package androidx.media3.extractor.wav;

import android.net.Uri;
import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.WavUtil;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class WavExtractor implements Extractor {

    /* JADX INFO: renamed from: h */
    public static final ExtractorsFactory f45578h = new ExtractorsFactory() { // from class: androidx.media3.extractor.wav.a
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return WavExtractor.m38446g();
        }
    };

    /* JADX INFO: renamed from: a */
    private ExtractorOutput f45579a;

    /* JADX INFO: renamed from: b */
    private TrackOutput f45580b;

    /* JADX INFO: renamed from: e */
    private OutputWriter f45583e;

    /* JADX INFO: renamed from: c */
    private int f45581c = 0;

    /* JADX INFO: renamed from: d */
    private long f45582d = -1;

    /* JADX INFO: renamed from: f */
    private int f45584f = -1;

    /* JADX INFO: renamed from: g */
    private long f45585g = -1;

    /* JADX INFO: loaded from: classes10.dex */
    private static final class ImaAdPcmOutputWriter implements OutputWriter {

        /* JADX INFO: renamed from: m */
        private static final int[] f45586m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n */
        private static final int[] f45587n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a */
        private final ExtractorOutput f45588a;

        /* JADX INFO: renamed from: b */
        private final TrackOutput f45589b;

        /* JADX INFO: renamed from: c */
        private final WavFormat f45590c;

        /* JADX INFO: renamed from: d */
        private final int f45591d;

        /* JADX INFO: renamed from: e */
        private final byte[] f45592e;

        /* JADX INFO: renamed from: f */
        private final ParsableByteArray f45593f;

        /* JADX INFO: renamed from: g */
        private final int f45594g;

        /* JADX INFO: renamed from: h */
        private final Format f45595h;

        /* JADX INFO: renamed from: i */
        private int f45596i;

        /* JADX INFO: renamed from: j */
        private long f45597j;

        /* JADX INFO: renamed from: k */
        private int f45598k;

        /* JADX INFO: renamed from: l */
        private long f45599l;

        public ImaAdPcmOutputWriter(ExtractorOutput extractorOutput, TrackOutput trackOutput, WavFormat wavFormat) throws ParserException {
            this.f45588a = extractorOutput;
            this.f45589b = trackOutput;
            this.f45590c = wavFormat;
            int iMax = Math.max(1, wavFormat.f45610c / 10);
            this.f45594g = iMax;
            ParsableByteArray parsableByteArray = new ParsableByteArray(wavFormat.f45614g);
            parsableByteArray.m32876z();
            int iM32876z = parsableByteArray.m32876z();
            this.f45591d = iM32876z;
            int i3 = wavFormat.f45609b;
            int i4 = (((wavFormat.f45612e - (i3 * 4)) * 8) / (wavFormat.f45613f * i3)) + 1;
            if (iM32876z == i4) {
                int iM33005k = Util.m33005k(iMax, iM32876z);
                this.f45592e = new byte[wavFormat.f45612e * iM33005k];
                this.f45593f = new ParsableByteArray(iM33005k * m38456h(iM32876z, i3));
                int i5 = ((wavFormat.f45610c * wavFormat.f45612e) * 8) / iM32876z;
                this.f45595h = new Format.Builder().m31909i0(MimeTypes.AUDIO_RAW).m31884J(i5).m31904d0(i5).m31901a0(m38456h(iMax, i3)).m31885K(wavFormat.f45609b).m31910j0(wavFormat.f45610c).m31903c0(2).m31882H();
                return;
            }
            throw ParserException.m32133a("Expected frames per block: " + i4 + "; got: " + iM32876z, null);
        }

        /* JADX INFO: renamed from: d */
        private void m38452d(byte[] bArr, int i3, ParsableByteArray parsableByteArray) {
            for (int i4 = 0; i4 < i3; i4++) {
                for (int i5 = 0; i5 < this.f45590c.f45609b; i5++) {
                    m38453e(bArr, i4, i5, parsableByteArray.m32857e());
                }
            }
            int iM38455g = m38455g(this.f45591d * i3);
            parsableByteArray.m32852U(0);
            parsableByteArray.m32851T(iM38455g);
        }

        /* JADX INFO: renamed from: e */
        private void m38453e(byte[] bArr, int i3, int i4, byte[] bArr2) {
            WavFormat wavFormat = this.f45590c;
            int i5 = wavFormat.f45612e;
            int i6 = wavFormat.f45609b;
            int i7 = (i3 * i5) + (i4 * 4);
            int i8 = (i6 * 4) + i7;
            int i9 = (i5 / i6) - 4;
            int iM33020p = (short) (((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255));
            int iMin = Math.min(bArr[i7 + 2] & 255, 88);
            int i10 = f45587n[iMin];
            int i11 = ((i3 * this.f45591d * i6) + i4) * 2;
            bArr2[i11] = (byte) (iM33020p & 255);
            bArr2[i11 + 1] = (byte) (iM33020p >> 8);
            for (int i12 = 0; i12 < i9 * 2; i12++) {
                byte b3 = bArr[((i12 / 8) * i6 * 4) + i8 + ((i12 / 2) % 4)];
                int i13 = i12 % 2 == 0 ? b3 & Ascii.f52489SI : (b3 & 255) >> 4;
                int i14 = ((((i13 & 7) * 2) + 1) * i10) >> 3;
                if ((i13 & 8) != 0) {
                    i14 = -i14;
                }
                iM33020p = Util.m33020p(iM33020p + i14, -32768, 32767);
                i11 += i6 * 2;
                bArr2[i11] = (byte) (iM33020p & 255);
                bArr2[i11 + 1] = (byte) (iM33020p >> 8);
                int i15 = iMin + f45586m[i13];
                int[] iArr = f45587n;
                iMin = Util.m33020p(i15, 0, iArr.length - 1);
                i10 = iArr[iMin];
            }
        }

        /* JADX INFO: renamed from: f */
        private int m38454f(int i3) {
            return i3 / (this.f45590c.f45609b * 2);
        }

        /* JADX INFO: renamed from: g */
        private int m38455g(int i3) {
            return m38456h(i3, this.f45590c.f45609b);
        }

        /* JADX INFO: renamed from: h */
        private static int m38456h(int i3, int i4) {
            return i3 * 2 * i4;
        }

        /* JADX INFO: renamed from: i */
        private void m38457i(int i3) {
            long jM32960S0 = this.f45597j + Util.m32960S0(this.f45599l, 1000000L, this.f45590c.f45610c);
            int iM38455g = m38455g(i3);
            this.f45589b.mo35225f(jM32960S0, 1, iM38455g, this.f45598k - iM38455g, null);
            this.f45599l += (long) i3;
            this.f45598k -= iM38455g;
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: a */
        public void mo38458a(int i3, long j3) {
            this.f45588a.mo35208c(new WavSeekMap(this.f45590c, this.f45591d, i3, j3));
            this.f45589b.mo35223d(this.f45595h);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: b */
        public void mo38459b(long j3) {
            this.f45596i = 0;
            this.f45597j = j3;
            this.f45598k = 0;
            this.f45599l = 0L;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0039 A[LOOP:0: B:6:0x001f->B:12:0x0039, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x003f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x001c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0021  */
        /* JADX WARN: Code duplicated, block: B:9:0x0025  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0036 -> B:4:0x001c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: c */
        public boolean mo38460c(androidx.media3.extractor.ExtractorInput r7, long r8) {
            /*
                r6 = this;
                int r0 = r6.f45594g
                int r1 = r6.f45598k
                int r1 = r6.m38454f(r1)
                int r0 = r0 - r1
                int r1 = r6.f45591d
                int r0 = androidx.media3.common.util.Util.m33005k(r0, r1)
                androidx.media3.extractor.wav.WavFormat r1 = r6.f45590c
                int r1 = r1.f45612e
                int r0 = r0 * r1
                r1 = 0
                r3 = 1
                int r4 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r4 != 0) goto L1e
            L1c:
                r1 = 1
                goto L1f
            L1e:
                r1 = 0
            L1f:
                if (r1 != 0) goto L3f
                int r2 = r6.f45596i
                if (r2 >= r0) goto L3f
                int r2 = r0 - r2
                long r4 = (long) r2
                long r4 = java.lang.Math.min(r4, r8)
                int r2 = (int) r4
                byte[] r4 = r6.f45592e
                int r5 = r6.f45596i
                int r2 = r7.read(r4, r5, r2)
                r4 = -1
                if (r2 != r4) goto L39
                goto L1c
            L39:
                int r4 = r6.f45596i
                int r4 = r4 + r2
                r6.f45596i = r4
                goto L1f
            L3f:
                int r7 = r6.f45596i
                androidx.media3.extractor.wav.WavFormat r8 = r6.f45590c
                int r8 = r8.f45612e
                int r7 = r7 / r8
                if (r7 <= 0) goto L77
                byte[] r8 = r6.f45592e
                androidx.media3.common.util.ParsableByteArray r9 = r6.f45593f
                r6.m38452d(r8, r7, r9)
                int r8 = r6.f45596i
                androidx.media3.extractor.wav.WavFormat r9 = r6.f45590c
                int r9 = r9.f45612e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f45596i = r8
                androidx.media3.common.util.ParsableByteArray r7 = r6.f45593f
                int r7 = r7.m32859g()
                androidx.media3.extractor.TrackOutput r8 = r6.f45589b
                androidx.media3.common.util.ParsableByteArray r9 = r6.f45593f
                r8.mo35221b(r9, r7)
                int r8 = r6.f45598k
                int r8 = r8 + r7
                r6.f45598k = r8
                int r7 = r6.m38454f(r8)
                int r8 = r6.f45594g
                if (r7 < r8) goto L77
                r6.m38457i(r8)
            L77:
                if (r1 == 0) goto L84
                int r7 = r6.f45598k
                int r7 = r6.m38454f(r7)
                if (r7 <= 0) goto L84
                r6.m38457i(r7)
            L84:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.wav.WavExtractor.ImaAdPcmOutputWriter.mo38460c(androidx.media3.extractor.ExtractorInput, long):boolean");
        }
    }

    private interface OutputWriter {
        /* JADX INFO: renamed from: a */
        void mo38458a(int i3, long j3);

        /* JADX INFO: renamed from: b */
        void mo38459b(long j3);

        /* JADX INFO: renamed from: c */
        boolean mo38460c(ExtractorInput extractorInput, long j3);
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class PassthroughOutputWriter implements OutputWriter {

        /* JADX INFO: renamed from: a */
        private final ExtractorOutput f45600a;

        /* JADX INFO: renamed from: b */
        private final TrackOutput f45601b;

        /* JADX INFO: renamed from: c */
        private final WavFormat f45602c;

        /* JADX INFO: renamed from: d */
        private final Format f45603d;

        /* JADX INFO: renamed from: e */
        private final int f45604e;

        /* JADX INFO: renamed from: f */
        private long f45605f;

        /* JADX INFO: renamed from: g */
        private int f45606g;

        /* JADX INFO: renamed from: h */
        private long f45607h;

        public PassthroughOutputWriter(ExtractorOutput extractorOutput, TrackOutput trackOutput, WavFormat wavFormat, String str, int i3) throws ParserException {
            this.f45600a = extractorOutput;
            this.f45601b = trackOutput;
            this.f45602c = wavFormat;
            int i4 = (wavFormat.f45609b * wavFormat.f45613f) / 8;
            if (wavFormat.f45612e == i4) {
                int i5 = wavFormat.f45610c;
                int i6 = i5 * i4 * 8;
                int iMax = Math.max(i4, (i5 * i4) / 10);
                this.f45604e = iMax;
                this.f45603d = new Format.Builder().m31909i0(str).m31884J(i6).m31904d0(i6).m31901a0(iMax).m31885K(wavFormat.f45609b).m31910j0(wavFormat.f45610c).m31903c0(i3).m31882H();
                return;
            }
            throw ParserException.m32133a("Expected block size: " + i4 + "; got: " + wavFormat.f45612e, null);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: a */
        public void mo38458a(int i3, long j3) {
            this.f45600a.mo35208c(new WavSeekMap(this.f45602c, 1, i3, j3));
            this.f45601b.mo35223d(this.f45603d);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: b */
        public void mo38459b(long j3) {
            this.f45605f = j3;
            this.f45606g = 0;
            this.f45607h = 0L;
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: c */
        public boolean mo38460c(ExtractorInput extractorInput, long j3) {
            int i3;
            int i4;
            long j4 = j3;
            while (j4 > 0 && (i3 = this.f45606g) < (i4 = this.f45604e)) {
                int iMo35224e = this.f45601b.mo35224e(extractorInput, (int) Math.min(i4 - i3, j4), true);
                if (iMo35224e == -1) {
                    j4 = 0;
                } else {
                    this.f45606g += iMo35224e;
                    j4 -= (long) iMo35224e;
                }
            }
            WavFormat wavFormat = this.f45602c;
            int i5 = wavFormat.f45612e;
            int i6 = this.f45606g / i5;
            if (i6 > 0) {
                long jM32960S0 = this.f45605f + Util.m32960S0(this.f45607h, 1000000L, wavFormat.f45610c);
                int i7 = i6 * i5;
                int i8 = this.f45606g - i7;
                this.f45601b.mo35225f(jM32960S0, 1, i7, i8, null);
                this.f45607h += (long) i6;
                this.f45606g = i8;
            }
            return j4 <= 0;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m38445f() {
        Assertions.m32648i(this.f45580b);
        Util.m32999i(this.f45579a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Extractor[] m38446g() {
        return new Extractor[]{new WavExtractor()};
    }

    /* JADX INFO: renamed from: h */
    private void m38447h(ExtractorInput extractorInput) throws ParserException {
        Assertions.m32646g(extractorInput.getPosition() == 0);
        int i3 = this.f45584f;
        if (i3 != -1) {
            extractorInput.skipFully(i3);
            this.f45581c = 4;
        } else {
            if (!WavHeaderReader.m38461a(extractorInput)) {
                throw ParserException.m32133a("Unsupported or unrecognized wav file type.", null);
            }
            extractorInput.skipFully((int) (extractorInput.getPeekPosition() - extractorInput.getPosition()));
            this.f45581c = 1;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m38448i(ExtractorInput extractorInput) throws ParserException {
        WavFormat wavFormatM38462b = WavHeaderReader.m38462b(extractorInput);
        int i3 = wavFormatM38462b.f45608a;
        if (i3 == 17) {
            this.f45583e = new ImaAdPcmOutputWriter(this.f45579a, this.f45580b, wavFormatM38462b);
        } else if (i3 == 6) {
            this.f45583e = new PassthroughOutputWriter(this.f45579a, this.f45580b, wavFormatM38462b, MimeTypes.AUDIO_ALAW, -1);
        } else if (i3 == 7) {
            this.f45583e = new PassthroughOutputWriter(this.f45579a, this.f45580b, wavFormatM38462b, MimeTypes.AUDIO_MLAW, -1);
        } else {
            int iM37348a = WavUtil.m37348a(i3, wavFormatM38462b.f45613f);
            if (iM37348a == 0) {
                throw ParserException.m32136d("Unsupported WAV format type: " + wavFormatM38462b.f45608a);
            }
            this.f45583e = new PassthroughOutputWriter(this.f45579a, this.f45580b, wavFormatM38462b, MimeTypes.AUDIO_RAW, iM37348a);
        }
        this.f45581c = 3;
    }

    /* JADX INFO: renamed from: j */
    private void m38449j(ExtractorInput extractorInput) {
        this.f45582d = WavHeaderReader.m38463c(extractorInput);
        this.f45581c = 2;
    }

    /* JADX INFO: renamed from: k */
    private int m38450k(ExtractorInput extractorInput) {
        Assertions.m32646g(this.f45585g != -1);
        return ((OutputWriter) Assertions.m32644e(this.f45583e)).mo38460c(extractorInput, this.f45585g - extractorInput.getPosition()) ? -1 : 0;
    }

    /* JADX INFO: renamed from: l */
    private void m38451l(ExtractorInput extractorInput) throws ParserException {
        Pair pairM38465e = WavHeaderReader.m38465e(extractorInput);
        this.f45584f = ((Long) pairM38465e.first).intValue();
        long jLongValue = ((Long) pairM38465e.second).longValue();
        long j3 = this.f45582d;
        if (j3 != -1 && jLongValue == 4294967295L) {
            jLongValue = j3;
        }
        this.f45585g = ((long) this.f45584f) + jLongValue;
        long length = extractorInput.getLength();
        if (length != -1 && this.f45585g > length) {
            Log.m32767i("WavExtractor", "Data exceeds input length: " + this.f45585g + ", " + length);
            this.f45585g = length;
        }
        ((OutputWriter) Assertions.m32644e(this.f45583e)).mo38458a(this.f45584f, this.f45585g);
        this.f45581c = 4;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        m38445f();
        int i3 = this.f45581c;
        if (i3 == 0) {
            m38447h(extractorInput);
            return 0;
        }
        if (i3 == 1) {
            m38449j(extractorInput);
            return 0;
        }
        if (i3 == 2) {
            m38448i(extractorInput);
            return 0;
        }
        if (i3 == 3) {
            m38451l(extractorInput);
            return 0;
        }
        if (i3 == 4) {
            return m38450k(extractorInput);
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        return WavHeaderReader.m38461a(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f45579a = extractorOutput;
        this.f45580b = extractorOutput.track(0, 1);
        extractorOutput.endTracks();
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f45581c = j3 == 0 ? 0 : 4;
        OutputWriter outputWriter = this.f45583e;
        if (outputWriter != null) {
            outputWriter.mo38459b(j4);
        }
    }
}
