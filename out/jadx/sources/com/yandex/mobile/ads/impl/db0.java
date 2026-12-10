package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class db0 implements p10 {

    /* JADX INFO: renamed from: a */
    private final qq1 f151371a;

    /* JADX INFO: renamed from: b */
    private String f151372b;

    /* JADX INFO: renamed from: c */
    private ty1 f151373c;

    /* JADX INFO: renamed from: d */
    private C21460a f151374d;

    /* JADX INFO: renamed from: e */
    private boolean f151375e;

    /* JADX INFO: renamed from: l */
    private long f151382l;

    /* JADX INFO: renamed from: f */
    private final boolean[] f151376f = new boolean[3];

    /* JADX INFO: renamed from: g */
    private final cz0 f151377g = new cz0(32);

    /* JADX INFO: renamed from: h */
    private final cz0 f151378h = new cz0(33);

    /* JADX INFO: renamed from: i */
    private final cz0 f151379i = new cz0(34);

    /* JADX INFO: renamed from: j */
    private final cz0 f151380j = new cz0(39);

    /* JADX INFO: renamed from: k */
    private final cz0 f151381k = new cz0(40);

    /* JADX INFO: renamed from: m */
    private long f151383m = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: n */
    private final ca1 f151384n = new ca1();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.db0$a */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class C21460a {

        /* JADX INFO: renamed from: a */
        private final ty1 f151385a;

        /* JADX INFO: renamed from: b */
        private long f151386b;

        /* JADX INFO: renamed from: c */
        private boolean f151387c;

        /* JADX INFO: renamed from: d */
        private int f151388d;

        /* JADX INFO: renamed from: e */
        private long f151389e;

        /* JADX INFO: renamed from: f */
        private boolean f151390f;

        /* JADX INFO: renamed from: g */
        private boolean f151391g;

        /* JADX INFO: renamed from: h */
        private boolean f151392h;

        /* JADX INFO: renamed from: i */
        private boolean f151393i;

        /* JADX INFO: renamed from: j */
        private boolean f151394j;

        /* JADX INFO: renamed from: k */
        private long f151395k;

        /* JADX INFO: renamed from: l */
        private long f151396l;

        /* JADX INFO: renamed from: m */
        private boolean f151397m;

        public C21460a(ty1 ty1Var) {
            this.f151385a = ty1Var;
        }
    }

    public db0(qq1 qq1Var) {
        this.f151371a = qq1Var;
    }

    @RequiresNonNull
    /* JADX INFO: renamed from: a */
    private void m135314a(byte[] bArr, int i3, int i4) {
        C21460a c21460a = this.f151374d;
        if (c21460a.f151390f) {
            int i5 = c21460a.f151388d;
            int i6 = (i3 + 2) - i5;
            if (i6 < i4) {
                c21460a.f151391g = (bArr[i6] & 128) != 0;
                c21460a.f151390f = false;
            } else {
                c21460a.f151388d = (i4 - i3) + i5;
            }
        }
        if (!this.f151375e) {
            this.f151377g.m135165a(bArr, i3, i4);
            this.f151378h.m135165a(bArr, i3, i4);
            this.f151379i.m135165a(bArr, i3, i4);
        }
        this.f151380j.m135165a(bArr, i3, i4);
        this.f151381k.m135165a(bArr, i3, i4);
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        this.f151382l = 0L;
        this.f151383m = C16907C.TIME_UNSET;
        dz0.m135617a(this.f151376f);
        this.f151377g.m135168b();
        this.f151378h.m135168b();
        this.f151379i.m135168b();
        this.f151380j.m135168b();
        this.f151381k.m135168b();
        C21460a c21460a = this.f151374d;
        if (c21460a != null) {
            c21460a.f151390f = false;
            c21460a.f151391g = false;
            c21460a.f151392h = false;
            c21460a.f151393i = false;
            c21460a.f151394j = false;
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f151383m = j3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:178:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:181:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:184:0x0421  */
    /* JADX WARN: Code duplicated, block: B:187:0x045f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0463  */
    /* JADX WARN: Code duplicated, block: B:190:0x0469  */
    /* JADX WARN: Code duplicated, block: B:192:0x046f  */
    /* JADX WARN: Code duplicated, block: B:202:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:204:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:206:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:211:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:213:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:216:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:219:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:221:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:224:0x04de  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) {
        int i3;
        int i4;
        C21460a c21460a;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        int i7;
        boolean z4 = true;
        if (this.f151373c == null) {
            throw new IllegalStateException();
        }
        int i8 = u12.f159069a;
        while (ca1Var.m134753a() > 0) {
            int iM134763d = ca1Var.m134763d();
            int iM134765e = ca1Var.m134765e();
            byte[] bArrM134762c = ca1Var.m134762c();
            this.f151382l += (long) ca1Var.m134753a();
            this.f151373c.mo136064a(ca1Var.m134753a(), ca1Var);
            while (iM134763d < iM134765e) {
                int iM135615a = dz0.m135615a(bArrM134762c, iM134763d, iM134765e, this.f151376f);
                if (iM135615a == iM134765e) {
                    m135314a(bArrM134762c, iM134763d, iM134765e);
                    return;
                }
                int i9 = iM135615a + 3;
                int i10 = (bArrM134762c[i9] & 126) >> (z4 ? 1 : 0);
                int i11 = iM135615a - iM134763d;
                if (i11 > 0) {
                    m135314a(bArrM134762c, iM134763d, iM135615a);
                }
                int i12 = iM134765e - iM135615a;
                long j3 = this.f151382l - ((long) i12);
                int i13 = i11 < 0 ? -i11 : 0;
                long j4 = this.f151383m;
                C21460a c21460a2 = this.f151374d;
                boolean z5 = this.f151375e;
                if (c21460a2.f151394j && c21460a2.f151391g) {
                    c21460a2.f151397m = c21460a2.f151387c;
                    c21460a2.f151394j = false;
                } else {
                    if (c21460a2.f151392h || c21460a2.f151391g) {
                        if (z5 && c21460a2.f151393i) {
                            long j5 = c21460a2.f151386b;
                            i3 = i13;
                            int i14 = i12 + ((int) (j3 - j5));
                            long j6 = c21460a2.f151396l;
                            if (j6 != C16907C.TIME_UNSET) {
                                c21460a2.f151385a.mo136065a(j6, c21460a2.f151397m ? 1 : 0, (int) (j5 - c21460a2.f151395k), i14, null);
                            }
                        } else {
                            i3 = i13;
                        }
                        c21460a2.f151395k = c21460a2.f151386b;
                        c21460a2.f151396l = c21460a2.f151389e;
                        c21460a2.f151397m = c21460a2.f151387c;
                        c21460a2.f151393i = z4;
                    }
                    if (this.f151375e) {
                        i4 = i3;
                    } else {
                        i4 = i3;
                        this.f151377g.m135167a(i4);
                        this.f151378h.m135167a(i4);
                        this.f151379i.m135167a(i4);
                        if (!this.f151377g.m135166a() && this.f151378h.m135166a() && this.f151379i.m135166a()) {
                            ty1 ty1Var = this.f151373c;
                            String str = this.f151372b;
                            cz0 cz0Var = this.f151377g;
                            cz0 cz0Var2 = this.f151378h;
                            iM134765e = iM134765e;
                            cz0 cz0Var3 = this.f151379i;
                            bArrM134762c = bArrM134762c;
                            int i15 = cz0Var.f151224e;
                            i9 = i9;
                            byte[] bArr = new byte[cz0Var2.f151224e + i15 + cz0Var3.f151224e];
                            i12 = i12;
                            System.arraycopy(cz0Var.f151223d, 0, bArr, 0, i15);
                            i10 = i10;
                            System.arraycopy(cz0Var2.f151223d, 0, bArr, cz0Var.f151224e, cz0Var2.f151224e);
                            System.arraycopy(cz0Var3.f151223d, 0, bArr, cz0Var.f151224e + cz0Var2.f151224e, cz0Var3.f151224e);
                            da1 da1Var = new da1(cz0Var2.f151223d, 0, cz0Var2.f151224e);
                            da1Var.m135305d(44);
                            int iM135301b = da1Var.m135301b(3);
                            da1Var.m135307f();
                            int iM135301b2 = da1Var.m135301b(2);
                            boolean zM135303c = da1Var.m135303c();
                            int iM135301b3 = da1Var.m135301b(5);
                            int i16 = 0;
                            int i17 = 0;
                            for (int i18 = 32; i16 < i18; i18 = 32) {
                                if (da1Var.m135303c()) {
                                    i7 = 1;
                                    i17 |= 1 << i16;
                                } else {
                                    i7 = 1;
                                }
                                i16 += i7;
                            }
                            int[] iArr = new int[6];
                            for (int i19 = 0; i19 < 6; i19++) {
                                iArr[i19] = da1Var.m135301b(8);
                            }
                            int iM135301b4 = da1Var.m135301b(8);
                            int i20 = 0;
                            for (int i21 = 0; i21 < iM135301b; i21++) {
                                if (da1Var.m135303c()) {
                                    i20 += 89;
                                }
                                if (da1Var.m135303c()) {
                                    i20 += 8;
                                }
                            }
                            da1Var.m135305d(i20);
                            if (iM135301b > 0) {
                                da1Var.m135305d((8 - iM135301b) * 2);
                            }
                            da1Var.m135306e();
                            int iM135306e = da1Var.m135306e();
                            if (iM135306e == 3) {
                                da1Var.m135307f();
                            }
                            int iM135306e2 = da1Var.m135306e();
                            int iM135306e3 = da1Var.m135306e();
                            if (da1Var.m135303c()) {
                                int iM135306e4 = da1Var.m135306e();
                                int iM135306e5 = da1Var.m135306e();
                                int iM135306e6 = da1Var.m135306e();
                                int iM135306e7 = da1Var.m135306e();
                                iM135306e2 -= (iM135306e4 + iM135306e5) * ((iM135306e == 1 || iM135306e == 2) ? 2 : 1);
                                iM135306e3 -= (iM135306e6 + iM135306e7) * (iM135306e == 1 ? 2 : 1);
                            }
                            da1Var.m135306e();
                            da1Var.m135306e();
                            int iM135306e8 = da1Var.m135306e();
                            for (int i22 = da1Var.m135303c() ? 0 : iM135301b; i22 <= iM135301b; i22++) {
                                da1Var.m135306e();
                                da1Var.m135306e();
                                da1Var.m135306e();
                            }
                            da1Var.m135306e();
                            da1Var.m135306e();
                            da1Var.m135306e();
                            da1Var.m135306e();
                            da1Var.m135306e();
                            da1Var.m135306e();
                            if (da1Var.m135303c() && da1Var.m135303c()) {
                                int i23 = 0;
                                for (int i24 = 4; i23 < i24; i24 = 4) {
                                    int i25 = 0;
                                    for (int i26 = 6; i25 < i26; i26 = 6) {
                                        if (da1Var.m135303c()) {
                                            int iMin = Math.min(64, 1 << ((i23 << 1) + 4));
                                            if (i23 > 1) {
                                                da1Var.m135304d();
                                            }
                                            for (int i27 = 0; i27 < iMin; i27++) {
                                                da1Var.m135304d();
                                            }
                                        } else {
                                            da1Var.m135306e();
                                        }
                                        i25 += i23 == 3 ? 3 : 1;
                                        j3 = j3;
                                    }
                                    i23++;
                                    j3 = j3;
                                }
                            }
                            j3 = j3;
                            da1Var.m135305d(2);
                            if (da1Var.m135303c()) {
                                da1Var.m135305d(8);
                                da1Var.m135306e();
                                da1Var.m135306e();
                                da1Var.m135307f();
                            }
                            int i28 = 0;
                            int i29 = 0;
                            boolean zM135303c2 = false;
                            for (int iM135306e9 = da1Var.m135306e(); i29 < iM135306e9; iM135306e9 = iM135306e9) {
                                if (i29 != 0) {
                                    zM135303c2 = da1Var.m135303c();
                                }
                                if (zM135303c2) {
                                    da1Var.m135307f();
                                    da1Var.m135306e();
                                    for (int i30 = 0; i30 <= i28; i30++) {
                                        if (da1Var.m135303c()) {
                                            da1Var.m135307f();
                                        }
                                    }
                                } else {
                                    int iM135306e10 = da1Var.m135306e();
                                    int iM135306e11 = da1Var.m135306e();
                                    int i31 = iM135306e10 + iM135306e11;
                                    for (int i32 = 0; i32 < iM135306e10; i32++) {
                                        da1Var.m135306e();
                                        da1Var.m135307f();
                                    }
                                    for (int i33 = 0; i33 < iM135306e11; i33++) {
                                        da1Var.m135306e();
                                        da1Var.m135307f();
                                    }
                                    i28 = i31;
                                }
                                i29++;
                            }
                            if (da1Var.m135303c()) {
                                for (int i34 = 0; i34 < da1Var.m135306e(); i34++) {
                                    da1Var.m135305d(iM135306e8 + 5);
                                }
                            }
                            da1Var.m135305d(2);
                            float f3 = 1.0f;
                            if (da1Var.m135303c()) {
                                if (da1Var.m135303c()) {
                                    int iM135301b5 = da1Var.m135301b(8);
                                    if (iM135301b5 == 255) {
                                        int iM135301b6 = da1Var.m135301b(16);
                                        int iM135301b7 = da1Var.m135301b(16);
                                        if (iM135301b6 != 0 && iM135301b7 != 0) {
                                            f3 = iM135301b6 / iM135301b7;
                                        }
                                    } else {
                                        float[] fArr = dz0.f151739b;
                                        if (iM135301b5 < 17) {
                                            f3 = fArr[iM135301b5];
                                        } else {
                                            hn0.m137068a("Unexpected aspect_ratio_idc value: ", iM135301b5, "H265Reader");
                                        }
                                    }
                                }
                                if (da1Var.m135303c()) {
                                    da1Var.m135307f();
                                }
                                if (da1Var.m135303c()) {
                                    da1Var.m135305d(4);
                                    if (da1Var.m135303c()) {
                                        da1Var.m135305d(24);
                                    }
                                }
                                if (da1Var.m135303c()) {
                                    da1Var.m135306e();
                                    da1Var.m135306e();
                                }
                                da1Var.m135307f();
                                if (da1Var.m135303c()) {
                                    iM135306e3 *= 2;
                                }
                                ty1Var.mo136066a(new k80.C21912a().m138031b(str).m138037e("video/hevc").m138023a(C21560eo.m135879a(iM135301b2, zM135303c, iM135301b3, i17, iArr, iM135301b4)).m138047o(iM135306e2).m138038f(iM135306e3).m138029b(f3).m138024a(Collections.singletonList(bArr)).m138026a());
                                this.f151375e = true;
                            }
                            ty1Var.mo136066a(new k80.C21912a().m138031b(str).m138037e("video/hevc").m138023a(C21560eo.m135879a(iM135301b2, zM135303c, iM135301b3, i17, iArr, iM135301b4)).m138047o(iM135306e2).m138038f(iM135306e3).m138029b(f3).m138024a(Collections.singletonList(bArr)).m138026a());
                            this.f151375e = true;
                        }
                        if (this.f151380j.m135167a(i4)) {
                            cz0 cz0Var4 = this.f151380j;
                            this.f151384n.m134756a(dz0.m135614a(cz0Var4.f151224e, cz0Var4.f151223d), this.f151380j.f151223d);
                            this.f151384n.m134768f(5);
                            this.f151371a.m140135a(j4, this.f151384n);
                        }
                        if (this.f151381k.m135167a(i4)) {
                            cz0 cz0Var5 = this.f151381k;
                            this.f151384n.m134756a(dz0.m135614a(cz0Var5.f151224e, cz0Var5.f151223d), this.f151381k.f151223d);
                            this.f151384n.m134768f(5);
                            this.f151371a.m140135a(j4, this.f151384n);
                        }
                        long j7 = this.f151383m;
                        c21460a = this.f151374d;
                        boolean z6 = this.f151375e;
                        c21460a.f151391g = false;
                        c21460a.f151392h = false;
                        c21460a.f151389e = j7;
                        c21460a.f151388d = 0;
                        long j8 = j3;
                        c21460a.f151386b = j8;
                        i5 = i10;
                        if (i5 >= 32) {
                            if (i5 == 40) {
                                i6 = 16;
                                z2 = false;
                            } else {
                                if (c21460a.f151393i || c21460a.f151394j) {
                                    z2 = false;
                                } else {
                                    if (z6) {
                                        long j9 = c21460a.f151396l;
                                        if (j9 == C16907C.TIME_UNSET) {
                                            z2 = false;
                                        } else {
                                            c21460a.f151385a.mo136065a(j9, c21460a.f151397m ? 1 : 0, (int) (j8 - c21460a.f151395k), i12, null);
                                        }
                                        c21460a.f151393i = z2;
                                    }
                                    z2 = false;
                                    c21460a.f151393i = z2;
                                }
                                if ((32 > i5 && i5 <= 35) || i5 == 39) {
                                    c21460a.f151392h = !c21460a.f151394j;
                                    c21460a.f151394j = true;
                                }
                            }
                            if (i5 >= i6 || i5 > 21) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            c21460a.f151387c = z3;
                            if (z3 || i5 <= 9) {
                                z2 = true;
                            }
                            c21460a.f151390f = z2;
                            if (!this.f151375e) {
                                this.f151377g.m135169b(i5);
                                this.f151378h.m135169b(i5);
                                this.f151379i.m135169b(i5);
                            }
                            this.f151380j.m135169b(i5);
                            this.f151381k.m135169b(i5);
                            iM134765e = iM134765e;
                            bArrM134762c = bArrM134762c;
                            iM134763d = i9;
                            z4 = true;
                        } else {
                            z2 = false;
                        }
                        i6 = 16;
                        if (i5 >= i6) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        c21460a.f151387c = z3;
                        if (z3) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        c21460a.f151390f = z2;
                        if (!this.f151375e) {
                            this.f151377g.m135169b(i5);
                            this.f151378h.m135169b(i5);
                            this.f151379i.m135169b(i5);
                        }
                        this.f151380j.m135169b(i5);
                        this.f151381k.m135169b(i5);
                        iM134765e = iM134765e;
                        bArrM134762c = bArrM134762c;
                        iM134763d = i9;
                        z4 = true;
                    }
                    if (this.f151380j.m135167a(i4)) {
                        cz0 cz0Var6 = this.f151380j;
                        this.f151384n.m134756a(dz0.m135614a(cz0Var6.f151224e, cz0Var6.f151223d), this.f151380j.f151223d);
                        this.f151384n.m134768f(5);
                        this.f151371a.m140135a(j4, this.f151384n);
                    }
                    if (this.f151381k.m135167a(i4)) {
                        cz0 cz0Var7 = this.f151381k;
                        this.f151384n.m134756a(dz0.m135614a(cz0Var7.f151224e, cz0Var7.f151223d), this.f151381k.f151223d);
                        this.f151384n.m134768f(5);
                        this.f151371a.m140135a(j4, this.f151384n);
                    }
                    long j10 = this.f151383m;
                    c21460a = this.f151374d;
                    boolean z7 = this.f151375e;
                    c21460a.f151391g = false;
                    c21460a.f151392h = false;
                    c21460a.f151389e = j10;
                    c21460a.f151388d = 0;
                    long j11 = j3;
                    c21460a.f151386b = j11;
                    i5 = i10;
                    if (i5 >= 32) {
                        if (i5 == 40) {
                            i6 = 16;
                            z2 = false;
                        } else {
                            if (c21460a.f151393i) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (32 > i5) {
                            }
                        }
                        if (i5 >= i6) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        c21460a.f151387c = z3;
                        if (z3) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        c21460a.f151390f = z2;
                        if (!this.f151375e) {
                            this.f151377g.m135169b(i5);
                            this.f151378h.m135169b(i5);
                            this.f151379i.m135169b(i5);
                        }
                        this.f151380j.m135169b(i5);
                        this.f151381k.m135169b(i5);
                        iM134765e = iM134765e;
                        bArrM134762c = bArrM134762c;
                        iM134763d = i9;
                        z4 = true;
                    } else {
                        z2 = false;
                    }
                    i6 = 16;
                    if (i5 >= i6) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    c21460a.f151387c = z3;
                    if (z3) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    c21460a.f151390f = z2;
                    if (!this.f151375e) {
                        this.f151377g.m135169b(i5);
                        this.f151378h.m135169b(i5);
                        this.f151379i.m135169b(i5);
                    }
                    this.f151380j.m135169b(i5);
                    this.f151381k.m135169b(i5);
                    iM134765e = iM134765e;
                    bArrM134762c = bArrM134762c;
                    iM134763d = i9;
                    z4 = true;
                }
                i3 = i13;
                if (this.f151375e) {
                    i4 = i3;
                    this.f151377g.m135167a(i4);
                    this.f151378h.m135167a(i4);
                    this.f151379i.m135167a(i4);
                    if (!this.f151377g.m135166a()) {
                    }
                } else {
                    i4 = i3;
                }
                if (this.f151380j.m135167a(i4)) {
                    cz0 cz0Var8 = this.f151380j;
                    this.f151384n.m134756a(dz0.m135614a(cz0Var8.f151224e, cz0Var8.f151223d), this.f151380j.f151223d);
                    this.f151384n.m134768f(5);
                    this.f151371a.m140135a(j4, this.f151384n);
                }
                if (this.f151381k.m135167a(i4)) {
                    cz0 cz0Var9 = this.f151381k;
                    this.f151384n.m134756a(dz0.m135614a(cz0Var9.f151224e, cz0Var9.f151223d), this.f151381k.f151223d);
                    this.f151384n.m134768f(5);
                    this.f151371a.m140135a(j4, this.f151384n);
                }
                long j12 = this.f151383m;
                c21460a = this.f151374d;
                boolean z8 = this.f151375e;
                c21460a.f151391g = false;
                c21460a.f151392h = false;
                c21460a.f151389e = j12;
                c21460a.f151388d = 0;
                long j13 = j3;
                c21460a.f151386b = j13;
                i5 = i10;
                if (i5 >= 32) {
                    if (i5 == 40) {
                        i6 = 16;
                        z2 = false;
                    } else {
                        if (c21460a.f151393i) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (32 > i5) {
                        }
                    }
                    if (i5 >= i6) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    c21460a.f151387c = z3;
                    if (z3) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    c21460a.f151390f = z2;
                    if (!this.f151375e) {
                        this.f151377g.m135169b(i5);
                        this.f151378h.m135169b(i5);
                        this.f151379i.m135169b(i5);
                    }
                    this.f151380j.m135169b(i5);
                    this.f151381k.m135169b(i5);
                    iM134765e = iM134765e;
                    bArrM134762c = bArrM134762c;
                    iM134763d = i9;
                    z4 = true;
                } else {
                    z2 = false;
                }
                i6 = 16;
                if (i5 >= i6) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                c21460a.f151387c = z3;
                if (z3) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                c21460a.f151390f = z2;
                if (!this.f151375e) {
                    this.f151377g.m135169b(i5);
                    this.f151378h.m135169b(i5);
                    this.f151379i.m135169b(i5);
                }
                this.f151380j.m135169b(i5);
                this.f151381k.m135169b(i5);
                iM134765e = iM134765e;
                bArrM134762c = bArrM134762c;
                iM134763d = i9;
                z4 = true;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        this.f151372b = c21638d.m136513b();
        ty1 ty1VarMo135627a = i40Var.mo135627a(c21638d.m136514c(), 2);
        this.f151373c = ty1VarMo135627a;
        this.f151374d = new C21460a(ty1VarMo135627a);
        this.f151371a.m140136a(i40Var, c21638d);
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
    }
}
