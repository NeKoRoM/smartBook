package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nw */
/* JADX INFO: loaded from: classes6.dex */
public final class C22148nw implements InterfaceC22307qb {

    /* JADX INFO: renamed from: a */
    private final boolean f156037a;

    /* JADX INFO: renamed from: b */
    private final int f156038b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final byte[] f156039c;

    /* JADX INFO: renamed from: d */
    private int f156040d;

    /* JADX INFO: renamed from: e */
    private int f156041e;

    /* JADX INFO: renamed from: f */
    private int f156042f;

    /* JADX INFO: renamed from: g */
    private C22236pb[] f156043g;

    public C22148nw() {
        this(0);
    }

    public C22148nw(int i3) {
        this.f156037a = true;
        this.f156038b = 65536;
        this.f156042f = 0;
        this.f156043g = new C22236pb[100];
        this.f156039c = null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C22236pb m139245a() {
        C22236pb c22236pb;
        try {
            int i3 = this.f156041e + 1;
            this.f156041e = i3;
            int i4 = this.f156042f;
            if (i4 > 0) {
                C22236pb[] c22236pbArr = this.f156043g;
                int i5 = i4 - 1;
                this.f156042f = i5;
                c22236pb = c22236pbArr[i5];
                c22236pb.getClass();
                this.f156043g[this.f156042f] = null;
            } else {
                C22236pb c22236pb2 = new C22236pb(0, new byte[this.f156038b]);
                C22236pb[] c22236pbArr2 = this.f156043g;
                if (i3 > c22236pbArr2.length) {
                    this.f156043g = (C22236pb[]) Arrays.copyOf(c22236pbArr2, c22236pbArr2.length * 2);
                }
                c22236pb = c22236pb2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c22236pb;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m139246a(int i3) {
        boolean z2 = i3 < this.f156040d;
        this.f156040d = i3;
        if (z2) {
            m139252e();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m139247a(C22236pb c22236pb) {
        C22236pb[] c22236pbArr = this.f156043g;
        int i3 = this.f156042f;
        this.f156042f = i3 + 1;
        c22236pbArr[i3] = c22236pb;
        this.f156041e--;
        notifyAll();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m139248a(@Nullable InterfaceC22307qb.a aVar) {
        while (aVar != null) {
            try {
                C22236pb[] c22236pbArr = this.f156043g;
                int i3 = this.f156042f;
                this.f156042f = i3 + 1;
                c22236pbArr[i3] = aVar.mo140017a();
                this.f156041e--;
                aVar = aVar.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    /* JADX INFO: renamed from: b */
    public final int m139249b() {
        return this.f156038b;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized int m139250c() {
        return this.f156041e * this.f156038b;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m139251d() {
        if (this.f156037a) {
            m139246a(0);
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m139252e() {
        try {
            int i3 = this.f156040d;
            int i4 = this.f156038b;
            int i5 = u12.f159069a;
            int i6 = (((i3 + i4) - 1) / i4) - this.f156041e;
            int i7 = 0;
            int iMax = Math.max(0, i6);
            int i8 = this.f156042f;
            if (iMax >= i8) {
                return;
            }
            if (this.f156039c != null) {
                int i9 = i8 - 1;
                while (i7 <= i9) {
                    C22236pb c22236pb = this.f156043g[i7];
                    c22236pb.getClass();
                    if (c22236pb.f156658a == this.f156039c) {
                        i7++;
                    } else {
                        C22236pb c22236pb2 = this.f156043g[i9];
                        c22236pb2.getClass();
                        if (c22236pb2.f156658a != this.f156039c) {
                            i9--;
                        } else {
                            C22236pb[] c22236pbArr = this.f156043g;
                            c22236pbArr[i7] = c22236pb2;
                            c22236pbArr[i9] = c22236pb;
                            i9--;
                            i7++;
                        }
                    }
                }
                iMax = Math.max(iMax, i7);
                if (iMax >= this.f156042f) {
                    return;
                }
            }
            Arrays.fill(this.f156043g, iMax, this.f156042f, (Object) null);
            this.f156042f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }
}
