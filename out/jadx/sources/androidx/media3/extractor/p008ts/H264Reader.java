package androidx.media3.extractor.p008ts;

import android.util.SparseArray;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.container.ParsableNalUnitBitArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class H264Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final SeiReader f45350a;

    /* JADX INFO: renamed from: b */
    private final boolean f45351b;

    /* JADX INFO: renamed from: c */
    private final boolean f45352c;

    /* JADX INFO: renamed from: g */
    private long f45356g;

    /* JADX INFO: renamed from: i */
    private String f45358i;

    /* JADX INFO: renamed from: j */
    private TrackOutput f45359j;

    /* JADX INFO: renamed from: k */
    private SampleReader f45360k;

    /* JADX INFO: renamed from: l */
    private boolean f45361l;

    /* JADX INFO: renamed from: n */
    private boolean f45363n;

    /* JADX INFO: renamed from: h */
    private final boolean[] f45357h = new boolean[3];

    /* JADX INFO: renamed from: d */
    private final NalUnitTargetBuffer f45353d = new NalUnitTargetBuffer(7, 128);

    /* JADX INFO: renamed from: e */
    private final NalUnitTargetBuffer f45354e = new NalUnitTargetBuffer(8, 128);

    /* JADX INFO: renamed from: f */
    private final NalUnitTargetBuffer f45355f = new NalUnitTargetBuffer(6, 128);

    /* JADX INFO: renamed from: m */
    private long f45362m = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: o */
    private final ParsableByteArray f45364o = new ParsableByteArray();

    /* JADX INFO: loaded from: classes3.dex */
    private static final class SampleReader {

        /* JADX INFO: renamed from: a */
        private final TrackOutput f45365a;

        /* JADX INFO: renamed from: b */
        private final boolean f45366b;

        /* JADX INFO: renamed from: c */
        private final boolean f45367c;

        /* JADX INFO: renamed from: d */
        private final SparseArray f45368d = new SparseArray();

        /* JADX INFO: renamed from: e */
        private final SparseArray f45369e = new SparseArray();

        /* JADX INFO: renamed from: f */
        private final ParsableNalUnitBitArray f45370f;

        /* JADX INFO: renamed from: g */
        private byte[] f45371g;

        /* JADX INFO: renamed from: h */
        private int f45372h;

        /* JADX INFO: renamed from: i */
        private int f45373i;

        /* JADX INFO: renamed from: j */
        private long f45374j;

        /* JADX INFO: renamed from: k */
        private boolean f45375k;

        /* JADX INFO: renamed from: l */
        private long f45376l;

        /* JADX INFO: renamed from: m */
        private SliceHeaderData f45377m;

        /* JADX INFO: renamed from: n */
        private SliceHeaderData f45378n;

        /* JADX INFO: renamed from: o */
        private boolean f45379o;

        /* JADX INFO: renamed from: p */
        private long f45380p;

        /* JADX INFO: renamed from: q */
        private long f45381q;

        /* JADX INFO: renamed from: r */
        private boolean f45382r;

        /* JADX INFO: renamed from: s */
        private boolean f45383s;

        private static final class SliceHeaderData {

            /* JADX INFO: renamed from: a */
            private boolean f45384a;

            /* JADX INFO: renamed from: b */
            private boolean f45385b;

            /* JADX INFO: renamed from: c */
            private NalUnitUtil.SpsData f45386c;

            /* JADX INFO: renamed from: d */
            private int f45387d;

            /* JADX INFO: renamed from: e */
            private int f45388e;

            /* JADX INFO: renamed from: f */
            private int f45389f;

            /* JADX INFO: renamed from: g */
            private int f45390g;

            /* JADX INFO: renamed from: h */
            private boolean f45391h;

            /* JADX INFO: renamed from: i */
            private boolean f45392i;

            /* JADX INFO: renamed from: j */
            private boolean f45393j;

            /* JADX INFO: renamed from: k */
            private boolean f45394k;

            /* JADX INFO: renamed from: l */
            private int f45395l;

            /* JADX INFO: renamed from: m */
            private int f45396m;

            /* JADX INFO: renamed from: n */
            private int f45397n;

            /* JADX INFO: renamed from: o */
            private int f45398o;

            /* JADX INFO: renamed from: p */
            private int f45399p;

            private SliceHeaderData() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public boolean m38332c(SliceHeaderData sliceHeaderData) {
                int i3;
                int i4;
                int i5;
                boolean z2;
                if (!this.f45384a) {
                    return false;
                }
                if (!sliceHeaderData.f45384a) {
                    return true;
                }
                NalUnitUtil.SpsData spsData = (NalUnitUtil.SpsData) Assertions.m32648i(this.f45386c);
                NalUnitUtil.SpsData spsData2 = (NalUnitUtil.SpsData) Assertions.m32648i(sliceHeaderData.f45386c);
                return (this.f45389f == sliceHeaderData.f45389f && this.f45390g == sliceHeaderData.f45390g && this.f45391h == sliceHeaderData.f45391h && (!this.f45392i || !sliceHeaderData.f45392i || this.f45393j == sliceHeaderData.f45393j) && (((i3 = this.f45387d) == (i4 = sliceHeaderData.f45387d) || (i3 != 0 && i4 != 0)) && (((i5 = spsData.f40017n) != 0 || spsData2.f40017n != 0 || (this.f45396m == sliceHeaderData.f45396m && this.f45397n == sliceHeaderData.f45397n)) && ((i5 != 1 || spsData2.f40017n != 1 || (this.f45398o == sliceHeaderData.f45398o && this.f45399p == sliceHeaderData.f45399p)) && (z2 = this.f45394k) == sliceHeaderData.f45394k && (!z2 || this.f45395l == sliceHeaderData.f45395l))))) ? false : true;
            }

            /* JADX INFO: renamed from: b */
            public void m38333b() {
                this.f45385b = false;
                this.f45384a = false;
            }

            /* JADX INFO: renamed from: d */
            public boolean m38334d() {
                int i3;
                return this.f45385b && ((i3 = this.f45388e) == 7 || i3 == 2);
            }

            /* JADX INFO: renamed from: e */
            public void m38335e(NalUnitUtil.SpsData spsData, int i3, int i4, int i5, int i6, boolean z2, boolean z3, boolean z4, boolean z5, int i7, int i8, int i9, int i10, int i11) {
                this.f45386c = spsData;
                this.f45387d = i3;
                this.f45388e = i4;
                this.f45389f = i5;
                this.f45390g = i6;
                this.f45391h = z2;
                this.f45392i = z3;
                this.f45393j = z4;
                this.f45394k = z5;
                this.f45395l = i7;
                this.f45396m = i8;
                this.f45397n = i9;
                this.f45398o = i10;
                this.f45399p = i11;
                this.f45384a = true;
                this.f45385b = true;
            }

            /* JADX INFO: renamed from: f */
            public void m38336f(int i3) {
                this.f45388e = i3;
                this.f45385b = true;
            }
        }

        public SampleReader(TrackOutput trackOutput, boolean z2, boolean z3) {
            this.f45365a = trackOutput;
            this.f45366b = z2;
            this.f45367c = z3;
            this.f45377m = new SliceHeaderData();
            this.f45378n = new SliceHeaderData();
            byte[] bArr = new byte[128];
            this.f45371g = bArr;
            this.f45370f = new ParsableNalUnitBitArray(bArr, 0, 0);
            m38329h();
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
        /* JADX INFO: renamed from: e */
        private void m38322e(int i3) {
            long j3 = this.f45381q;
            if (j3 == C16907C.TIME_UNSET) {
                return;
            }
            boolean z2 = this.f45382r;
            this.f45365a.mo35225f(j3, z2 ? 1 : 0, (int) (this.f45374j - this.f45380p), i3, null);
        }

        /* JADX WARN: Code duplicated, block: B:53:0x0100  */
        /* JADX WARN: Code duplicated, block: B:54:0x0103  */
        /* JADX WARN: Code duplicated, block: B:56:0x0107  */
        /* JADX WARN: Code duplicated, block: B:58:0x010f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:59:0x0110  */
        /* JADX WARN: Code duplicated, block: B:60:0x0119  */
        /* JADX WARN: Code duplicated, block: B:63:0x011f  */
        /* JADX WARN: Code duplicated, block: B:65:0x0129 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x012a  */
        /* JADX WARN: Code duplicated, block: B:77:0x0155  */
        /* JADX INFO: renamed from: a */
        public void m38323a(byte[] bArr, int i3, int i4) {
            boolean z2;
            boolean z3;
            boolean zM33091d;
            boolean z4;
            int iM33094h;
            int i5;
            int i6;
            int i7;
            int iM33093g;
            int iM33093g2;
            int iM33092e;
            if (this.f45375k) {
                int i8 = i4 - i3;
                byte[] bArr2 = this.f45371g;
                int length = bArr2.length;
                int i9 = this.f45372h;
                if (length < i9 + i8) {
                    this.f45371g = Arrays.copyOf(bArr2, (i9 + i8) * 2);
                }
                System.arraycopy(bArr, i3, this.f45371g, this.f45372h, i8);
                int i10 = this.f45372h + i8;
                this.f45372h = i10;
                this.f45370f.m33095i(this.f45371g, 0, i10);
                if (this.f45370f.m33089b(8)) {
                    this.f45370f.m33096k();
                    int iM33092e2 = this.f45370f.m33092e(2);
                    this.f45370f.m33097l(5);
                    if (this.f45370f.m33090c()) {
                        this.f45370f.m33094h();
                        if (this.f45370f.m33090c()) {
                            int iM33094h2 = this.f45370f.m33094h();
                            if (!this.f45367c) {
                                this.f45375k = false;
                                this.f45378n.m38336f(iM33094h2);
                                return;
                            }
                            if (this.f45370f.m33090c()) {
                                int iM33094h3 = this.f45370f.m33094h();
                                if (this.f45369e.indexOfKey(iM33094h3) < 0) {
                                    this.f45375k = false;
                                    return;
                                }
                                NalUnitUtil.PpsData ppsData = (NalUnitUtil.PpsData) this.f45369e.get(iM33094h3);
                                NalUnitUtil.SpsData spsData = (NalUnitUtil.SpsData) this.f45368d.get(ppsData.f40002b);
                                if (spsData.f40014k) {
                                    if (!this.f45370f.m33089b(2)) {
                                        return;
                                    } else {
                                        this.f45370f.m33097l(2);
                                    }
                                }
                                if (this.f45370f.m33089b(spsData.f40016m)) {
                                    int iM33092e3 = this.f45370f.m33092e(spsData.f40016m);
                                    if (!spsData.f40015l) {
                                        if (this.f45370f.m33089b(1)) {
                                            boolean zM33091d2 = this.f45370f.m33091d();
                                            if (!zM33091d2) {
                                                z2 = zM33091d2;
                                            } else {
                                                if (!this.f45370f.m33089b(1)) {
                                                    return;
                                                }
                                                z2 = zM33091d2;
                                                zM33091d = this.f45370f.m33091d();
                                                z3 = true;
                                            }
                                            if (this.f45373i == 5) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                iM33094h = 0;
                                            } else if (!this.f45370f.m33090c()) {
                                                return;
                                            } else {
                                                iM33094h = this.f45370f.m33094h();
                                            }
                                            i5 = spsData.f40017n;
                                            if (i5 != 0) {
                                                if (this.f45370f.m33089b(spsData.f40018o)) {
                                                    iM33092e = this.f45370f.m33092e(spsData.f40018o);
                                                    if (ppsData.f40003c || z2) {
                                                        i6 = iM33092e;
                                                    } else {
                                                        if (!this.f45370f.m33090c()) {
                                                            return;
                                                        }
                                                        iM33093g = this.f45370f.m33093g();
                                                        i6 = iM33092e;
                                                    }
                                                    i7 = 0;
                                                    iM33093g2 = 0;
                                                    this.f45378n.m38335e(spsData, iM33092e2, iM33094h2, iM33092e3, iM33094h3, z2, z3, zM33091d, z4, iM33094h, i6, iM33093g, i7, iM33093g2);
                                                    this.f45375k = false;
                                                }
                                                return;
                                            }
                                            if (i5 == 1 || spsData.f40019p) {
                                                i6 = 0;
                                            } else {
                                                if (!this.f45370f.m33090c()) {
                                                    return;
                                                }
                                                int iM33093g3 = this.f45370f.m33093g();
                                                if (!ppsData.f40003c || z2) {
                                                    i7 = iM33093g3;
                                                    i6 = 0;
                                                    iM33093g = 0;
                                                    iM33093g2 = 0;
                                                } else {
                                                    if (!this.f45370f.m33090c()) {
                                                        return;
                                                    }
                                                    iM33093g2 = this.f45370f.m33093g();
                                                    i7 = iM33093g3;
                                                    i6 = 0;
                                                    iM33093g = 0;
                                                }
                                            }
                                            this.f45378n.m38335e(spsData, iM33092e2, iM33094h2, iM33092e3, iM33094h3, z2, z3, zM33091d, z4, iM33094h, i6, iM33093g, i7, iM33093g2);
                                            this.f45375k = false;
                                            iM33093g = 0;
                                            i7 = 0;
                                            iM33093g2 = 0;
                                            this.f45378n.m38335e(spsData, iM33092e2, iM33094h2, iM33092e3, iM33094h3, z2, z3, zM33091d, z4, iM33094h, i6, iM33093g, i7, iM33093g2);
                                            this.f45375k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    zM33091d = false;
                                    if (this.f45373i == 5) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        iM33094h = 0;
                                    } else if (!this.f45370f.m33090c()) {
                                        return;
                                    } else {
                                        iM33094h = this.f45370f.m33094h();
                                    }
                                    i5 = spsData.f40017n;
                                    if (i5 != 0) {
                                        if (i5 == 1) {
                                        }
                                        i6 = 0;
                                    } else {
                                        if (this.f45370f.m33089b(spsData.f40018o)) {
                                            return;
                                        }
                                        iM33092e = this.f45370f.m33092e(spsData.f40018o);
                                        if (ppsData.f40003c) {
                                        }
                                        i6 = iM33092e;
                                    }
                                    iM33093g = 0;
                                    i7 = 0;
                                    iM33093g2 = 0;
                                    this.f45378n.m38335e(spsData, iM33092e2, iM33094h2, iM33092e3, iM33094h3, z2, z3, zM33091d, z4, iM33094h, i6, iM33093g, i7, iM33093g2);
                                    this.f45375k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m38324b(long j3) {
            this.f45374j = j3;
            m38322e(0);
            this.f45379o = false;
        }

        /* JADX INFO: renamed from: c */
        public boolean m38325c(long j3, int i3, boolean z2) {
            boolean z3 = false;
            if (this.f45373i == 9 || (this.f45367c && this.f45378n.m38332c(this.f45377m))) {
                if (z2 && this.f45379o) {
                    m38322e(i3 + ((int) (j3 - this.f45374j)));
                }
                this.f45380p = this.f45374j;
                this.f45381q = this.f45376l;
                this.f45382r = false;
                this.f45379o = true;
            }
            boolean zM38334d = this.f45366b ? this.f45378n.m38334d() : this.f45383s;
            boolean z4 = this.f45382r;
            int i4 = this.f45373i;
            if (i4 == 5 || (zM38334d && i4 == 1)) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            this.f45382r = z5;
            return z5;
        }

        /* JADX INFO: renamed from: d */
        public boolean m38326d() {
            return this.f45367c;
        }

        /* JADX INFO: renamed from: f */
        public void m38327f(NalUnitUtil.PpsData ppsData) {
            this.f45369e.append(ppsData.f40001a, ppsData);
        }

        /* JADX INFO: renamed from: g */
        public void m38328g(NalUnitUtil.SpsData spsData) {
            this.f45368d.append(spsData.f40007d, spsData);
        }

        /* JADX INFO: renamed from: h */
        public void m38329h() {
            this.f45375k = false;
            this.f45379o = false;
            this.f45378n.m38333b();
        }

        /* JADX INFO: renamed from: i */
        public void m38330i(long j3, int i3, long j4, boolean z2) {
            this.f45373i = i3;
            this.f45376l = j4;
            this.f45374j = j3;
            this.f45383s = z2;
            if (!this.f45366b || i3 != 1) {
                if (!this.f45367c) {
                    return;
                }
                if (i3 != 5 && i3 != 1 && i3 != 2) {
                    return;
                }
            }
            SliceHeaderData sliceHeaderData = this.f45377m;
            this.f45377m = this.f45378n;
            this.f45378n = sliceHeaderData;
            sliceHeaderData.m38333b();
            this.f45372h = 0;
            this.f45375k = true;
        }
    }

    public H264Reader(SeiReader seiReader, boolean z2, boolean z3) {
        this.f45350a = seiReader;
        this.f45351b = z2;
        this.f45352c = z3;
    }

    /* JADX INFO: renamed from: e */
    private void m38318e() {
        Assertions.m32648i(this.f45359j);
        Util.m32999i(this.f45360k);
    }

    /* JADX INFO: renamed from: f */
    private void m38319f(long j3, int i3, int i4, long j4) {
        if (!this.f45361l || this.f45360k.m38326d()) {
            this.f45353d.m38362b(i4);
            this.f45354e.m38362b(i4);
            if (this.f45361l) {
                if (this.f45353d.m38363c()) {
                    NalUnitTargetBuffer nalUnitTargetBuffer = this.f45353d;
                    this.f45360k.m38328g(NalUnitUtil.m33080l(nalUnitTargetBuffer.f45469d, 3, nalUnitTargetBuffer.f45470e));
                    this.f45353d.m38364d();
                } else if (this.f45354e.m38363c()) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f45354e;
                    this.f45360k.m38327f(NalUnitUtil.m33078j(nalUnitTargetBuffer2.f45469d, 3, nalUnitTargetBuffer2.f45470e));
                    this.f45354e.m38364d();
                }
            } else if (this.f45353d.m38363c() && this.f45354e.m38363c()) {
                ArrayList arrayList = new ArrayList();
                NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f45353d;
                arrayList.add(Arrays.copyOf(nalUnitTargetBuffer3.f45469d, nalUnitTargetBuffer3.f45470e));
                NalUnitTargetBuffer nalUnitTargetBuffer4 = this.f45354e;
                arrayList.add(Arrays.copyOf(nalUnitTargetBuffer4.f45469d, nalUnitTargetBuffer4.f45470e));
                NalUnitTargetBuffer nalUnitTargetBuffer5 = this.f45353d;
                NalUnitUtil.SpsData spsDataM33080l = NalUnitUtil.m33080l(nalUnitTargetBuffer5.f45469d, 3, nalUnitTargetBuffer5.f45470e);
                NalUnitTargetBuffer nalUnitTargetBuffer6 = this.f45354e;
                NalUnitUtil.PpsData ppsDataM33078j = NalUnitUtil.m33078j(nalUnitTargetBuffer6.f45469d, 3, nalUnitTargetBuffer6.f45470e);
                this.f45359j.mo35223d(new Format.Builder().m31897W(this.f45358i).m31909i0("video/avc").m31886L(CodecSpecificDataUtil.m32671a(spsDataM33080l.f40004a, spsDataM33080l.f40005b, spsDataM33080l.f40006c)).m31916p0(spsDataM33080l.f40009f).m31895U(spsDataM33080l.f40010g).m31887M(new ColorInfo.Builder().m31800d(spsDataM33080l.f40020q).m31799c(spsDataM33080l.f40021r).m31801e(spsDataM33080l.f40022s).m31803g(spsDataM33080l.f40012i + 8).m31798b(spsDataM33080l.f40013j + 8).m31797a()).m31905e0(spsDataM33080l.f40011h).m31898X(arrayList).m31882H());
                this.f45361l = true;
                this.f45360k.m38328g(spsDataM33080l);
                this.f45360k.m38327f(ppsDataM33078j);
                this.f45353d.m38364d();
                this.f45354e.m38364d();
            }
        }
        if (this.f45355f.m38362b(i4)) {
            NalUnitTargetBuffer nalUnitTargetBuffer7 = this.f45355f;
            this.f45364o.m32850S(this.f45355f.f45469d, NalUnitUtil.m33085q(nalUnitTargetBuffer7.f45469d, nalUnitTargetBuffer7.f45470e));
            this.f45364o.m32852U(4);
            this.f45350a.m38399a(j4, this.f45364o);
        }
        if (this.f45360k.m38325c(j3, i3, this.f45361l)) {
            this.f45363n = false;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m38320g(byte[] bArr, int i3, int i4) {
        if (!this.f45361l || this.f45360k.m38326d()) {
            this.f45353d.m38361a(bArr, i3, i4);
            this.f45354e.m38361a(bArr, i3, i4);
        }
        this.f45355f.m38361a(bArr, i3, i4);
        this.f45360k.m38323a(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: h */
    private void m38321h(long j3, int i3, long j4) {
        if (!this.f45361l || this.f45360k.m38326d()) {
            this.f45353d.m38365e(i3);
            this.f45354e.m38365e(i3);
        }
        this.f45355f.m38365e(i3);
        this.f45360k.m38330i(j3, i3, j4, this.f45363n);
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        m38318e();
        int iM32858f = parsableByteArray.m32858f();
        int iM32859g = parsableByteArray.m32859g();
        byte[] bArrM32857e = parsableByteArray.m32857e();
        this.f45356g += (long) parsableByteArray.m32854a();
        this.f45359j.mo35221b(parsableByteArray, parsableByteArray.m32854a());
        while (true) {
            int iM33071c = NalUnitUtil.m33071c(bArrM32857e, iM32858f, iM32859g, this.f45357h);
            if (iM33071c == iM32859g) {
                m38320g(bArrM32857e, iM32858f, iM32859g);
                return;
            }
            int iM33074f = NalUnitUtil.m33074f(bArrM32857e, iM33071c);
            int i3 = iM33071c - iM32858f;
            if (i3 > 0) {
                m38320g(bArrM32857e, iM32858f, iM33071c);
            }
            int i4 = iM32859g - iM33071c;
            long j3 = this.f45356g - ((long) i4);
            m38319f(j3, i4, i3 < 0 ? -i3 : 0, this.f45362m);
            m38321h(j3, iM33074f, this.f45362m);
            iM32858f = iM33071c + 3;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f45362m = j3;
        }
        this.f45363n |= (i3 & 2) != 0;
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        this.f45358i = trackIdGenerator.m38436b();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m38437c(), 2);
        this.f45359j = trackOutputTrack;
        this.f45360k = new SampleReader(trackOutputTrack, this.f45351b, this.f45352c);
        this.f45350a.m38400b(extractorOutput, trackIdGenerator);
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
        m38318e();
        if (z2) {
            this.f45360k.m38324b(this.f45356g);
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        this.f45356g = 0L;
        this.f45363n = false;
        this.f45362m = C16907C.TIME_UNSET;
        NalUnitUtil.m33069a(this.f45357h);
        this.f45353d.m38364d();
        this.f45354e.m38364d();
        this.f45355f.m38364d();
        SampleReader sampleReader = this.f45360k;
        if (sampleReader != null) {
            sampleReader.m38329h();
        }
    }
}
