package com.google.android.exoplayer2.extractor.p197ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.ParsableNalUnitBitArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class H264Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final SeiReader f76051a;

    /* JADX INFO: renamed from: b */
    private final boolean f76052b;

    /* JADX INFO: renamed from: c */
    private final boolean f76053c;

    /* JADX INFO: renamed from: g */
    private long f76057g;

    /* JADX INFO: renamed from: i */
    private String f76059i;

    /* JADX INFO: renamed from: j */
    private TrackOutput f76060j;

    /* JADX INFO: renamed from: k */
    private SampleReader f76061k;

    /* JADX INFO: renamed from: l */
    private boolean f76062l;

    /* JADX INFO: renamed from: n */
    private boolean f76064n;

    /* JADX INFO: renamed from: h */
    private final boolean[] f76058h = new boolean[3];

    /* JADX INFO: renamed from: d */
    private final NalUnitTargetBuffer f76054d = new NalUnitTargetBuffer(7, 128);

    /* JADX INFO: renamed from: e */
    private final NalUnitTargetBuffer f76055e = new NalUnitTargetBuffer(8, 128);

    /* JADX INFO: renamed from: f */
    private final NalUnitTargetBuffer f76056f = new NalUnitTargetBuffer(6, 128);

    /* JADX INFO: renamed from: m */
    private long f76063m = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: o */
    private final ParsableByteArray f76065o = new ParsableByteArray();

    /* JADX INFO: loaded from: classes11.dex */
    private static final class SampleReader {

        /* JADX INFO: renamed from: a */
        private final TrackOutput f76066a;

        /* JADX INFO: renamed from: b */
        private final boolean f76067b;

        /* JADX INFO: renamed from: c */
        private final boolean f76068c;

        /* JADX INFO: renamed from: d */
        private final SparseArray f76069d = new SparseArray();

        /* JADX INFO: renamed from: e */
        private final SparseArray f76070e = new SparseArray();

        /* JADX INFO: renamed from: f */
        private final ParsableNalUnitBitArray f76071f;

        /* JADX INFO: renamed from: g */
        private byte[] f76072g;

        /* JADX INFO: renamed from: h */
        private int f76073h;

        /* JADX INFO: renamed from: i */
        private int f76074i;

        /* JADX INFO: renamed from: j */
        private long f76075j;

        /* JADX INFO: renamed from: k */
        private boolean f76076k;

        /* JADX INFO: renamed from: l */
        private long f76077l;

        /* JADX INFO: renamed from: m */
        private SliceHeaderData f76078m;

        /* JADX INFO: renamed from: n */
        private SliceHeaderData f76079n;

        /* JADX INFO: renamed from: o */
        private boolean f76080o;

        /* JADX INFO: renamed from: p */
        private long f76081p;

        /* JADX INFO: renamed from: q */
        private long f76082q;

        /* JADX INFO: renamed from: r */
        private boolean f76083r;

        /* JADX INFO: loaded from: classes9.dex */
        private static final class SliceHeaderData {

            /* JADX INFO: renamed from: a */
            private boolean f76084a;

            /* JADX INFO: renamed from: b */
            private boolean f76085b;

            /* JADX INFO: renamed from: c */
            private NalUnitUtil.SpsData f76086c;

            /* JADX INFO: renamed from: d */
            private int f76087d;

            /* JADX INFO: renamed from: e */
            private int f76088e;

            /* JADX INFO: renamed from: f */
            private int f76089f;

            /* JADX INFO: renamed from: g */
            private int f76090g;

            /* JADX INFO: renamed from: h */
            private boolean f76091h;

            /* JADX INFO: renamed from: i */
            private boolean f76092i;

            /* JADX INFO: renamed from: j */
            private boolean f76093j;

            /* JADX INFO: renamed from: k */
            private boolean f76094k;

            /* JADX INFO: renamed from: l */
            private int f76095l;

            /* JADX INFO: renamed from: m */
            private int f76096m;

            /* JADX INFO: renamed from: n */
            private int f76097n;

            /* JADX INFO: renamed from: o */
            private int f76098o;

            /* JADX INFO: renamed from: p */
            private int f76099p;

            private SliceHeaderData() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public boolean m69895c(SliceHeaderData sliceHeaderData) {
                int i3;
                int i4;
                int i5;
                boolean z2;
                if (!this.f76084a) {
                    return false;
                }
                if (!sliceHeaderData.f76084a) {
                    return true;
                }
                NalUnitUtil.SpsData spsData = (NalUnitUtil.SpsData) Assertions.m73590i(this.f76086c);
                NalUnitUtil.SpsData spsData2 = (NalUnitUtil.SpsData) Assertions.m73590i(sliceHeaderData.f76086c);
                return (this.f76089f == sliceHeaderData.f76089f && this.f76090g == sliceHeaderData.f76090g && this.f76091h == sliceHeaderData.f76091h && (!this.f76092i || !sliceHeaderData.f76092i || this.f76093j == sliceHeaderData.f76093j) && (((i3 = this.f76087d) == (i4 = sliceHeaderData.f76087d) || (i3 != 0 && i4 != 0)) && (((i5 = spsData.f80551l) != 0 || spsData2.f80551l != 0 || (this.f76096m == sliceHeaderData.f76096m && this.f76097n == sliceHeaderData.f76097n)) && ((i5 != 1 || spsData2.f80551l != 1 || (this.f76098o == sliceHeaderData.f76098o && this.f76099p == sliceHeaderData.f76099p)) && (z2 = this.f76094k) == sliceHeaderData.f76094k && (!z2 || this.f76095l == sliceHeaderData.f76095l))))) ? false : true;
            }

            /* JADX INFO: renamed from: b */
            public void m69896b() {
                this.f76085b = false;
                this.f76084a = false;
            }

            /* JADX INFO: renamed from: d */
            public boolean m69897d() {
                int i3;
                return this.f76085b && ((i3 = this.f76088e) == 7 || i3 == 2);
            }

            /* JADX INFO: renamed from: e */
            public void m69898e(NalUnitUtil.SpsData spsData, int i3, int i4, int i5, int i6, boolean z2, boolean z3, boolean z4, boolean z5, int i7, int i8, int i9, int i10, int i11) {
                this.f76086c = spsData;
                this.f76087d = i3;
                this.f76088e = i4;
                this.f76089f = i5;
                this.f76090g = i6;
                this.f76091h = z2;
                this.f76092i = z3;
                this.f76093j = z4;
                this.f76094k = z5;
                this.f76095l = i7;
                this.f76096m = i8;
                this.f76097n = i9;
                this.f76098o = i10;
                this.f76099p = i11;
                this.f76084a = true;
                this.f76085b = true;
            }

            /* JADX INFO: renamed from: f */
            public void m69899f(int i3) {
                this.f76088e = i3;
                this.f76085b = true;
            }
        }

        public SampleReader(TrackOutput trackOutput, boolean z2, boolean z3) {
            this.f76066a = trackOutput;
            this.f76067b = z2;
            this.f76068c = z3;
            this.f76078m = new SliceHeaderData();
            this.f76079n = new SliceHeaderData();
            byte[] bArr = new byte[128];
            this.f76072g = bArr;
            this.f76071f = new ParsableNalUnitBitArray(bArr, 0, 0);
            m69892g();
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
        /* JADX INFO: renamed from: d */
        private void m69886d(int i3) {
            long j3 = this.f76082q;
            if (j3 == C16907C.TIME_UNSET) {
                return;
            }
            boolean z2 = this.f76083r;
            this.f76066a.mo69333e(j3, z2 ? 1 : 0, (int) (this.f76075j - this.f76081p), i3, null);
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
        public void m69887a(byte[] bArr, int i3, int i4) {
            boolean z2;
            boolean z3;
            boolean zM73883d;
            boolean z4;
            int iM73886h;
            int i5;
            int i6;
            int i7;
            int iM73885g;
            int iM73885g2;
            int iM73884e;
            if (this.f76076k) {
                int i8 = i4 - i3;
                byte[] bArr2 = this.f76072g;
                int length = bArr2.length;
                int i9 = this.f76073h;
                if (length < i9 + i8) {
                    this.f76072g = Arrays.copyOf(bArr2, (i9 + i8) * 2);
                }
                System.arraycopy(bArr, i3, this.f76072g, this.f76073h, i8);
                int i10 = this.f76073h + i8;
                this.f76073h = i10;
                this.f76071f.m73887i(this.f76072g, 0, i10);
                if (this.f76071f.m73881b(8)) {
                    this.f76071f.m73888k();
                    int iM73884e2 = this.f76071f.m73884e(2);
                    this.f76071f.m73889l(5);
                    if (this.f76071f.m73882c()) {
                        this.f76071f.m73886h();
                        if (this.f76071f.m73882c()) {
                            int iM73886h2 = this.f76071f.m73886h();
                            if (!this.f76068c) {
                                this.f76076k = false;
                                this.f76079n.m69899f(iM73886h2);
                                return;
                            }
                            if (this.f76071f.m73882c()) {
                                int iM73886h3 = this.f76071f.m73886h();
                                if (this.f76070e.indexOfKey(iM73886h3) < 0) {
                                    this.f76076k = false;
                                    return;
                                }
                                NalUnitUtil.PpsData ppsData = (NalUnitUtil.PpsData) this.f76070e.get(iM73886h3);
                                NalUnitUtil.SpsData spsData = (NalUnitUtil.SpsData) this.f76069d.get(ppsData.f80538b);
                                if (spsData.f80548i) {
                                    if (!this.f76071f.m73881b(2)) {
                                        return;
                                    } else {
                                        this.f76071f.m73889l(2);
                                    }
                                }
                                if (this.f76071f.m73881b(spsData.f80550k)) {
                                    int iM73884e3 = this.f76071f.m73884e(spsData.f80550k);
                                    if (!spsData.f80549j) {
                                        if (this.f76071f.m73881b(1)) {
                                            boolean zM73883d2 = this.f76071f.m73883d();
                                            if (!zM73883d2) {
                                                z2 = zM73883d2;
                                            } else {
                                                if (!this.f76071f.m73881b(1)) {
                                                    return;
                                                }
                                                z2 = zM73883d2;
                                                zM73883d = this.f76071f.m73883d();
                                                z3 = true;
                                            }
                                            if (this.f76074i == 5) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                iM73886h = 0;
                                            } else if (!this.f76071f.m73882c()) {
                                                return;
                                            } else {
                                                iM73886h = this.f76071f.m73886h();
                                            }
                                            i5 = spsData.f80551l;
                                            if (i5 != 0) {
                                                if (this.f76071f.m73881b(spsData.f80552m)) {
                                                    iM73884e = this.f76071f.m73884e(spsData.f80552m);
                                                    if (ppsData.f80539c || z2) {
                                                        i6 = iM73884e;
                                                    } else {
                                                        if (!this.f76071f.m73882c()) {
                                                            return;
                                                        }
                                                        iM73885g = this.f76071f.m73885g();
                                                        i6 = iM73884e;
                                                    }
                                                    i7 = 0;
                                                    iM73885g2 = 0;
                                                    this.f76079n.m69898e(spsData, iM73884e2, iM73886h2, iM73884e3, iM73886h3, z2, z3, zM73883d, z4, iM73886h, i6, iM73885g, i7, iM73885g2);
                                                    this.f76076k = false;
                                                }
                                                return;
                                            }
                                            if (i5 == 1 || spsData.f80553n) {
                                                i6 = 0;
                                            } else {
                                                if (!this.f76071f.m73882c()) {
                                                    return;
                                                }
                                                int iM73885g3 = this.f76071f.m73885g();
                                                if (!ppsData.f80539c || z2) {
                                                    i7 = iM73885g3;
                                                    i6 = 0;
                                                    iM73885g = 0;
                                                    iM73885g2 = 0;
                                                } else {
                                                    if (!this.f76071f.m73882c()) {
                                                        return;
                                                    }
                                                    iM73885g2 = this.f76071f.m73885g();
                                                    i7 = iM73885g3;
                                                    i6 = 0;
                                                    iM73885g = 0;
                                                }
                                            }
                                            this.f76079n.m69898e(spsData, iM73884e2, iM73886h2, iM73884e3, iM73886h3, z2, z3, zM73883d, z4, iM73886h, i6, iM73885g, i7, iM73885g2);
                                            this.f76076k = false;
                                            iM73885g = 0;
                                            i7 = 0;
                                            iM73885g2 = 0;
                                            this.f76079n.m69898e(spsData, iM73884e2, iM73886h2, iM73884e3, iM73886h3, z2, z3, zM73883d, z4, iM73886h, i6, iM73885g, i7, iM73885g2);
                                            this.f76076k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    zM73883d = false;
                                    if (this.f76074i == 5) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        iM73886h = 0;
                                    } else if (!this.f76071f.m73882c()) {
                                        return;
                                    } else {
                                        iM73886h = this.f76071f.m73886h();
                                    }
                                    i5 = spsData.f80551l;
                                    if (i5 != 0) {
                                        if (i5 == 1) {
                                        }
                                        i6 = 0;
                                    } else {
                                        if (this.f76071f.m73881b(spsData.f80552m)) {
                                            return;
                                        }
                                        iM73884e = this.f76071f.m73884e(spsData.f80552m);
                                        if (ppsData.f80539c) {
                                        }
                                        i6 = iM73884e;
                                    }
                                    iM73885g = 0;
                                    i7 = 0;
                                    iM73885g2 = 0;
                                    this.f76079n.m69898e(spsData, iM73884e2, iM73886h2, iM73884e3, iM73886h3, z2, z3, zM73883d, z4, iM73886h, i6, iM73885g, i7, iM73885g2);
                                    this.f76076k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m69888b(long j3, int i3, boolean z2, boolean z3) {
            boolean z4 = false;
            if (this.f76074i == 9 || (this.f76068c && this.f76079n.m69895c(this.f76078m))) {
                if (z2 && this.f76080o) {
                    m69886d(i3 + ((int) (j3 - this.f76075j)));
                }
                this.f76081p = this.f76075j;
                this.f76082q = this.f76077l;
                this.f76083r = false;
                this.f76080o = true;
            }
            if (this.f76067b) {
                z3 = this.f76079n.m69897d();
            }
            boolean z5 = this.f76083r;
            int i4 = this.f76074i;
            if (i4 == 5 || (z3 && i4 == 1)) {
                z4 = true;
            }
            boolean z6 = z5 | z4;
            this.f76083r = z6;
            return z6;
        }

        /* JADX INFO: renamed from: c */
        public boolean m69889c() {
            return this.f76068c;
        }

        /* JADX INFO: renamed from: e */
        public void m69890e(NalUnitUtil.PpsData ppsData) {
            this.f76070e.append(ppsData.f80537a, ppsData);
        }

        /* JADX INFO: renamed from: f */
        public void m69891f(NalUnitUtil.SpsData spsData) {
            this.f76069d.append(spsData.f80543d, spsData);
        }

        /* JADX INFO: renamed from: g */
        public void m69892g() {
            this.f76076k = false;
            this.f76080o = false;
            this.f76079n.m69896b();
        }

        /* JADX INFO: renamed from: h */
        public void m69893h(long j3, int i3, long j4) {
            this.f76074i = i3;
            this.f76077l = j4;
            this.f76075j = j3;
            if (!this.f76067b || i3 != 1) {
                if (!this.f76068c) {
                    return;
                }
                if (i3 != 5 && i3 != 1 && i3 != 2) {
                    return;
                }
            }
            SliceHeaderData sliceHeaderData = this.f76078m;
            this.f76078m = this.f76079n;
            this.f76079n = sliceHeaderData;
            sliceHeaderData.m69896b();
            this.f76073h = 0;
            this.f76076k = true;
        }
    }

    public H264Reader(SeiReader seiReader, boolean z2, boolean z3) {
        this.f76051a = seiReader;
        this.f76052b = z2;
        this.f76053c = z3;
    }

    /* JADX INFO: renamed from: a */
    private void m69882a() {
        Assertions.m73590i(this.f76060j);
        Util.m74036j(this.f76061k);
    }

    /* JADX INFO: renamed from: e */
    private void m69883e(long j3, int i3, int i4, long j4) {
        if (!this.f76062l || this.f76061k.m69889c()) {
            this.f76054d.m69924b(i4);
            this.f76055e.m69924b(i4);
            if (this.f76062l) {
                if (this.f76054d.m69925c()) {
                    NalUnitTargetBuffer nalUnitTargetBuffer = this.f76054d;
                    this.f76061k.m69891f(NalUnitUtil.m73796l(nalUnitTargetBuffer.f76169d, 3, nalUnitTargetBuffer.f76170e));
                    this.f76054d.m69926d();
                } else if (this.f76055e.m69925c()) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f76055e;
                    this.f76061k.m69890e(NalUnitUtil.m73794j(nalUnitTargetBuffer2.f76169d, 3, nalUnitTargetBuffer2.f76170e));
                    this.f76055e.m69926d();
                }
            } else if (this.f76054d.m69925c() && this.f76055e.m69925c()) {
                ArrayList arrayList = new ArrayList();
                NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f76054d;
                arrayList.add(Arrays.copyOf(nalUnitTargetBuffer3.f76169d, nalUnitTargetBuffer3.f76170e));
                NalUnitTargetBuffer nalUnitTargetBuffer4 = this.f76055e;
                arrayList.add(Arrays.copyOf(nalUnitTargetBuffer4.f76169d, nalUnitTargetBuffer4.f76170e));
                NalUnitTargetBuffer nalUnitTargetBuffer5 = this.f76054d;
                NalUnitUtil.SpsData spsDataM73796l = NalUnitUtil.m73796l(nalUnitTargetBuffer5.f76169d, 3, nalUnitTargetBuffer5.f76170e);
                NalUnitTargetBuffer nalUnitTargetBuffer6 = this.f76055e;
                NalUnitUtil.PpsData ppsDataM73794j = NalUnitUtil.m73794j(nalUnitTargetBuffer6.f76169d, 3, nalUnitTargetBuffer6.f76170e);
                this.f76060j.mo69332d(new Format.Builder().m67622U(this.f76059i).m67634g0("video/avc").m67612K(CodecSpecificDataUtil.m73613a(spsDataM73796l.f80540a, spsDataM73796l.f80541b, spsDataM73796l.f80542c)).m67641n0(spsDataM73796l.f80545f).m67620S(spsDataM73796l.f80546g).m67630c0(spsDataM73796l.f80547h).m67623V(arrayList).m67608G());
                this.f76062l = true;
                this.f76061k.m69891f(spsDataM73796l);
                this.f76061k.m69890e(ppsDataM73794j);
                this.f76054d.m69926d();
                this.f76055e.m69926d();
            }
        }
        if (this.f76056f.m69924b(i4)) {
            NalUnitTargetBuffer nalUnitTargetBuffer7 = this.f76056f;
            this.f76065o.m73851S(this.f76056f.f76169d, NalUnitUtil.m73801q(nalUnitTargetBuffer7.f76169d, nalUnitTargetBuffer7.f76170e));
            this.f76065o.m73853U(4);
            this.f76051a.m69961a(j4, this.f76065o);
        }
        if (this.f76061k.m69888b(j3, i3, this.f76062l, this.f76064n)) {
            this.f76064n = false;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m69884f(byte[] bArr, int i3, int i4) {
        if (!this.f76062l || this.f76061k.m69889c()) {
            this.f76054d.m69923a(bArr, i3, i4);
            this.f76055e.m69923a(bArr, i3, i4);
        }
        this.f76056f.m69923a(bArr, i3, i4);
        this.f76061k.m69887a(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: g */
    private void m69885g(long j3, int i3, long j4) {
        if (!this.f76062l || this.f76061k.m69889c()) {
            this.f76054d.m69927e(i3);
            this.f76055e.m69927e(i3);
        }
        this.f76056f.m69927e(i3);
        this.f76061k.m69893h(j3, i3, j4);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f76063m = j3;
        }
        this.f76064n |= (i3 & 2) != 0;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        m69882a();
        int iM73859f = parsableByteArray.m73859f();
        int iM73860g = parsableByteArray.m73860g();
        byte[] bArrM73858e = parsableByteArray.m73858e();
        this.f76057g += (long) parsableByteArray.m73855a();
        this.f76060j.mo69331c(parsableByteArray, parsableByteArray.m73855a());
        while (true) {
            int iM73787c = NalUnitUtil.m73787c(bArrM73858e, iM73859f, iM73860g, this.f76058h);
            if (iM73787c == iM73860g) {
                m69884f(bArrM73858e, iM73859f, iM73860g);
                return;
            }
            int iM73790f = NalUnitUtil.m73790f(bArrM73858e, iM73787c);
            int i3 = iM73787c - iM73859f;
            if (i3 > 0) {
                m69884f(bArrM73858e, iM73859f, iM73787c);
            }
            int i4 = iM73860g - iM73787c;
            long j3 = this.f76057g - ((long) i4);
            m69883e(j3, i4, i3 < 0 ? -i3 : 0, this.f76063m);
            m69885g(j3, iM73790f, this.f76063m);
            iM73859f = iM73787c + 3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        this.f76059i = trackIdGenerator.m69998b();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m69999c(), 2);
        this.f76060j = trackOutputTrack;
        this.f76061k = new SampleReader(trackOutputTrack, this.f76052b, this.f76053c);
        this.f76051a.m69962b(extractorOutput, trackIdGenerator);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        this.f76057g = 0L;
        this.f76064n = false;
        this.f76063m = C16907C.TIME_UNSET;
        NalUnitUtil.m73785a(this.f76058h);
        this.f76054d.m69926d();
        this.f76055e.m69926d();
        this.f76056f.m69926d();
        SampleReader sampleReader = this.f76061k;
        if (sampleReader != null) {
            sampleReader.m69892g();
        }
    }
}
