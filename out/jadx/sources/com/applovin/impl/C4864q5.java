package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.q5 */
/* JADX INFO: loaded from: classes5.dex */
public final class C4864q5 implements InterfaceC4742n0 {

    /* JADX INFO: renamed from: a */
    private final boolean f57497a;

    /* JADX INFO: renamed from: b */
    private final int f57498b;

    /* JADX INFO: renamed from: c */
    private final byte[] f57499c;

    /* JADX INFO: renamed from: d */
    private final C4604m0[] f57500d;

    /* JADX INFO: renamed from: e */
    private int f57501e;

    /* JADX INFO: renamed from: f */
    private int f57502f;

    /* JADX INFO: renamed from: g */
    private int f57503g;

    /* JADX INFO: renamed from: h */
    private C4604m0[] f57504h;

    public C4864q5(boolean z2, int i3) {
        this(z2, i3, 0);
    }

    public C4864q5(boolean z2, int i3, int i4) {
        AbstractC4198b1.m46366a(i3 > 0);
        AbstractC4198b1.m46366a(i4 >= 0);
        this.f57497a = z2;
        this.f57498b = i3;
        this.f57503g = i4;
        this.f57504h = new C4604m0[i4 + 100];
        if (i4 > 0) {
            this.f57499c = new byte[i4 * i3];
            for (int i5 = 0; i5 < i4; i5++) {
                this.f57504h[i5] = new C4604m0(this.f57499c, i5 * i3);
            }
        } else {
            this.f57499c = null;
        }
        this.f57500d = new C4604m0[1];
    }

    @Override // com.applovin.impl.InterfaceC4742n0
    /* JADX INFO: renamed from: a */
    public synchronized void mo50190a() {
        try {
            int i3 = 0;
            int iMax = Math.max(0, AbstractC5288xp.m53912a(this.f57501e, this.f57498b) - this.f57502f);
            int i4 = this.f57503g;
            if (iMax >= i4) {
                return;
            }
            if (this.f57499c != null) {
                int i5 = i4 - 1;
                while (i3 <= i5) {
                    C4604m0 c4604m0 = (C4604m0) AbstractC4198b1.m46363a(this.f57504h[i3]);
                    if (c4604m0.f56201a == this.f57499c) {
                        i3++;
                    } else {
                        C4604m0 c4604m1 = (C4604m0) AbstractC4198b1.m46363a(this.f57504h[i5]);
                        if (c4604m1.f56201a != this.f57499c) {
                            i5--;
                        } else {
                            C4604m0[] c4604m0Arr = this.f57504h;
                            c4604m0Arr[i3] = c4604m1;
                            c4604m0Arr[i5] = c4604m0;
                            i5--;
                            i3++;
                        }
                    }
                }
                iMax = Math.max(iMax, i3);
                if (iMax >= this.f57503g) {
                    return;
                }
            }
            Arrays.fill(this.f57504h, iMax, this.f57503g, (Object) null);
            this.f57503g = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m50809a(int i3) {
        boolean z2 = i3 < this.f57501e;
        this.f57501e = i3;
        if (z2) {
            mo50190a();
        }
    }

    @Override // com.applovin.impl.InterfaceC4742n0
    /* JADX INFO: renamed from: a */
    public synchronized void mo50191a(C4604m0 c4604m0) {
        C4604m0[] c4604m0Arr = this.f57500d;
        c4604m0Arr[0] = c4604m0;
        mo50192a(c4604m0Arr);
    }

    @Override // com.applovin.impl.InterfaceC4742n0
    /* JADX INFO: renamed from: a */
    public synchronized void mo50192a(C4604m0[] c4604m0Arr) {
        try {
            int i3 = this.f57503g;
            int length = c4604m0Arr.length + i3;
            C4604m0[] c4604m0Arr2 = this.f57504h;
            if (length >= c4604m0Arr2.length) {
                this.f57504h = (C4604m0[]) Arrays.copyOf(c4604m0Arr2, Math.max(c4604m0Arr2.length * 2, i3 + c4604m0Arr.length));
            }
            for (C4604m0 c4604m0 : c4604m0Arr) {
                C4604m0[] c4604m0Arr3 = this.f57504h;
                int i4 = this.f57503g;
                this.f57503g = i4 + 1;
                c4604m0Arr3[i4] = c4604m0;
            }
            this.f57502f -= c4604m0Arr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.applovin.impl.InterfaceC4742n0
    /* JADX INFO: renamed from: b */
    public synchronized C4604m0 mo50193b() {
        C4604m0 c4604m0;
        try {
            this.f57502f++;
            int i3 = this.f57503g;
            if (i3 > 0) {
                C4604m0[] c4604m0Arr = this.f57504h;
                int i4 = i3 - 1;
                this.f57503g = i4;
                c4604m0 = (C4604m0) AbstractC4198b1.m46363a(c4604m0Arr[i4]);
                this.f57504h[this.f57503g] = null;
            } else {
                c4604m0 = new C4604m0(new byte[this.f57498b], 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c4604m0;
    }

    @Override // com.applovin.impl.InterfaceC4742n0
    /* JADX INFO: renamed from: c */
    public int mo50194c() {
        return this.f57498b;
    }

    /* JADX INFO: renamed from: d */
    public synchronized int m50810d() {
        return this.f57502f * this.f57498b;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m50811e() {
        if (this.f57497a) {
            m50809a(0);
        }
    }
}
