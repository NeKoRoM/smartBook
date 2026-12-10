package com.yandex.mobile.ads.impl;

import com.google.android.gms.safetynet.SafetyNetStatusCodes;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e */
/* JADX INFO: loaded from: classes11.dex */
public final class C21512e {

    /* JADX INFO: renamed from: a */
    private static final int[] f151767a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b */
    private static final int[] f151768b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f151769a;

        /* JADX INFO: renamed from: b */
        public final int f151770b;

        /* JADX INFO: renamed from: c */
        public final String f151771c;

        private a(int i3, int i4, String str) {
            this.f151769a = i3;
            this.f151770b = i4;
            this.f151771c = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m135620a(ba1 ba1Var, boolean z2) throws ga1 {
        int iM134269b;
        int iM134269b2;
        int iM134269b3 = ba1Var.m134269b(5);
        if (iM134269b3 == 31) {
            iM134269b3 = ba1Var.m134269b(6) + 32;
        }
        int iM134269b4 = ba1Var.m134269b(4);
        if (iM134269b4 == 15) {
            iM134269b = ba1Var.m134269b(24);
        } else {
            if (iM134269b4 >= 13) {
                throw ga1.m136630a((String) null, (Exception) null);
            }
            iM134269b = f151767a[iM134269b4];
        }
        int iM134269b5 = ba1Var.m134269b(4);
        String strM141386a = C22550uc.m141386a("mp4a.40.", iM134269b3);
        if (iM134269b3 == 5 || iM134269b3 == 29) {
            int iM134269b6 = ba1Var.m134269b(4);
            if (iM134269b6 == 15) {
                iM134269b2 = ba1Var.m134269b(24);
            } else {
                if (iM134269b6 >= 13) {
                    throw ga1.m136630a((String) null, (Exception) null);
                }
                iM134269b2 = f151767a[iM134269b6];
            }
            iM134269b = iM134269b2;
            int iM134269b7 = ba1Var.m134269b(5);
            if (iM134269b7 == 31) {
                iM134269b7 = ba1Var.m134269b(6) + 32;
            }
            iM134269b3 = iM134269b7;
            if (iM134269b3 == 22) {
                iM134269b5 = ba1Var.m134269b(4);
            }
        }
        if (z2) {
            if (iM134269b3 != 6 && iM134269b3 != 7 && iM134269b3 != 17 && iM134269b3 != 1 && iM134269b3 != 2 && iM134269b3 != 3 && iM134269b3 != 4) {
                switch (iM134269b3) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ga1.m136629a("Unsupported audio object type: " + iM134269b3);
                }
            }
            if (ba1Var.m134277f()) {
                oo0.m139506d("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (ba1Var.m134277f()) {
                ba1Var.m134274d(14);
            }
            boolean zM134277f = ba1Var.m134277f();
            if (iM134269b5 == 0) {
                throw new UnsupportedOperationException();
            }
            if (iM134269b3 == 6 || iM134269b3 == 20) {
                ba1Var.m134274d(3);
            }
            if (zM134277f) {
                if (iM134269b3 == 22) {
                    ba1Var.m134274d(16);
                }
                if (iM134269b3 == 17 || iM134269b3 == 19 || iM134269b3 == 20 || iM134269b3 == 23) {
                    ba1Var.m134274d(3);
                }
                ba1Var.m134274d(1);
            }
            switch (iM134269b3) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM134269b8 = ba1Var.m134269b(2);
                    if (iM134269b8 == 2 || iM134269b8 == 3) {
                        throw ga1.m136629a("Unsupported epConfig: " + iM134269b8);
                    }
                    break;
            }
        }
        int i3 = f151768b[iM134269b5];
        if (i3 != -1) {
            return new a(iM134269b, i3, strM141386a);
        }
        throw ga1.m136630a((String) null, (Exception) null);
    }
}
