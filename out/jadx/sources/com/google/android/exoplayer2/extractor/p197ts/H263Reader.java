package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class H263Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: l */
    private static final float[] f76025l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a */
    private final UserDataReader f76026a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f76027b;

    /* JADX INFO: renamed from: e */
    private final NalUnitTargetBuffer f76030e;

    /* JADX INFO: renamed from: f */
    private SampleReader f76031f;

    /* JADX INFO: renamed from: g */
    private long f76032g;

    /* JADX INFO: renamed from: h */
    private String f76033h;

    /* JADX INFO: renamed from: i */
    private TrackOutput f76034i;

    /* JADX INFO: renamed from: j */
    private boolean f76035j;

    /* JADX INFO: renamed from: c */
    private final boolean[] f76028c = new boolean[4];

    /* JADX INFO: renamed from: d */
    private final CsdBuffer f76029d = new CsdBuffer(128);

    /* JADX INFO: renamed from: k */
    private long f76036k = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes7.dex */
    private static final class CsdBuffer {

        /* JADX INFO: renamed from: f */
        private static final byte[] f76037f = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        private boolean f76038a;

        /* JADX INFO: renamed from: b */
        private int f76039b;

        /* JADX INFO: renamed from: c */
        public int f76040c;

        /* JADX INFO: renamed from: d */
        public int f76041d;

        /* JADX INFO: renamed from: e */
        public byte[] f76042e;

        public CsdBuffer(int i3) {
            this.f76042e = new byte[i3];
        }

        /* JADX INFO: renamed from: a */
        public void m69875a(byte[] bArr, int i3, int i4) {
            if (this.f76038a) {
                int i5 = i4 - i3;
                byte[] bArr2 = this.f76042e;
                int length = bArr2.length;
                int i6 = this.f76040c;
                if (length < i6 + i5) {
                    this.f76042e = Arrays.copyOf(bArr2, (i6 + i5) * 2);
                }
                System.arraycopy(bArr, i3, this.f76042e, this.f76040c, i5);
                this.f76040c += i5;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m69876b(int i3, int i4) {
            int i5 = this.f76039b;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i3 == 179 || i3 == 181) {
                                this.f76040c -= i4;
                                this.f76038a = false;
                                return true;
                            }
                        } else if ((i3 & PsExtractor.VIDEO_STREAM_MASK) != 32) {
                            Log.m73742i("H263Reader", "Unexpected start code value");
                            m69877c();
                        } else {
                            this.f76041d = this.f76040c;
                            this.f76039b = 4;
                        }
                    } else if (i3 > 31) {
                        Log.m73742i("H263Reader", "Unexpected start code value");
                        m69877c();
                    } else {
                        this.f76039b = 3;
                    }
                } else if (i3 != 181) {
                    Log.m73742i("H263Reader", "Unexpected start code value");
                    m69877c();
                } else {
                    this.f76039b = 2;
                }
            } else if (i3 == 176) {
                this.f76039b = 1;
                this.f76038a = true;
            }
            byte[] bArr = f76037f;
            m69875a(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m69877c() {
            this.f76038a = false;
            this.f76040c = 0;
            this.f76039b = 0;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class SampleReader {

        /* JADX INFO: renamed from: a */
        private final TrackOutput f76043a;

        /* JADX INFO: renamed from: b */
        private boolean f76044b;

        /* JADX INFO: renamed from: c */
        private boolean f76045c;

        /* JADX INFO: renamed from: d */
        private boolean f76046d;

        /* JADX INFO: renamed from: e */
        private int f76047e;

        /* JADX INFO: renamed from: f */
        private int f76048f;

        /* JADX INFO: renamed from: g */
        private long f76049g;

        /* JADX INFO: renamed from: h */
        private long f76050h;

        public SampleReader(TrackOutput trackOutput) {
            this.f76043a = trackOutput;
        }

        /* JADX INFO: renamed from: a */
        public void m69878a(byte[] bArr, int i3, int i4) {
            if (this.f76045c) {
                int i5 = this.f76048f;
                int i6 = (i3 + 1) - i5;
                if (i6 >= i4) {
                    this.f76048f = i5 + (i4 - i3);
                } else {
                    this.f76046d = ((bArr[i6] & 192) >> 6) == 0;
                    this.f76045c = false;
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
        public void m69879b(long j3, int i3, boolean z2) {
            if (this.f76047e == 182 && z2 && this.f76044b) {
                long j4 = this.f76050h;
                if (j4 != C16907C.TIME_UNSET) {
                    this.f76043a.mo69333e(j4, this.f76046d ? 1 : 0, (int) (j3 - this.f76049g), i3, null);
                }
            }
            if (this.f76047e != 179) {
                this.f76049g = j3;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m69880c(int i3, long j3) {
            this.f76047e = i3;
            this.f76046d = false;
            this.f76044b = i3 == 182 || i3 == 179;
            this.f76045c = i3 == 182;
            this.f76048f = 0;
            this.f76050h = j3;
        }

        /* JADX INFO: renamed from: d */
        public void m69881d() {
            this.f76044b = false;
            this.f76045c = false;
            this.f76046d = false;
            this.f76047e = -1;
        }
    }

    H263Reader(UserDataReader userDataReader) {
        this.f76026a = userDataReader;
        if (userDataReader != null) {
            this.f76030e = new NalUnitTargetBuffer(178, 128);
            this.f76027b = new ParsableByteArray();
        } else {
            this.f76030e = null;
            this.f76027b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Format m69874a(CsdBuffer csdBuffer, int i3, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(csdBuffer.f76042e, csdBuffer.f76040c);
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArrCopyOf);
        parsableBitArray.m73828s(i3);
        parsableBitArray.m73828s(4);
        parsableBitArray.m73826q();
        parsableBitArray.m73827r(8);
        if (parsableBitArray.m73816g()) {
            parsableBitArray.m73827r(4);
            parsableBitArray.m73827r(3);
        }
        int iM73817h = parsableBitArray.m73817h(4);
        float f3 = 1.0f;
        if (iM73817h == 15) {
            int iM73817h2 = parsableBitArray.m73817h(8);
            int iM73817h3 = parsableBitArray.m73817h(8);
            if (iM73817h3 == 0) {
                Log.m73742i("H263Reader", "Invalid aspect ratio");
            } else {
                f3 = iM73817h2 / iM73817h3;
            }
        } else {
            float[] fArr = f76025l;
            if (iM73817h < fArr.length) {
                f3 = fArr[iM73817h];
            } else {
                Log.m73742i("H263Reader", "Invalid aspect ratio");
            }
        }
        if (parsableBitArray.m73816g()) {
            parsableBitArray.m73827r(2);
            parsableBitArray.m73827r(1);
            if (parsableBitArray.m73816g()) {
                parsableBitArray.m73827r(15);
                parsableBitArray.m73826q();
                parsableBitArray.m73827r(15);
                parsableBitArray.m73826q();
                parsableBitArray.m73827r(15);
                parsableBitArray.m73826q();
                parsableBitArray.m73827r(3);
                parsableBitArray.m73827r(11);
                parsableBitArray.m73826q();
                parsableBitArray.m73827r(15);
                parsableBitArray.m73826q();
            }
        }
        if (parsableBitArray.m73817h(2) != 0) {
            Log.m73742i("H263Reader", "Unhandled video object layer shape");
        }
        parsableBitArray.m73826q();
        int iM73817h4 = parsableBitArray.m73817h(16);
        parsableBitArray.m73826q();
        if (parsableBitArray.m73816g()) {
            if (iM73817h4 == 0) {
                Log.m73742i("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i4 = 0;
                for (int i5 = iM73817h4 - 1; i5 > 0; i5 >>= 1) {
                    i4++;
                }
                parsableBitArray.m73827r(i4);
            }
        }
        parsableBitArray.m73826q();
        int iM73817h5 = parsableBitArray.m73817h(13);
        parsableBitArray.m73826q();
        int iM73817h6 = parsableBitArray.m73817h(13);
        parsableBitArray.m73826q();
        parsableBitArray.m73826q();
        return new Format.Builder().m67622U(str).m67634g0(MimeTypes.VIDEO_MP4V).m67641n0(iM73817h5).m67620S(iM73817h6).m67630c0(f3).m67623V(Collections.singletonList(bArrCopyOf)).m67608G();
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f76036k = j3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        Assertions.m73590i(this.f76031f);
        Assertions.m73590i(this.f76034i);
        int iM73859f = parsableByteArray.m73859f();
        int iM73860g = parsableByteArray.m73860g();
        byte[] bArrM73858e = parsableByteArray.m73858e();
        this.f76032g += (long) parsableByteArray.m73855a();
        this.f76034i.mo69331c(parsableByteArray, parsableByteArray.m73855a());
        while (true) {
            int iM73787c = NalUnitUtil.m73787c(bArrM73858e, iM73859f, iM73860g, this.f76028c);
            if (iM73787c == iM73860g) {
                break;
            }
            int i3 = iM73787c + 3;
            int i4 = parsableByteArray.m73858e()[i3] & 255;
            int i5 = iM73787c - iM73859f;
            int i6 = 0;
            if (!this.f76035j) {
                if (i5 > 0) {
                    this.f76029d.m69875a(bArrM73858e, iM73859f, iM73787c);
                }
                if (this.f76029d.m69876b(i4, i5 < 0 ? -i5 : 0)) {
                    TrackOutput trackOutput = this.f76034i;
                    CsdBuffer csdBuffer = this.f76029d;
                    trackOutput.mo69332d(m69874a(csdBuffer, csdBuffer.f76041d, (String) Assertions.m73586e(this.f76033h)));
                    this.f76035j = true;
                }
            }
            this.f76031f.m69878a(bArrM73858e, iM73859f, iM73787c);
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f76030e;
            if (nalUnitTargetBuffer != null) {
                if (i5 > 0) {
                    nalUnitTargetBuffer.m69923a(bArrM73858e, iM73859f, iM73787c);
                } else {
                    i6 = -i5;
                }
                if (this.f76030e.m69924b(i6)) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f76030e;
                    ((ParsableByteArray) Util.m74036j(this.f76027b)).m73851S(this.f76030e.f76169d, NalUnitUtil.m73801q(nalUnitTargetBuffer2.f76169d, nalUnitTargetBuffer2.f76170e));
                    ((UserDataReader) Util.m74036j(this.f76026a)).m70004a(this.f76036k, this.f76027b);
                }
                if (i4 == 178 && parsableByteArray.m73858e()[iM73787c + 2] == 1) {
                    this.f76030e.m69927e(i4);
                }
            }
            int i7 = iM73860g - iM73787c;
            this.f76031f.m69879b(this.f76032g - ((long) i7), i7, this.f76035j);
            this.f76031f.m69880c(i4, this.f76036k);
            iM73859f = i3;
        }
        if (!this.f76035j) {
            this.f76029d.m69875a(bArrM73858e, iM73859f, iM73860g);
        }
        this.f76031f.m69878a(bArrM73858e, iM73859f, iM73860g);
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f76030e;
        if (nalUnitTargetBuffer3 != null) {
            nalUnitTargetBuffer3.m69923a(bArrM73858e, iM73859f, iM73860g);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        this.f76033h = trackIdGenerator.m69998b();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m69999c(), 2);
        this.f76034i = trackOutputTrack;
        this.f76031f = new SampleReader(trackOutputTrack);
        UserDataReader userDataReader = this.f76026a;
        if (userDataReader != null) {
            userDataReader.m70005b(extractorOutput, trackIdGenerator);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        NalUnitUtil.m73785a(this.f76028c);
        this.f76029d.m69877c();
        SampleReader sampleReader = this.f76031f;
        if (sampleReader != null) {
            sampleReader.m69881d();
        }
        NalUnitTargetBuffer nalUnitTargetBuffer = this.f76030e;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.m69926d();
        }
        this.f76032g = 0L;
        this.f76036k = C16907C.TIME_UNSET;
    }
}
