package com.facebook.ads.redexgen.core;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.LevelPlayAdError;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.L2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8322L2 {
    public static byte[] A00;
    public static String[] A01 = {"T4dPy6oALRnRtXie0LYtNa7PXoaz5xNV", "GuB", "", "N5ZcwGbFLOfjQt8i7LOYdNhhAY9bfZ8J", "XGEF2r9HzP4eyBZiq0puzcaX55o", "r68Pu4BAqG0jUrZ19Ek7iVXcY822rh1q", "w97ZnD7u", "Y1Vl"};

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A00 = new byte[]{77, 66, 83, 74, 78, 56, 77, 83, 95, 73, 79, 89, 94, 73, 83, 88, 67, 71, 73, 66, 84, 91, 74, 82, 69, 70, 74, 84, 81, 74, 86, 90, 91, 65, 80, 91, 65, 85, 87, 90, 90, 83, 68, 73, 82, 89, 91, 87, 95, 88, 88, 122, 117, 60, 111, 59, 104, 111, 122, 105, 111, 59, 90, 110, Ascii.DEL, 114, 126, 117, 120, 126, 85, 126, 111, 108, 116, 105, 112, 90, 120, 111, 114, 109, 114, 111, 98, 53, 59, 86, 122, 112, 126, 59, 104, 110, 105, 126, 59, 111, 115, 122, 111, 59, 114, 111, 60, 104, 59, 114, 117, 59, 98, 116, 110, 105, 59, 90, 117, Ascii.DEL, 105, 116, 114, Ascii.DEL, 86, 122, 117, 114, 125, 126, 104, 111, 53, 99, 118, 119, 59, 125, 114, 119, 126, 53, Ascii.f52483FS, 1, Ascii.f52480CR, Ascii.f52493VT, Ascii.CAN, 6, Ascii.f52482FF, Ascii.f52493VT, Ascii.NAK, Ascii.NAK, 17, Ascii.DC2, 38, 55, 58, 54, 61, 48, 54, Ascii.f52484GS, 54, 39, 36, 60, 33, 56, Ascii.SUB, 104, 64, 79, 126, 64, 66, 85, 72, 87, 72, 85, 88, 41, 38, 44, 58, 39, 33, 44, 36, 43, 33, 55, 42, 44, 33, 107, 44, 43, 49, 32, 43, 49, 107, 36, 38, 49, 44, 42, 43, 107, 19, Ascii.f52482FF, 0, Ascii.DC2, 58, 53, Utf8.REPLACEMENT_BYTE, 41, 52, 50, Utf8.REPLACEMENT_BYTE, 117, 50, 53, 47, 62, 53, 47, 117, 56, 58, 47, 62, 60, 52, 41, 34, 117, Ascii.f52481EM, 9, Ascii.DC4, Ascii.f52482FF, 8, Ascii.SUB, Ascii.f52481EM, Ascii.ETB, Ascii.f52488RS, 112, 125, 125, 126, 70, 86, 75, 83, 87, 65, 86, 113, 118, 104, 50, 48, 61, 61, 52, 35, Ascii.CAN, 53, Ascii.DC4, Ascii.SYN, Ascii.ESC, Ascii.ESC, Ascii.DC2, 5, 35, Ascii.f52490SO, 7, Ascii.DC2, 54, 57, 60, 48, 59, 33, 1, 58, 62, 48, 59, 113, 125, Ascii.DEL, 60, 115, 124, 118, 96, 125, 123, 118, 60, 112, 96, 125, 101, 97, 119, 96, 60, 115, 98, 98, 126, 123, 113, 115, 102, 123, 125, 124, 77, 123, 118, Ascii.f52489SI, 3, 1, 66, Ascii.f52480CR, 2, 8, Ascii.f52488RS, 3, 5, 8, 66, Ascii.SUB, 9, 2, 8, 5, 2, Ascii.f52493VT, 103, 107, 105, 42, 98, 101, 103, 97, 102, 107, 107, 111, 42, 99, 107, 107, 99, 104, 97, 116, 104, 101, 125, 119, 112, 107, 118, 97, 101, 106, 42, 67, 107, 107, 99, 104, 97, 84, 104, 101, 125, 87, 112, 107, 118, 97, 69, 74, 75, 114, 97, 118, 104, 101, 125, 65, 124, 112, 97, 118, 106, 101, 104, 69, 103, 112, 109, 114, 109, 112, 125, 109, 97, 99, 32, 104, 111, 109, 107, 108, 97, 97, 101, 32, 101, 111, 122, 111, 96, 111, 66, 78, 79, 71, 72, 70, 126, 82, 84, 81, 81, 78, 83, 85, 82, 108, 84, 77, 85, 72, 118, 72, 79, 69, 78, 86, 3, Ascii.f52489SI, Ascii.f52490SO, 6, 9, 7, Utf8.REPLACEMENT_BYTE, 19, Ascii.NAK, Ascii.DLE, Ascii.DLE, Ascii.f52489SI, Ascii.DC2, Ascii.DC4, 19, 51, Ascii.DLE, Ascii.f52482FF, 9, Ascii.DC4, 51, 3, Ascii.DC2, 5, 5, Ascii.f52490SO, 45, Ascii.NAK, Ascii.f52482FF, Ascii.DC4, 9, 55, 9, Ascii.f52490SO, 4, Ascii.f52489SI, Ascii.ETB, 5, Ascii.DC4, 3, 7, Ascii.DC2, 3, 57, 8, 3, 17, 57, Ascii.DC2, 7, 4, 75, 79, 4, Ascii.f52493VT, Ascii.f52490SO, Ascii.SYN, 7, Ascii.DLE, 7, 6, 61, 1, Ascii.f52490SO, Ascii.f52493VT, 1, 9, 61, 6, 7, Ascii.f52490SO, 3, Ascii.ESC, 61, Ascii.f52489SI, 17, 39, 46, 33, 43, 35, 42, 61, Ascii.ESC, 38, 34, 42, Ascii.ETB, Ascii.f52493VT, Ascii.f52493VT, Ascii.f52489SI, 36, 56, 56, 60, 118, 99, 99, 60, 32, 45, 53, 98, 43, 35, 35, 43, 32, 41, 98, 47, 35, 33, 99, Utf8.REPLACEMENT_BYTE, 56, 35, 62, 41, 99, 45, 60, 60, Utf8.REPLACEMENT_BYTE, 99, 38, 58, 58, 62, 61, 83, 94, Ascii.CAN, Ascii.f52492US, 2, 5, Ascii.DLE, Ascii.f52492US, 5, 46, Ascii.SYN, Ascii.DLE, Ascii.f52483FS, Ascii.DC4, 2, 64, 90, 118, 74, 72, 74, 118, 79, 64, 69, 93, 76, 91, 118, 74, 69, 64, 74, 66, 90, 118, 70, 71, 118, 74, 93, 72, 61, 39, Ascii.f52493VT, 55, 38, 49, 53, 32, 61, 34, 49, Ascii.f52493VT, 53, 39, Ascii.f52493VT, 55, 32, 53, Ascii.f52493VT, 34, 102, 9, 5, Ascii.SYN, Ascii.f52489SI, 1, Ascii.DLE, 104, 113, 98, 117, 107, 102, 126, 74, 86, 91, 67, Ascii.DC4, 93, 85, 85, 93, 86, 95, Ascii.DC4, 89, 85, 87, 59, 44, 58, 32, 51, 44, 4, 38, 45, 44, 50, 41, 46, 54, 50, 34, Ascii.f52490SO, 35, 32, Utf8.REPLACEMENT_BYTE, 51, 33, 2, 47, 38, 51};
    }

    static {
        A08();
    }

    private int A00(C9237Zs c9237Zs) {
        PackageInfo packageInfo;
        try {
            PackageManager packageManager = c9237Zs.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(A06(TTAdConstant.IMAGE_URL_CODE, 19, 65), 0)) != null && !TextUtils.isEmpty(packageInfo.versionName)) {
                return Integer.parseInt(packageInfo.versionName.split(A06(166, 2, 9), 2)[0]);
            }
            return -1;
        } catch (PackageManager.NameNotFoundException | NumberFormatException unused) {
            return -1;
        }
    }

    public static Intent A01(Uri uri) {
        Intent intent = new Intent(A06(186, 26, 10), uri);
        intent.setComponent(null);
        if (Build.VERSION.SDK_INT >= 15) {
            intent.setSelector(null);
        }
        return intent;
    }

    public static Intent A02(C9237Zs c9237Zs, Uri uri) {
        Intent intentA01 = A01(uri);
        intentA01.addCategory(A06(212, 33, 20));
        intentA01.addFlags(DriveFile.MODE_READ_ONLY);
        intentA01.putExtra(A06(288, 34, 93), c9237Zs.getPackageName());
        intentA01.putExtra(A06(494, 14, 41), false);
        if (C8187Im.A1u(c9237Zs)) {
            if (A06(IronSourceError.ERROR_CODE_INIT_FAILED, 2, 98).equals(uri.getScheme())) {
                intentA01.setPackage(A06(TTAdConstant.IMAGE_URL_CODE, 19, 65));
            }
        }
        return intentA01;
    }

    public static Intent A03(C9237Zs c9237Zs, Uri uri) {
        Intent intentA01 = A01(uri);
        intentA01.setPackage(A06(322, 19, 35));
        intentA01.putExtra(A06(259, 8, 30), c9237Zs.getPackageName());
        intentA01.putExtra(A06(656, 7, 72), true);
        return intentA01;
    }

    private final EnumC71120g A04(C9237Zs c9237Zs, Uri uri, String str, Map<String, String> map) throws C8310Ko {
        boolean zA05 = AbstractC8188In.A05(c9237Zs);
        boolean isInAppBrowserEnabled = A0E(uri);
        if (isInAppBrowserEnabled && zA05) {
            A0B(c9237Zs, uri, str, map);
            EnumC71120g enumC71120g = EnumC71120g.A08;
            if (A01[7].length() == 30) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[2] = "";
            strArr[1] = "Q7p";
            return enumC71120g;
        }
        c9237Zs.A0E().A94(zA05);
        A09(c9237Zs, uri);
        return EnumC71120g.A07;
    }

    public static EnumC71120g A05(C8322L2 c8322l2, C9237Zs c9237Zs, Uri uri, String str, Map<String, String> extraData) throws C8310Ko {
        boolean z2 = A0E(uri) && A06(663, 15, 117).equals(uri.getHost());
        boolean isGooglePlayWebLink = A06(650, 6, 43).equals(uri.getScheme());
        if (!isGooglePlayWebLink && !z2) {
            return c8322l2.A04(c9237Zs, uri, str, extraData);
        }
        try {
            c8322l2.A0A(c9237Zs, uri, str);
            return EnumC71120g.A03;
        } catch (C8320L0 unused) {
            return c8322l2.A04(c9237Zs, uri, str, extraData);
        }
    }

    private String A07(String str) {
        return Base64.encodeToString(str.getBytes(), 0);
    }

    private void A09(C9237Zs c9237Zs, Uri uri) throws C8310Ko {
        C8312Kq.A0C(c9237Zs, A02(c9237Zs, uri));
    }

    private final void A0A(C9237Zs c9237Zs, Uri uri, String str) throws C8310Ko, C8320L0 {
        if (A0G(c9237Zs)) {
            if (C8187Im.A1B(c9237Zs)) {
                String queryParameter = uri.getQueryParameter(A06(587, 2, 117));
                if (!TextUtils.isEmpty(queryParameter)) {
                    if (A01[3].charAt(29) != 'Z') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A01;
                    strArr[4] = "AXwrjbGi2NqoDqohSkmHlyhQGK6";
                    strArr[6] = "xSKC0PNk";
                    String strA06 = A06(589, 13, 62);
                    String packageName = uri.toString();
                    AbstractC72152M.A03(queryParameter, strA06, packageName);
                }
            }
            boolean z2 = (c9237Zs.A0G().A01() && C8187Im.A1W(c9237Zs)) || (C8187Im.A1v(c9237Zs) && A0H(c9237Zs));
            if (!z2) {
                boolean shouldTryToOpenSplitScreen = C8187Im.A2H(c9237Zs);
                if (shouldTryToOpenSplitScreen) {
                    boolean shouldTryToOpenSplitScreen2 = C8312Kq.A0D(c9237Zs, A03(c9237Zs, uri));
                    if (shouldTryToOpenSplitScreen2) {
                        return;
                    }
                }
            }
            boolean zA0K = A0K(c9237Zs, uri, str);
            if (A01[3].charAt(29) != 'Z') {
                A01[7] = "w5Gj6271lmeoEbiTTMEsWTdaWp";
                if (zA0K) {
                    return;
                }
            } else {
                A01[3] = "TMuIQjN9vpUXBqY7VYY4Z8DVMg5lcZnK";
                if (zA0K) {
                    return;
                }
            }
            Intent intentA02 = A02(c9237Zs, uri);
            intentA02.setPackage(A06(322, 19, 35));
            if (Build.VERSION.SDK_INT >= 24 && z2) {
                intentA02.addFlags(268472320);
            }
            C8312Kq.A0C(c9237Zs, intentA02);
            return;
        }
        throw new C8320L0();
    }

    private void A0B(C9237Zs c9237Zs, Uri uri, String str, Map<String, String> map) {
        AdActivityIntent adActivityIntentA04 = C8312Kq.A04(c9237Zs);
        if (!ProcessUtils.isRemoteRenderingProcess()) {
            adActivityIntentA04.addFlags(DriveFile.MODE_READ_ONLY);
        }
        adActivityIntentA04.putExtra(A06(696, 8, 25), EnumC8277KG.A03);
        adActivityIntentA04.putExtra(A06(249, 10, 107), uri.toString());
        adActivityIntentA04.putExtra(A06(277, 11, 26), str);
        adActivityIntentA04.putExtra(A06(533, 11, 0), System.currentTimeMillis());
        if (map != null) {
            String strA06 = A06(267, 10, 56);
            adActivityIntentA04.putExtra(strA06, map.get(strA06));
            String strA07 = A06(LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, 21, 27);
            adActivityIntentA04.putExtra(strA07, map.get(strA07));
            String strA08 = A06(IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD, 27, 102);
            adActivityIntentA04.putExtra(strA08, map.get(strA08));
            String strA09 = A06(510, 23, 45);
            adActivityIntentA04.putExtra(strA09, map.get(strA09));
            String strA010 = A06(688, 8, 8);
            String str2 = map.get(strA010);
            if (str2 != null) {
                adActivityIntentA04.putExtra(strA010, str2);
            }
        }
        try {
            C8312Kq.A0A(c9237Zs, adActivityIntentA04);
        } catch (C8310Ko e3) {
            Throwable cause = e3.getCause();
            C8310Ko cause2 = e3;
            if (cause != null) {
                cause2 = e3.getCause();
            }
            c9237Zs.A07().AA0(A06(168, 11, InterfaceC13347c3.d.b.f99517h), AbstractC75628E.A0D, new C75638F(cause2));
            Log.e(A06(149, 17, 28), A06(50, 90, 84), cause2);
        }
    }

    public static void A0C(C8322L2 c8322l2, C9237Zs c9237Zs, Uri uri, String str) {
        c8322l2.A0L(c9237Zs, uri, str);
    }

    public static void A0D(C8322L2 c8322l2, C9237Zs c9237Zs, Uri uri, String str) throws C8310Ko {
        A05(c8322l2, c9237Zs, uri, str, null);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
    public static boolean A0E(Uri uri) {
        boolean isHttpPermitted;
        boolean isHttpPermitted2 = Build.VERSION.SDK_INT < 24 || NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() || NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(uri.getHost());
        String scheme = uri.getScheme();
        if (isHttpPermitted2) {
            boolean isHttpPermitted3 = A06(544, 4, 48).equalsIgnoreCase(scheme);
            if (!isHttpPermitted3) {
                isHttpPermitted = A06(582, 5, 1).equalsIgnoreCase(scheme);
                if (isHttpPermitted) {
                    return false;
                }
            }
        } else {
            isHttpPermitted = A06(582, 5, 1).equalsIgnoreCase(scheme);
            if (isHttpPermitted) {
                return false;
            }
        }
        return true;
    }

    private boolean A0F(C9237Zs c9237Zs) {
        if (!C8187Im.A19(c9237Zs)) {
            return false;
        }
        int deviceFBVersion = C8187Im.A0E(c9237Zs);
        int iA00 = A00(c9237Zs);
        if (deviceFBVersion == -1 || iA00 == -1 || deviceFBVersion > iA00) {
            return false;
        }
        int i3 = Build.VERSION.SDK_INT;
        String[] strArr = A01;
        String str = strArr[4];
        String str2 = strArr[6];
        int length = str.length();
        int fbVersionWithGPOverlay = str2.length();
        if (length == fbVersionWithGPOverlay) {
            throw new RuntimeException();
        }
        A01[7] = "9F";
        if (i3 < 28) {
            return false;
        }
        String[] strArr2 = A01;
        String str3 = strArr2[2];
        String str4 = strArr2[1];
        int length2 = str3.length();
        int fbVersionWithGPOverlay2 = str4.length();
        if (length2 != fbVersionWithGPOverlay2) {
            String[] strArr3 = A01;
            strArr3[4] = "HTEWLbQNfCJbfH7LEcJTogLCYG9";
            strArr3[6] = "jIuteURS";
            return true;
        }
        return true;
    }

    private boolean A0G(C9237Zs c9237Zs) {
        Intent playStoreIntent = new Intent(A06(186, 26, 10), AbstractC8325L5.A00(A06(548, 34, 3)));
        Iterator<ResolveInfo> it = c9237Zs.getPackageManager().queryIntentActivities(playStoreIntent, 0).iterator();
        do {
            boolean zHasNext = it.hasNext();
            String[] strArr = A01;
            if (strArr[5].charAt(7) != strArr[0].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "NqbTETCkL6wtg2G74gvKWlTJws9";
            strArr2[6] = "JszVyiBC";
            if (!zHasNext) {
                return false;
            }
        } while (!it.next().activityInfo.applicationInfo.packageName.equals(A06(322, 19, 35)));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0079 A[PHI: r0 r1 r5
      0x0079: PHI (r0v21 int) = (r0v17 int), (r0v25 int) binds: [B:33:0x00d7, B:19:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x0079: PHI (r1v15 java.lang.String) = (r1v12 java.lang.String), (r1v19 java.lang.String) binds: [B:33:0x00d7, B:19:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x0079: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:33:0x00d7, B:19:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean A0H(C9237Zs c9237Zs) {
        String strA06;
        String strA07;
        int identifier;
        boolean z2 = Build.VERSION.SDK_INT >= 24;
        boolean zA0I = A0I(c9237Zs);
        String[] strArr = A01;
        if (strArr[5].charAt(7) != strArr[0].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[2] = "";
        strArr2[1] = "LeI";
        boolean z3 = z2 && zA0I;
        boolean z4 = true;
        boolean supportsSplitScreenMultiWindow = true;
        boolean appResizingSupported = true;
        boolean onAndAboveNOS = C8187Im.A24(c9237Zs);
        if (onAndAboveNOS) {
            Resources system = Resources.getSystem();
            String[] strArr3 = A01;
            if (strArr3[5].charAt(7) != strArr3[0].charAt(7)) {
                String strA08 = A06(431, 26, InterfaceC13347c3.d.b.f99517h);
                strA06 = A06(245, 4, 93);
                strA07 = A06(179, 7, 7);
                identifier = system.getIdentifier(strA08, strA06, strA07);
                if (identifier != 0) {
                    z4 = Resources.getSystem().getBoolean(identifier);
                }
            } else {
                String[] strArr4 = A01;
                strArr4[2] = "";
                strArr4[1] = "Rqc";
                String strA09 = A06(431, 26, InterfaceC13347c3.d.b.f99517h);
                strA06 = A06(245, 4, 93);
                strA07 = A06(179, 7, 7);
                identifier = system.getIdentifier(strA09, strA06, strA07);
                if (identifier != 0) {
                    z4 = Resources.getSystem().getBoolean(identifier);
                }
            }
            int identifier2 = system.getIdentifier(A06(457, 37, 47), strA06, strA07);
            if (identifier2 != 0) {
                supportsSplitScreenMultiWindow = Resources.getSystem().getBoolean(identifier2);
            }
            appResizingSupported = AbstractC8334LE.A0C(c9237Zs);
            z3 &= z4 && supportsSplitScreenMultiWindow && appResizingSupported;
        }
        c9237Zs.A0E().AAX(zA0I, z3, z4, supportsSplitScreenMultiWindow, appResizingSupported);
        return z3;
    }

    public static boolean A0I(C9237Zs c9237Zs) {
        ActivityInfo activityInfo;
        try {
            Activity activityA0D = c9237Zs.A0D();
            PackageManager packageManager = c9237Zs.getPackageManager();
            if (activityA0D == null || packageManager == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT > 32) {
                activityInfo = packageManager.getActivityInfo(activityA0D.getComponentName(), PackageManager.ComponentInfoFlags.of(0L));
            } else {
                activityInfo = packageManager.getActivityInfo(activityA0D.getComponentName(), 128);
            }
            Field declaredField = ActivityInfo.class.getDeclaredField(A06(678, 10, 6));
            declaredField.setAccessible(true);
            Object obj = declaredField.get(activityInfo);
            return (obj instanceof Integer) && ((Integer) obj).intValue() != 0;
        } catch (PackageManager.NameNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
            c9237Zs.A0E().AAV(e3.getMessage());
        }
        return false;
    }

    private boolean A0J(C9237Zs c9237Zs, Uri uri, String str) throws C8310Ko {
        try {
            Activity activityA0D = c9237Zs.A0D();
            String string = uri.toString();
            if (activityA0D != null && !TextUtils.isEmpty(string)) {
                Intent fbIntent = new Intent();
                if (C8187Im.A1A(c9237Zs)) {
                    String strA06 = AbstractC9379cD.A06(str);
                    if (TextUtils.isEmpty(strA06)) {
                        return false;
                    }
                    fbIntent.putExtra(A06(0, 20, 67), A07(strA06));
                }
                fbIntent.setComponent(new ComponentName(A06(TTAdConstant.IMAGE_URL_CODE, 19, 65), A06(341, 71, 75)));
                fbIntent.putExtra(A06(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 9, 22), string);
                fbIntent.putExtra(A06(37, 13, 89), A07(A06(20, 17, 90)));
                if (!C8312Kq.A0D(c9237Zs, fbIntent)) {
                    activityA0D.startActivityForResult(fbIntent, 2);
                    return true;
                }
                return true;
            }
            return false;
        } catch (ActivityNotFoundException | IllegalStateException e3) {
            c9237Zs.A0E().AA4(e3.getMessage());
            return false;
        }
    }

    private boolean A0K(C9237Zs c9237Zs, Uri uri, String str) throws C8310Ko {
        return A0F(c9237Zs) && A0J(c9237Zs, uri, str);
    }

    private final boolean A0L(C9237Zs c9237Zs, Uri uri, String str) {
        return C8312Kq.A0H(c9237Zs, uri, str);
    }

    public static boolean A0M(C8322L2 c8322l2, C9237Zs c9237Zs, Uri uri, String str) {
        try {
            A0D(c8322l2, c9237Zs, uri, str);
            return true;
        } catch (C8310Ko e3) {
            Throwable cause = e3.getCause();
            C8310Ko cause2 = e3;
            if (cause != null) {
                cause2 = e3.getCause();
            }
            c9237Zs.A07().AA0(A06(168, 11, InterfaceC13347c3.d.b.f99517h), AbstractC75628E.A05, new C75638F(cause2));
            return false;
        }
    }
}
