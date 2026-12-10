package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class Sonic {
    private static final int AMDF_FREQUENCY = 4000;
    private static final int MAXIMUM_PITCH = 400;
    private static final int MINIMUM_PITCH = 65;
    private final int channelCount;
    private final short[] downSampleBuffer;
    private short[] inputBuffer;
    private int inputFrameCount;
    private final int inputSampleRateHz;
    private int maxDiff;
    private final int maxPeriod;
    private final int maxRequiredFrameCount;
    private int minDiff;
    private final int minPeriod;
    private int newRatePosition;
    private int oldRatePosition;
    private short[] outputBuffer;
    private int outputFrameCount;
    private final float pitch;
    private short[] pitchBuffer;
    private int pitchFrameCount;
    private int prevMinDiff;
    private int prevPeriod;
    private final float rate;
    private int remainingInputToCopyFrameCount;
    private final float speed;

    public Sonic(int i3, int i4, float f3, float f4, int i5) {
        this.inputSampleRateHz = i3;
        this.channelCount = i4;
        this.speed = f3;
        this.pitch = f4;
        this.rate = i3 / i5;
        this.minPeriod = i3 / 400;
        int i6 = i3 / 65;
        this.maxPeriod = i6;
        int i7 = i6 * 2;
        this.maxRequiredFrameCount = i7;
        this.downSampleBuffer = new short[i7];
        this.inputBuffer = new short[i7 * i4];
        this.outputBuffer = new short[i7 * i4];
        this.pitchBuffer = new short[i7 * i4];
    }

    private void adjustRate(float f3, int i3) {
        int i4;
        int i5;
        if (this.outputFrameCount == i3) {
            return;
        }
        int i6 = this.inputSampleRateHz;
        int i7 = (int) (i6 / f3);
        while (true) {
            if (i7 <= 16384 && i6 <= 16384) {
                break;
            }
            i7 /= 2;
            i6 /= 2;
        }
        moveNewSamplesToPitchBuffer(i3);
        int i8 = 0;
        while (true) {
            int i9 = this.pitchFrameCount;
            if (i8 >= i9 - 1) {
                removePitchFrames(i9 - 1);
                return;
            }
            while (true) {
                i4 = this.oldRatePosition;
                int i10 = (i4 + 1) * i7;
                i5 = this.newRatePosition;
                if (i10 <= i5 * i6) {
                    break;
                }
                this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, 1);
                int i11 = 0;
                while (true) {
                    int i12 = this.channelCount;
                    if (i11 < i12) {
                        this.outputBuffer[(this.outputFrameCount * i12) + i11] = interpolate(this.pitchBuffer, (i12 * i8) + i11, i6, i7);
                        i11++;
                    }
                }
                this.newRatePosition++;
                this.outputFrameCount++;
            }
            int i13 = i4 + 1;
            this.oldRatePosition = i13;
            if (i13 == i6) {
                this.oldRatePosition = 0;
                Assertions.checkState(i5 == i7);
                this.newRatePosition = 0;
            }
            i8++;
        }
    }

    private void changeSpeed(float f3) {
        int iSkipPitchPeriod;
        int i3 = this.inputFrameCount;
        if (i3 < this.maxRequiredFrameCount) {
            return;
        }
        int i4 = 0;
        do {
            if (this.remainingInputToCopyFrameCount > 0) {
                iSkipPitchPeriod = copyInputToOutput(i4);
            } else {
                int iFindPitchPeriod = findPitchPeriod(this.inputBuffer, i4);
                iSkipPitchPeriod = ((double) f3) > 1.0d ? iFindPitchPeriod + skipPitchPeriod(this.inputBuffer, i4, f3, iFindPitchPeriod) : insertPitchPeriod(this.inputBuffer, i4, f3, iFindPitchPeriod);
            }
            i4 += iSkipPitchPeriod;
        } while (this.maxRequiredFrameCount + i4 <= i3);
        removeProcessedInputFrames(i4);
    }

    private int copyInputToOutput(int i3) {
        int iMin = Math.min(this.maxRequiredFrameCount, this.remainingInputToCopyFrameCount);
        copyToOutput(this.inputBuffer, i3, iMin);
        this.remainingInputToCopyFrameCount -= iMin;
        return iMin;
    }

    private void copyToOutput(short[] sArr, int i3, int i4) {
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i4);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        int i5 = this.channelCount;
        System.arraycopy(sArr, i3 * i5, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount * i5, i5 * i4);
        this.outputFrameCount += i4;
    }

    private void downSampleInput(short[] sArr, int i3, int i4) {
        int i5 = this.maxRequiredFrameCount / i4;
        int i6 = this.channelCount;
        int i7 = i4 * i6;
        int i8 = i3 * i6;
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = 0;
            for (int i11 = 0; i11 < i7; i11++) {
                i10 += sArr[(i9 * i7) + i8 + i11];
            }
            this.downSampleBuffer[i9] = (short) (i10 / i7);
        }
    }

    private short[] ensureSpaceForAdditionalFrames(short[] sArr, int i3, int i4) {
        int length = sArr.length;
        int i5 = this.channelCount;
        int i6 = length / i5;
        return i3 + i4 <= i6 ? sArr : Arrays.copyOf(sArr, (((i6 * 3) / 2) + i4) * i5);
    }

    private int findPitchPeriod(short[] sArr, int i3) {
        int iFindPitchPeriodInRange;
        int i4 = this.inputSampleRateHz;
        int i5 = i4 > 4000 ? i4 / 4000 : 1;
        if (this.channelCount == 1 && i5 == 1) {
            iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i3, this.minPeriod, this.maxPeriod);
        } else {
            downSampleInput(sArr, i3, i5);
            int iFindPitchPeriodInRange2 = findPitchPeriodInRange(this.downSampleBuffer, 0, this.minPeriod / i5, this.maxPeriod / i5);
            if (i5 != 1) {
                int i6 = iFindPitchPeriodInRange2 * i5;
                int i7 = i5 * 4;
                int i8 = i6 - i7;
                int i9 = i6 + i7;
                int i10 = this.minPeriod;
                if (i8 < i10) {
                    i8 = i10;
                }
                int i11 = this.maxPeriod;
                if (i9 > i11) {
                    i9 = i11;
                }
                if (this.channelCount == 1) {
                    iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i3, i8, i9);
                } else {
                    downSampleInput(sArr, i3, 1);
                    iFindPitchPeriodInRange = findPitchPeriodInRange(this.downSampleBuffer, 0, i8, i9);
                }
            } else {
                iFindPitchPeriodInRange = iFindPitchPeriodInRange2;
            }
        }
        int i12 = previousPeriodBetter(this.minDiff, this.maxDiff) ? this.prevPeriod : iFindPitchPeriodInRange;
        this.prevMinDiff = this.minDiff;
        this.prevPeriod = iFindPitchPeriodInRange;
        return i12;
    }

    private int findPitchPeriodInRange(short[] sArr, int i3, int i4, int i5) {
        int i6 = i3 * this.channelCount;
        int i7 = 255;
        int i8 = 1;
        int i9 = 0;
        int i10 = 0;
        while (i4 <= i5) {
            int iAbs = 0;
            for (int i11 = 0; i11 < i4; i11++) {
                iAbs += Math.abs(sArr[i6 + i11] - sArr[(i6 + i4) + i11]);
            }
            if (iAbs * i9 < i8 * i4) {
                i9 = i4;
                i8 = iAbs;
            }
            if (iAbs * i7 > i10 * i4) {
                i7 = i4;
                i10 = iAbs;
            }
            i4++;
        }
        this.minDiff = i8 / i9;
        this.maxDiff = i10 / i7;
        return i9;
    }

    private int insertPitchPeriod(short[] sArr, int i3, float f3, int i4) {
        int i5;
        if (f3 < 0.5f) {
            i5 = (int) ((i4 * f3) / (1.0f - f3));
        } else {
            this.remainingInputToCopyFrameCount = (int) ((i4 * ((2.0f * f3) - 1.0f)) / (1.0f - f3));
            i5 = i4;
        }
        int i6 = i4 + i5;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i6);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        int i7 = this.channelCount;
        System.arraycopy(sArr, i3 * i7, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount * i7, i7 * i4);
        overlapAdd(i5, this.channelCount, this.outputBuffer, this.outputFrameCount + i4, sArr, i3 + i4, sArr, i3);
        this.outputFrameCount += i6;
        return i5;
    }

    private short interpolate(short[] sArr, int i3, int i4, int i5) {
        short s2 = sArr[i3];
        short s3 = sArr[i3 + this.channelCount];
        int i6 = this.newRatePosition * i4;
        int i7 = this.oldRatePosition;
        int i8 = i7 * i5;
        int i9 = (i7 + 1) * i5;
        int i10 = i9 - i6;
        int i11 = i9 - i8;
        return (short) (((s2 * i10) + ((i11 - i10) * s3)) / i11);
    }

    private void moveNewSamplesToPitchBuffer(int i3) {
        int i4 = this.outputFrameCount - i3;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.pitchBuffer, this.pitchFrameCount, i4);
        this.pitchBuffer = sArrEnsureSpaceForAdditionalFrames;
        short[] sArr = this.outputBuffer;
        int i5 = this.channelCount;
        System.arraycopy(sArr, i3 * i5, sArrEnsureSpaceForAdditionalFrames, this.pitchFrameCount * i5, i5 * i4);
        this.outputFrameCount = i3;
        this.pitchFrameCount += i4;
    }

    private static void overlapAdd(int i3, int i4, short[] sArr, int i5, short[] sArr2, int i6, short[] sArr3, int i7) {
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = (i5 * i4) + i8;
            int i10 = (i7 * i4) + i8;
            int i11 = (i6 * i4) + i8;
            for (int i12 = 0; i12 < i3; i12++) {
                sArr[i9] = (short) (((sArr2[i11] * (i3 - i12)) + (sArr3[i10] * i12)) / i3);
                i9 += i4;
                i11 += i4;
                i10 += i4;
            }
        }
    }

    private boolean previousPeriodBetter(int i3, int i4) {
        return i3 != 0 && this.prevPeriod != 0 && i4 <= i3 * 3 && i3 * 2 > this.prevMinDiff * 3;
    }

    private void processStreamInput() {
        int i3 = this.outputFrameCount;
        float f3 = this.speed;
        float f4 = this.pitch;
        float f5 = f3 / f4;
        float f6 = this.rate * f4;
        double d3 = f5;
        if (d3 > 1.00001d || d3 < 0.99999d) {
            changeSpeed(f5);
        } else {
            copyToOutput(this.inputBuffer, 0, this.inputFrameCount);
            this.inputFrameCount = 0;
        }
        if (f6 != 1.0f) {
            adjustRate(f6, i3);
        }
    }

    private void removePitchFrames(int i3) {
        if (i3 == 0) {
            return;
        }
        short[] sArr = this.pitchBuffer;
        int i4 = this.channelCount;
        System.arraycopy(sArr, i3 * i4, sArr, 0, (this.pitchFrameCount - i3) * i4);
        this.pitchFrameCount -= i3;
    }

    private void removeProcessedInputFrames(int i3) {
        int i4 = this.inputFrameCount - i3;
        short[] sArr = this.inputBuffer;
        int i5 = this.channelCount;
        System.arraycopy(sArr, i3 * i5, sArr, 0, i5 * i4);
        this.inputFrameCount = i4;
    }

    private int skipPitchPeriod(short[] sArr, int i3, float f3, int i4) {
        int i5;
        if (f3 >= 2.0f) {
            i5 = (int) (i4 / (f3 - 1.0f));
        } else {
            this.remainingInputToCopyFrameCount = (int) ((i4 * (2.0f - f3)) / (f3 - 1.0f));
            i5 = i4;
        }
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i5);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        overlapAdd(i5, this.channelCount, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount, sArr, i3, sArr, i3 + i4);
        this.outputFrameCount += i5;
        return i5;
    }

    public final void flush() {
        this.inputFrameCount = 0;
        this.outputFrameCount = 0;
        this.pitchFrameCount = 0;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.prevPeriod = 0;
        this.prevMinDiff = 0;
        this.minDiff = 0;
        this.maxDiff = 0;
    }

    public final int getFramesAvailable() {
        return this.outputFrameCount;
    }

    public final void getOutput(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.channelCount, this.outputFrameCount);
        shortBuffer.put(this.outputBuffer, 0, this.channelCount * iMin);
        int i3 = this.outputFrameCount - iMin;
        this.outputFrameCount = i3;
        short[] sArr = this.outputBuffer;
        int i4 = this.channelCount;
        System.arraycopy(sArr, iMin * i4, sArr, 0, i3 * i4);
    }

    public final void queueEndOfStream() {
        int i3;
        int i4 = this.inputFrameCount;
        float f3 = this.speed;
        float f4 = this.pitch;
        int i5 = this.outputFrameCount + ((int) ((((i4 / (f3 / f4)) + this.pitchFrameCount) / (this.rate * f4)) + 0.5f));
        this.inputBuffer = ensureSpaceForAdditionalFrames(this.inputBuffer, i4, (this.maxRequiredFrameCount * 2) + i4);
        int i6 = 0;
        while (true) {
            i3 = this.maxRequiredFrameCount;
            int i7 = this.channelCount;
            if (i6 >= i3 * 2 * i7) {
                break;
            }
            this.inputBuffer[(i7 * i4) + i6] = 0;
            i6++;
        }
        this.inputFrameCount += i3 * 2;
        processStreamInput();
        if (this.outputFrameCount > i5) {
            this.outputFrameCount = i5;
        }
        this.inputFrameCount = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.pitchFrameCount = 0;
    }

    public final void queueInput(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i3 = this.channelCount;
        int i4 = iRemaining / i3;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.inputBuffer, this.inputFrameCount, i4);
        this.inputBuffer = sArrEnsureSpaceForAdditionalFrames;
        shortBuffer.get(sArrEnsureSpaceForAdditionalFrames, this.inputFrameCount * this.channelCount, ((i3 * i4) * 2) / 2);
        this.inputFrameCount += i4;
        processStreamInput();
    }
}
