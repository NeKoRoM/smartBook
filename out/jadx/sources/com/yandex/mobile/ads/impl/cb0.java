package com.yandex.mobile.ads.impl;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class cb0 implements p10 {

    /* JADX INFO: renamed from: a */
    private final qq1 f150874a;

    /* JADX INFO: renamed from: b */
    private final boolean f150875b;

    /* JADX INFO: renamed from: c */
    private final boolean f150876c;

    /* JADX INFO: renamed from: g */
    private long f150880g;

    /* JADX INFO: renamed from: i */
    private String f150882i;

    /* JADX INFO: renamed from: j */
    private ty1 f150883j;

    /* JADX INFO: renamed from: k */
    private C21399a f150884k;

    /* JADX INFO: renamed from: l */
    private boolean f150885l;

    /* JADX INFO: renamed from: n */
    private boolean f150887n;

    /* JADX INFO: renamed from: h */
    private final boolean[] f150881h = new boolean[3];

    /* JADX INFO: renamed from: d */
    private final cz0 f150877d = new cz0(7);

    /* JADX INFO: renamed from: e */
    private final cz0 f150878e = new cz0(8);

    /* JADX INFO: renamed from: f */
    private final cz0 f150879f = new cz0(6);

    /* JADX INFO: renamed from: m */
    private long f150886m = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: o */
    private final ca1 f150888o = new ca1();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cb0$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C21399a {

        /* JADX INFO: renamed from: a */
        private final ty1 f150889a;

        /* JADX INFO: renamed from: b */
        private final boolean f150890b;

        /* JADX INFO: renamed from: c */
        private final boolean f150891c;

        /* JADX INFO: renamed from: d */
        private final SparseArray<dz0.C21511c> f150892d = new SparseArray<>();

        /* JADX INFO: renamed from: e */
        private final SparseArray<dz0.C21510b> f150893e = new SparseArray<>();

        /* JADX INFO: renamed from: f */
        private final da1 f150894f;

        /* JADX INFO: renamed from: g */
        private byte[] f150895g;

        /* JADX INFO: renamed from: h */
        private int f150896h;

        /* JADX INFO: renamed from: i */
        private int f150897i;

        /* JADX INFO: renamed from: j */
        private long f150898j;

        /* JADX INFO: renamed from: k */
        private boolean f150899k;

        /* JADX INFO: renamed from: l */
        private long f150900l;

        /* JADX INFO: renamed from: m */
        private a f150901m;

        /* JADX INFO: renamed from: n */
        private a f150902n;

        /* JADX INFO: renamed from: o */
        private boolean f150903o;

        /* JADX INFO: renamed from: p */
        private long f150904p;

        /* JADX INFO: renamed from: q */
        private long f150905q;

        /* JADX INFO: renamed from: r */
        private boolean f150906r;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cb0$a$a */
        /* JADX INFO: loaded from: classes8.dex */
        private static final class a {

            /* JADX INFO: renamed from: a */
            private boolean f150907a;

            /* JADX INFO: renamed from: b */
            private boolean f150908b;

            /* JADX INFO: renamed from: c */
            @Nullable
            private dz0.C21511c f150909c;

            /* JADX INFO: renamed from: d */
            private int f150910d;

            /* JADX INFO: renamed from: e */
            private int f150911e;

            /* JADX INFO: renamed from: f */
            private int f150912f;

            /* JADX INFO: renamed from: g */
            private int f150913g;

            /* JADX INFO: renamed from: h */
            private boolean f150914h;

            /* JADX INFO: renamed from: i */
            private boolean f150915i;

            /* JADX INFO: renamed from: j */
            private boolean f150916j;

            /* JADX INFO: renamed from: k */
            private boolean f150917k;

            /* JADX INFO: renamed from: l */
            private int f150918l;

            /* JADX INFO: renamed from: m */
            private int f150919m;

            /* JADX INFO: renamed from: n */
            private int f150920n;

            /* JADX INFO: renamed from: o */
            private int f150921o;

            /* JADX INFO: renamed from: p */
            private int f150922p;

            private a() {
            }
        }

        public C21399a(ty1 ty1Var, boolean z2, boolean z3) {
            this.f150889a = ty1Var;
            this.f150890b = z2;
            this.f150891c = z3;
            this.f150901m = new a();
            this.f150902n = new a();
            byte[] bArr = new byte[128];
            this.f150895g = bArr;
            this.f150894f = new da1(bArr, 0, 0);
            m134827a();
        }

        /* JADX INFO: renamed from: a */
        public final void m134827a() {
            this.f150899k = false;
            this.f150903o = false;
            a aVar = this.f150902n;
            aVar.f150908b = false;
            aVar.f150907a = false;
        }

        /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:55:0x0100  */
        /* JADX WARN: Code duplicated, block: B:57:0x0108 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x0109  */
        /* JADX WARN: Code duplicated, block: B:59:0x0110  */
        /* JADX WARN: Code duplicated, block: B:62:0x0115  */
        /* JADX WARN: Code duplicated, block: B:64:0x011f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:65:0x0120  */
        /* JADX WARN: Code duplicated, block: B:73:0x0140  */
        /* JADX WARN: Code duplicated, block: B:74:0x0143  */
        /* JADX WARN: Code duplicated, block: B:88:0x0173 A[PHI: r4
          0x0173: PHI (r4v3 int) = (r4v2 int), (r4v2 int), (r4v4 int) binds: [B:74:0x0143, B:76:0x0147, B:87:0x0172] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: a */
        public final void m134828a(byte[] bArr, int i3, int i4) {
            boolean zM135303c;
            boolean zM135303c2;
            boolean z2;
            boolean z3;
            int iM135306e;
            int i5;
            int iM135304d;
            int iM135304d2;
            int iM135301b;
            if (this.f150899k) {
                int i6 = i4 - i3;
                byte[] bArr2 = this.f150895g;
                int length = bArr2.length;
                int i7 = this.f150896h + i6;
                if (length < i7) {
                    this.f150895g = Arrays.copyOf(bArr2, i7 * 2);
                }
                System.arraycopy(bArr, i3, this.f150895g, this.f150896h, i6);
                int i8 = this.f150896h + i6;
                this.f150896h = i8;
                int i9 = 0;
                this.f150894f.m135299a(this.f150895g, 0, i8);
                if (this.f150894f.m135300a(8)) {
                    this.f150894f.m135307f();
                    int iM135301b2 = this.f150894f.m135301b(2);
                    this.f150894f.m135305d(5);
                    if (this.f150894f.m135302b()) {
                        this.f150894f.m135306e();
                        if (this.f150894f.m135302b()) {
                            int iM135306e2 = this.f150894f.m135306e();
                            if (!this.f150891c) {
                                this.f150899k = false;
                                a aVar = this.f150902n;
                                aVar.f150911e = iM135306e2;
                                aVar.f150908b = true;
                                return;
                            }
                            if (this.f150894f.m135302b()) {
                                int iM135306e3 = this.f150894f.m135306e();
                                if (this.f150893e.indexOfKey(iM135306e3) < 0) {
                                    this.f150899k = false;
                                    return;
                                }
                                dz0.C21510b c21510b = this.f150893e.get(iM135306e3);
                                dz0.C21511c c21511c = this.f150892d.get(c21510b.f151749a);
                                if (c21511c.f151758h) {
                                    if (!this.f150894f.m135300a(2)) {
                                        return;
                                    } else {
                                        this.f150894f.m135305d(2);
                                    }
                                }
                                if (this.f150894f.m135300a(c21511c.f151760j)) {
                                    int iM135301b3 = this.f150894f.m135301b(c21511c.f151760j);
                                    if (!c21511c.f151759i) {
                                        if (this.f150894f.m135300a(1)) {
                                            zM135303c = this.f150894f.m135303c();
                                            if (zM135303c) {
                                                if (!this.f150894f.m135300a(1)) {
                                                    return;
                                                }
                                                zM135303c2 = this.f150894f.m135303c();
                                                z2 = true;
                                            }
                                            if (this.f150897i == 5) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                iM135306e = 0;
                                            } else if (!this.f150894f.m135302b()) {
                                                return;
                                            } else {
                                                iM135306e = this.f150894f.m135306e();
                                            }
                                            i5 = c21511c.f151761k;
                                            if (i5 == 0) {
                                                if (!this.f150894f.m135300a(c21511c.f151762l)) {
                                                    return;
                                                }
                                                iM135301b = this.f150894f.m135301b(c21511c.f151762l);
                                                if (c21510b.f151750b || zM135303c) {
                                                    iM135304d = 0;
                                                } else if (!this.f150894f.m135302b()) {
                                                    return;
                                                } else {
                                                    iM135304d = this.f150894f.m135304d();
                                                }
                                                iM135304d2 = 0;
                                            } else if (i5 == 1 || c21511c.f151763m) {
                                                iM135304d = 0;
                                                iM135304d2 = 0;
                                                iM135301b = 0;
                                            } else {
                                                if (!this.f150894f.m135302b()) {
                                                    return;
                                                }
                                                int iM135304d3 = this.f150894f.m135304d();
                                                if (!c21510b.f151750b || zM135303c) {
                                                    i9 = iM135304d3;
                                                    iM135304d = 0;
                                                    iM135304d2 = 0;
                                                    iM135301b = 0;
                                                } else {
                                                    if (!this.f150894f.m135302b()) {
                                                        return;
                                                    }
                                                    i9 = iM135304d3;
                                                    iM135301b = 0;
                                                    iM135304d2 = this.f150894f.m135304d();
                                                    iM135304d = 0;
                                                }
                                            }
                                            a aVar2 = this.f150902n;
                                            aVar2.f150909c = c21511c;
                                            aVar2.f150910d = iM135301b2;
                                            aVar2.f150911e = iM135306e2;
                                            aVar2.f150912f = iM135301b3;
                                            aVar2.f150913g = iM135306e3;
                                            aVar2.f150914h = zM135303c;
                                            aVar2.f150915i = z2;
                                            aVar2.f150916j = zM135303c2;
                                            aVar2.f150917k = z3;
                                            aVar2.f150918l = iM135306e;
                                            aVar2.f150919m = iM135301b;
                                            aVar2.f150920n = iM135304d;
                                            aVar2.f150921o = i9;
                                            aVar2.f150922p = iM135304d2;
                                            aVar2.f150907a = true;
                                            aVar2.f150908b = true;
                                            this.f150899k = false;
                                        }
                                        return;
                                    }
                                    zM135303c = false;
                                    zM135303c2 = false;
                                    z2 = false;
                                    if (this.f150897i == 5) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        iM135306e = 0;
                                    } else if (!this.f150894f.m135302b()) {
                                        return;
                                    } else {
                                        iM135306e = this.f150894f.m135306e();
                                    }
                                    i5 = c21511c.f151761k;
                                    if (i5 == 0) {
                                        if (!this.f150894f.m135300a(c21511c.f151762l)) {
                                            return;
                                        }
                                        iM135301b = this.f150894f.m135301b(c21511c.f151762l);
                                        if (c21510b.f151750b) {
                                            iM135304d = 0;
                                        } else {
                                            iM135304d = 0;
                                        }
                                        iM135304d2 = 0;
                                    } else if (i5 == 1) {
                                        iM135304d = 0;
                                        iM135304d2 = 0;
                                        iM135301b = 0;
                                    } else {
                                        iM135304d = 0;
                                        iM135304d2 = 0;
                                        iM135301b = 0;
                                    }
                                    a aVar3 = this.f150902n;
                                    aVar3.f150909c = c21511c;
                                    aVar3.f150910d = iM135301b2;
                                    aVar3.f150911e = iM135306e2;
                                    aVar3.f150912f = iM135301b3;
                                    aVar3.f150913g = iM135306e3;
                                    aVar3.f150914h = zM135303c;
                                    aVar3.f150915i = z2;
                                    aVar3.f150916j = zM135303c2;
                                    aVar3.f150917k = z3;
                                    aVar3.f150918l = iM135306e;
                                    aVar3.f150919m = iM135301b;
                                    aVar3.f150920n = iM135304d;
                                    aVar3.f150921o = i9;
                                    aVar3.f150922p = iM135304d2;
                                    aVar3.f150907a = true;
                                    aVar3.f150908b = true;
                                    this.f150899k = false;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public cb0(qq1 qq1Var, boolean z2, boolean z3) {
        this.f150874a = qq1Var;
        this.f150875b = z2;
        this.f150876c = z3;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        this.f150880g = 0L;
        this.f150887n = false;
        this.f150886m = C16907C.TIME_UNSET;
        dz0.m135617a(this.f150881h);
        this.f150877d.m135168b();
        this.f150878e.m135168b();
        this.f150879f.m135168b();
        C21399a c21399a = this.f150884k;
        if (c21399a != null) {
            c21399a.m134827a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f150886m = j3;
        }
        this.f150887n = ((i3 & 2) != 0) | this.f150887n;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:111:0x030a  */
    /* JADX WARN: Code duplicated, block: B:146:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) {
        long j3;
        int i3;
        long j4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        int i10 = 3;
        if (this.f150883j == null) {
            throw new IllegalStateException();
        }
        int i11 = u12.f159069a;
        int iM134763d = ca1Var.m134763d();
        int iM134765e = ca1Var.m134765e();
        byte[] bArrM134762c = ca1Var.m134762c();
        this.f150880g += (long) ca1Var.m134753a();
        this.f150883j.mo136064a(ca1Var.m134753a(), ca1Var);
        while (true) {
            int iM135615a = dz0.m135615a(bArrM134762c, iM134763d, iM134765e, this.f150881h);
            if (iM135615a == iM134765e) {
                if (!this.f150885l || this.f150884k.f150891c) {
                    this.f150877d.m135165a(bArrM134762c, iM134763d, iM134765e);
                    this.f150878e.m135165a(bArrM134762c, iM134763d, iM134765e);
                }
                this.f150879f.m135165a(bArrM134762c, iM134763d, iM134765e);
                this.f150884k.m134828a(bArrM134762c, iM134763d, iM134765e);
                return;
            }
            int i12 = iM135615a + 3;
            int i13 = bArrM134762c[i12] & Ascii.f52492US;
            int i14 = iM135615a - iM134763d;
            if (i14 > 0) {
                if (!this.f150885l || this.f150884k.f150891c) {
                    this.f150877d.m135165a(bArrM134762c, iM134763d, iM135615a);
                    this.f150878e.m135165a(bArrM134762c, iM134763d, iM135615a);
                }
                this.f150879f.m135165a(bArrM134762c, iM134763d, iM135615a);
                this.f150884k.m134828a(bArrM134762c, iM134763d, iM135615a);
            }
            int i15 = iM134765e - iM135615a;
            long j5 = this.f150880g - ((long) i15);
            int i16 = i14 < 0 ? -i14 : 0;
            long j6 = this.f150886m;
            if (!this.f150885l || this.f150884k.f150891c) {
                this.f150877d.m135167a(i16);
                this.f150878e.m135167a(i16);
                if (this.f150885l) {
                    iM134765e = iM134765e;
                    bArrM134762c = bArrM134762c;
                    i12 = i12;
                    i13 = i13;
                    if (this.f150877d.m135166a()) {
                        cz0 cz0Var = this.f150877d;
                        dz0.C21511c c21511cM135618b = dz0.m135618b(cz0Var.f151223d, 3, cz0Var.f151224e);
                        this.f150884k.f150892d.append(c21511cM135618b.f151754d, c21511cM135618b);
                        this.f150877d.m135168b();
                    } else if (this.f150878e.m135166a()) {
                        cz0 cz0Var2 = this.f150878e;
                        da1 da1Var = new da1(cz0Var2.f151223d, 4, cz0Var2.f151224e);
                        int iM135306e = da1Var.m135306e();
                        int iM135306e2 = da1Var.m135306e();
                        da1Var.m135307f();
                        this.f150884k.f150893e.append(iM135306e, new dz0.C21510b(iM135306e, iM135306e2, da1Var.m135303c()));
                        this.f150878e.m135168b();
                    }
                } else if (this.f150877d.m135166a() && this.f150878e.m135166a()) {
                    ArrayList arrayList = new ArrayList();
                    cz0 cz0Var3 = this.f150877d;
                    arrayList.add(Arrays.copyOf(cz0Var3.f151223d, cz0Var3.f151224e));
                    cz0 cz0Var4 = this.f150878e;
                    arrayList.add(Arrays.copyOf(cz0Var4.f151223d, cz0Var4.f151224e));
                    cz0 cz0Var5 = this.f150877d;
                    dz0.C21511c c21511cM135618b2 = dz0.m135618b(cz0Var5.f151223d, i10, cz0Var5.f151224e);
                    cz0 cz0Var6 = this.f150878e;
                    da1 da1Var2 = new da1(cz0Var6.f151223d, 4, cz0Var6.f151224e);
                    int iM135306e3 = da1Var2.m135306e();
                    int iM135306e4 = da1Var2.m135306e();
                    da1Var2.m135307f();
                    dz0.C21510b c21510b = new dz0.C21510b(iM135306e3, iM135306e4, da1Var2.m135303c());
                    this.f150883j.mo136066a(new k80.C21912a().m138031b(this.f150882i).m138037e("video/avc").m138023a(String.format("avc1.%02X%02X%02X", Integer.valueOf(c21511cM135618b2.f151751a), Integer.valueOf(c21511cM135618b2.f151752b), Integer.valueOf(c21511cM135618b2.f151753c))).m138047o(c21511cM135618b2.f151755e).m138038f(c21511cM135618b2.f151756f).m138029b(c21511cM135618b2.f151757g).m138024a(arrayList).m138026a());
                    this.f150885l = true;
                    this.f150884k.f150892d.append(c21511cM135618b2.f151754d, c21511cM135618b2);
                    this.f150884k.f150893e.append(iM135306e3, c21510b);
                    this.f150877d.m135168b();
                    this.f150878e.m135168b();
                }
            }
            if (this.f150879f.m135167a(i16)) {
                cz0 cz0Var7 = this.f150879f;
                this.f150888o.m134756a(dz0.m135614a(cz0Var7.f151224e, cz0Var7.f151223d), this.f150879f.f151223d);
                this.f150888o.m134766e(4);
                this.f150874a.m140135a(j6, this.f150888o);
            }
            C21399a c21399a = this.f150884k;
            boolean z3 = this.f150885l;
            boolean z4 = this.f150887n;
            if (c21399a.f150897i == 9) {
                if (z3 && c21399a.f150903o) {
                    j3 = c21399a.f150898j;
                    i3 = i15 + ((int) (j5 - j3));
                    j4 = c21399a.f150905q;
                    if (j4 != C16907C.TIME_UNSET) {
                        c21399a.f150889a.mo136065a(j4, c21399a.f150906r ? 1 : 0, (int) (j3 - c21399a.f150904p), i3, null);
                    }
                }
                c21399a.f150904p = c21399a.f150898j;
                c21399a.f150905q = c21399a.f150900l;
                c21399a.f150906r = false;
                c21399a.f150903o = true;
            } else if (c21399a.f150891c) {
                C21399a.a aVar = c21399a.f150902n;
                C21399a.a aVar2 = c21399a.f150901m;
                if (aVar.f150907a) {
                    if (aVar2.f150907a) {
                        dz0.C21511c c21511c = aVar.f150909c;
                        if (c21511c == null) {
                            throw new IllegalStateException();
                        }
                        dz0.C21511c c21511c2 = aVar2.f150909c;
                        if (c21511c2 == null) {
                            throw new IllegalStateException();
                        }
                        if (aVar.f150912f != aVar2.f150912f || aVar.f150913g != aVar2.f150913g || aVar.f150914h != aVar2.f150914h || ((aVar.f150915i && aVar2.f150915i && aVar.f150916j != aVar2.f150916j) || (((i7 = aVar.f150910d) != (i8 = aVar2.f150910d) && (i7 == 0 || i8 == 0)) || (((i9 = c21511c.f151761k) == 0 && c21511c2.f151761k == 0 && (aVar.f150919m != aVar2.f150919m || aVar.f150920n != aVar2.f150920n)) || ((i9 == 1 && c21511c2.f151761k == 1 && (aVar.f150921o != aVar2.f150921o || aVar.f150922p != aVar2.f150922p)) || (z2 = aVar.f150917k) != aVar2.f150917k || (z2 && aVar.f150918l != aVar2.f150918l)))))) {
                            if (z3) {
                                j3 = c21399a.f150898j;
                                i3 = i15 + ((int) (j5 - j3));
                                j4 = c21399a.f150905q;
                                if (j4 != C16907C.TIME_UNSET) {
                                    c21399a.f150889a.mo136065a(j4, c21399a.f150906r ? 1 : 0, (int) (j3 - c21399a.f150904p), i3, null);
                                }
                            }
                            c21399a.f150904p = c21399a.f150898j;
                            c21399a.f150905q = c21399a.f150900l;
                            c21399a.f150906r = false;
                            c21399a.f150903o = true;
                        }
                    } else {
                        if (z3) {
                            j3 = c21399a.f150898j;
                            i3 = i15 + ((int) (j5 - j3));
                            j4 = c21399a.f150905q;
                            if (j4 != C16907C.TIME_UNSET) {
                                c21399a.f150889a.mo136065a(j4, c21399a.f150906r ? 1 : 0, (int) (j3 - c21399a.f150904p), i3, null);
                            }
                        }
                        c21399a.f150904p = c21399a.f150898j;
                        c21399a.f150905q = c21399a.f150900l;
                        c21399a.f150906r = false;
                        c21399a.f150903o = true;
                    }
                }
            }
            if (c21399a.f150890b) {
                C21399a.a aVar3 = c21399a.f150902n;
                z4 = aVar3.f150908b && ((i6 = aVar3.f150911e) == 7 || i6 == 2);
            }
            boolean z5 = c21399a.f150906r;
            int i17 = c21399a.f150897i;
            boolean z6 = z5 | (i17 == 5 || (z4 && i17 == 1));
            c21399a.f150906r = z6;
            if (z6) {
                this.f150887n = false;
            }
            long j7 = this.f150886m;
            if (!this.f150885l || this.f150884k.f150891c) {
                i4 = i13;
                this.f150877d.m135169b(i4);
                this.f150878e.m135169b(i4);
            } else {
                i4 = i13;
            }
            this.f150879f.m135169b(i4);
            C21399a c21399a2 = this.f150884k;
            c21399a2.f150897i = i4;
            c21399a2.f150900l = j7;
            c21399a2.f150898j = j5;
            if (c21399a2.f150890b) {
                i5 = 1;
                if (i4 == 1) {
                    C21399a.a aVar4 = c21399a2.f150901m;
                    c21399a2.f150901m = c21399a2.f150902n;
                    c21399a2.f150902n = aVar4;
                    aVar4.f150908b = false;
                    aVar4.f150907a = false;
                    c21399a2.f150896h = 0;
                    c21399a2.f150899k = true;
                }
                iM134765e = iM134765e;
                bArrM134762c = bArrM134762c;
                iM134763d = i12;
                i10 = 3;
            } else {
                i5 = 1;
            }
            if (c21399a2.f150891c) {
                if (i4 != 5 && i4 != i5) {
                    if (i4 == 2) {
                    }
                    iM134765e = iM134765e;
                    bArrM134762c = bArrM134762c;
                    iM134763d = i12;
                    i10 = 3;
                }
                C21399a.a aVar5 = c21399a2.f150901m;
                c21399a2.f150901m = c21399a2.f150902n;
                c21399a2.f150902n = aVar5;
                aVar5.f150908b = false;
                aVar5.f150907a = false;
                c21399a2.f150896h = 0;
                c21399a2.f150899k = true;
                iM134765e = iM134765e;
                bArrM134762c = bArrM134762c;
                iM134763d = i12;
                i10 = 3;
            }
            iM134765e = iM134765e;
            bArrM134762c = bArrM134762c;
            iM134763d = i12;
            i10 = 3;
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        this.f150882i = c21638d.m136513b();
        ty1 ty1VarMo135627a = i40Var.mo135627a(c21638d.m136514c(), 2);
        this.f150883j = ty1VarMo135627a;
        this.f150884k = new C21399a(ty1VarMo135627a, this.f150875b, this.f150876c);
        this.f150874a.m140136a(i40Var, c21638d);
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
    }
}
