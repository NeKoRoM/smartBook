package com.google.android.exoplayer2.extractor.p197ts;

import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class H262Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: q */
    private static final double[] f76003q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a */
    private String f76004a;

    /* JADX INFO: renamed from: b */
    private TrackOutput f76005b;

    /* JADX INFO: renamed from: c */
    private final UserDataReader f76006c;

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f76007d;

    /* JADX INFO: renamed from: e */
    private final NalUnitTargetBuffer f76008e;

    /* JADX INFO: renamed from: f */
    private final boolean[] f76009f;

    /* JADX INFO: renamed from: g */
    private final CsdBuffer f76010g;

    /* JADX INFO: renamed from: h */
    private long f76011h;

    /* JADX INFO: renamed from: i */
    private boolean f76012i;

    /* JADX INFO: renamed from: j */
    private boolean f76013j;

    /* JADX INFO: renamed from: k */
    private long f76014k;

    /* JADX INFO: renamed from: l */
    private long f76015l;

    /* JADX INFO: renamed from: m */
    private long f76016m;

    /* JADX INFO: renamed from: n */
    private long f76017n;

    /* JADX INFO: renamed from: o */
    private boolean f76018o;

    /* JADX INFO: renamed from: p */
    private boolean f76019p;

    private static final class CsdBuffer {

        /* JADX INFO: renamed from: e */
        private static final byte[] f76020e = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        private boolean f76021a;

        /* JADX INFO: renamed from: b */
        public int f76022b;

        /* JADX INFO: renamed from: c */
        public int f76023c;

        /* JADX INFO: renamed from: d */
        public byte[] f76024d;

        public CsdBuffer(int i3) {
            this.f76024d = new byte[i3];
        }

        /* JADX INFO: renamed from: a */
        public void m69871a(byte[] bArr, int i3, int i4) {
            if (this.f76021a) {
                int i5 = i4 - i3;
                byte[] bArr2 = this.f76024d;
                int length = bArr2.length;
                int i6 = this.f76022b;
                if (length < i6 + i5) {
                    this.f76024d = Arrays.copyOf(bArr2, (i6 + i5) * 2);
                }
                System.arraycopy(bArr, i3, this.f76024d, this.f76022b, i5);
                this.f76022b += i5;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m69872b(int i3, int i4) {
            if (this.f76021a) {
                int i5 = this.f76022b - i4;
                this.f76022b = i5;
                if (this.f76023c != 0 || i3 != 181) {
                    this.f76021a = false;
                    return true;
                }
                this.f76023c = i5;
            } else if (i3 == 179) {
                this.f76021a = true;
            }
            byte[] bArr = f76020e;
            m69871a(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m69873c() {
            this.f76021a = false;
            this.f76022b = 0;
            this.f76023c = 0;
        }
    }

    public H262Reader() {
        this(null);
    }

    H262Reader(UserDataReader userDataReader) {
        this.f76006c = userDataReader;
        this.f76009f = new boolean[4];
        this.f76010g = new CsdBuffer(128);
        if (userDataReader != null) {
            this.f76008e = new NalUnitTargetBuffer(178, 128);
            this.f76007d = new ParsableByteArray();
        } else {
            this.f76008e = null;
            this.f76007d = null;
        }
        this.f76015l = C16907C.TIME_UNSET;
        this.f76017n = C16907C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX INFO: renamed from: a */
    private static Pair m69870a(CsdBuffer csdBuffer, String str) {
        float f3;
        int i3;
        float f4;
        int i4;
        long j3;
        double[] dArr;
        double d3;
        int i5;
        int i6;
        byte[] bArrCopyOf = Arrays.copyOf(csdBuffer.f76024d, csdBuffer.f76022b);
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
                Format formatM67608G = new Format.Builder().m67622U(str).m67634g0(MimeTypes.VIDEO_MPEG2).m67641n0(i8).m67620S(i9).m67630c0(f4).m67623V(Collections.singletonList(bArrCopyOf)).m67608G();
                i4 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
                if (i4 >= 0) {
                    dArr = f76003q;
                    if (i4 < dArr.length) {
                        d3 = dArr[i4];
                        byte b4 = bArrCopyOf[csdBuffer.f76023c + 9];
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
                return Pair.create(formatM67608G, Long.valueOf(j3));
            }
            f3 = i9 * 16;
            i3 = i8 * 9;
        }
        f4 = f3 / i3;
        Format formatM67608G2 = new Format.Builder().m67622U(str).m67634g0(MimeTypes.VIDEO_MPEG2).m67641n0(i8).m67620S(i9).m67630c0(f4).m67623V(Collections.singletonList(bArrCopyOf)).m67608G();
        i4 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
        if (i4 >= 0) {
            dArr = f76003q;
            if (i4 < dArr.length) {
                d3 = dArr[i4];
                byte b5 = bArrCopyOf[csdBuffer.f76023c + 9];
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
        return Pair.create(formatM67608G2, Long.valueOf(j3));
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        this.f76015l = j3;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0112  */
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
    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        int i3;
        Assertions.m73590i(this.f76005b);
        int iM73859f = parsableByteArray.m73859f();
        int iM73860g = parsableByteArray.m73860g();
        byte[] bArrM73858e = parsableByteArray.m73858e();
        this.f76011h += (long) parsableByteArray.m73855a();
        this.f76005b.mo69331c(parsableByteArray, parsableByteArray.m73855a());
        while (true) {
            int iM73787c = NalUnitUtil.m73787c(bArrM73858e, iM73859f, iM73860g, this.f76009f);
            if (iM73787c == iM73860g) {
                break;
            }
            int i4 = iM73787c + 3;
            int i5 = parsableByteArray.m73858e()[i4] & 255;
            int i6 = iM73787c - iM73859f;
            if (!this.f76013j) {
                if (i6 > 0) {
                    this.f76010g.m69871a(bArrM73858e, iM73859f, iM73787c);
                }
                if (this.f76010g.m69872b(i5, i6 < 0 ? -i6 : 0)) {
                    Pair pairM69870a = m69870a(this.f76010g, (String) Assertions.m73586e(this.f76004a));
                    this.f76005b.mo69332d((Format) pairM69870a.first);
                    this.f76014k = ((Long) pairM69870a.second).longValue();
                    this.f76013j = true;
                }
            }
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f76008e;
            if (nalUnitTargetBuffer != null) {
                if (i6 > 0) {
                    nalUnitTargetBuffer.m69923a(bArrM73858e, iM73859f, iM73787c);
                    i3 = 0;
                } else {
                    i3 = -i6;
                }
                if (this.f76008e.m69924b(i3)) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f76008e;
                    ((ParsableByteArray) Util.m74036j(this.f76007d)).m73851S(this.f76008e.f76169d, NalUnitUtil.m73801q(nalUnitTargetBuffer2.f76169d, nalUnitTargetBuffer2.f76170e));
                    ((UserDataReader) Util.m74036j(this.f76006c)).m70004a(this.f76017n, this.f76007d);
                }
                if (i5 == 178 && parsableByteArray.m73858e()[iM73787c + 2] == 1) {
                    this.f76008e.m69927e(i5);
                }
            }
            if (i5 == 0 || i5 == 179) {
                int i7 = iM73860g - iM73787c;
                if (this.f76019p && this.f76013j) {
                    long j3 = this.f76017n;
                    if (j3 != C16907C.TIME_UNSET) {
                        this.f76005b.mo69333e(j3, this.f76018o ? 1 : 0, ((int) (this.f76011h - this.f76016m)) - i7, i7, null);
                    }
                }
                if (!this.f76012i || this.f76019p) {
                    this.f76016m = this.f76011h - ((long) i7);
                    long j4 = this.f76015l;
                    if (j4 == C16907C.TIME_UNSET) {
                        long j5 = this.f76017n;
                        j4 = j5 != C16907C.TIME_UNSET ? j5 + this.f76014k : -9223372036854775807L;
                    }
                    this.f76017n = j4;
                    this.f76018o = false;
                    this.f76015l = C16907C.TIME_UNSET;
                    this.f76012i = true;
                }
                this.f76019p = i5 == 0;
            } else if (i5 == 184) {
                this.f76018o = true;
            }
            iM73859f = i4;
        }
        if (!this.f76013j) {
            this.f76010g.m69871a(bArrM73858e, iM73859f, iM73860g);
        }
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f76008e;
        if (nalUnitTargetBuffer3 != null) {
            nalUnitTargetBuffer3.m69923a(bArrM73858e, iM73859f, iM73860g);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        this.f76004a = trackIdGenerator.m69998b();
        this.f76005b = extractorOutput.track(trackIdGenerator.m69999c(), 2);
        UserDataReader userDataReader = this.f76006c;
        if (userDataReader != null) {
            userDataReader.m70005b(extractorOutput, trackIdGenerator);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        NalUnitUtil.m73785a(this.f76009f);
        this.f76010g.m69873c();
        NalUnitTargetBuffer nalUnitTargetBuffer = this.f76008e;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.m69926d();
        }
        this.f76011h = 0L;
        this.f76012i = false;
        this.f76015l = C16907C.TIME_UNSET;
        this.f76017n = C16907C.TIME_UNSET;
    }
}
