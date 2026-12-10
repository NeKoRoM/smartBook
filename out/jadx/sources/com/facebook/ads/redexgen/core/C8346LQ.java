package com.facebook.ads.redexgen.core;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.LQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8346LQ {
    public static byte[] A00;
    public static String[] A01 = {"fKOq3CLbRisV2HCvxbP8DswDC3h61WtS", "qQcG8iivYcbnleQXnFNfPBjKpUSTKwt1", "90Y8NMpYXvys60lz4Y4AY7bkcR6rkmkz", "C2raqoqRf1xXuaxgLg", "Co6wMAKL4SYYucOnnpwSDFFGSy", "pPL6tu27HuVGqH4ILm", "ywYYaeUt5bOEJr09A3", "jMc4mNTDFQmf2DaMzWYBnxz0IZlySjfz"};
    public static final String A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ascii.ESC, 57, 54, Ascii.DEL, 44, 120, 60, 61, 44, 61, 42, 53, 49, 54, 61, 120, 49, 62, 120, 57, 40, 40, 120, 49, 43, 120, Ascii.f52480CR, 54, 49, 44, 33, 118, 55, Ascii.f52480CR, 94, 43, Ascii.DLE, Ascii.ETB, 10, 7, 94, Ascii.f52492US, Ascii.f52490SO, Ascii.f52490SO, 68, 94, 88, 84, 86, Ascii.NAK, 93, 90, 88, 94, 89, 84, 84, 80, Ascii.NAK, 73, 94, 90, 88, 79, Ascii.NAK, 105, 94, 90, 88, 79, 122, 88, 79, 82, 77, 82, 79, 66, Ascii.DC2, Ascii.f52488RS, Ascii.f52483FS, 95, 4, Ascii.f52492US, Ascii.CAN, 5, 8, 66, Ascii.NAK, 95, 1, Ascii.f52484GS, Ascii.DLE, 8, Ascii.DC4, 3, 95, 36, Ascii.f52492US, Ascii.CAN, 5, 8, 33, Ascii.f52484GS, Ascii.DLE, 8, Ascii.DC4, 3, 48, Ascii.DC2, 5, Ascii.CAN, 7, Ascii.CAN, 5, 8};
    }

    static {
        A01();
        A02 = C8346LQ.class.getSimpleName();
    }

    public static boolean A02() {
        try {
            Class.forName(A00(46, 32, 44));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean A03() {
        try {
            Class.forName(A00(78, 38, 102));
            if (A01[2].charAt(21) != '7') {
                throw new RuntimeException();
            }
            A01[2] = "fqSGPLRwldKX66WDmKKlg7YQ1V3cstss";
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean A04(int i3, int i4) {
        return i3 >= 640 && i4 >= 640;
    }

    public static boolean A05(C75317j c75317j) {
        boolean z2 = false;
        try {
            PackageManager packageManager = c75317j.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            boolean isUnity = true;
            ActivityInfo[] activityInfoArr = packageManager.getPackageInfo(c75317j.getPackageName(), 1).activities;
            if (activityInfoArr != null) {
                for (ActivityInfo activityInfo : activityInfoArr) {
                    boolean activityDeclared = A00(78, 38, 102).equals(activityInfo.name);
                    if (activityDeclared) {
                        z2 = true;
                        break;
                    }
                }
            }
            if (!z2) {
                boolean activityDeclared2 = A03();
                if (!activityDeclared2) {
                    isUnity = false;
                }
            }
            boolean activityDeclared3 = c75317j.A04().A9O();
            if (activityDeclared3) {
                String str = A00(32, 14, 105) + isUnity;
            }
            return isUnity;
        } catch (Throwable th) {
            if (c75317j.A04().A9O()) {
                Log.e(A02, A00(0, 32, 79), th);
            }
            return false;
        }
    }
}
