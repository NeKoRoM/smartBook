package com.group_ib.sdk;

import android.os.Build;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.s1 */
/* JADX INFO: loaded from: classes13.dex */
public final class C12592s1 implements InterfaceC12576o1 {

    /* JADX INFO: renamed from: d */
    public static final String[] f94421d = {"/data/local/", "/data/local/bin/", "/data/local/xbin/", "/sbin/", "/su/bin/", "/system/bin/", "/system/bin/.ext/", "/system/bin/failsafe/", "/system/sd/xbin/", "/system/usr/we-need-root/", "/system/xbin/", "/cache/", "/data/", "/dev/"};

    /* JADX INFO: renamed from: f */
    public static final String[] f94422f = {"/system", "/system/bin", "/system/sbin", "/system/xbin", "/vendor/bin", "/sbin", "/etc"};

    /* JADX INFO: renamed from: b */
    public final MobileSdkService f94423b;

    /* JADX INFO: renamed from: c */
    public JSONObject f94424c = null;

    public C12592s1(MobileSdkService mobileSdkService) {
        this.f94423b = mobileSdkService;
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        if (i3 != 128) {
            return;
        }
        this.f94424c = new JSONObject();
        try {
            String str = Build.TAGS;
            if (str != null && str.contains("test-keys")) {
                this.f94424c.put("test-keys", true);
            }
        } catch (Exception e3) {
            C12572n1.m89095i("RootProvider", "failed to check test keys", e3);
        }
        String[] strArr = f94421d;
        m89145b(strArr, "su");
        m89145b(strArr, "busybox");
        m89145b(strArr, "magisk");
        m89146c();
        String[] strArr2 = f94422f;
        try {
            String[] strArrM89049f = C12548i0.m89049f("mount");
            if (strArrM89049f != null && strArrM89049f.length != 0) {
                loop0: for (String str2 : strArrM89049f) {
                    String[] strArrSplit = str2.split(" ");
                    if (strArrSplit.length >= 4) {
                        String str3 = strArrSplit[1];
                        String str4 = strArrSplit[3];
                        for (int i4 = 0; i4 < 7; i4++) {
                            String str5 = strArr2[i4];
                            if (str3.equalsIgnoreCase(str5)) {
                                for (String str6 : str4.split(StringUtils.COMMA)) {
                                    if (str6.equalsIgnoreCase("rw")) {
                                        this.f94424c.put(str5, "rw");
                                        C12572n1.m89100n("RootProvider", str5 + " is writable");
                                        break loop0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e4) {
            C12572n1.m89095i("RootProvider", "failed to check rw permission on mount points", e4);
        }
        m89147d();
        if (this.f94424c.length() != 0) {
            C12572n1.m89100n("RootProvider", "Root data has changed: " + this.f94424c.toString());
            MobileSdkService mobileSdkService = this.f94423b;
            JSONObject jSONObject = this.f94424c;
            if (jSONObject == null) {
                mobileSdkService.getClass();
                return;
            }
            synchronized (mobileSdkService.f94154p) {
                mobileSdkService.f94130D = jSONObject;
                mobileSdkService.f94155q.m88978b(false);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m89145b(String[] strArr, String str) {
        try {
            for (String str2 : strArr) {
                if (new File(str2 + str).exists()) {
                    C12572n1.m89100n("RootProvider", str2 + str + " exists");
                    this.f94424c.put(str2 + str, true);
                    return;
                }
            }
        } catch (Exception e3) {
            C12572n1.m89095i("RootProvider", "failed to check file existance", e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m89146c() {
        try {
            String[] strArrM89049f = C12548i0.m89049f("getprop");
            if (strArrM89049f != null && strArrM89049f.length != 0) {
                for (String str : strArrM89049f) {
                    if (!str.contains("ro.debuggable")) {
                        if (str.contains("ro.secure") && str.contains("[0]")) {
                            this.f94424c.put("ro.secure", "0");
                            C12572n1.m89100n("RootProvider", "ro.secure is [0]");
                            break;
                        }
                    } else {
                        if (str.contains("[1]")) {
                            C12572n1.m89100n("RootProvider", "ro.debuggable is [1]");
                            this.f94424c.put("ro.debuggable", "1");
                            break;
                        }
                    }
                }
            }
        } catch (Exception e3) {
            C12572n1.m89095i("RootProvider", "failed to check dangerous props", e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m89147d() {
        Process processExec;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"which", "su"});
            try {
                if (new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null) {
                    this.f94424c.put("which_su", true);
                    C12572n1.m89100n("RootProvider", "su detected");
                }
                processExec.destroy();
            } catch (Throwable unused) {
                if (processExec != null) {
                    processExec.destroy();
                }
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
    }
}
