package com.yandex.mobile.ads.impl;

import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.monetization.ads.exo.drm.DrmInitData;
import com.monetization.ads.exo.drm.InterfaceC17575e;
import com.monetization.ads.exo.drm.InterfaceC17577f;
import com.monetization.ads.exo.drm.InterfaceC17579g;
import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
public final class vm1 implements ty1 {

    /* JADX INFO: renamed from: A */
    private boolean f159971A;

    /* JADX INFO: renamed from: B */
    private boolean f159972B;

    /* JADX INFO: renamed from: a */
    private final um1 f159973a;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final InterfaceC17579g f159976d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final InterfaceC17577f.a f159977e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC22637c f159978f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private k80 f159979g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private InterfaceC17575e f159980h;

    /* JADX INFO: renamed from: p */
    private int f159988p;

    /* JADX INFO: renamed from: q */
    private int f159989q;

    /* JADX INFO: renamed from: r */
    private int f159990r;

    /* JADX INFO: renamed from: s */
    private int f159991s;

    /* JADX INFO: renamed from: w */
    private boolean f159995w;

    /* JADX INFO: renamed from: z */
    @Nullable
    private k80 f159998z;

    /* JADX INFO: renamed from: b */
    private final C22635a f159974b = new C22635a();

    /* JADX INFO: renamed from: i */
    private int f159981i = 1000;

    /* JADX INFO: renamed from: j */
    private int[] f159982j = new int[1000];

    /* JADX INFO: renamed from: k */
    private long[] f159983k = new long[1000];

    /* JADX INFO: renamed from: n */
    private long[] f159986n = new long[1000];

    /* JADX INFO: renamed from: m */
    private int[] f159985m = new int[1000];

    /* JADX INFO: renamed from: l */
    private int[] f159984l = new int[1000];

    /* JADX INFO: renamed from: o */
    private ty1.C22530a[] f159987o = new ty1.C22530a[1000];

    /* JADX INFO: renamed from: c */
    private final tu1<C22636b> f159975c = new tu1<>(new InterfaceC22082mp() { // from class: com.yandex.mobile.ads.impl.mv2
        @Override // com.yandex.mobile.ads.impl.InterfaceC22082mp
        /* JADX INFO: renamed from: a */
        public final void mo116240a(Object obj) {
            vm1.m142076a((vm1.C22636b) obj);
        }
    });

    /* JADX INFO: renamed from: t */
    private long f159992t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u */
    private long f159993u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v */
    private long f159994v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y */
    private boolean f159997y = true;

    /* JADX INFO: renamed from: x */
    private boolean f159996x = true;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vm1$a */
    /* JADX INFO: loaded from: classes9.dex */
    static final class C22635a {

        /* JADX INFO: renamed from: a */
        public int f159999a;

        /* JADX INFO: renamed from: b */
        public long f160000b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public ty1.C22530a f160001c;

        C22635a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vm1$b */
    /* JADX INFO: loaded from: classes9.dex */
    static final class C22636b {

        /* JADX INFO: renamed from: a */
        public final k80 f160002a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC17579g.b f160003b;

        private C22636b(k80 k80Var, InterfaceC17579g.b bVar) {
            this.f160002a = k80Var;
            this.f160003b = bVar;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vm1$c */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC22637c {
    }

    protected vm1(InterfaceC22307qb interfaceC22307qb, @Nullable InterfaceC17579g interfaceC17579g, @Nullable InterfaceC17577f.a aVar) {
        this.f159976d = interfaceC17579g;
        this.f159977e = aVar;
        this.f159973a = new um1(interfaceC22307qb);
    }

    /* JADX INFO: renamed from: a */
    private int m142072a(int i3, int i4, long j3, boolean z2) {
        int i5 = -1;
        for (int i6 = 0; i6 < i4; i6++) {
            long j4 = this.f159986n[i3];
            if (j4 > j3) {
                break;
            }
            if (!z2 || (this.f159985m[i3] & 1) != 0) {
                i5 = i6;
                if (j4 == j3) {
                    break;
                }
            }
            i3++;
            if (i3 == this.f159981i) {
                i3 = 0;
            }
        }
        return i5;
    }

    @GuardedBy
    /* JADX INFO: renamed from: a */
    private long m142073a(int i3) {
        this.f159993u = Math.max(this.f159993u, m142077b(i3));
        this.f159988p -= i3;
        int i4 = this.f159989q + i3;
        this.f159989q = i4;
        int i5 = this.f159990r + i3;
        this.f159990r = i5;
        int i6 = this.f159981i;
        if (i5 >= i6) {
            this.f159990r = i5 - i6;
        }
        int i7 = this.f159991s - i3;
        this.f159991s = i7;
        if (i7 < 0) {
            this.f159991s = 0;
        }
        this.f159975c.m141191a(i4);
        if (this.f159988p != 0) {
            return this.f159983k[this.f159990r];
        }
        int i8 = this.f159990r;
        if (i8 == 0) {
            i8 = this.f159981i;
        }
        int i9 = i8 - 1;
        return this.f159983k[i9] + ((long) this.f159984l[i9]);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m142074a(long j3, int i3, long j4, int i4, @Nullable ty1.C22530a c22530a) {
        try {
            int i5 = this.f159988p;
            if (i5 > 0) {
                int iM142079c = m142079c(i5 - 1);
                if (this.f159983k[iM142079c] + ((long) this.f159984l[iM142079c]) > j4) {
                    throw new IllegalArgumentException();
                }
            }
            this.f159995w = (536870912 & i3) != 0;
            this.f159994v = Math.max(this.f159994v, j3);
            int iM142079c2 = m142079c(this.f159988p);
            this.f159986n[iM142079c2] = j3;
            this.f159983k[iM142079c2] = j4;
            this.f159984l[iM142079c2] = i4;
            this.f159985m[iM142079c2] = i3;
            this.f159987o[iM142079c2] = c22530a;
            this.f159982j[iM142079c2] = 0;
            if (this.f159975c.m141195c() || !this.f159975c.m141193b().f160002a.equals(this.f159998z)) {
                InterfaceC17579g interfaceC17579g = this.f159976d;
                InterfaceC17579g.b bVarMo116148b = interfaceC17579g != null ? interfaceC17579g.mo116148b(this.f159977e, this.f159998z) : InterfaceC17579g.b.f127457a;
                tu1<C22636b> tu1Var = this.f159975c;
                int i6 = this.f159989q + this.f159988p;
                k80 k80Var = this.f159998z;
                k80Var.getClass();
                tu1Var.m141192a(i6, new C22636b(k80Var, bVarMo116148b));
            }
            int i7 = this.f159988p + 1;
            this.f159988p = i7;
            int i8 = this.f159981i;
            if (i7 == i8) {
                int i9 = i8 + 1000;
                int[] iArr = new int[i9];
                long[] jArr = new long[i9];
                long[] jArr2 = new long[i9];
                int[] iArr2 = new int[i9];
                int[] iArr3 = new int[i9];
                ty1.C22530a[] c22530aArr = new ty1.C22530a[i9];
                int i10 = this.f159990r;
                int i11 = i8 - i10;
                System.arraycopy(this.f159983k, i10, jArr, 0, i11);
                System.arraycopy(this.f159986n, this.f159990r, jArr2, 0, i11);
                System.arraycopy(this.f159985m, this.f159990r, iArr2, 0, i11);
                System.arraycopy(this.f159984l, this.f159990r, iArr3, 0, i11);
                System.arraycopy(this.f159987o, this.f159990r, c22530aArr, 0, i11);
                System.arraycopy(this.f159982j, this.f159990r, iArr, 0, i11);
                int i12 = this.f159990r;
                System.arraycopy(this.f159983k, 0, jArr, i11, i12);
                System.arraycopy(this.f159986n, 0, jArr2, i11, i12);
                System.arraycopy(this.f159985m, 0, iArr2, i11, i12);
                System.arraycopy(this.f159984l, 0, iArr3, i11, i12);
                System.arraycopy(this.f159987o, 0, c22530aArr, i11, i12);
                System.arraycopy(this.f159982j, 0, iArr, i11, i12);
                this.f159983k = jArr;
                this.f159986n = jArr2;
                this.f159985m = iArr2;
                this.f159984l = iArr3;
                this.f159987o = c22530aArr;
                this.f159982j = iArr;
                this.f159990r = 0;
                this.f159981i = i9;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m142075a(k80 k80Var, l80 l80Var) {
        k80 k80Var2 = this.f159979g;
        boolean z2 = k80Var2 == null;
        DrmInitData drmInitData = z2 ? null : k80Var2.f154458p;
        this.f159979g = k80Var;
        DrmInitData drmInitData2 = k80Var.f154458p;
        InterfaceC17579g interfaceC17579g = this.f159976d;
        l80Var.f155015b = interfaceC17579g != null ? k80Var.m137955a(interfaceC17579g.mo116144a(k80Var)) : k80Var;
        l80Var.f155014a = this.f159980h;
        if (this.f159976d == null) {
            return;
        }
        if (z2 || !u12.m141302a(drmInitData, drmInitData2)) {
            InterfaceC17575e interfaceC17575e = this.f159980h;
            InterfaceC17575e interfaceC17575eMo116145a = this.f159976d.mo116145a(this.f159977e, k80Var);
            this.f159980h = interfaceC17575eMo116145a;
            l80Var.f155014a = interfaceC17575eMo116145a;
            if (interfaceC17575e != null) {
                interfaceC17575e.mo116121b(this.f159977e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m142076a(C22636b c22636b) {
        c22636b.f160003b.release();
    }

    /* JADX INFO: renamed from: b */
    private long m142077b(int i3) {
        long jMax = Long.MIN_VALUE;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int iM142079c = m142079c(i3 - 1);
        for (int i4 = 0; i4 < i3; i4++) {
            jMax = Math.max(jMax, this.f159986n[iM142079c]);
            if ((this.f159985m[iM142079c] & 1) != 0) {
                break;
            }
            iM142079c--;
            if (iM142079c == -1) {
                iM142079c = this.f159981i - 1;
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: c */
    private int m142079c(int i3) {
        int i4 = this.f159990r + i3;
        int i5 = this.f159981i;
        return i4 < i5 ? i4 : i4 - i5;
    }

    /* JADX INFO: renamed from: j */
    private synchronized void m142080j() {
        this.f159991s = 0;
        this.f159973a.m141492c();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m142081a(long j3, boolean z2) {
        int iM142079c = m142079c(this.f159991s);
        int i3 = this.f159991s;
        int i4 = this.f159988p;
        if (i3 != i4 && j3 >= this.f159986n[iM142079c]) {
            if (j3 > this.f159994v && z2) {
                return i4 - i3;
            }
            int iM142072a = m142072a(iM142079c, i4 - i3, j3, true);
            if (iM142072a == -1) {
                return 0;
            }
            return iM142072a;
        }
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: a */
    public final int mo136063a(InterfaceC21369bt interfaceC21369bt, int i3, boolean z2) throws IOException {
        return this.f159973a.m141485a(interfaceC21369bt, i3, z2);
    }

    @CallSuper
    /* JADX INFO: renamed from: a */
    public final int m142082a(l80 l80Var, C21434cw c21434cw, int i3, boolean z2) {
        int i4;
        boolean z3 = (i3 & 2) != 0;
        C22635a c22635a = this.f159974b;
        synchronized (this) {
            try {
                c21434cw.f151162e = false;
                int i5 = this.f159991s;
                i4 = -5;
                if (i5 != this.f159988p) {
                    k80 k80Var = this.f159975c.m141194b(this.f159989q + i5).f160002a;
                    if (z3 || k80Var != this.f159979g) {
                        m142075a(k80Var, l80Var);
                    } else {
                        int iM142079c = m142079c(this.f159991s);
                        InterfaceC17575e interfaceC17575e = this.f159980h;
                        if (interfaceC17575e != null && interfaceC17575e.getState() != 4 && ((this.f159985m[iM142079c] & 1073741824) != 0 || !this.f159980h.playClearSamplesWithoutKeys())) {
                            c21434cw.f151162e = true;
                            i4 = -3;
                        }
                        c21434cw.m134516d(this.f159985m[iM142079c]);
                        long j3 = this.f159986n[iM142079c];
                        c21434cw.f151163f = j3;
                        if (j3 < this.f159992t) {
                            c21434cw.m134513b(Integer.MIN_VALUE);
                        }
                        c22635a.f159999a = this.f159984l[iM142079c];
                        c22635a.f160000b = this.f159983k[iM142079c];
                        c22635a.f160001c = this.f159987o[iM142079c];
                        i4 = -4;
                    }
                } else if (z2 || this.f159995w) {
                    c21434cw.m134516d(4);
                    i4 = -4;
                } else {
                    k80 k80Var2 = this.f159998z;
                    if (k80Var2 == null || (!z3 && k80Var2 == this.f159979g)) {
                        i4 = -3;
                    } else {
                        m142075a(k80Var2, l80Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i4 == -4 && !c21434cw.m134519f()) {
            boolean z4 = (i3 & 1) != 0;
            if ((i3 & 4) == 0) {
                if (z4) {
                    this.f159973a.m141489a(c21434cw, this.f159974b);
                } else {
                    this.f159973a.m141491b(c21434cw, this.f159974b);
                }
            }
            if (!z4) {
                this.f159991s++;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public final void m142083a() {
        long jM142073a;
        um1 um1Var = this.f159973a;
        synchronized (this) {
            int i3 = this.f159988p;
            jM142073a = i3 == 0 ? -1L : m142073a(i3);
        }
        um1Var.m141488a(jM142073a);
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136064a(int i3, ca1 ca1Var) {
        xt2.m142827a(this, i3, ca1Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m142084a(long j3) {
        this.f159992t = j3;
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: a */
    public final void mo136065a(long j3, int i3, int i4, int i5, @Nullable ty1.C22530a c22530a) {
        int i6 = i3 & 1;
        boolean z2 = i6 != 0;
        if (this.f159996x) {
            if (!z2) {
                return;
            } else {
                this.f159996x = false;
            }
        }
        if (this.f159971A) {
            if (j3 < this.f159992t) {
                return;
            }
            if (i6 == 0) {
                if (!this.f159972B) {
                    oo0.m139506d("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f159998z);
                    this.f159972B = true;
                }
                i3 |= 1;
            }
        }
        m142074a(j3, i3, (this.f159973a.m141486a() - ((long) i4)) - ((long) i5), i4, c22530a);
    }

    /* JADX INFO: renamed from: a */
    public final void m142085a(long j3, boolean z2, boolean z3) {
        long jM142073a;
        int i3;
        um1 um1Var = this.f159973a;
        synchronized (this) {
            try {
                int i4 = this.f159988p;
                jM142073a = -1;
                if (i4 != 0) {
                    long[] jArr = this.f159986n;
                    int i5 = this.f159990r;
                    if (j3 >= jArr[i5]) {
                        if (z3 && (i3 = this.f159991s) != i4) {
                            i4 = i3 + 1;
                        }
                        int iM142072a = m142072a(i5, i4, j3, z2);
                        if (iM142072a != -1) {
                            jM142073a = m142073a(iM142072a);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        um1Var.m141488a(jM142073a);
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: a */
    public final void mo136066a(k80 k80Var) {
        boolean z2;
        synchronized (this) {
            z2 = false;
            try {
                this.f159997y = false;
                if (!u12.m141302a(k80Var, this.f159998z)) {
                    if (this.f159975c.m141195c() || !this.f159975c.m141193b().f160002a.equals(k80Var)) {
                        this.f159998z = k80Var;
                    } else {
                        this.f159998z = this.f159975c.m141193b().f160002a;
                    }
                    k80 k80Var2 = this.f159998z;
                    this.f159971A = xv0.m142840a(k80Var2.f154455m, k80Var2.f154452j);
                    this.f159972B = false;
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        InterfaceC22637c interfaceC22637c = this.f159978f;
        if (interfaceC22637c == null || !z2) {
            return;
        }
        ((xf1) interfaceC22637c).m142757h();
    }

    /* JADX INFO: renamed from: a */
    public final void m142086a(@Nullable InterfaceC22637c interfaceC22637c) {
        this.f159978f = interfaceC22637c;
    }

    @CallSuper
    /* JADX INFO: renamed from: a */
    public final synchronized boolean m142087a(boolean z2) {
        k80 k80Var;
        int i3 = this.f159991s;
        boolean z3 = false;
        if (i3 == this.f159988p) {
            if (z2 || this.f159995w || ((k80Var = this.f159998z) != null && k80Var != this.f159979g)) {
                z3 = true;
            }
            return z3;
        }
        if (this.f159975c.m141194b(this.f159989q + i3).f160002a != this.f159979g) {
            return true;
        }
        int iM142079c = m142079c(this.f159991s);
        InterfaceC17575e interfaceC17575e = this.f159980h;
        if (interfaceC17575e == null || interfaceC17575e.getState() == 4 || ((this.f159985m[iM142079c] & 1073741824) == 0 && this.f159980h.playClearSamplesWithoutKeys())) {
            z3 = true;
        }
        return z3;
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: b */
    public /* synthetic */ int mo136067b(InterfaceC21369bt interfaceC21369bt, int i3, boolean z2) {
        return xt2.m142828b(this, interfaceC21369bt, i3, z2);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m142088b() {
        return this.f159994v;
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: b */
    public final void mo136068b(int i3, ca1 ca1Var) {
        this.f159973a.m141487a(i3, ca1Var);
    }

    @CallSuper
    /* JADX INFO: renamed from: b */
    public final void m142089b(boolean z2) {
        this.f159973a.m141490b();
        this.f159988p = 0;
        this.f159989q = 0;
        this.f159990r = 0;
        this.f159991s = 0;
        this.f159996x = true;
        this.f159992t = Long.MIN_VALUE;
        this.f159993u = Long.MIN_VALUE;
        this.f159994v = Long.MIN_VALUE;
        this.f159995w = false;
        this.f159975c.m141190a();
        if (z2) {
            this.f159998z = null;
            this.f159997y = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m142090b(long j3, boolean z2) {
        m142080j();
        int iM142079c = m142079c(this.f159991s);
        int i3 = this.f159991s;
        int i4 = this.f159988p;
        if (i3 != i4 && j3 >= this.f159986n[iM142079c] && (j3 <= this.f159994v || z2)) {
            int iM142072a = m142072a(iM142079c, i4 - i3, j3, true);
            if (iM142072a == -1) {
                return false;
            }
            this.f159992t = j3;
            this.f159991s += iM142072a;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final int m142091c() {
        return this.f159989q + this.f159991s;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final synchronized k80 m142092d() {
        return this.f159997y ? null : this.f159998z;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m142093d(int i3) {
        if (i3 >= 0) {
            int i4 = this.f159991s + i3;
            if (i4 <= this.f159988p) {
                this.f159991s = i4;
            }
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: e */
    public final int m142094e() {
        return this.f159989q + this.f159988p;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized boolean m142095f() {
        return this.f159995w;
    }

    @CallSuper
    /* JADX INFO: renamed from: g */
    public final void m142096g() throws IOException {
        InterfaceC17575e interfaceC17575e = this.f159980h;
        if (interfaceC17575e == null || interfaceC17575e.getState() != 1) {
            return;
        }
        InterfaceC17575e.a error = this.f159980h.getError();
        error.getClass();
        throw error;
    }

    @CallSuper
    /* JADX INFO: renamed from: h */
    public final void m142097h() {
        m142083a();
        InterfaceC17575e interfaceC17575e = this.f159980h;
        if (interfaceC17575e != null) {
            interfaceC17575e.mo116121b(this.f159977e);
            this.f159980h = null;
            this.f159979g = null;
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: i */
    public final void m142098i() {
        m142089b(true);
        InterfaceC17575e interfaceC17575e = this.f159980h;
        if (interfaceC17575e != null) {
            interfaceC17575e.mo116121b(this.f159977e);
            this.f159980h = null;
            this.f159979g = null;
        }
    }
}
