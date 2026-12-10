package com.p346my.tracker.obfuscated;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import com.json.C14170v8;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.m */
/* JADX INFO: loaded from: classes10.dex */
public final class C18211m {

    /* JADX INFO: renamed from: a */
    private boolean f129956a = false;

    /* JADX INFO: renamed from: b */
    private String f129957b = "";

    /* JADX INFO: renamed from: c */
    private String f129958c = "";

    /* JADX INFO: renamed from: d */
    private String f129959d = "";

    /* JADX INFO: renamed from: e */
    private String f129960e = "";

    /* JADX INFO: renamed from: f */
    private String f129961f = "";

    /* JADX INFO: renamed from: g */
    private String f129962g = "";

    /* JADX INFO: renamed from: h */
    private String f129963h = "";

    /* JADX INFO: renamed from: i */
    private String f129964i = "";

    /* JADX INFO: renamed from: j */
    private String f129965j = "";

    /* JADX INFO: renamed from: k */
    private String f129966k = "";

    /* JADX INFO: renamed from: l */
    private String f129967l = "";

    /* JADX INFO: renamed from: m */
    private String f129968m = "";

    /* JADX INFO: renamed from: n */
    private String f129969n = "";

    /* JADX INFO: renamed from: o */
    private String f129970o = "";

    /* JADX INFO: renamed from: p */
    private String f129971p = "";

    /* JADX INFO: renamed from: q */
    private int f129972q = -1;

    /* JADX INFO: renamed from: r */
    private int f129973r = -1;

    /* JADX INFO: renamed from: s */
    private int f129974s = -1;

    /* JADX INFO: renamed from: t */
    private float f129975t = Float.NaN;

    /* JADX INFO: renamed from: u */
    private float f129976u = Float.NaN;

    /* JADX INFO: renamed from: v */
    private float f129977v = Float.NaN;

    /* JADX INFO: renamed from: w */
    private int f129978w = -1;

    /* JADX INFO: renamed from: x */
    private long f129979x = -1;

    /* JADX INFO: renamed from: y */
    private long f129980y = -1;

    /* JADX INFO: renamed from: z */
    private int f129981z = -1;

    /* JADX INFO: renamed from: A */
    private int f129955A = -1;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.m$a */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a {

        /* JADX INFO: renamed from: a */
        static final int f129982a = m118724a() ? 1 : 0;

        /* JADX INFO: renamed from: a */
        private static boolean m118724a() throws Throwable {
            Process processExec;
            String str = Build.TAGS;
            if (str != null && str.contains("test-keys")) {
                return true;
            }
            String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
            for (int i3 = 0; i3 < 10; i3++) {
                if (new File(strArr[i3]).exists()) {
                    return true;
                }
            }
            Runtime runtime = Runtime.getRuntime();
            String[] strArr2 = {"/system/xbin/which su", "/system/bin/which su", "which su"};
            int i4 = 0;
            while (true) {
                BufferedReader bufferedReader = null;
                try {
                    if (i4 < 3) {
                        try {
                            processExec = runtime.exec(strArr2[i4]);
                            try {
                                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                                try {
                                    StringBuilder sb = new StringBuilder();
                                    while (true) {
                                        String line = bufferedReader2.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        sb.append(line);
                                    }
                                    processExec.destroy();
                                    if (!TextUtils.isEmpty(sb.toString())) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (Throwable unused) {
                                        }
                                        try {
                                            processExec.destroy();
                                        } catch (Throwable unused2) {
                                        }
                                        return true;
                                    }
                                    try {
                                        bufferedReader2.close();
                                    } catch (Throwable unused3) {
                                    }
                                    try {
                                        processExec.destroy();
                                    } catch (Throwable unused4) {
                                    }
                                    i4++;
                                } catch (Throwable unused5) {
                                    bufferedReader = bufferedReader2;
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable unused6) {
                                        }
                                    }
                                    if (processExec != null) {
                                    }
                                    i4++;
                                }
                            } catch (Throwable unused7) {
                            }
                        } catch (Throwable unused8) {
                            processExec = null;
                        }
                    } else {
                        try {
                            BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(new FileInputStream(String.format(Locale.US, "/proc/%d/mounts", Integer.valueOf(Process.myPid())))));
                            try {
                                String[] strArr3 = {"/sbin/.magisk/", "/sbin/.core/mirror", "/sbin/.core/img", "/sbin/.core/db-0/magisk.db"};
                                while (true) {
                                    String line2 = bufferedReader3.readLine();
                                    if (line2 != null) {
                                        for (int i5 = 0; i5 < 4; i5++) {
                                            if (line2.contains(strArr3[i5])) {
                                                try {
                                                    bufferedReader3.close();
                                                } catch (Throwable unused9) {
                                                }
                                                return true;
                                            }
                                        }
                                    } else {
                                        bufferedReader3.close();
                                    }
                                    break;
                                }
                            } catch (Exception unused10) {
                                bufferedReader = bufferedReader3;
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader3;
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable unused11) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception unused12) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } catch (Throwable unused13) {
                }
            }
            return false;
        }
    }

    C18211m() {
    }

    /* JADX INFO: renamed from: b */
    private void m118719b(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir == null) {
            return;
        }
        this.f129979x = filesDir.getTotalSpace();
        this.f129980y = filesDir.getFreeSpace();
    }

    /* JADX INFO: renamed from: c */
    private void m118720c(Context context) {
        Display display;
        DisplayManager displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d);
        if (displayManager == null || (display = displayManager.getDisplay(0)) == null) {
            return;
        }
        Point point = new Point();
        display.getRealSize(point);
        this.f129972q = point.x;
        this.f129973r = point.y;
    }

    /* JADX INFO: renamed from: a */
    public void m118721a(Context context) {
        if (this.f129956a) {
            return;
        }
        C18276z0.m119114a("DeviceParamsDataProvider: collect application info...");
        this.f129958c = Build.DEVICE;
        this.f129963h = Build.MANUFACTURER;
        this.f129964i = Build.MODEL;
        this.f129959d = Build.VERSION.RELEASE;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                this.f129969n = telephonyManager.getNetworkOperatorName();
                String networkOperator = telephonyManager.getNetworkOperator();
                if (TextUtils.isEmpty(networkOperator) || networkOperator.length() <= 3) {
                    this.f129968m = networkOperator;
                } else {
                    this.f129968m = networkOperator.substring(3);
                    this.f129967l = networkOperator.substring(0, 3);
                }
                if (telephonyManager.getSimState() == 5) {
                    this.f129970o = telephonyManager.getSimOperator();
                }
            }
        } catch (Throwable th) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting telephony exception: ", th);
        }
        try {
            this.f129960e = context.getPackageName();
        } catch (Throwable th2) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting packageName exception: ", th2);
        }
        try {
            this.f129966k = context.getResources().getConfiguration().locale.getLanguage();
        } catch (Throwable th3) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting app lang exception: ", th3);
        }
        try {
            PackageInfo packageInfoM118669a = AbstractC18201k.m118669a(context);
            if (packageInfoM118669a != null) {
                this.f129962g = packageInfoM118669a.versionName;
                this.f129961f = Long.toString(Build.VERSION.SDK_INT < 28 ? packageInfoM118669a.versionCode : packageInfoM118669a.getLongVersionCode());
            }
        } catch (Throwable th4) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting app package info exception: ", th4);
        }
        try {
            m118720c(context);
        } catch (Throwable th5) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting screen size exception: ", th5);
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            if (displayMetrics != null) {
                this.f129974s = displayMetrics.densityDpi;
                this.f129975t = displayMetrics.density;
                this.f129976u = displayMetrics.xdpi;
                this.f129977v = displayMetrics.ydpi;
            }
        } catch (Throwable th6) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting display metrics exception: ", th6);
        }
        try {
            TimeZone timeZone = TimeZone.getDefault();
            this.f129971p = timeZone.getDisplayName(false, 0) + " " + timeZone.getID();
        } catch (Throwable th7) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting timezone exception: ", th7);
        }
        try {
            this.f129978w = a.f129982a;
        } catch (Throwable th8) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting isRooted exception: ", th8);
        }
        try {
            m118719b(context);
        } catch (Throwable th9) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting disk info exception: ", th9);
        }
        try {
            this.f129965j = Locale.getDefault().getLanguage();
        } catch (Throwable th10) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting lang exception: ", th10);
        }
        try {
            this.f129981z = context.getPackageManager().hasSystemFeature("android.hardware.touchscreen") ? 1 : 0;
        } catch (Throwable th11) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting touchscreen info exception: ", th11);
        }
        try {
            this.f129955A = ((UiModeManager) context.getSystemService("uimode")).getCurrentModeType();
        } catch (Throwable th12) {
            C18276z0.m119115a("DeviceParamsDataProvider: collecting ui mode info exception: ", th12);
        }
        this.f129957b = C18158b1.m118520a(context);
        this.f129956a = true;
        C18276z0.m119114a("DeviceParamsDataProvider: collected");
    }

    /* JADX INFO: renamed from: a */
    public void m118722a(C18242s0 c18242s0, Context context) {
        if (!TextUtils.isEmpty(this.f129958c)) {
            c18242s0.m118975g(this.f129958c);
        }
        if (!TextUtils.isEmpty(this.f129963h)) {
            c18242s0.m118991l(this.f129963h);
        }
        if (!TextUtils.isEmpty(this.f129959d)) {
            c18242s0.m119000q(this.f129959d);
        }
        if (!TextUtils.isEmpty(this.f129965j)) {
            c18242s0.m118999p(this.f129965j);
        }
        if (!TextUtils.isEmpty(this.f129967l)) {
            c18242s0.m119003t(this.f129967l);
        }
        if (!TextUtils.isEmpty(this.f129964i)) {
            c18242s0.m118979h(this.f129964i);
        }
        if (!TextUtils.isEmpty(this.f129968m)) {
            c18242s0.m119001r(this.f129968m);
        }
        if (!TextUtils.isEmpty(this.f129969n)) {
            c18242s0.m119002s(this.f129969n);
        }
        if (!TextUtils.isEmpty(this.f129970o)) {
            c18242s0.m119004u(this.f129970o);
        }
        if (!TextUtils.isEmpty(this.f129971p)) {
            c18242s0.m119005v(this.f129971p);
        }
        if (!TextUtils.isEmpty(this.f129960e)) {
            c18242s0.m118967e(this.f129960e);
        }
        if (!TextUtils.isEmpty(this.f129962g)) {
            c18242s0.m118971f(this.f129962g);
        }
        if (!TextUtils.isEmpty(this.f129961f)) {
            c18242s0.m118948b(this.f129961f);
        }
        if (!TextUtils.isEmpty(this.f129966k)) {
            c18242s0.m118963d(this.f129966k);
        }
        if (!TextUtils.isEmpty(this.f129957b)) {
            c18242s0.m118985j(this.f129957b);
        }
        c18242s0.m118990l(3);
        c18242s0.m118998p(this.f129972q);
        c18242s0.m118987k(this.f129973r);
        c18242s0.m118981i(this.f129974s);
        c18242s0.m118925a(this.f129975t);
        c18242s0.m118945b(this.f129976u);
        c18242s0.m118955c(this.f129977v);
        c18242s0.m118992m(this.f129978w);
        c18242s0.m118947b(this.f129979x);
        c18242s0.m118929a(this.f129980y);
        c18242s0.m118994n(this.f129981z);
        c18242s0.m118996o(this.f129955A);
    }

    /* JADX INFO: renamed from: d */
    public void m118723d(Context context) {
    }
}
