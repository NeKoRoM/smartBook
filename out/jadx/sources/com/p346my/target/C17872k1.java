package com.p346my.target;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.p346my.target.common.MyTargetConfig;
import com.p346my.target.common.MyTargetVersion;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: renamed from: com.my.target.k1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C17872k1 extends AbstractC17987q1 {

    /* JADX INFO: renamed from: a */
    public volatile String f128356a;

    /* JADX INFO: renamed from: b */
    public C17855j1 f128357b;

    /* JADX INFO: renamed from: c */
    public Map f128358c;

    /* JADX INFO: renamed from: a */
    public C17855j1 m117099a() {
        return this.f128357b;
    }

    /* JADX INFO: renamed from: a */
    public String m117100a(Context context) {
        if (AbstractC17733c0.m116548a()) {
            AbstractC17864ja.m117087a("DeviceParamsDataProvider: You must not call getInstanceId method from main thread");
            return "";
        }
        if (this.f128356a == null) {
            synchronized (this) {
                try {
                    if (this.f128356a == null) {
                        String strM116449g = C17702a8.m116432a(context).m116449g();
                        if (TextUtils.isEmpty(strM116449g)) {
                            strM116449g = UUID.randomUUID().toString();
                            C17702a8.m116432a(context).m116450g(strM116449g);
                        }
                        this.f128356a = strM116449g;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String str = this.f128356a;
        return str == null ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0284 A[Catch: all -> 0x0012, LOOP:0: B:98:0x027e->B:100:0x0284, LOOP_END, TryCatch #9 {, blocks: (B:4:0x0005, B:6:0x0009, B:11:0x0015, B:22:0x00a7, B:53:0x0111, B:55:0x011b, B:57:0x012a, B:59:0x0131, B:61:0x013b, B:63:0x0144, B:69:0x016c, B:71:0x0176, B:75:0x017d, B:83:0x019d, B:97:0x01e2, B:98:0x027e, B:100:0x0284, B:101:0x02b3, B:21:0x008e), top: B:133:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x011b A[Catch: all -> 0x0012, TryCatch #9 {, blocks: (B:4:0x0005, B:6:0x0009, B:11:0x0015, B:22:0x00a7, B:53:0x0111, B:55:0x011b, B:57:0x012a, B:59:0x0131, B:61:0x013b, B:63:0x0144, B:69:0x016c, B:71:0x0176, B:75:0x017d, B:83:0x019d, B:97:0x01e2, B:98:0x027e, B:100:0x0284, B:101:0x02b3, B:21:0x008e), top: B:133:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012a A[Catch: all -> 0x0012, TryCatch #9 {, blocks: (B:4:0x0005, B:6:0x0009, B:11:0x0015, B:22:0x00a7, B:53:0x0111, B:55:0x011b, B:57:0x012a, B:59:0x0131, B:61:0x013b, B:63:0x0144, B:69:0x016c, B:71:0x0176, B:75:0x017d, B:83:0x019d, B:97:0x01e2, B:98:0x027e, B:100:0x0284, B:101:0x02b3, B:21:0x008e), top: B:133:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x012f  */
    /* JADX WARN: Code duplicated, block: B:61:0x013b A[Catch: all -> 0x0012, TryCatch #9 {, blocks: (B:4:0x0005, B:6:0x0009, B:11:0x0015, B:22:0x00a7, B:53:0x0111, B:55:0x011b, B:57:0x012a, B:59:0x0131, B:61:0x013b, B:63:0x0144, B:69:0x016c, B:71:0x0176, B:75:0x017d, B:83:0x019d, B:97:0x01e2, B:98:0x027e, B:100:0x0284, B:101:0x02b3, B:21:0x008e), top: B:133:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0144 A[Catch: all -> 0x0012, TryCatch #9 {, blocks: (B:4:0x0005, B:6:0x0009, B:11:0x0015, B:22:0x00a7, B:53:0x0111, B:55:0x011b, B:57:0x012a, B:59:0x0131, B:61:0x013b, B:63:0x0144, B:69:0x016c, B:71:0x0176, B:75:0x017d, B:83:0x019d, B:97:0x01e2, B:98:0x027e, B:100:0x0284, B:101:0x02b3, B:21:0x008e), top: B:133:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0157  */
    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:68:0x015f  */
    /* JADX WARN: Code duplicated, block: B:74:0x017b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:81:0x0198  */
    /* JADX WARN: Code duplicated, block: B:82:0x019b  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:88:0x01af  */
    /* JADX WARN: Code duplicated, block: B:92:0x01bd A[Catch: all -> 0x01c4, TRY_LEAVE, TryCatch #1 {all -> 0x01c4, blocks: (B:90:0x01b4, B:92:0x01bd), top: B:117:0x01b4 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x0284, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public synchronized Map m117101a(MyTargetConfig myTargetConfig, Context context) {
        String str;
        String str2;
        PackageManager packageManager;
        String str3;
        String string;
        String str4;
        String str5;
        TelephonyManager telephonyManager;
        String str6;
        String networkOperator;
        String str7;
        int i3;
        int i4;
        boolean z2;
        String str8;
        PackageInfo packageInfo;
        String str9;
        String simOperator;
        PackageManager packageManager2;
        if (this.f128358c != null) {
            return new HashMap(this.f128358c);
        }
        final HashMap map = new HashMap();
        AbstractC17864ja.m117087a("DeviceParamsDataProvider: Collect application info...");
        String str10 = Build.DEVICE;
        String str11 = Build.MANUFACTURER;
        String str12 = Build.MODEL;
        String str13 = Build.VERSION.RELEASE;
        String packageName = context.getPackageName();
        String language = Locale.getDefault().getLanguage();
        String language2 = context.getResources().getConfiguration().locale.getLanguage();
        String strSubstring = "";
        String installingPackageName = "";
        int iM117168b = C17881ka.m117168b();
        float fM117153a = C17881ka.m117153a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TimeZone timeZone = TimeZone.getDefault();
        String string2 = "";
        String str14 = "";
        try {
            StringBuilder sb = new StringBuilder();
            str = "";
            str2 = "";
            try {
                sb.append(timeZone.getDisplayName(false, 0));
                sb.append(" ");
                sb.append(timeZone.getID());
                string2 = sb.toString();
            } catch (Throwable th) {
                th = th;
                AbstractC17864ja.m117088b("DeviceParamsDataProvider: Timezone name error - " + th.getMessage());
            }
        } catch (Throwable th2) {
            th = th2;
            str = "";
            str2 = "";
        }
        String str15 = string2;
        AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.mc
            @Override // java.lang.Runnable
            public final void run() {
                this.f128548b.m117102a(map);
            }
        });
        try {
            PackageManager packageManager3 = context.getPackageManager();
            try {
                PackageInfo packageInfo2 = packageManager3.getPackageInfo(packageName, 0);
                String str16 = packageInfo2.versionName;
                packageManager2 = packageManager3;
                try {
                    str14 = str16;
                    try {
                        string = Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo2.getLongVersionCode()) : Integer.toString(packageInfo2.versionCode);
                        packageManager = packageManager2;
                        str3 = str14;
                    } catch (Throwable unused) {
                        str3 = str14;
                        packageManager = packageManager2;
                        string = str;
                    }
                } catch (Throwable unused2) {
                    str14 = str16;
                }
            } catch (Throwable unused3) {
                packageManager2 = packageManager3;
            }
        } catch (Throwable unused4) {
            packageManager = null;
            str3 = str14;
        }
        try {
            try {
                try {
                    try {
                        if (packageManager != null) {
                            str4 = "";
                            try {
                                str5 = "";
                                try {
                                    installingPackageName = Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo(packageName).getInstallingPackageName() : packageManager.getInstallerPackageName(packageName);
                                } catch (Throwable unused5) {
                                }
                            } catch (Throwable unused6) {
                                str5 = "";
                            }
                            String str17 = installingPackageName;
                            telephonyManager = (TelephonyManager) context.getSystemService("phone");
                            if (telephonyManager != null) {
                                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                                if (telephonyManager.getSimState() == 5) {
                                    simOperator = telephonyManager.getSimOperator();
                                } else {
                                    simOperator = str4;
                                }
                                networkOperator = telephonyManager.getNetworkOperator();
                                if (TextUtils.isEmpty(networkOperator)) {
                                    str4 = simOperator;
                                } else {
                                    str4 = simOperator;
                                    if (networkOperator.length() > 3) {
                                        String strSubstring2 = networkOperator.substring(3);
                                        strSubstring = networkOperator.substring(0, 3);
                                        networkOperator = strSubstring2;
                                    }
                                }
                                str6 = strSubstring;
                                str7 = networkOperatorName;
                            } else {
                                str12 = str12;
                                str6 = "";
                                networkOperator = str5;
                                str7 = str2;
                            }
                            String str18 = str4;
                            DisplayMetrics displayMetricsM117159a = C17881ka.m117159a(context);
                            String str19 = str7;
                            i3 = displayMetricsM117159a.widthPixels;
                            if (i3 > 0 || (i4 = displayMetricsM117159a.heightPixels) <= 0) {
                                i3 = 0;
                                i4 = 0;
                            }
                            String str20 = networkOperator;
                            int i5 = i4;
                            if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                str8 = "1";
                            } else {
                                str8 = "0";
                            }
                            map.put("dkm", str8);
                            if (packageManager != null) {
                                try {
                                    if (packageManager.hasSystemFeature("android.hardware.touchscreen")) {
                                        str9 = "1";
                                    } else {
                                        str9 = "0";
                                    }
                                    map.put("tscr", str9);
                                } catch (Throwable unused7) {
                                }
                                try {
                                    packageInfo = packageManager.getPackageInfo("com.google.android.webview", 0);
                                    if (packageInfo != null) {
                                        map.put("swvv", packageInfo.versionName);
                                    }
                                } catch (Throwable unused8) {
                                }
                            }
                            map.put("uimd", String.valueOf(((UiModeManager) context.getSystemService("uimode")).getCurrentModeType()));
                            m117103a(map, context);
                            m117106c(map, context);
                            m117104b(map, context);
                            map.put(C14170v8.h.f104137G, str10);
                            map.put(C12918ad.f95495y, C14170v8.f103965d);
                            map.put("manufacture", str11);
                            map.put("osver", str13);
                            map.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, packageName);
                            map.put("appver", str3);
                            map.put("appbuild", string);
                            map.put(C12918ad.f95477p, language);
                            map.put("app_lang", language2);
                            map.put("sim_loc", str6);
                            map.put("euname", str12);
                            map.put("w", String.valueOf(i3));
                            map.put("h", String.valueOf(i5));
                            map.put("dpi", String.valueOf(iM117168b));
                            map.put("density", String.valueOf(fM117153a));
                            map.put("operator_id", str20);
                            map.put("operator_name", str19);
                            map.put("sim_operator_id", str18);
                            map.put("timezone", str15);
                            map.put("instance_id", m117100a(context));
                            map.put("btms", String.valueOf(jElapsedRealtime));
                            map.put("ains", str17);
                            for (Map.Entry entry : map.entrySet()) {
                                AbstractC17864ja.m117087a("DeviceParamsDataProvider: " + ((String) entry.getKey()) + " = " + ((String) entry.getValue()));
                            }
                            this.f128357b = C17855j1.m117022a(this.f128356a, C14170v8.f103965d, str13, packageName, str3, MyTargetVersion.VERSION);
                            this.f128358c = map;
                            AbstractC17864ja.m117087a("DeviceParamsDataProvider: Collected");
                            return new HashMap(this.f128358c);
                        }
                        str4 = "";
                        m117106c(map, context);
                    } catch (Throwable unused9) {
                    }
                    m117103a(map, context);
                } catch (Throwable unused10) {
                }
                map.put("uimd", String.valueOf(((UiModeManager) context.getSystemService("uimode")).getCurrentModeType()));
            } catch (Throwable unused11) {
            }
            m117104b(map, context);
        } catch (Throwable unused12) {
        }
        str5 = "";
        String str110 = installingPackageName;
        telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            String networkOperatorName2 = telephonyManager.getNetworkOperatorName();
            if (telephonyManager.getSimState() == 5) {
                simOperator = telephonyManager.getSimOperator();
            } else {
                simOperator = str4;
            }
            networkOperator = telephonyManager.getNetworkOperator();
            if (TextUtils.isEmpty(networkOperator)) {
                str4 = simOperator;
                if (networkOperator.length() > 3) {
                    String strSubstring3 = networkOperator.substring(3);
                    strSubstring = networkOperator.substring(0, 3);
                    networkOperator = strSubstring3;
                }
            } else {
                str4 = simOperator;
            }
            str6 = strSubstring;
            str7 = networkOperatorName2;
        } else {
            str12 = str12;
            str6 = "";
            networkOperator = str5;
            str7 = str2;
        }
        String str111 = str4;
        DisplayMetrics displayMetricsM117159a2 = C17881ka.m117159a(context);
        String str112 = str7;
        i3 = displayMetricsM117159a2.widthPixels;
        if (i3 > 0) {
            i3 = 0;
            i4 = 0;
        } else {
            i3 = 0;
            i4 = 0;
        }
        String str21 = networkOperator;
        int i6 = i4;
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            str8 = "1";
        } else {
            str8 = "0";
        }
        map.put("dkm", str8);
        if (packageManager != null) {
            if (packageManager.hasSystemFeature("android.hardware.touchscreen")) {
                str9 = "1";
            } else {
                str9 = "0";
            }
            map.put("tscr", str9);
            packageInfo = packageManager.getPackageInfo("com.google.android.webview", 0);
            if (packageInfo != null) {
                map.put("swvv", packageInfo.versionName);
            }
        }
        map.put(C14170v8.h.f104137G, str10);
        map.put(C12918ad.f95495y, C14170v8.f103965d);
        map.put("manufacture", str11);
        map.put("osver", str13);
        map.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, packageName);
        map.put("appver", str3);
        map.put("appbuild", string);
        map.put(C12918ad.f95477p, language);
        map.put("app_lang", language2);
        map.put("sim_loc", str6);
        map.put("euname", str12);
        map.put("w", String.valueOf(i3));
        map.put("h", String.valueOf(i6));
        map.put("dpi", String.valueOf(iM117168b));
        map.put("density", String.valueOf(fM117153a));
        map.put("operator_id", str21);
        map.put("operator_name", str112);
        map.put("sim_operator_id", str111);
        map.put("timezone", str15);
        map.put("instance_id", m117100a(context));
        map.put("btms", String.valueOf(jElapsedRealtime));
        map.put("ains", str110);
        while (r0.hasNext()) {
            AbstractC17864ja.m117087a("DeviceParamsDataProvider: " + ((String) entry.getKey()) + " = " + ((String) entry.getValue()));
        }
        this.f128357b = C17855j1.m117022a(this.f128356a, C14170v8.f103965d, str13, packageName, str3, MyTargetVersion.VERSION);
        this.f128358c = map;
        AbstractC17864ja.m117087a("DeviceParamsDataProvider: Collected");
        return new HashMap(this.f128358c);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117102a(Map map) {
        boolean zM117105b = m117105b();
        synchronized (this) {
            try {
                map.put("rooted", zM117105b ? "1" : "0");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117103a(Map map, Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir == null) {
            return;
        }
        long totalSpace = filesDir.getTotalSpace();
        long freeSpace = filesDir.getFreeSpace();
        map.put("mm_tt", String.valueOf(totalSpace));
        map.put("mm_av", String.valueOf(freeSpace));
    }

    /* JADX INFO: renamed from: b */
    public final void m117104b(Map map, Context context) {
        List<InputMethodInfo> enabledInputMethodList;
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager == null || (enabledInputMethodList = inputMethodManager.getEnabledInputMethodList()) == null) {
            return;
        }
        Iterator<InputMethodInfo> it = enabledInputMethodList.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true);
            if (enabledInputMethodSubtypeList != null) {
                for (InputMethodSubtype inputMethodSubtype : enabledInputMethodSubtypeList) {
                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                        String locale = inputMethodSubtype.getLocale();
                        if (!TextUtils.isEmpty(locale)) {
                            if (hashSet == null) {
                                hashSet = new HashSet();
                            }
                            hashSet.add(locale.split("_", 2)[0]);
                        }
                    }
                }
            }
        }
        if (hashSet == null || hashSet.isEmpty()) {
            return;
        }
        String strJoin = TextUtils.join(StringUtils.COMMA, hashSet);
        if (TextUtils.isEmpty(strJoin)) {
            return;
        }
        map.put("kb_lang", strJoin);
    }

    /* JADX WARN: Code duplicated, block: B:85:0x00a7 A[EXC_TOP_SPLITTER, PHI: r0 r7
      0x00a7: PHI (r0v15 boolean) = (r0v16 boolean), (r0v13 boolean) binds: [B:46:0x00a5, B:43:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00a7: PHI (r7v9 java.lang.Process) = (r7v10 java.lang.Process), (r7v11 java.lang.Process) binds: [B:46:0x00a5, B:43:0x00a0] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00aa A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public boolean m117105b() {
        Process processExec;
        BufferedReader bufferedReader;
        String str = Build.TAGS;
        boolean z2 = str != null && str.contains("test-keys");
        if (!z2) {
            String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
            for (int i3 = 0; i3 < 10; i3++) {
                if (new File(strArr[i3]).exists()) {
                    z2 = true;
                    break;
                }
            }
        }
        BufferedReader bufferedReader2 = null;
        if (!z2) {
            Runtime runtime = Runtime.getRuntime();
            String[] strArr2 = {"/system/xbin/which su", "/system/bin/which su", "which su"};
            for (int i4 = 0; i4 < 3; i4++) {
                try {
                    processExec = runtime.exec(strArr2[i4]);
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                        try {
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            }
                            processExec.destroy();
                            if (TextUtils.isEmpty(sb.toString())) {
                                try {
                                    bufferedReader.close();
                                    if (processExec != null) {
                                        processExec.destroy();
                                    }
                                } catch (Throwable unused) {
                                    if (processExec != null) {
                                    }
                                }
                            } else {
                                try {
                                    bufferedReader.close();
                                    try {
                                        processExec.destroy();
                                    } catch (Throwable unused2) {
                                    }
                                    z2 = true;
                                    break;
                                } catch (Throwable unused3) {
                                    z2 = true;
                                    if (processExec != null) {
                                        try {
                                            processExec.destroy();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                }
                            }
                            if (processExec != null) {
                                processExec.destroy();
                            }
                        } catch (Throwable unused5) {
                            if (bufferedReader != null) {
                            }
                            if (processExec != null) {
                                processExec.destroy();
                            }
                        }
                    } catch (Throwable unused6) {
                        bufferedReader = null;
                    }
                } catch (Throwable unused7) {
                    processExec = null;
                }
            }
        }
        if (!z2) {
            try {
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(new FileInputStream(String.format(Locale.US, "/proc/%d/mounts", Integer.valueOf(Process.myPid())))));
                    try {
                        String[] strArr3 = {"/sbin/.magisk/", "/sbin/.core/mirror", "/sbin/.core/img", "/sbin/.core/db-0/magisk.db"};
                        while (true) {
                            String line2 = bufferedReader3.readLine();
                            if (line2 == null) {
                                break;
                            }
                            for (int i5 = 0; i5 < 4; i5++) {
                                if (line2.contains(strArr3[i5])) {
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                        bufferedReader3.close();
                    } catch (Throwable unused8) {
                        bufferedReader2 = bufferedReader3;
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        return z2;
                    }
                } catch (Throwable unused9) {
                }
            } catch (Throwable unused10) {
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: c */
    public final void m117106c(Map map, Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        map.put("rs", audioManager.getRingerMode() == 2 ? "1" : "0");
    }
}
