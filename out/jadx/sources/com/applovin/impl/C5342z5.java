package com.applovin.impl;

import java.util.ArrayDeque;

/* JADX INFO: renamed from: com.applovin.impl.z5 */
/* JADX INFO: loaded from: classes6.dex */
final class C5342z5 implements InterfaceC4786o7 {

    /* JADX INFO: renamed from: a */
    private final byte[] f60832a = new byte[8];

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f60833b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private final C5362zp f60834c = new C5362zp();

    /* JADX INFO: renamed from: d */
    private InterfaceC4749n7 f60835d;

    /* JADX INFO: renamed from: e */
    private int f60836e;

    /* JADX INFO: renamed from: f */
    private int f60837f;

    /* JADX INFO: renamed from: g */
    private long f60838g;

    /* JADX INFO: renamed from: com.applovin.impl.z5$b */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final int f60839a;

        /* JADX INFO: renamed from: b */
        private final long f60840b;

        private b(int i3, long j3) {
            this.f60839a = i3;
            this.f60840b = j3;
        }
    }

    /* JADX INFO: renamed from: a */
    private double m54375a(InterfaceC4538k8 interfaceC4538k8, int i3) {
        long jM54377b = m54377b(interfaceC4538k8, i3);
        return i3 == 4 ? Float.intBitsToFloat((int) jM54377b) : Double.longBitsToDouble(jM54377b);
    }

    /* JADX INFO: renamed from: b */
    private long m54376b(InterfaceC4538k8 interfaceC4538k8) {
        interfaceC4538k8.mo45807b();
        while (true) {
            interfaceC4538k8.mo45811c(this.f60832a, 0, 4);
            int iM54528a = C5362zp.m54528a(this.f60832a[0]);
            if (iM54528a != -1 && iM54528a <= 4) {
                int iM54529a = (int) C5362zp.m54529a(this.f60832a, iM54528a, false);
                if (this.f60835d.mo50219c(iM54529a)) {
                    interfaceC4538k8.mo45802a(iM54528a);
                    return iM54529a;
                }
            }
            interfaceC4538k8.mo45802a(1);
        }
    }

    /* JADX INFO: renamed from: b */
    private long m54377b(InterfaceC4538k8 interfaceC4538k8, int i3) {
        interfaceC4538k8.mo45813d(this.f60832a, 0, i3);
        long j3 = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            j3 = (j3 << 8) | ((long) (this.f60832a[i4] & 255));
        }
        return j3;
    }

    /* JADX INFO: renamed from: c */
    private static String m54378c(InterfaceC4538k8 interfaceC4538k8, int i3) {
        if (i3 == 0) {
            return "";
        }
        byte[] bArr = new byte[i3];
        interfaceC4538k8.mo45813d(bArr, 0, i3);
        while (i3 > 0 && bArr[i3 - 1] == 0) {
            i3--;
        }
        return new String(bArr, 0, i3);
    }

    @Override // com.applovin.impl.InterfaceC4786o7
    /* JADX INFO: renamed from: a */
    public void mo50377a(InterfaceC4749n7 interfaceC4749n7) {
        this.f60835d = interfaceC4749n7;
    }

    @Override // com.applovin.impl.InterfaceC4786o7
    /* JADX INFO: renamed from: a */
    public boolean mo50378a(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        AbstractC4198b1.m46368b(this.f60835d);
        while (true) {
            b bVar = (b) this.f60833b.peek();
            if (bVar != null && interfaceC4538k8.mo45814f() >= bVar.f60840b) {
                this.f60835d.mo50212a(((b) this.f60833b.pop()).f60839a);
                return true;
            }
            if (this.f60836e == 0) {
                long jM54531a = this.f60834c.m54531a(interfaceC4538k8, true, false, 4);
                if (jM54531a == -2) {
                    jM54531a = m54376b(interfaceC4538k8);
                }
                if (jM54531a == -1) {
                    return false;
                }
                this.f60837f = (int) jM54531a;
                this.f60836e = 1;
            }
            if (this.f60836e == 1) {
                this.f60838g = this.f60834c.m54531a(interfaceC4538k8, false, true, 8);
                this.f60836e = 2;
            }
            int iMo50218b = this.f60835d.mo50218b(this.f60837f);
            if (iMo50218b != 0) {
                if (iMo50218b == 1) {
                    long jMo45814f = interfaceC4538k8.mo45814f();
                    this.f60833b.push(new b(this.f60837f, this.f60838g + jMo45814f));
                    this.f60835d.mo50216a(this.f60837f, jMo45814f, this.f60838g);
                    this.f60836e = 0;
                    return true;
                }
                if (iMo50218b == 2) {
                    long j3 = this.f60838g;
                    if (j3 <= 8) {
                        this.f60835d.mo50215a(this.f60837f, m54377b(interfaceC4538k8, (int) j3));
                        this.f60836e = 0;
                        return true;
                    }
                    throw C4250ch.m46849a("Invalid integer size: " + this.f60838g, null);
                }
                if (iMo50218b == 3) {
                    long j4 = this.f60838g;
                    if (j4 <= 2147483647L) {
                        this.f60835d.mo50217a(this.f60837f, m54378c(interfaceC4538k8, (int) j4));
                        this.f60836e = 0;
                        return true;
                    }
                    throw C4250ch.m46849a("String element size: " + this.f60838g, null);
                }
                if (iMo50218b == 4) {
                    this.f60835d.mo50214a(this.f60837f, (int) this.f60838g, interfaceC4538k8);
                    this.f60836e = 0;
                    return true;
                }
                if (iMo50218b != 5) {
                    throw C4250ch.m46849a("Invalid element type " + iMo50218b, null);
                }
                long j5 = this.f60838g;
                if (j5 == 4 || j5 == 8) {
                    this.f60835d.mo50213a(this.f60837f, m54375a(interfaceC4538k8, (int) j5));
                    this.f60836e = 0;
                    return true;
                }
                throw C4250ch.m46849a("Invalid float size: " + this.f60838g, null);
            }
            interfaceC4538k8.mo45802a((int) this.f60838g);
            this.f60836e = 0;
        }
    }

    @Override // com.applovin.impl.InterfaceC4786o7
    public void reset() {
        this.f60836e = 0;
        this.f60833b.clear();
        this.f60834c.m54532b();
    }
}
