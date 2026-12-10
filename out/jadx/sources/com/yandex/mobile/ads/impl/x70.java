package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;

/* JADX INFO: loaded from: classes2.dex */
public final class x70 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.x70$a */
    public static final class C22734a {

        /* JADX INFO: renamed from: a */
        public long f160790a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m142673a(ca1 ca1Var, b80 b80Var, int i3, C22734a c22734a) {
        int i4;
        int i5;
        int i6;
        int iM134782t;
        int iM134763d = ca1Var.m134763d();
        long jM134784v = ca1Var.m134784v();
        long j3 = jM134784v >>> 16;
        if (j3 != i3) {
            return false;
        }
        boolean z2 = (j3 & 1) == 1;
        int i7 = (int) ((jM134784v >> 12) & 15);
        int i8 = (int) ((jM134784v >> 8) & 15);
        int i9 = (int) ((jM134784v >> 4) & 15);
        int i10 = (int) ((jM134784v >> 1) & 7);
        boolean z3 = (jM134784v & 1) == 1;
        if (i9 <= 7) {
            if (i9 != b80Var.f150240g - 1) {
                return false;
            }
        } else if (i9 > 10 || b80Var.f150240g != 2) {
            return false;
        }
        if (!(i10 == 0 || i10 == b80Var.f150242i) || z3) {
            return false;
        }
        try {
            long jM134752A = ca1Var.m134752A();
            if (!z2) {
                jM134752A *= (long) b80Var.f150235b;
            }
            c22734a.f160790a = jM134752A;
            switch (i7) {
                case 1:
                    i4 = PsExtractor.AUDIO_STREAM;
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    i5 = i7 - 2;
                    i6 = 576;
                    i4 = i6 << i5;
                    break;
                case 6:
                    iM134782t = ca1Var.m134782t();
                    i4 = iM134782t + 1;
                    break;
                case 7:
                    iM134782t = ca1Var.m134788z();
                    i4 = iM134782t + 1;
                    break;
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    i5 = i7 - 8;
                    i6 = 256;
                    i4 = i6 << i5;
                    break;
                default:
                    i4 = -1;
                    break;
            }
            if (i4 == -1 || i4 > b80Var.f150235b) {
                return false;
            }
            int i11 = b80Var.f150238e;
            if (i8 != 0) {
                if (i8 <= 11) {
                    if (i8 != b80Var.f150239f) {
                        return false;
                    }
                } else if (i8 == 12) {
                    if (ca1Var.m134782t() * 1000 != i11) {
                        return false;
                    }
                } else {
                    if (i8 > 14) {
                        return false;
                    }
                    int iM134788z = ca1Var.m134788z();
                    if (i8 == 14) {
                        iM134788z *= 10;
                    }
                    if (iM134788z != i11) {
                        return false;
                    }
                }
            }
            return ca1Var.m134782t() == u12.m141277a(iM134763d, ca1Var.m134763d() - 1, ca1Var.m134762c());
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
