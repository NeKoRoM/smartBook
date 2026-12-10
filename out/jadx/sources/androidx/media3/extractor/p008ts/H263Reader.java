package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class H263Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: l */
    private static final float[] f45324l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a */
    private final UserDataReader f45325a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f45326b;

    /* JADX INFO: renamed from: e */
    private final NalUnitTargetBuffer f45329e;

    /* JADX INFO: renamed from: f */
    private SampleReader f45330f;

    /* JADX INFO: renamed from: g */
    private long f45331g;

    /* JADX INFO: renamed from: h */
    private String f45332h;

    /* JADX INFO: renamed from: i */
    private TrackOutput f45333i;

    /* JADX INFO: renamed from: j */
    private boolean f45334j;

    /* JADX INFO: renamed from: c */
    private final boolean[] f45327c = new boolean[4];

    /* JADX INFO: renamed from: d */
    private final CsdBuffer f45328d = new CsdBuffer(128);

    /* JADX INFO: renamed from: k */
    private long f45335k = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes3.dex */
    private static final class CsdBuffer {

        /* JADX INFO: renamed from: f */
        private static final byte[] f45336f = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        private boolean f45337a;

        /* JADX INFO: renamed from: b */
        private int f45338b;

        /* JADX INFO: renamed from: c */
        public int f45339c;

        /* JADX INFO: renamed from: d */
        public int f45340d;

        /* JADX INFO: renamed from: e */
        public byte[] f45341e;

        public CsdBuffer(int i3) {
            this.f45341e = new byte[i3];
        }

        /* JADX INFO: renamed from: a */
        public void m38311a(byte[] bArr, int i3, int i4) {
            if (this.f45337a) {
                int i5 = i4 - i3;
                byte[] bArr2 = this.f45341e;
                int length = bArr2.length;
                int i6 = this.f45339c;
                if (length < i6 + i5) {
                    this.f45341e = Arrays.copyOf(bArr2, (i6 + i5) * 2);
                }
                System.arraycopy(bArr, i3, this.f45341e, this.f45339c, i5);
                this.f45339c += i5;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m38312b(int i3, int i4) {
            int i5 = this.f45338b;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i3 == 179 || i3 == 181) {
                                this.f45339c -= i4;
                                this.f45337a = false;
                                return true;
                            }
                        } else if ((i3 & PsExtractor.VIDEO_STREAM_MASK) != 32) {
                            Log.m32767i("H263Reader", "Unexpected start code value");
                            m38313c();
                        } else {
                            this.f45340d = this.f45339c;
                            this.f45338b = 4;
                        }
                    } else if (i3 > 31) {
                        Log.m32767i("H263Reader", "Unexpected start code value");
                        m38313c();
                    } else {
                        this.f45338b = 3;
                    }
                } else if (i3 != 181) {
                    Log.m32767i("H263Reader", "Unexpected start code value");
                    m38313c();
                } else {
                    this.f45338b = 2;
                }
            } else if (i3 == 176) {
                this.f45338b = 1;
                this.f45337a = true;
            }
            byte[] bArr = f45336f;
            m38311a(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m38313c() {
            this.f45337a = false;
            this.f45339c = 0;
            this.f45338b = 0;
        }
    }

    private static final class SampleReader {

        /* JADX INFO: renamed from: a */
        private final TrackOutput f45342a;

        /* JADX INFO: renamed from: b */
        private boolean f45343b;

        /* JADX INFO: renamed from: c */
        private boolean f45344c;

        /* JADX INFO: renamed from: d */
        private boolean f45345d;

        /* JADX INFO: renamed from: e */
        private int f45346e;

        /* JADX INFO: renamed from: f */
        private int f45347f;

        /* JADX INFO: renamed from: g */
        private long f45348g;

        /* JADX INFO: renamed from: h */
        private long f45349h;

        public SampleReader(TrackOutput trackOutput) {
            this.f45342a = trackOutput;
        }

        /* JADX INFO: renamed from: a */
        public void m38314a(byte[] bArr, int i3, int i4) {
            if (this.f45344c) {
                int i5 = this.f45347f;
                int i6 = (i3 + 1) - i5;
                if (i6 >= i4) {
                    this.f45347f = i5 + (i4 - i3);
                } else {
                    this.f45345d = ((bArr[i6] & 192) >> 6) == 0;
                    this.f45344c = false;
                }
            }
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
        /* JADX INFO: renamed from: b */
        public void m38315b(long j3, int i3, boolean z2) {
            if (this.f45346e == 182 && z2 && this.f45343b) {
                long j4 = this.f45349h;
                if (j4 != C16907C.TIME_UNSET) {
                    this.f45342a.mo35225f(j4, this.f45345d ? 1 : 0, (int) (j3 - this.f45348g), i3, null);
                }
            }
            if (this.f45346e != 179) {
                this.f45348g = j3;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m38316c(int i3, long j3) {
            this.f45346e = i3;
            this.f45345d = false;
            this.f45343b = i3 == 182 || i3 == 179;
            this.f45344c = i3 == 182;
            this.f45347f = 0;
            this.f45349h = j3;
        }

        /* JADX INFO: renamed from: d */
        public void m38317d() {
            this.f45343b = false;
            this.f45344c = false;
            this.f45345d = false;
            this.f45346e = -1;
        }
    }

    H263Reader(UserDataReader userDataReader) {
        this.f45325a = userDataReader;
        if (userDataReader != null) {
            this.f45329e = new NalUnitTargetBuffer(178, 128);
            this.f45326b = new ParsableByteArray();
        } else {
            this.f45329e = null;
            this.f45326b = null;
        }
    }

    /* JADX INFO: renamed from: e */
    private static Format m38310e(CsdBuffer csdBuffer, int i3, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(csdBuffer.f45341e, csdBuffer.f45339c);
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArrCopyOf);
        parsableBitArray.m32827s(i3);
        parsableBitArray.m32827s(4);
        parsableBitArray.m32825q();
        parsableBitArray.m32826r(8);
        if (parsableBitArray.m32815g()) {
            parsableBitArray.m32826r(4);
            parsableBitArray.m32826r(3);
        }
        int iM32816h = parsableBitArray.m32816h(4);
        float f3 = 1.0f;
        if (iM32816h == 15) {
            int iM32816h2 = parsableBitArray.m32816h(8);
            int iM32816h3 = parsableBitArray.m32816h(8);
            if (iM32816h3 == 0) {
                Log.m32767i("H263Reader", "Invalid aspect ratio");
            } else {
                f3 = iM32816h2 / iM32816h3;
            }
        } else {
            float[] fArr = f45324l;
            if (iM32816h < fArr.length) {
                f3 = fArr[iM32816h];
            } else {
                Log.m32767i("H263Reader", "Invalid aspect ratio");
            }
        }
        if (parsableBitArray.m32815g()) {
            parsableBitArray.m32826r(2);
            parsableBitArray.m32826r(1);
            if (parsableBitArray.m32815g()) {
                parsableBitArray.m32826r(15);
                parsableBitArray.m32825q();
                parsableBitArray.m32826r(15);
                parsableBitArray.m32825q();
                parsableBitArray.m32826r(15);
                parsableBitArray.m32825q();
                parsableBitArray.m32826r(3);
                parsableBitArray.m32826r(11);
                parsableBitArray.m32825q();
                parsableBitArray.m32826r(15);
                parsableBitArray.m32825q();
            }
        }
        if (parsableBitArray.m32816h(2) != 0) {
            Log.m32767i("H263Reader", "Unhandled video object layer shape");
        }
        parsableBitArray.m32825q();
        int iM32816h4 = parsableBitArray.m32816h(16);
        parsableBitArray.m32825q();
        if (parsableBitArray.m32815g()) {
            if (iM32816h4 == 0) {
                Log.m32767i("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i4 = 0;
                for (int i5 = iM32816h4 - 1; i5 > 0; i5 >>= 1) {
                    i4++;
                }
                parsableBitArray.m32826r(i4);
            }
        }
        parsableBitArray.m32825q();
        int iM32816h5 = parsableBitArray.m32816h(13);
        parsableBitArray.m32825q();
        int iM32816h6 = parsableBitArray.m32816h(13);
        parsableBitArray.m32825q();
        parsableBitArray.m32825q();
        return new Format.Builder().m31897W(str).m31909i0(MimeTypes.VIDEO_MP4V).m31916p0(iM32816h5).m31895U(iM32816h6).m31905e0(f3).m31898X(Collections.singletonList(bArrCopyOf)).m31882H();
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        Assertions.m32648i(this.f45330f);
        Assertions.m32648i(this.f45333i);
        int iM32858f = parsableByteArray.m32858f();
        int iM32859g = parsableByteArray.m32859g();
        byte[] bArrM32857e = parsableByteArray.m32857e();
        this.f45331g += (long) parsableByteArray.m32854a();
        this.f45333i.mo35221b(parsableByteArray, parsableByteArray.m32854a());
        while (true) {
            int iM33071c = NalUnitUtil.m33071c(bArrM32857e, iM32858f, iM32859g, this.f45327c);
            if (iM33071c == iM32859g) {
                break;
            }
            int i3 = iM33071c + 3;
            int i4 = parsableByteArray.m32857e()[i3] & 255;
            int i5 = iM33071c - iM32858f;
            int i6 = 0;
            if (!this.f45334j) {
                if (i5 > 0) {
                    this.f45328d.m38311a(bArrM32857e, iM32858f, iM33071c);
                }
                if (this.f45328d.m38312b(i4, i5 < 0 ? -i5 : 0)) {
                    TrackOutput trackOutput = this.f45333i;
                    CsdBuffer csdBuffer = this.f45328d;
                    trackOutput.mo35223d(m38310e(csdBuffer, csdBuffer.f45340d, (String) Assertions.m32644e(this.f45332h)));
                    this.f45334j = true;
                }
            }
            this.f45330f.m38314a(bArrM32857e, iM32858f, iM33071c);
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f45329e;
            if (nalUnitTargetBuffer != null) {
                if (i5 > 0) {
                    nalUnitTargetBuffer.m38361a(bArrM32857e, iM32858f, iM33071c);
                } else {
                    i6 = -i5;
                }
                if (this.f45329e.m38362b(i6)) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f45329e;
                    ((ParsableByteArray) Util.m32999i(this.f45326b)).m32850S(this.f45329e.f45469d, NalUnitUtil.m33085q(nalUnitTargetBuffer2.f45469d, nalUnitTargetBuffer2.f45470e));
                    ((UserDataReader) Util.m32999i(this.f45325a)).m38442a(this.f45335k, this.f45326b);
                }
                if (i4 == 178 && parsableByteArray.m32857e()[iM33071c + 2] == 1) {
                    this.f45329e.m38365e(i4);
                }
            }
            int i7 = iM32859g - iM33071c;
            this.f45330f.m38315b(this.f45331g - ((long) i7), i7, this.f45334j);
            this.f45330f.m38316c(i4, this.f45335k);
            iM32858f = i3;
        }
        if (!this.f45334j) {
            this.f45328d.m38311a(bArrM32857e, iM32858f, iM32859g);
        }
        this.f45330f.m38314a(bArrM32857e, iM32858f, iM32859g);
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f45329e;
        if (nalUnitTargetBuffer3 != null) {
            nalUnitTargetBuffer3.m38361a(bArrM32857e, iM32858f, iM32859g);
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f45335k = j3;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        this.f45332h = trackIdGenerator.m38436b();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m38437c(), 2);
        this.f45333i = trackOutputTrack;
        this.f45330f = new SampleReader(trackOutputTrack);
        UserDataReader userDataReader = this.f45325a;
        if (userDataReader != null) {
            userDataReader.m38443b(extractorOutput, trackIdGenerator);
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
        Assertions.m32648i(this.f45330f);
        if (z2) {
            this.f45330f.m38315b(this.f45331g, 0, this.f45334j);
            this.f45330f.m38317d();
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        NalUnitUtil.m33069a(this.f45327c);
        this.f45328d.m38313c();
        SampleReader sampleReader = this.f45330f;
        if (sampleReader != null) {
            sampleReader.m38317d();
        }
        NalUnitTargetBuffer nalUnitTargetBuffer = this.f45329e;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.m38364d();
        }
        this.f45331g = 0L;
        this.f45335k = C16907C.TIME_UNSET;
    }
}
