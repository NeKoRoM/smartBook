package com.json;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.json.mediationsdk.logger.IronLog;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.v3 */
/* JADX INFO: loaded from: classes7.dex */
public class C14165v3 {
    /* JADX INFO: renamed from: a */
    public static int m98613a(Activity activity) {
        return activity.getRequestedOrientation();
    }

    /* JADX INFO: renamed from: a */
    static PackageInfo m98614a(Context context) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(m98626g(context), 0);
    }

    /* JADX INFO: renamed from: a */
    public static String m98615a(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && !TextUtils.isEmpty(str)) {
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString();
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m98616a(Context context, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            int i3 = 0;
            if (jSONArray.length() == 0) {
                while (true) {
                    String[] strArr = packageInfo.requestedPermissions;
                    if (i3 >= strArr.length) {
                        break;
                    }
                    jSONObject.put(strArr[i3], (packageInfo.requestedPermissionsFlags[i3] & 2) != 0 ? "Granted" : "Rejected");
                    i3++;
                }
            } else {
                List listAsList = Arrays.asList(packageInfo.requestedPermissions);
                while (i3 < jSONArray.length()) {
                    String string = jSONArray.getString(i3);
                    int iIndexOf = listAsList.indexOf(string);
                    if (iIndexOf != -1) {
                        jSONObject.put(string, (packageInfo.requestedPermissionsFlags[iIndexOf] & 2) != 0 ? "Granted" : "Rejected");
                    } else {
                        jSONObject.put(string, "notFoundInManifest");
                    }
                    i3++;
                }
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m98617a() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static String m98618b(Context context) {
        try {
            return m98614a(context).versionName;
        } catch (PackageManager.NameNotFoundException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m98619b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m98620c(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            return cacheDir.getPath();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m98621c(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: renamed from: d */
    public static long m98622d(Context context) {
        try {
            return m98614a(context).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return -1L;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m98623d(Context context, String str) {
        boolean z2 = false;
        int i3 = 0;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (packageInfo.requestedPermissions == null) {
                return false;
            }
            boolean zEquals = false;
            while (true) {
                try {
                    String[] strArr = packageInfo.requestedPermissions;
                    if (i3 >= strArr.length || zEquals) {
                        break;
                    }
                    zEquals = str.equals(strArr[i3]);
                    i3++;
                } catch (Exception e3) {
                    e = e3;
                    z2 = zEquals;
                    C13582i9.m95343d().m95345a(e);
                    IronLog.INTERNAL.error(e.toString());
                    return z2;
                }
            }
            return zEquals;
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m98624e(Context context) {
        String installerPackageName;
        try {
            installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            installerPackageName = null;
        }
        return TextUtils.isEmpty(installerPackageName) ? "" : installerPackageName;
    }

    /* JADX INFO: renamed from: f */
    public static long m98625f(Context context) {
        try {
            return m98614a(context).lastUpdateTime;
        } catch (PackageManager.NameNotFoundException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return -1L;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m98626g(Context context) {
        return context.getPackageName();
    }
}
