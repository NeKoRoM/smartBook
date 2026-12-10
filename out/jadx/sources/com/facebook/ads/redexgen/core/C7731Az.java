package com.facebook.ads.redexgen.core;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Az */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7731Az {
    public static byte[] A0P;
    public static String[] A0Q = {"LlgsTT0Zui6IKPeQPgD8fSGM6QqYY5Rc", "pm8SMp4UFXjr9JE8LdvH4UGGKUCw8m3c", "zxRdy6MMcurCLd", "LTFO7rX5uSjfOX3uaTYKwhSNZ2EHHmg0", "A3FflbVDLT8hKrCOMbhf6ddg", "YVrA88PsPmqtAXS24dEjb0zjZhY9NNbQ", "ykDXgz0RSMwhstOtB5XzMrmFiU4VC1of", "nTtGLRyiyXzbXESigTOLKBAlDpVOCduX"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public AudioTrack A0H;
    public C7728Aw A0I;
    public Method A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public final InterfaceC7729Ax A0N;
    public final long[] A0O;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0P, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0Q[5].charAt(9) != 'm') {
                throw new RuntimeException();
            }
            A0Q[7] = "gTtjPRse8wyQODgaJCc8oOoIzj4GdKlV";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 87);
            i6++;
        }
    }

    public static void A06() {
        A0P = new byte[]{72, 74, 91, 99, 78, 91, 74, 65, 76, 86};
    }

    static {
        A06();
    }

    public C7731Az(InterfaceC7729Ax interfaceC7729Ax) {
        this.A0N = (InterfaceC7729Ax) AbstractC8120Hf.A01(interfaceC7729Ax);
        if (AbstractC8161IK.A02 >= 18) {
            try {
                this.A0J = AudioTrack.class.getMethod(A03(0, 10, 120), null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.A0O = new long[10];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    private long A00() {
        if (this.A0G != C16907C.TIME_UNSET) {
            long jElapsedRealtime = (((long) this.A03) * ((SystemClock.elapsedRealtime() * 1000) - this.A0G)) / 1000000;
            long framesSinceStop = this.A06;
            long elapsedTimeSinceStopUs = this.A0F;
            return Math.min(framesSinceStop, elapsedTimeSinceStopUs + jElapsedRealtime);
        }
        AudioTrack audioTrack = this.A0H;
        if (A0Q[5].charAt(9) != 'm') {
            throw new RuntimeException();
        }
        String[] strArr = A0Q;
        strArr[1] = "d80ONhhmndH09owa4u2QAX5SlUichMvU";
        strArr[6] = "CIqJ6TE5ysQtBriEUDM02SGlAUBl025g";
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        int state = this.A0H.getPlaybackHeadPosition();
        long j3 = ((long) state) & 4294967295L;
        if (this.A0M) {
            if (playState == 2 && j3 == 0) {
                this.A0C = this.A0A;
            }
            j3 += this.A0C;
        }
        int i3 = AbstractC8161IK.A02;
        String[] strArr2 = A0Q;
        String str = strArr2[1];
        String str2 = strArr2[6];
        int iCharAt = str.charAt(25);
        int state2 = str2.charAt(25);
        if (iCharAt != state2) {
            A0Q[7] = "5iWZAq8M1nv4aO5I6gqcI5mp7gM0VRVV";
            if (i3 <= 28) {
                if (j3 != 0 && this.A0A > 0 && playState == 3) {
                    if (this.A07 == C16907C.TIME_UNSET) {
                        this.A07 = SystemClock.elapsedRealtime();
                    }
                    return this.A0A;
                }
                this.A07 = C16907C.TIME_UNSET;
            }
        } else {
            A0Q[7] = "djRU2aqvmlim9RkyPQU7a4pzcS1yn5uI";
            if (i3 <= 28) {
                if (j3 != 0) {
                }
                this.A07 = C16907C.TIME_UNSET;
            }
        }
        if (this.A0A > j3) {
            this.A0D++;
        }
        this.A0A = j3;
        return (this.A0D << 32) + j3;
    }

    private long A01() {
        return A02(A00());
    }

    private long A02(long j3) {
        return (1000000 * j3) / ((long) this.A03);
    }

    private void A04() {
        long jA01 = A01();
        if (jA01 == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.A09 >= 30000) {
            this.A0O[this.A01] = jA01 - jNanoTime;
            this.A01 = (this.A01 + 1) % 10;
            if (this.A04 < 10) {
                this.A04++;
            }
            this.A09 = jNanoTime;
            this.A0E = 0L;
            for (int i3 = 0; i3 < this.A04; i3++) {
                long j3 = this.A0E;
                long j4 = this.A0O[i3];
                long playbackPositionUs = this.A04;
                this.A0E = j3 + (j4 / playbackPositionUs);
            }
        }
        if (this.A0M) {
            return;
        }
        A08(jNanoTime, jA01);
        String[] strArr = A0Q;
        if (strArr[0].charAt(8) != strArr[3].charAt(8)) {
            throw new RuntimeException();
        }
        A0Q[4] = "NIXZw08ktYL6dUzDfb0VMH0i";
        A07(jNanoTime);
    }

    private void A05() {
        this.A0E = 0L;
        this.A04 = 0;
        this.A01 = 0;
        this.A09 = 0L;
    }

    private void A07(long j3) {
        if (this.A0L && this.A0J != null && j3 - this.A08 >= 500000) {
            try {
                this.A0B = (((long) ((Integer) this.A0J.invoke(this.A0H, null)).intValue()) * 1000) - this.A05;
                this.A0B = Math.max(this.A0B, 0L);
                if (this.A0B > 5000000) {
                    this.A0N.ACM(this.A0B);
                    this.A0B = 0L;
                }
            } catch (Exception unused) {
                this.A0J = null;
            }
            this.A08 = j3;
        }
    }

    private void A08(long j3, long audioTimestampSystemTimeUs) {
        if (!this.A0I.A08(j3)) {
            return;
        }
        long jA02 = this.A0I.A02();
        long jA01 = this.A0I.A01();
        if (Math.abs(jA02 - j3) > 5000000) {
            this.A0N.ADk(jA01, jA02, j3, audioTimestampSystemTimeUs);
            this.A0I.A04();
        } else if (Math.abs(A02(jA01) - audioTimestampSystemTimeUs) > 5000000) {
            this.A0N.ADB(jA01, jA02, j3, audioTimestampSystemTimeUs);
            this.A0I.A04();
        } else {
            this.A0I.A03();
        }
    }

    private boolean A09() {
        return this.A0M && this.A0H.getPlayState() == 2 && A00() == 0;
    }

    public static boolean A0A(int i3) {
        return AbstractC8161IK.A02 < 23 && (i3 == 5 || i3 == 6);
    }

    public final int A0B(long j3) {
        int bytesPending = (int) (j3 - (A00() * ((long) this.A02)));
        return this.A00 - bytesPending;
    }

    public final long A0C(boolean z2) {
        long positionUs;
        if (this.A0H.getPlayState() == 3) {
            A04();
        }
        long timestampPositionUs = System.nanoTime() / 1000;
        if (this.A0I.A06()) {
            long systemTimeUs = this.A0I.A01();
            long timestampPositionFrames = A02(systemTimeUs);
            if (!this.A0I.A07()) {
                return timestampPositionFrames;
            }
            long systemTimeUs2 = this.A0I.A02();
            return timestampPositionFrames + (timestampPositionUs - systemTimeUs2);
        }
        if (this.A04 == 0) {
            positionUs = A01();
        } else {
            long positionUs2 = this.A0E;
            positionUs = positionUs2 + timestampPositionUs;
        }
        if (!z2) {
            long j3 = this.A0B;
            String[] strArr = A0Q;
            if (strArr[0].charAt(8) != strArr[3].charAt(8)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0Q;
            strArr2[0] = "lcRtxCp1u16sb9wLaNGF5MQQPhmhPIjy";
            strArr2[3] = "crTnJJYSu7Bzqj8lWvsfk12r9Prdsw4f";
            return positionUs - j3;
        }
        return positionUs;
    }

    public final void A0D() {
        A05();
        this.A0H = null;
        this.A0I = null;
    }

    public final void A0E() {
        this.A0I.A05();
    }

    public final void A0F(long j3) {
        this.A0F = A00();
        this.A0G = SystemClock.elapsedRealtime() * 1000;
        this.A06 = j3;
    }

    public final void A0G(AudioTrack audioTrack, int i3, int i4, int i5) {
        long jA02;
        this.A0H = audioTrack;
        this.A02 = i4;
        this.A00 = i5;
        this.A0I = new C7728Aw(audioTrack);
        this.A03 = audioTrack.getSampleRate();
        this.A0M = A0A(i3);
        this.A0L = AbstractC8161IK.A0c(i3);
        if (this.A0L) {
            long j3 = i5 / i4;
            if (A0Q[7].charAt(5) == 'U') {
                throw new RuntimeException();
            }
            A0Q[7] = "0drPZAnnslhsUu7nqTZLhFKaqhlU4ehr";
            jA02 = A02(j3);
        } else {
            jA02 = -9223372036854775807L;
        }
        this.A05 = jA02;
        this.A0A = 0L;
        this.A0D = 0L;
        this.A0C = 0L;
        this.A0K = false;
        this.A0G = C16907C.TIME_UNSET;
        this.A07 = C16907C.TIME_UNSET;
        this.A0B = 0L;
    }

    public final boolean A0H() {
        return this.A0H.getPlayState() == 3;
    }

    public final boolean A0I() {
        A05();
        if (this.A0G == C16907C.TIME_UNSET) {
            this.A0I.A05();
            return true;
        }
        return false;
    }

    public final boolean A0J(long j3) {
        return j3 > A00() || A09();
    }

    public final boolean A0K(long j3) {
        return this.A07 != C16907C.TIME_UNSET && j3 > 0 && SystemClock.elapsedRealtime() - this.A07 >= 200;
    }

    public final boolean A0L(long j3) {
        int playState = this.A0H.getPlayState();
        if (this.A0M) {
            if (playState == 2) {
                this.A0K = false;
                return false;
            }
            if (playState == 1 && A00() == 0) {
                return false;
            }
        }
        boolean hadData = this.A0K;
        this.A0K = A0J(j3);
        if (hadData && !this.A0K && playState != 1 && this.A0N != null) {
            this.A0N.ADt(this.A00, AbstractC76469b.A01(this.A05));
        }
        return true;
    }
}
