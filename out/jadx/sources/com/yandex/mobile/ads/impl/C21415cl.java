package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cl */
/* JADX INFO: loaded from: classes10.dex */
public final class C21415cl {

    /* JADX INFO: renamed from: a */
    private final C22376rk f151052a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC22134nk f151053b;

    /* JADX INFO: renamed from: c */
    private final C21884jt f151054c;

    /* JADX INFO: renamed from: d */
    private final String f151055d;

    /* JADX INFO: renamed from: e */
    private final byte[] f151056e = new byte[131072];

    /* JADX INFO: renamed from: f */
    @Nullable
    private final a f151057f;

    /* JADX INFO: renamed from: g */
    private long f151058g;

    /* JADX INFO: renamed from: h */
    private long f151059h;

    /* JADX INFO: renamed from: i */
    private long f151060i;

    /* JADX INFO: renamed from: j */
    private volatile boolean f151061j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cl$a */
    /* JADX INFO: loaded from: classes11.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116337a(long j3, long j4, long j5);
    }

    public C21415cl(C22376rk c22376rk, C21884jt c21884jt, @Nullable a aVar) {
        this.f151052a = c22376rk;
        this.f151053b = c22376rk.m140355f();
        this.f151054c = c21884jt;
        this.f151057f = aVar;
        this.f151055d = c22376rk.m140356g().mo141805a(c21884jt);
        this.f151058g = c21884jt.f154285f;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x016e  */
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m134963a() throws IOException {
        long jMo135066a;
        long j3;
        if (this.f151061j) {
            throw new InterruptedIOException();
        }
        InterfaceC22134nk interfaceC22134nk = this.f151053b;
        String str = this.f151055d;
        C21884jt c21884jt = this.f151054c;
        this.f151060i = interfaceC22134nk.mo139178b(str, c21884jt.f154285f, c21884jt.f154286g);
        C21884jt c21884jt2 = this.f151054c;
        long j4 = c21884jt2.f154286g;
        long j5 = -1;
        if (j4 != -1) {
            this.f151059h = c21884jt2.f154285f + j4;
        } else {
            long jM142877b = this.f151053b.mo139179b(this.f151055d).m142877b();
            if (jM142877b == -1) {
                jM142877b = -1;
            }
            this.f151059h = jM142877b;
        }
        a aVar = this.f151057f;
        if (aVar != null) {
            long j6 = this.f151059h;
            aVar.mo116337a(j6 == -1 ? -1L : j6 - this.f151054c.f154285f, this.f151060i, 0L);
        }
        while (true) {
            long j7 = this.f151059h;
            if (j7 != j5 && this.f151058g >= j7) {
                return;
            }
            if (this.f151061j) {
                throw new InterruptedIOException();
            }
            long j8 = this.f151059h;
            long jMo139182d = this.f151053b.mo139182d(this.f151055d, this.f151058g, j8 == j5 ? Long.MAX_VALUE : j8 - this.f151058g);
            if (jMo139182d > 0) {
                this.f151058g += jMo139182d;
            } else {
                long j9 = -jMo139182d;
                if (j9 == Long.MAX_VALUE) {
                    j9 = j5;
                }
                long j10 = this.f151058g;
                boolean z2 = true;
                int i3 = 0;
                boolean z3 = j10 + j9 == this.f151059h || j9 == j5;
                if (j9 != j5) {
                    try {
                        jMo135066a = this.f151052a.mo135066a(this.f151054c.m137833a().m137843b(j10).m137836a(j9).m137841a());
                    } catch (IOException unused) {
                        C21750ht.m137090a(this.f151052a);
                        jMo135066a = j5;
                        z2 = false;
                    }
                } else {
                    jMo135066a = j5;
                    z2 = false;
                }
                if (!z2) {
                    if (this.f151061j) {
                        throw new InterruptedIOException();
                    }
                    try {
                        jMo135066a = this.f151052a.mo135066a(this.f151054c.m137833a().m137843b(j10).m137836a(j5).m137841a());
                    } catch (IOException e3) {
                        C21750ht.m137090a(this.f151052a);
                        throw e3;
                    }
                }
                if (z3 && jMo135066a != j5) {
                    long j11 = jMo135066a + j10;
                    try {
                        if (this.f151059h != j11) {
                            this.f151059h = j11;
                            a aVar2 = this.f151057f;
                            if (aVar2 != null) {
                                aVar2.mo116337a(j11 == j5 ? j5 : j11 - this.f151054c.f154285f, this.f151060i, 0L);
                            }
                        }
                    } catch (IOException e4) {
                        C21750ht.m137090a(this.f151052a);
                        throw e4;
                    }
                }
                int i4 = 0;
                int i5 = 0;
                while (i4 != -1) {
                    if (this.f151061j) {
                        throw new InterruptedIOException();
                    }
                    C22376rk c22376rk = this.f151052a;
                    byte[] bArr = this.f151056e;
                    i4 = c22376rk.read(bArr, i3, bArr.length);
                    if (i4 != -1) {
                        long j12 = i4;
                        long j13 = this.f151060i + j12;
                        this.f151060i = j13;
                        a aVar3 = this.f151057f;
                        if (aVar3 != null) {
                            long j14 = this.f151059h;
                            if (j14 != j5) {
                                j5 = j14 - this.f151054c.f154285f;
                            }
                            aVar3.mo116337a(j5, j13, j12);
                        }
                        i5 += i4;
                        j5 = -1;
                        i3 = 0;
                    }
                }
                if (z3) {
                    long j15 = ((long) i5) + j10;
                    if (this.f151059h == j15) {
                        j3 = -1;
                    } else {
                        this.f151059h = j15;
                        a aVar4 = this.f151057f;
                        if (aVar4 != null) {
                            j3 = -1;
                            aVar4.mo116337a(j15 == -1 ? -1L : j15 - this.f151054c.f154285f, this.f151060i, 0L);
                        } else {
                            j3 = -1;
                        }
                    }
                } else {
                    j3 = -1;
                }
                this.f151052a.close();
                this.f151058g = j10 + ((long) i5);
                j5 = j3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m134964b() {
        this.f151061j = true;
    }
}
