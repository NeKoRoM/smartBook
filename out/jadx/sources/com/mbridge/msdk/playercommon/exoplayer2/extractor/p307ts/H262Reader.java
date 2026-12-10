package com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts;

import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class H262Reader implements ElementaryStreamReader {
    private static final double[] FRAME_RATE_VALUES = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private static final int START_EXTENSION = 181;
    private static final int START_GROUP = 184;
    private static final int START_PICTURE = 0;
    private static final int START_SEQUENCE_HEADER = 179;
    private String formatId;
    private long frameDurationUs;
    private boolean hasOutputFormat;
    private TrackOutput output;
    private long pesTimeUs;
    private boolean sampleHasPicture;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;
    private boolean startedFirstSample;
    private long totalBytesWritten;
    private final boolean[] prefixFlags = new boolean[4];
    private final CsdBuffer csdBuffer = new CsdBuffer(128);

    private static final class CsdBuffer {
        private static final byte[] START_CODE = {0, 0, 1};
        public byte[] data;
        private boolean isFilling;
        public int length;
        public int sequenceExtensionPosition;

        public CsdBuffer(int i3) {
            this.data = new byte[i3];
        }

        public final void onData(byte[] bArr, int i3, int i4) {
            if (this.isFilling) {
                int i5 = i4 - i3;
                byte[] bArr2 = this.data;
                int length = bArr2.length;
                int i6 = this.length;
                if (length < i6 + i5) {
                    this.data = Arrays.copyOf(bArr2, (i6 + i5) * 2);
                }
                System.arraycopy(bArr, i3, this.data, this.length, i5);
                this.length += i5;
            }
        }

        public final boolean onStartCode(int i3, int i4) {
            if (this.isFilling) {
                int i5 = this.length - i4;
                this.length = i5;
                if (this.sequenceExtensionPosition != 0 || i3 != H262Reader.START_EXTENSION) {
                    this.isFilling = false;
                    return true;
                }
                this.sequenceExtensionPosition = i5;
            } else if (i3 == H262Reader.START_SEQUENCE_HEADER) {
                this.isFilling = true;
            }
            byte[] bArr = START_CODE;
            onData(bArr, 0, bArr.length);
            return false;
        }

        public final void reset() {
            this.isFilling = false;
            this.length = 0;
            this.sequenceExtensionPosition = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0069  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    /* JADX WARN: Code duplicated, block: B:20:0x008f  */
    private static Pair<Format, Long> parseCsdBuffer(CsdBuffer csdBuffer, String str) {
        float f3;
        int i3;
        float f4;
        int i4;
        long j3;
        double[] dArr;
        double d3;
        int i5;
        int i6;
        byte[] bArrCopyOf = Arrays.copyOf(csdBuffer.data, csdBuffer.length);
        int i7 = bArrCopyOf[4] & 255;
        byte b3 = bArrCopyOf[5];
        int i8 = (i7 << 4) | ((b3 & 255) >> 4);
        int i9 = ((b3 & Ascii.f52489SI) << 8) | (bArrCopyOf[6] & 255);
        int i10 = (bArrCopyOf[7] & 240) >> 4;
        if (i10 == 2) {
            f3 = i9 * 4;
            i3 = i8 * 3;
        } else {
            if (i10 != 3) {
                if (i10 != 4) {
                    f4 = 1.0f;
                } else {
                    f3 = i9 * 121;
                    i3 = i8 * 100;
                }
                Format formatCreateVideoSampleFormat = Format.createVideoSampleFormat(str, MimeTypes.VIDEO_MPEG2, null, -1, -1, i8, i9, -1.0f, Collections.singletonList(bArrCopyOf), -1, f4, null);
                i4 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
                if (i4 >= 0) {
                    dArr = FRAME_RATE_VALUES;
                    if (i4 < dArr.length) {
                        d3 = dArr[i4];
                        byte b4 = bArrCopyOf[csdBuffer.sequenceExtensionPosition + 9];
                        i5 = (b4 & 96) >> 5;
                        i6 = b4 & Ascii.f52492US;
                        if (i5 != i6) {
                            d3 *= (((double) i5) + 1.0d) / ((double) (i6 + 1));
                        }
                        j3 = (long) (1000000.0d / d3);
                    } else {
                        j3 = 0;
                    }
                } else {
                    j3 = 0;
                }
                return Pair.create(formatCreateVideoSampleFormat, Long.valueOf(j3));
            }
            f3 = i9 * 16;
            i3 = i8 * 9;
        }
        f4 = f3 / i3;
        Format formatCreateVideoSampleFormat2 = Format.createVideoSampleFormat(str, MimeTypes.VIDEO_MPEG2, null, -1, -1, i8, i9, -1.0f, Collections.singletonList(bArrCopyOf), -1, f4, null);
        i4 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
        if (i4 >= 0) {
            dArr = FRAME_RATE_VALUES;
            if (i4 < dArr.length) {
                d3 = dArr[i4];
                byte b5 = bArrCopyOf[csdBuffer.sequenceExtensionPosition + 9];
                i5 = (b5 & 96) >> 5;
                i6 = b5 & Ascii.f52492US;
                if (i5 != i6) {
                    d3 *= (((double) i5) + 1.0d) / ((double) (i6 + 1));
                }
                j3 = (long) (1000000.0d / d3);
            } else {
                j3 = 0;
            }
        } else {
            j3 = 0;
        }
        return Pair.create(formatCreateVideoSampleFormat2, Long.valueOf(j3));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.ElementaryStreamReader
    public final void consume(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        int iLimit = parsableByteArray.limit();
        byte[] bArr = parsableByteArray.data;
        this.totalBytesWritten += (long) parsableByteArray.bytesLeft();
        this.output.sampleData(parsableByteArray, parsableByteArray.bytesLeft());
        while (true) {
            int iFindNalUnit = NalUnitUtil.findNalUnit(bArr, position, iLimit, this.prefixFlags);
            if (iFindNalUnit == iLimit) {
                break;
            }
            int i3 = iFindNalUnit + 3;
            int i4 = parsableByteArray.data[i3] & 255;
            if (!this.hasOutputFormat) {
                int i5 = iFindNalUnit - position;
                if (i5 > 0) {
                    this.csdBuffer.onData(bArr, position, iFindNalUnit);
                }
                if (this.csdBuffer.onStartCode(i4, i5 < 0 ? -i5 : 0)) {
                    Pair<Format, Long> csdBuffer = parseCsdBuffer(this.csdBuffer, this.formatId);
                    this.output.format((Format) csdBuffer.first);
                    this.frameDurationUs = ((Long) csdBuffer.second).longValue();
                    this.hasOutputFormat = true;
                }
            }
            if (i4 == 0 || i4 == START_SEQUENCE_HEADER) {
                int i6 = iLimit - iFindNalUnit;
                if (this.startedFirstSample && this.sampleHasPicture && this.hasOutputFormat) {
                    this.output.sampleMetadata(this.sampleTimeUs, this.sampleIsKeyframe ? 1 : 0, ((int) (this.totalBytesWritten - this.samplePosition)) - i6, i6, null);
                }
                boolean z2 = this.startedFirstSample;
                if (!z2 || this.sampleHasPicture) {
                    this.samplePosition = this.totalBytesWritten - ((long) i6);
                    long j3 = this.pesTimeUs;
                    if (j3 == C16907C.TIME_UNSET) {
                        j3 = z2 ? this.sampleTimeUs + this.frameDurationUs : 0L;
                    }
                    this.sampleTimeUs = j3;
                    this.sampleIsKeyframe = false;
                    this.pesTimeUs = C16907C.TIME_UNSET;
                    this.startedFirstSample = true;
                }
                this.sampleHasPicture = i4 == 0;
            } else if (i4 == START_GROUP) {
                this.sampleIsKeyframe = true;
            }
            position = i3;
        }
        if (this.hasOutputFormat) {
            return;
        }
        this.csdBuffer.onData(bArr, position, iLimit);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.ElementaryStreamReader
    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        this.formatId = trackIdGenerator.getFormatId();
        this.output = extractorOutput.track(trackIdGenerator.getTrackId(), 2);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.ElementaryStreamReader
    public final void packetFinished() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.ElementaryStreamReader
    public final void packetStarted(long j3, boolean z2) {
        this.pesTimeUs = j3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.ElementaryStreamReader
    public final void seek() {
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.csdBuffer.reset();
        this.totalBytesWritten = 0L;
        this.startedFirstSample = false;
    }
}
