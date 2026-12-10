package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.bZ */
/* JADX INFO: loaded from: classes13.dex */
public class C6973bZ {

    /* JADX INFO: renamed from: Sg */
    public static boolean f67552Sg = false;
    public static boolean YFl = false;

    /* JADX INFO: renamed from: vc */
    private static int f67554vc = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: wN */
    private static String f67555wN;

    /* JADX INFO: renamed from: tN */
    private static final CharSequence f67553tN = "amigo";
    private static final CharSequence AlY = "funtouch";
    private static final ConcurrentHashMap<String, String> DSW = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.bZ$YFl */
    public static class YFl implements Callable<String> {
        private final String YFl;

        public YFl(String str) {
            this.YFl = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            String str = (String) C6973bZ.DSW.get(this.YFl);
            if (str != null) {
                return str;
            }
            System.currentTimeMillis();
            String strM60163tN = C6973bZ.m60163tN(this.YFl);
            System.currentTimeMillis();
            if (strM60163tN != null) {
                C6973bZ.DSW.put(this.YFl, strM60163tN);
            }
            return strM60163tN;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String AlY(String str) {
        String str2;
        String str3 = DSW.get(str);
        if (str3 != null) {
            return str3;
        }
        try {
            if (TextUtils.isEmpty("")) {
                final com.bytedance.sdk.component.qsH.DSW dsw = new com.bytedance.sdk.component.qsH.DSW(new YFl(str), 5, 2);
                C6979mn.m60174Sg(new com.bytedance.sdk.component.qsH.qsH("_getSystemPropertyTask") { // from class: com.bytedance.sdk.openadsdk.utils.bZ.1
                    @Override // java.lang.Runnable
                    public void run() {
                        dsw.run();
                    }
                });
                str2 = (String) dsw.get(1L, TimeUnit.SECONDS);
            } else {
                str2 = "";
            }
        } catch (Throwable unused) {
        }
        return str2 == null ? "" : str2;
    }

    public static boolean AlY() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean DSW() {
        String strAlY = AlY("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strAlY) && strAlY.toLowerCase().contains(AlY);
    }

    /* JADX INFO: renamed from: EH */
    public static boolean m60153EH() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    /* JADX INFO: renamed from: GA */
    public static String m60154GA() {
        String strPDU = pDU();
        if (strPDU == null || !strPDU.toLowerCase().contains("emotionui")) {
            return "";
        }
        return strPDU + "_" + Build.DISPLAY;
    }

    /* JADX INFO: renamed from: Ne */
    private static String m60155Ne() {
        if (m60153EH()) {
            return rkt();
        }
        if (m60165wN()) {
            return YoT();
        }
        if (m60157Sg()) {
            return m60159lG();
        }
        if (Wwa()) {
            return m60161qO();
        }
        String strM60154GA = m60154GA();
        if (!TextUtils.isEmpty(strM60154GA)) {
            return strM60154GA;
        }
        if (DSW()) {
            return m60164vc();
        }
        if (qsH()) {
            return NjR();
        }
        if (AlY()) {
            return m60162tN();
        }
        String strM60160nc = m60160nc();
        return !TextUtils.isEmpty(strM60160nc) ? strM60160nc : Build.DISPLAY;
    }

    public static String NjR() {
        return Build.DISPLAY + "_" + AlY("ro.gn.sv.version");
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m60157Sg() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static boolean Wwa() {
        if (f67554vc == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String strDSW = Sco.DSW("kllk");
            if (TextUtils.isEmpty(str) || !str.toLowerCase().contains(strDSW)) {
                f67554vc = 0;
            } else {
                f67554vc = 1;
            }
        }
        return f67554vc == 1;
    }

    public static String YFl() {
        if (!TextUtils.isEmpty(f67555wN)) {
            return f67555wN;
        }
        String strYFl = com.bytedance.sdk.openadsdk.core.NjR.YFl("sdk_local_rom_info", 604800000L);
        f67555wN = strYFl;
        if (TextUtils.isEmpty(strYFl)) {
            String strM60155Ne = m60155Ne();
            f67555wN = strM60155Ne;
            com.bytedance.sdk.openadsdk.core.NjR.YFl("sdk_local_rom_info", strM60155Ne);
        }
        return f67555wN;
    }

    public static boolean YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            str = pDU();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || aIu();
    }

    public static String YoT() {
        if (!m60165wN()) {
            return "";
        }
        return "miui_" + AlY("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    public static boolean aIu() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2) || !str2.toLowerCase().startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: eT */
    public static boolean m60158eT() {
        return !TextUtils.isEmpty(AlY("ro.letv.release.version"));
    }

    /* JADX INFO: renamed from: lG */
    public static String m60159lG() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    /* JADX INFO: renamed from: nc */
    public static String m60160nc() {
        if (!m60158eT()) {
            return "";
        }
        return "eui_" + AlY("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static String pDU() {
        return AlY("ro.build.version.emui");
    }

    /* JADX INFO: renamed from: qO */
    public static String m60161qO() {
        if (!Wwa()) {
            return "";
        }
        return "coloros_" + AlY(Sco.DSW("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
    }

    public static boolean qsH() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(f67553tN);
    }

    public static String rkt() {
        if (m60153EH()) {
            try {
                return "smartisan_".concat(String.valueOf(AlY("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    /* JADX INFO: renamed from: tN */
    public static String m60162tN() {
        return AlY("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public static String m60163tN(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        String line = "";
        Process process = null;
        try {
            try {
                try {
                    Process processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                        try {
                            line = bufferedReader.readLine();
                            processExec.exitValue();
                            bufferedReader.close();
                        } catch (IllegalThreadStateException unused) {
                            process = processExec;
                            try {
                                process.destroy();
                            } catch (Throwable unused2) {
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return line;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                com.bytedance.sdk.component.utils.YoT.YFl("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                                return line;
                            } finally {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e3) {
                                        com.bytedance.sdk.component.utils.YoT.YFl("ToolUtils", "Exception while closing InputStream", e3);
                                    }
                                }
                            }
                        }
                    } catch (IllegalThreadStateException unused3) {
                        bufferedReader = null;
                    }
                } catch (IOException e4) {
                    com.bytedance.sdk.component.utils.YoT.YFl("ToolUtils", "Exception while closing InputStream", e4);
                }
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (IllegalThreadStateException unused4) {
            bufferedReader = null;
        }
        return line;
    }

    /* JADX INFO: renamed from: vc */
    public static String m60164vc() {
        return AlY("ro.vivo.os.build.display.id") + "_" + AlY("ro.vivo.product.version");
    }

    /* JADX INFO: renamed from: wN */
    public static boolean m60165wN() {
        if (!f67552Sg) {
            try {
                Class.forName("miui.os.Build");
                YFl = true;
                f67552Sg = true;
                return true;
            } catch (Exception unused) {
                f67552Sg = true;
            }
        }
        return YFl;
    }
}
