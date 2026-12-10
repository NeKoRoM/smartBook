package com.google.android.exoplayer2.extractor.wav;

import android.net.Uri;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.WavUtil;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class WavExtractor implements Extractor {

    /* JADX INFO: renamed from: h */
    public static final ExtractorsFactory f76278h = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.wav.a
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return WavExtractor.m70008f();
        }
    };

    /* JADX INFO: renamed from: a */
    private ExtractorOutput f76279a;

    /* JADX INFO: renamed from: b */
    private TrackOutput f76280b;

    /* JADX INFO: renamed from: e */
    private OutputWriter f76283e;

    /* JADX INFO: renamed from: c */
    private int f76281c = 0;

    /* JADX INFO: renamed from: d */
    private long f76282d = -1;

    /* JADX INFO: renamed from: f */
    private int f76284f = -1;

    /* JADX INFO: renamed from: g */
    private long f76285g = -1;

    /* JADX INFO: loaded from: classes10.dex */
    private static final class ImaAdPcmOutputWriter implements OutputWriter {

        /* JADX INFO: renamed from: m */
        private static final int[] f76286m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n */
        private static final int[] f76287n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a */
        private final ExtractorOutput f76288a;

        /* JADX INFO: renamed from: b */
        private final TrackOutput f76289b;

        /* JADX INFO: renamed from: c */
        private final WavFormat f76290c;

        /* JADX INFO: renamed from: d */
        private final int f76291d;

        /* JADX INFO: renamed from: e */
        private final byte[] f76292e;

        /* JADX INFO: renamed from: f */
        private final ParsableByteArray f76293f;

        /* JADX INFO: renamed from: g */
        private final int f76294g;

        /* JADX INFO: renamed from: h */
        private final Format f76295h;

        /* JADX INFO: renamed from: i */
        private int f76296i;

        /* JADX INFO: renamed from: j */
        private long f76297j;

        /* JADX INFO: renamed from: k */
        private int f76298k;

        /* JADX INFO: renamed from: l */
        private long f76299l;

        public ImaAdPcmOutputWriter(ExtractorOutput extractorOutput, TrackOutput trackOutput, WavFormat wavFormat) throws ParserException {
            this.f76288a = extractorOutput;
            this.f76289b = trackOutput;
            this.f76290c = wavFormat;
            int iMax = Math.max(1, wavFormat.f76310c / 10);
            this.f76294g = iMax;
            ParsableByteArray parsableByteArray = new ParsableByteArray(wavFormat.f76314g);
            parsableByteArray.m73877z();
            int iM73877z = parsableByteArray.m73877z();
            this.f76291d = iM73877z;
            int i3 = wavFormat.f76309b;
            int i4 = (((wavFormat.f76312e - (i3 * 4)) * 8) / (wavFormat.f76313f * i3)) + 1;
            if (iM73877z == i4) {
                int iM74040l = Util.m74040l(iMax, iM73877z);
                this.f76292e = new byte[wavFormat.f76312e * iM74040l];
                this.f76293f = new ParsableByteArray(iM74040l * m70018h(iM73877z, i3));
                int i5 = ((wavFormat.f76310c * wavFormat.f76312e) * 8) / iM73877z;
                this.f76295h = new Format.Builder().m67634g0(MimeTypes.AUDIO_RAW).m67610I(i5).m67629b0(i5).m67626Y(m70018h(iMax, i3)).m67611J(wavFormat.f76309b).m67635h0(wavFormat.f76310c).m67628a0(2).m67608G();
                return;
            }
            throw ParserException.m67974a("Expected frames per block: " + i4 + "; got: " + iM73877z, null);
        }

        /* JADX INFO: renamed from: d */
        private void m70014d(byte[] bArr, int i3, ParsableByteArray parsableByteArray) {
            for (int i4 = 0; i4 < i3; i4++) {
                for (int i5 = 0; i5 < this.f76290c.f76309b; i5++) {
                    m70015e(bArr, i4, i5, parsableByteArray.m73858e());
                }
            }
            int iM70017g = m70017g(this.f76291d * i3);
            parsableByteArray.m73853U(0);
            parsableByteArray.m73852T(iM70017g);
        }

        /* JADX INFO: renamed from: e */
        private void m70015e(byte[] bArr, int i3, int i4, byte[] bArr2) {
            WavFormat wavFormat = this.f76290c;
            int i5 = wavFormat.f76312e;
            int i6 = wavFormat.f76309b;
            int i7 = (i3 * i5) + (i4 * 4);
            int i8 = (i6 * 4) + i7;
            int i9 = (i5 / i6) - 4;
            int iM74050q = (short) (((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255));
            int iMin = Math.min(bArr[i7 + 2] & 255, 88);
            int i10 = f76287n[iMin];
            int i11 = ((i3 * this.f76291d * i6) + i4) * 2;
            bArr2[i11] = (byte) (iM74050q & 255);
            bArr2[i11 + 1] = (byte) (iM74050q >> 8);
            for (int i12 = 0; i12 < i9 * 2; i12++) {
                byte b3 = bArr[((i12 / 8) * i6 * 4) + i8 + ((i12 / 2) % 4)];
                int i13 = i12 % 2 == 0 ? b3 & Ascii.f52489SI : (b3 & 255) >> 4;
                int i14 = ((((i13 & 7) * 2) + 1) * i10) >> 3;
                if ((i13 & 8) != 0) {
                    i14 = -i14;
                }
                iM74050q = Util.m74050q(iM74050q + i14, -32768, 32767);
                i11 += i6 * 2;
                bArr2[i11] = (byte) (iM74050q & 255);
                bArr2[i11 + 1] = (byte) (iM74050q >> 8);
                int i15 = iMin + f76286m[i13];
                int[] iArr = f76287n;
                iMin = Util.m74050q(i15, 0, iArr.length - 1);
                i10 = iArr[iMin];
            }
        }

        /* JADX INFO: renamed from: f */
        private int m70016f(int i3) {
            return i3 / (this.f76290c.f76309b * 2);
        }

        /* JADX INFO: renamed from: g */
        private int m70017g(int i3) {
            return m70018h(i3, this.f76290c.f76309b);
        }

        /* JADX INFO: renamed from: h */
        private static int m70018h(int i3, int i4) {
            return i3 * 2 * i4;
        }

        /* JADX INFO: renamed from: i */
        private void m70019i(int i3) {
            long jM73986O0 = this.f76297j + Util.m73986O0(this.f76299l, 1000000L, this.f76290c.f76310c);
            int iM70017g = m70017g(i3);
            this.f76289b.mo69333e(jM73986O0, 1, iM70017g, this.f76298k - iM70017g, null);
            this.f76299l += (long) i3;
            this.f76298k -= iM70017g;
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: a */
        public void mo70020a(int i3, long j3) {
            this.f76288a.mo69328e(new WavSeekMap(this.f76290c, this.f76291d, i3, j3));
            this.f76289b.mo69332d(this.f76295h);
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: b */
        public void mo70021b(long j3) {
            this.f76296i = 0;
            this.f76297j = j3;
            this.f76298k = 0;
            this.f76299l = 0L;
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
        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: c */
        public boolean mo70022c(com.google.android.exoplayer2.extractor.ExtractorInput r7, long r8) {
            /*
                r6 = this;
                int r0 = r6.f76294g
                int r1 = r6.f76298k
                int r1 = r6.m70016f(r1)
                int r0 = r0 - r1
                int r1 = r6.f76291d
                int r0 = com.google.android.exoplayer2.util.Util.m74040l(r0, r1)
                com.google.android.exoplayer2.extractor.wav.WavFormat r1 = r6.f76290c
                int r1 = r1.f76312e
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
                int r2 = r6.f76296i
                if (r2 >= r0) goto L3f
                int r2 = r0 - r2
                long r4 = (long) r2
                long r4 = java.lang.Math.min(r4, r8)
                int r2 = (int) r4
                byte[] r4 = r6.f76292e
                int r5 = r6.f76296i
                int r2 = r7.read(r4, r5, r2)
                r4 = -1
                if (r2 != r4) goto L39
                goto L1c
            L39:
                int r4 = r6.f76296i
                int r4 = r4 + r2
                r6.f76296i = r4
                goto L1f
            L3f:
                int r7 = r6.f76296i
                com.google.android.exoplayer2.extractor.wav.WavFormat r8 = r6.f76290c
                int r8 = r8.f76312e
                int r7 = r7 / r8
                if (r7 <= 0) goto L77
                byte[] r8 = r6.f76292e
                com.google.android.exoplayer2.util.ParsableByteArray r9 = r6.f76293f
                r6.m70014d(r8, r7, r9)
                int r8 = r6.f76296i
                com.google.android.exoplayer2.extractor.wav.WavFormat r9 = r6.f76290c
                int r9 = r9.f76312e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f76296i = r8
                com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.f76293f
                int r7 = r7.m73860g()
                com.google.android.exoplayer2.extractor.TrackOutput r8 = r6.f76289b
                com.google.android.exoplayer2.util.ParsableByteArray r9 = r6.f76293f
                r8.mo69331c(r9, r7)
                int r8 = r6.f76298k
                int r8 = r8 + r7
                r6.f76298k = r8
                int r7 = r6.m70016f(r8)
                int r8 = r6.f76294g
                if (r7 < r8) goto L77
                r6.m70019i(r8)
            L77:
                if (r1 == 0) goto L84
                int r7 = r6.f76298k
                int r7 = r6.m70016f(r7)
                if (r7 <= 0) goto L84
                r6.m70019i(r7)
            L84:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.wav.WavExtractor.ImaAdPcmOutputWriter.mo70022c(com.google.android.exoplayer2.extractor.ExtractorInput, long):boolean");
        }
    }

    private interface OutputWriter {
        /* JADX INFO: renamed from: a */
        void mo70020a(int i3, long j3);

        /* JADX INFO: renamed from: b */
        void mo70021b(long j3);

        /* JADX INFO: renamed from: c */
        boolean mo70022c(ExtractorInput extractorInput, long j3);
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class PassthroughOutputWriter implements OutputWriter {

        /* JADX INFO: renamed from: a */
        private final ExtractorOutput f76300a;

        /* JADX INFO: renamed from: b */
        private final TrackOutput f76301b;

        /* JADX INFO: renamed from: c */
        private final WavFormat f76302c;

        /* JADX INFO: renamed from: d */
        private final Format f76303d;

        /* JADX INFO: renamed from: e */
        private final int f76304e;

        /* JADX INFO: renamed from: f */
        private long f76305f;

        /* JADX INFO: renamed from: g */
        private int f76306g;

        /* JADX INFO: renamed from: h */
        private long f76307h;

        public PassthroughOutputWriter(ExtractorOutput extractorOutput, TrackOutput trackOutput, WavFormat wavFormat, String str, int i3) throws ParserException {
            this.f76300a = extractorOutput;
            this.f76301b = trackOutput;
            this.f76302c = wavFormat;
            int i4 = (wavFormat.f76309b * wavFormat.f76313f) / 8;
            if (wavFormat.f76312e == i4) {
                int i5 = wavFormat.f76310c;
                int i6 = i5 * i4 * 8;
                int iMax = Math.max(i4, (i5 * i4) / 10);
                this.f76304e = iMax;
                this.f76303d = new Format.Builder().m67634g0(str).m67610I(i6).m67629b0(i6).m67626Y(iMax).m67611J(wavFormat.f76309b).m67635h0(wavFormat.f76310c).m67628a0(i3).m67608G();
                return;
            }
            throw ParserException.m67974a("Expected block size: " + i4 + "; got: " + wavFormat.f76312e, null);
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: a */
        public void mo70020a(int i3, long j3) {
            this.f76300a.mo69328e(new WavSeekMap(this.f76302c, 1, i3, j3));
            this.f76301b.mo69332d(this.f76303d);
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: b */
        public void mo70021b(long j3) {
            this.f76305f = j3;
            this.f76306g = 0;
            this.f76307h = 0L;
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: c */
        public boolean mo70022c(ExtractorInput extractorInput, long j3) {
            int i3;
            int i4;
            long j4 = j3;
            while (j4 > 0 && (i3 = this.f76306g) < (i4 = this.f76304e)) {
                int iMo69330b = this.f76301b.mo69330b(extractorInput, (int) Math.min(i4 - i3, j4), true);
                if (iMo69330b == -1) {
                    j4 = 0;
                } else {
                    this.f76306g += iMo69330b;
                    j4 -= (long) iMo69330b;
                }
            }
            WavFormat wavFormat = this.f76302c;
            int i5 = wavFormat.f76312e;
            int i6 = this.f76306g / i5;
            if (i6 > 0) {
                long jM73986O0 = this.f76305f + Util.m73986O0(this.f76307h, 1000000L, wavFormat.f76310c);
                int i7 = i6 * i5;
                int i8 = this.f76306g - i7;
                this.f76301b.mo69333e(jM73986O0, 1, i7, i8, null);
                this.f76307h += (long) i6;
                this.f76306g = i8;
            }
            return j4 <= 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m70007b() {
        Assertions.m73590i(this.f76280b);
        Util.m74036j(this.f76279a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Extractor[] m70008f() {
        return new Extractor[]{new WavExtractor()};
    }

    /* JADX INFO: renamed from: g */
    private void m70009g(ExtractorInput extractorInput) throws ParserException {
        Assertions.m73588g(extractorInput.getPosition() == 0);
        int i3 = this.f76284f;
        if (i3 != -1) {
            extractorInput.skipFully(i3);
            this.f76281c = 4;
        } else {
            if (!WavHeaderReader.m70023a(extractorInput)) {
                throw ParserException.m67974a("Unsupported or unrecognized wav file type.", null);
            }
            extractorInput.skipFully((int) (extractorInput.getPeekPosition() - extractorInput.getPosition()));
            this.f76281c = 1;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m70010h(ExtractorInput extractorInput) throws ParserException {
        WavFormat wavFormatM70024b = WavHeaderReader.m70024b(extractorInput);
        int i3 = wavFormatM70024b.f76308a;
        if (i3 == 17) {
            this.f76283e = new ImaAdPcmOutputWriter(this.f76279a, this.f76280b, wavFormatM70024b);
        } else if (i3 == 6) {
            this.f76283e = new PassthroughOutputWriter(this.f76279a, this.f76280b, wavFormatM70024b, MimeTypes.AUDIO_ALAW, -1);
        } else if (i3 == 7) {
            this.f76283e = new PassthroughOutputWriter(this.f76279a, this.f76280b, wavFormatM70024b, MimeTypes.AUDIO_MLAW, -1);
        } else {
            int iM69010a = WavUtil.m69010a(i3, wavFormatM70024b.f76313f);
            if (iM69010a == 0) {
                throw ParserException.m67978e("Unsupported WAV format type: " + wavFormatM70024b.f76308a);
            }
            this.f76283e = new PassthroughOutputWriter(this.f76279a, this.f76280b, wavFormatM70024b, MimeTypes.AUDIO_RAW, iM69010a);
        }
        this.f76281c = 3;
    }

    /* JADX INFO: renamed from: i */
    private void m70011i(ExtractorInput extractorInput) {
        this.f76282d = WavHeaderReader.m70025c(extractorInput);
        this.f76281c = 2;
    }

    /* JADX INFO: renamed from: j */
    private int m70012j(ExtractorInput extractorInput) {
        Assertions.m73588g(this.f76285g != -1);
        return ((OutputWriter) Assertions.m73586e(this.f76283e)).mo70022c(extractorInput, this.f76285g - extractorInput.getPosition()) ? -1 : 0;
    }

    /* JADX INFO: renamed from: k */
    private void m70013k(ExtractorInput extractorInput) throws ParserException {
        Pair pairM70027e = WavHeaderReader.m70027e(extractorInput);
        this.f76284f = ((Long) pairM70027e.first).intValue();
        long jLongValue = ((Long) pairM70027e.second).longValue();
        long j3 = this.f76282d;
        if (j3 != -1 && jLongValue == 4294967295L) {
            jLongValue = j3;
        }
        this.f76285g = ((long) this.f76284f) + jLongValue;
        long length = extractorInput.getLength();
        if (length != -1 && this.f76285g > length) {
            Log.m73742i("WavExtractor", "Data exceeds input length: " + this.f76285g + ", " + length);
            this.f76285g = length;
        }
        ((OutputWriter) Assertions.m73586e(this.f76283e)).mo70020a(this.f76284f, this.f76285g);
        this.f76281c = 4;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f76279a = extractorOutput;
        this.f76280b = extractorOutput.track(0, 1);
        extractorOutput.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        return WavHeaderReader.m70023a(extractorInput);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        m70007b();
        int i3 = this.f76281c;
        if (i3 == 0) {
            m70009g(extractorInput);
            return 0;
        }
        if (i3 == 1) {
            m70011i(extractorInput);
            return 0;
        }
        if (i3 == 2) {
            m70010h(extractorInput);
            return 0;
        }
        if (i3 == 3) {
            m70013k(extractorInput);
            return 0;
        }
        if (i3 == 4) {
            return m70012j(extractorInput);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f76281c = j3 == 0 ? 0 : 4;
        OutputWriter outputWriter = this.f76283e;
        if (outputWriter != null) {
            outputWriter.mo70021b(j4);
        }
    }
}
