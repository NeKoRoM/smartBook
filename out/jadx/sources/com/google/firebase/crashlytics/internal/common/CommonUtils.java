package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.firebase.crashlytics.internal.Logger;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/* JADX INFO: loaded from: classes8.dex */
public class CommonUtils {

    /* JADX INFO: renamed from: a */
    private static final char[] f89155a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.firebase.crashlytics.internal.common.CommonUtils$Architecture, still in use, count: 1, list:
      (r0v0 com.google.firebase.crashlytics.internal.common.CommonUtils$Architecture) from 0x0084: INVOKE (r5v5 java.util.HashMap), ("x86"), (r0v0 com.google.firebase.crashlytics.internal.common.CommonUtils$Architecture) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    static final class Architecture {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;


        /* JADX INFO: renamed from: m */
        private static final Map f89166m;

        static {
            HashMap map = new HashMap(4);
            f89166m = map;
            map.put("armeabi-v7a", new Architecture());
            map.put("armeabi", new Architecture());
            map.put("arm64-v8a", new Architecture());
            map.put("x86", new Architecture());
        }

        private Architecture() {
            super(str, i);
        }

        /* JADX INFO: renamed from: b */
        static Architecture m82779b() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                Logger.m82701f().m82708i("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            Architecture architecture = (Architecture) f89166m.get(str.toLowerCase(Locale.US));
            return architecture == null ? UNKNOWN : architecture;
        }

        public static Architecture valueOf(String str) {
            return (Architecture) Enum.valueOf(Architecture.class, str);
        }

        public static Architecture[] values() {
            return (Architecture[]) f89167n.clone();
        }
    }

    /* JADX INFO: renamed from: A */
    public static String m82751A(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }

    /* JADX INFO: renamed from: a */
    public static long m82752a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized long m82753b(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* JADX INFO: renamed from: c */
    public static long m82754c(String str) {
        StatFs statFs = new StatFs(str);
        long blockSize = statFs.getBlockSize();
        return (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m82755d(Context context) {
        if (!m82756e(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m82756e(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: renamed from: f */
    public static void m82757f(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e3) {
                Logger.m82701f().m82705e(str, e3);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m82758g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m82759h(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (str != null) {
                arrayList.add(str.replace("-", "").toLowerCase(Locale.US));
            }
        }
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        String string = sb.toString();
        if (string.length() > 0) {
            return m82777z(string);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m82760i(Context context, String str, boolean z2) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int iM82767p = m82767p(context, str, "bool");
            if (iM82767p > 0) {
                return resources.getBoolean(iM82767p);
            }
            int iM82767p2 = m82767p(context, str, "string");
            if (iM82767p2 > 0) {
                return Boolean.parseBoolean(context.getString(iM82767p2));
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: j */
    public static List m82761j(Context context) {
        ArrayList arrayList = new ArrayList();
        int iM82767p = m82767p(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iM82767p2 = m82767p(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iM82767p3 = m82767p(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iM82767p == 0 || iM82767p2 == 0 || iM82767p3 == 0) {
            Logger.m82701f().m82702b(String.format("Could not find resources: %d %d %d", Integer.valueOf(iM82767p), Integer.valueOf(iM82767p2), Integer.valueOf(iM82767p3)));
            return arrayList;
        }
        String[] stringArray = context.getResources().getStringArray(iM82767p);
        String[] stringArray2 = context.getResources().getStringArray(iM82767p2);
        String[] stringArray3 = context.getResources().getStringArray(iM82767p3);
        if (stringArray.length != stringArray3.length || stringArray2.length != stringArray3.length) {
            Logger.m82701f().m82702b(String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length)));
            return arrayList;
        }
        for (int i3 = 0; i3 < stringArray3.length; i3++) {
            arrayList.add(new BuildIdInfo(stringArray[i3], stringArray2[i3], stringArray3[i3]));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static int m82762k() {
        return Architecture.m82779b().ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: l */
    public static int m82763l() {
        boolean zM82774w = m82774w();
        ?? r2 = zM82774w;
        if (m82775x()) {
            r2 = (zM82774w ? 1 : 0) | 2;
        }
        return m82773v() ? r2 | 4 : r2;
    }

    /* JADX INFO: renamed from: m */
    public static String m82764m(Context context) {
        int iM82767p = m82767p(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iM82767p == 0) {
            iM82767p = m82767p(context, "com.crashlytics.android.build_id", "string");
        }
        if (iM82767p != 0) {
            return context.getResources().getString(iM82767p);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m82765n(Context context) {
        return (m82774w() || ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public static String m82766o(Context context) {
        int i3 = context.getApplicationContext().getApplicationInfo().icon;
        if (i3 <= 0) {
            return context.getPackageName();
        }
        try {
            String resourcePackageName = context.getResources().getResourcePackageName(i3);
            return "android".equals(resourcePackageName) ? context.getPackageName() : resourcePackageName;
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    /* JADX INFO: renamed from: p */
    public static int m82767p(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, m82766o(context));
    }

    /* JADX INFO: renamed from: q */
    public static SharedPreferences m82768q(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    /* JADX INFO: renamed from: r */
    private static String m82769r(String str, String str2) {
        return m82770s(str.getBytes(), str2);
    }

    /* JADX INFO: renamed from: s */
    private static String m82770s(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return m82771t(messageDigest.digest());
        } catch (NoSuchAlgorithmException e3) {
            Logger.m82701f().m82705e("Could not create hashing algorithm: " + str + ", returning empty string.", e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m82771t(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b3 = bArr[i3];
            int i4 = i3 * 2;
            char[] cArr2 = f89155a;
            cArr[i4] = cArr2[(b3 & 255) >>> 4];
            cArr[i4 + 1] = cArr2[b3 & Ascii.f52489SI];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m82772u(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m82773v() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    /* JADX INFO: renamed from: w */
    public static boolean m82774w() {
        if (!Build.PRODUCT.contains(ServiceProvider.NAMED_SDK)) {
            String str = Build.HARDWARE;
            if (!str.contains("goldfish") && !str.contains("ranchu")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m82775x() {
        boolean zM82774w = m82774w();
        String str = Build.TAGS;
        if ((zM82774w || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zM82774w && new File("/system/xbin/su").exists();
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m82776y(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    /* JADX INFO: renamed from: z */
    public static String m82777z(String str) {
        return m82769r(str, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }
}
