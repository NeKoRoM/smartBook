package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.hi */
/* JADX INFO: loaded from: classes9.dex */
final class C4438hi {

    /* JADX INFO: renamed from: c */
    private boolean f54958c;

    /* JADX INFO: renamed from: d */
    private boolean f54959d;

    /* JADX INFO: renamed from: e */
    private boolean f54960e;

    /* JADX INFO: renamed from: a */
    private final C4444ho f54956a = new C4444ho(0);

    /* JADX INFO: renamed from: f */
    private long f54961f = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: g */
    private long f54962g = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: h */
    private long f54963h = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: b */
    private final C4177ah f54957b = new C4177ah();

    C4438hi() {
    }

    /* JADX INFO: renamed from: a */
    private int m48552a(InterfaceC4538k8 interfaceC4538k8) {
        this.f54957b.m46081a(AbstractC5288xp.f60492f);
        this.f54958c = true;
        interfaceC4538k8.mo45807b();
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private int m48553a(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    private long m48554a(C4177ah c4177ah) {
        int iM46090e = c4177ah.m46090e();
        for (int iM46088d = c4177ah.m46088d(); iM46088d < iM46090e - 3; iM46088d++) {
            if (m48553a(c4177ah.m46087c(), iM46088d) == 442) {
                c4177ah.m46093f(iM46088d + 4);
                long jM48560c = m48560c(c4177ah);
                if (jM48560c != C16907C.TIME_UNSET) {
                    return jM48560c;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m48555a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* JADX INFO: renamed from: b */
    private int m48556b(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        int iMin = (int) Math.min(20000L, interfaceC4538k8.mo45801a());
        long j3 = 0;
        if (interfaceC4538k8.mo45814f() != j3) {
            c5132th.f59257a = j3;
            return 1;
        }
        this.f54957b.m46089d(iMin);
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45811c(this.f54957b.m46087c(), 0, iMin);
        this.f54961f = m48554a(this.f54957b);
        this.f54959d = true;
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private long m48557b(C4177ah c4177ah) {
        int iM46088d = c4177ah.m46088d();
        for (int iM46090e = c4177ah.m46090e() - 4; iM46090e >= iM46088d; iM46090e--) {
            if (m48553a(c4177ah.m46087c(), iM46090e) == 442) {
                c4177ah.m46093f(iM46090e + 4);
                long jM48560c = m48560c(c4177ah);
                if (jM48560c != C16907C.TIME_UNSET) {
                    return jM48560c;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: b */
    private static long m48558b(byte[] bArr) {
        long j3 = bArr[0];
        long j4 = ((j3 & 3) << 28) | (((56 & j3) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20);
        long j5 = bArr[2];
        return j4 | (((j5 & 248) >> 3) << 15) | ((j5 & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    /* JADX INFO: renamed from: c */
    private int m48559c(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        long jMo45801a = interfaceC4538k8.mo45801a();
        int iMin = (int) Math.min(20000L, jMo45801a);
        long j3 = jMo45801a - ((long) iMin);
        if (interfaceC4538k8.mo45814f() != j3) {
            c5132th.f59257a = j3;
            return 1;
        }
        this.f54957b.m46089d(iMin);
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45811c(this.f54957b.m46087c(), 0, iMin);
        this.f54962g = m48557b(this.f54957b);
        this.f54960e = true;
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static long m48560c(C4177ah c4177ah) {
        int iM46088d = c4177ah.m46088d();
        if (c4177ah.m46076a() < 9) {
            return C16907C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        c4177ah.m46083a(bArr, 0, 9);
        c4177ah.m46093f(iM46088d);
        return !m48555a(bArr) ? C16907C.TIME_UNSET : m48558b(bArr);
    }

    /* JADX INFO: renamed from: a */
    public int m48561a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        if (!this.f54960e) {
            return m48559c(interfaceC4538k8, c5132th);
        }
        if (this.f54962g == C16907C.TIME_UNSET) {
            return m48552a(interfaceC4538k8);
        }
        if (!this.f54959d) {
            return m48556b(interfaceC4538k8, c5132th);
        }
        long j3 = this.f54961f;
        if (j3 == C16907C.TIME_UNSET) {
            return m48552a(interfaceC4538k8);
        }
        long jM48597b = this.f54956a.m48597b(this.f54962g) - this.f54956a.m48597b(j3);
        this.f54963h = jM48597b;
        if (jM48597b < 0) {
            AbstractC4791oc.m50452d("PsDurationReader", "Invalid duration: " + this.f54963h + ". Using TIME_UNSET instead.");
            this.f54963h = C16907C.TIME_UNSET;
        }
        return m48552a(interfaceC4538k8);
    }

    /* JADX INFO: renamed from: a */
    public long m48562a() {
        return this.f54963h;
    }

    /* JADX INFO: renamed from: b */
    public C4444ho m48563b() {
        return this.f54956a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m48564c() {
        return this.f54958c;
    }
}
