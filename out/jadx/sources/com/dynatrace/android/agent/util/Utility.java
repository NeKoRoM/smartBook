package com.dynatrace.android.agent.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.dynatrace.android.agent.Global;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"SimpleDateFormat"})
public class Utility {

    /* JADX INFO: renamed from: a */
    private static final String f68919a = Global.f68522a + "Utility";

    /* JADX INFO: renamed from: b */
    private static AtomicInteger f68920b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c */
    private static AtomicLong f68921c = new AtomicLong(0);

    /* JADX INFO: renamed from: a */
    public static int m61492a(Context context) {
        ApplicationInfo applicationInfo;
        if (context == null) {
            return 0;
        }
        try {
            applicationInfo = Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(0L)) : context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
        } catch (Exception unused) {
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            return applicationInfo.targetSdkVersion;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static String m61493b() throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        String str = "";
        Process process = null;
        inputStream = null;
        InputStream inputStream3 = null;
        Process process2 = null;
        try {
            try {
                Process processStart = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
                try {
                    inputStream3 = processStart.getInputStream();
                    byte[] bArr = new byte[1024];
                    String str2 = "";
                    while (inputStream3.read(bArr) != -1) {
                        str2 = str2 + new String(bArr).trim();
                    }
                    String[] strArrSplit = str2.split("\n");
                    if (strArrSplit != null && strArrSplit.length >= 1) {
                        for (String str3 : strArrSplit) {
                            String strM61498g = m61498g(str3);
                            if (strM61498g != null) {
                                str = strM61498g;
                                break;
                            }
                        }
                        processStart.destroy();
                        inputStream3.close();
                        return str;
                    }
                    processStart.destroy();
                    try {
                        inputStream3.close();
                    } catch (IOException unused) {
                    }
                    return "";
                } catch (IOException unused2) {
                    inputStream2 = inputStream3;
                    process2 = processStart;
                    if (process2 != null) {
                        process2.destroy();
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    return str;
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStream3;
                    process = processStart;
                    if (process != null) {
                        process.destroy();
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused4) {
            }
        } catch (IOException unused5) {
            inputStream2 = null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m61494c() {
        return f68920b.getAndIncrement();
    }

    /* JADX INFO: renamed from: d */
    public static long m61495d() {
        return f68921c.incrementAndGet();
    }

    /* JADX INFO: renamed from: e */
    private static String m61496e() {
        return String.format("#%d.", Long.valueOf(Thread.currentThread().getId()));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m61497f() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Process.isIsolated();
        }
        try {
            return ((Boolean) Process.class.getDeclaredMethod("isIsolated", null).invoke(null, null)).booleanValue();
        } catch (Exception e3) {
            if (!Global.f68523b) {
                return true;
            }
            m61510s(f68919a, "Error occurred determining process isolation state", e3);
            return true;
        }
    }

    /* JADX INFO: renamed from: g */
    private static String m61498g(String str) {
        String[] strArrSplit;
        String str2;
        String str3;
        if (str == null || (strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER)) == null || strArrSplit.length <= 1 || (str2 = strArrSplit[0]) == null) {
            return null;
        }
        if (str2.startsWith("Processor")) {
            String str4 = strArrSplit[1];
            if (str4 == null) {
                return null;
            }
            return str4.replaceAll(" Processor ", " ").trim();
        }
        if (!strArrSplit[0].startsWith("vendor_id") || (str3 = strArrSplit[1]) == null) {
            return null;
        }
        return str3.trim();
    }

    /* JADX INFO: renamed from: h */
    public static int m61499h(String str, String str2, int i3, int i4, int i5) {
        return m61500i(str, str2, i3, i4, i5, false);
    }

    /* JADX INFO: renamed from: i */
    public static int m61500i(String str, String str2, int i3, int i4, int i5, boolean z2) {
        if (str2 != null && !str2.isEmpty()) {
            try {
                int i6 = Integer.parseInt(str2);
                if (i6 < i3) {
                    if (Global.f68523b) {
                        m61509r(f68919a, String.format("%s value of %s is not within the range of %s and %s", str, str2, Integer.valueOf(i3), Integer.valueOf(i4)));
                    }
                    return z2 ? i5 : i3;
                }
                if (i6 <= i4) {
                    return i6;
                }
                if (Global.f68523b) {
                    m61509r(f68919a, String.format("%s value of %s is not within the range of %s and %s", str, str2, Integer.valueOf(i3), Integer.valueOf(i4)));
                }
                return z2 ? i5 : i4;
            } catch (NumberFormatException e3) {
                if (Global.f68523b) {
                    m61512u(f68919a, str, e3);
                }
            }
        }
        return i5;
    }

    /* JADX INFO: renamed from: j */
    public static int m61501j(Map map, String str, int i3, int i4, int i5) {
        return m61499h(str, (String) map.get(str), i3, i4, i5);
    }

    /* JADX INFO: renamed from: k */
    public static int m61502k(Map map, String str, int i3, int i4, int i5, boolean z2) {
        return m61500i(str, (String) map.get(str), i3, i4, i5, z2);
    }

    /* JADX INFO: renamed from: l */
    public static Map m61503l(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split(C14170v8.i.f104244c)) {
            String[] strArrSplit = str2.split(C14170v8.i.f104242b);
            if (strArrSplit.length != 2) {
                return null;
            }
            map.put(strArrSplit[0], strArrSplit[1]);
        }
        return map;
    }

    /* JADX INFO: renamed from: m */
    public static byte[] m61504m(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m61505n() {
        f68920b.set(1);
    }

    /* JADX INFO: renamed from: o */
    public static String m61506o(String str, int i3) {
        if (str == null) {
            return null;
        }
        return str.length() > i3 ? str.substring(0, i3) : str;
    }

    /* JADX INFO: renamed from: p */
    public static String m61507p(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf < 0 || 250 < iIndexOf) {
            iIndexOf = IronSourceConstants.INTERSTITIAL_DAILY_CAPPED;
        }
        return str.length() > iIndexOf ? str.substring(0, iIndexOf) : str;
    }

    /* JADX INFO: renamed from: q */
    public static String m61508q(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLEncoder.encode(str, C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            if (Global.f68523b) {
                m61511t(f68919a, e3.toString());
            }
            return str.replaceAll(C14170v8.i.f104244c, "%26").replaceAll(C14170v8.i.f104242b, "%3D");
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m61509r(String str, String str2) {
        String str3 = m61496e() + str2;
        int length = (str3.length() - 1) / 4000;
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 * 4000;
            i3++;
            Log.d(str, str3.substring(i4, i3 * 4000));
        }
        Log.d(str, str3.substring(i3 * 4000));
    }

    /* JADX INFO: renamed from: s */
    public static void m61510s(String str, String str2, Throwable th) {
        Log.d(str, m61496e() + str2, th);
    }

    /* JADX INFO: renamed from: t */
    public static void m61511t(String str, String str2) {
        Log.e(str, m61496e() + str2);
    }

    /* JADX INFO: renamed from: u */
    public static void m61512u(String str, String str2, Throwable th) {
        Log.e(str, m61496e() + str2, th);
    }

    /* JADX INFO: renamed from: v */
    public static void m61513v(String str, String str2) {
        Log.i(str, m61496e() + str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m61514w(String str, String str2) {
        Log.w(str, m61496e() + str2);
    }
}
