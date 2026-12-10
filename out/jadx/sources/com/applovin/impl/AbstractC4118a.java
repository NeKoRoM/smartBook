package com.applovin.impl;

import com.google.android.gms.safetynet.SafetyNetStatusCodes;

/* JADX INFO: renamed from: com.applovin.impl.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4118a {

    /* JADX INFO: renamed from: a */
    private static final int[] f52791a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b */
    private static final int[] f52792b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: com.applovin.impl.a$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f52793a;

        /* JADX INFO: renamed from: b */
        public final int f52794b;

        /* JADX INFO: renamed from: c */
        public final String f52795c;

        private b(int i3, int i4, String str) {
            this.f52793a = i3;
            this.f52794b = i4;
            this.f52795c = str;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m45716a(C5353zg c5353zg) {
        int iM54469a = c5353zg.m54469a(5);
        return iM54469a == 31 ? c5353zg.m54469a(6) + 32 : iM54469a;
    }

    /* JADX INFO: renamed from: a */
    public static b m45717a(C5353zg c5353zg, boolean z2) throws C4250ch {
        int iM45716a = m45716a(c5353zg);
        int iM45721b = m45721b(c5353zg);
        int iM54469a = c5353zg.m54469a(4);
        String str = "mp4a.40." + iM45716a;
        if (iM45716a == 5 || iM45716a == 29) {
            iM45721b = m45721b(c5353zg);
            iM45716a = m45716a(c5353zg);
            if (iM45716a == 22) {
                iM54469a = c5353zg.m54469a(4);
            }
        }
        if (z2) {
            if (iM45716a != 6 && iM45716a != 7 && iM45716a != 17 && iM45716a != 1 && iM45716a != 2 && iM45716a != 3 && iM45716a != 4) {
                switch (iM45716a) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw C4250ch.m46848a("Unsupported audio object type: " + iM45716a);
                }
            }
            m45719a(c5353zg, iM45716a, iM54469a);
            switch (iM45716a) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM54469a2 = c5353zg.m54469a(2);
                    if (iM54469a2 == 2 || iM54469a2 == 3) {
                        throw C4250ch.m46848a("Unsupported epConfig: " + iM54469a2);
                    }
                    break;
            }
        }
        int i3 = f52792b[iM54469a];
        if (i3 != -1) {
            return new b(iM45721b, i3, str);
        }
        throw C4250ch.m46849a(null, null);
    }

    /* JADX INFO: renamed from: a */
    public static b m45718a(byte[] bArr) {
        return m45717a(new C5353zg(bArr), false);
    }

    /* JADX INFO: renamed from: a */
    private static void m45719a(C5353zg c5353zg, int i3, int i4) {
        if (c5353zg.m54485f()) {
            AbstractC4791oc.m50452d("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (c5353zg.m54485f()) {
            c5353zg.m54482d(14);
        }
        boolean zM54485f = c5353zg.m54485f();
        if (i4 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i3 == 6 || i3 == 20) {
            c5353zg.m54482d(3);
        }
        if (zM54485f) {
            if (i3 == 22) {
                c5353zg.m54482d(16);
            }
            if (i3 == 17 || i3 == 19 || i3 == 20 || i3 == 23) {
                c5353zg.m54482d(3);
            }
            c5353zg.m54482d(1);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m45720a(int i3, int i4, int i5) {
        return new byte[]{(byte) (((i3 << 3) & 248) | ((i4 >> 1) & 7)), (byte) (((i4 << 7) & 128) | ((i5 << 3) & 120))};
    }

    /* JADX INFO: renamed from: b */
    private static int m45721b(C5353zg c5353zg) throws C4250ch {
        int iM54469a = c5353zg.m54469a(4);
        if (iM54469a == 15) {
            return c5353zg.m54469a(24);
        }
        if (iM54469a < 13) {
            return f52791a[iM54469a];
        }
        throw C4250ch.m46849a(null, null);
    }
}
