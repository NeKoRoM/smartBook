package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6124Ne;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.openadsdk.common.C6450Sg;
import com.bytedance.sdk.openadsdk.common.C6461tN;
import com.bytedance.sdk.openadsdk.core.C6594EH;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6708mn;
import com.bytedance.sdk.openadsdk.core.C6800tN;
import com.bytedance.sdk.openadsdk.core.model.C6736wN;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.multipro.C6885tN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.google.android.gms.drive.DriveFile;
import com.json.C14107tj;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class Sco {

    /* JADX INFO: renamed from: EH */
    private static String f67526EH;

    /* JADX INFO: renamed from: GA */
    private static final byte[] f67527GA;
    public static Integer YFl;
    private static final byte[] YoT;

    /* JADX INFO: renamed from: eT */
    private static final HashSet<String> f67529eT;
    private static String pDU;

    /* JADX INFO: renamed from: Sg */
    private static final ExecutorService f67528Sg = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: tN */
    private static volatile boolean f67531tN = false;
    private static final AtomicInteger AlY = new AtomicInteger(0);

    /* JADX INFO: renamed from: wN */
    private static volatile String f67533wN = "";

    /* JADX INFO: renamed from: vc */
    private static final ReentrantLock f67532vc = new ReentrantLock();
    private static String DSW = null;
    private static String qsH = null;
    private static String NjR = null;

    /* JADX INFO: renamed from: nc */
    private static final HashSet<String> f67530nc = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.Sco$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static class RunnableC69591 implements Runnable {
        RunnableC69591() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(Sco.f67533wN)) {
                    com.bytedance.sdk.component.NjR.AlY alY = new com.bytedance.sdk.component.NjR.AlY(C6707lG.YFl());
                    alY.setWebViewClient(new com.bytedance.sdk.component.NjR.AlY.YFl());
                    String unused = Sco.f67533wN = alY.getUserAgentString();
                }
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", "", e3);
            } catch (NoClassDefFoundError e4) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", "", e4);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.Sco$Sg */
    /* JADX INFO: loaded from: classes.dex */
    public static class C6961Sg {

        /* JADX INFO: renamed from: Sg */
        public final int f67534Sg;
        public final ComponentName YFl;

        public C6961Sg(ComponentName componentName, int i3) {
            this.YFl = componentName;
            this.f67534Sg = i3;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class YFl implements Callable<String> {
        private final int YFl;

        YFl(int i3) {
            this.YFl = i3;
        }

        /* JADX INFO: renamed from: Sg */
        private String m60135Sg() {
            String property;
            Throwable th;
            try {
                property = System.getProperty("http.agent");
                if (property != null) {
                    try {
                        if (!"unKnow".equals(property)) {
                            if (C6863Sg.m59812tN()) {
                                com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_ua_data", "android_system_ua", property);
                            } else {
                                C6800tN.YFl(C6707lG.YFl()).YFl("android_system_ua", property);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        com.bytedance.sdk.component.utils.YoT.YFl("getUA", "e:" + th.getMessage());
                    }
                }
            } catch (Throwable th3) {
                property = "unKnow";
                th = th3;
            }
            return property;
        }

        /* JADX INFO: renamed from: tN */
        private synchronized String m60136tN() {
            final String[] strArr;
            strArr = new String[]{"unKnow"};
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.Sco.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = Sco.UZM();
                    String str = strArr[0];
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(2L, TimeUnit.SECONDS);
            } catch (InterruptedException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", e3.getMessage());
            }
            return strArr[0];
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public synchronized String call() throws Exception {
            String strM60135Sg;
            try {
                strM60135Sg = "unKnow";
                int i3 = this.YFl;
                if (i3 == 1) {
                    strM60135Sg = m60136tN();
                } else if (i3 == 2) {
                    strM60135Sg = m60135Sg();
                }
            } catch (Throwable th) {
                throw th;
            }
            return strM60135Sg;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        f67529eT = hashSet;
        hashSet.addAll(Arrays.asList("America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"));
        YFl = null;
        YoT = new byte[]{108, 111, 97, 100, 105, 110, 103};
        f67527GA = new byte[]{97, 114, 98, 105, 116, 114, 97, 103, 101};
    }

    public static long AlY(Context context) {
        return C6800tN.YFl(context).m59705Sg("free_internal_storage", 0L).longValue();
    }

    public static String AlY() {
        return C6958Ne.YFl();
    }

    public static String AlY(String str) {
        return YFl(str, false);
    }

    public static boolean AlY(int i3) {
        return i3 == 4;
    }

    public static boolean AlY(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        return wwa != null && wwa.mo59320ko() == 3 && wwa.mo59311iY() && (wwa.mo59236Bh() == 4 || wwa.mo59236Bh() == 5);
    }

    public static int DSW(int i3) {
        if (i3 == 1) {
            return 0;
        }
        if (i3 == 4) {
            return 1;
        }
        if (i3 == 5) {
            return 4;
        }
        if (i3 != 6) {
            return i3;
        }
        return 5;
    }

    public static synchronized String DSW() {
        try {
            if (TextUtils.isEmpty(NjR) && C6707lG.YFl() != null) {
                try {
                    PackageInfo packageInfo = C6707lG.YFl().getPackageManager().getPackageInfo(m60132wN(), 0);
                    qsH = String.valueOf(packageInfo.versionCode);
                    NjR = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", "ToolUtils getVersionName throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return NjR;
    }

    public static String DSW(@NonNull Context context) {
        try {
            return (Build.VERSION.SDK_INT >= 24 ? context.getResources().getConfiguration().getLocales().get(0) : Locale.getDefault()).getLanguage();
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", e3.toString());
            return "";
        }
    }

    public static String DSW(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }

    /* JADX INFO: renamed from: EH */
    public static String m60099EH() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", e3.toString());
            return "";
        }
    }

    /* JADX INFO: renamed from: GA */
    public static String m60100GA() {
        return String.format("https://%s", "log.byteoversea.com/service/2/app_log_test/");
    }

    /* JADX INFO: renamed from: GA */
    public static void m60101GA(Context context) {
        try {
            AtomicInteger atomicInteger = AlY;
            if (atomicInteger.get() != 0) {
                return;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            boolean zIsEnabled = accessibilityManager.isEnabled();
            boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (!zIsEnabled || !zIsTouchExplorationEnabled) {
                atomicInteger.set(2);
            } else {
                atomicInteger.set(1);
                C6897tN.YFl().m59903tN();
            }
        } catch (Exception unused) {
            AlY.set(2);
        }
    }

    public static String NjR() {
        return m60124tN("MemTotal");
    }

    public static boolean NjR(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
        }
    }

    public static boolean NjR(String str) {
        if (com.bytedance.sdk.openadsdk.core.pDU.m59525wN()) {
            return true;
        }
        com.bytedance.sdk.component.utils.YoT.m57490Sg("You must use method '" + str + "' after initialization, please check.");
        return false;
    }

    /* JADX INFO: renamed from: Sg */
    public static int m60103Sg(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (wwa == null) {
            return -1;
        }
        int iMo59283Uv = wwa.mo59283Uv();
        int i3 = 1;
        if (iMo59283Uv == 1) {
            return 2;
        }
        if (iMo59283Uv == 3) {
            return 4;
        }
        if (iMo59283Uv != 5) {
            i3 = 7;
            if (iMo59283Uv != 7) {
                return iMo59283Uv != 8 ? -1 : 5;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: Sg */
    public static long m60104Sg(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: Sg */
    public static C6961Sg m60105Sg(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
            return new C6961Sg(null, 0);
        }
        ActivityInfo activityInfo = listQueryIntentActivities.get(0).activityInfo;
        return (activityInfo == null || TextUtils.isEmpty(activityInfo.packageName) || TextUtils.isEmpty(activityInfo.name)) ? new C6961Sg(null, listQueryIntentActivities.size()) : new C6961Sg(new ComponentName(activityInfo.packageName, activityInfo.name), listQueryIntentActivities.size());
    }

    /* JADX INFO: renamed from: Sg */
    public static String m60106Sg() {
        String str = "unKnow";
        C6885tN.YFl(C6707lG.YFl());
        try {
            String strM59807Sg = C6863Sg.m59812tN() ? com.bytedance.sdk.openadsdk.multipro.AlY.YFl.m59807Sg("sp_multi_ua_data", "android_system_ua", "unKnow") : C6800tN.YFl(C6707lG.YFl()).m59706Sg("android_system_ua", "unKnow");
            if (strM59807Sg != null && !"unKnow".equals(strM59807Sg)) {
                return strM59807Sg;
            }
            FutureTask futureTask = new FutureTask(new YFl(2));
            f67528Sg.execute(futureTask);
            str = (String) futureTask.get(500L, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
        }
        com.bytedance.sdk.component.utils.YoT.YFl("getUA", " getAndroidSystemUA userAgent".concat(String.valueOf(str)));
        return str;
    }

    /* JADX INFO: renamed from: Sg */
    public static String m60107Sg(int i3) {
        if (i3 == 1) {
            return "embeded_ad_landingpage";
        }
        if (i3 == 2) {
            return "banner_ad_landingpage";
        }
        if (i3 == 3) {
            return "interaction_landingpage";
        }
        if (i3 == 4) {
            return "splash_ad_landingpage";
        }
        if (i3 != 5) {
            return i3 != 7 ? "unknow" : "rewarded_video_landingpage";
        }
        return "fullscreen_interstitial_ad";
    }

    /* JADX INFO: renamed from: Sg */
    public static String m60108Sg(Context context) {
        return C6800tN.YFl(context).m59706Sg("total_memory", "0");
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m60109Sg(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String UZM() {
        try {
            WebView webView = new WebView(C6707lG.YFl());
            webView.setWebViewClient(new com.bytedance.sdk.component.NjR.AlY.YFl());
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString != null && !"unKnow".equals(userAgentString)) {
                if (C6863Sg.m59812tN()) {
                    com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_ua_data", "webview_ua", userAgentString);
                } else {
                    C6800tN.YFl(C6707lG.YFl()).YFl("webview_ua", userAgentString);
                }
            }
            return userAgentString;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("getUA", "e:" + th.getMessage());
            return "unKnow";
        }
    }

    public static String Wwa() {
        int i3 = -m60115lG();
        return i3 >= 0 ? "Etc/GMT+".concat(String.valueOf(i3)) : "Etc/GMT".concat(String.valueOf(i3));
    }

    public static int YFl(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 2;
            case "rewarded_video":
                return 7;
            case "open_ad":
            case "cache_splash_ad":
                return 4;
            case "fullscreen_interstitial_ad":
                return 5;
            case "interaction":
                return 3;
            default:
                return 1;
        }
    }

    public static Intent YFl(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(DriveFile.MODE_READ_ONLY);
        return launchIntentForPackage;
    }

    public static C6461tN YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, com.bytedance.sdk.component.NjR.AlY alY, Context context, String str) {
        int iMo59236Bh = wwa.mo59236Bh();
        if (!wwa.mo59311iY() || (iMo59236Bh != 1 && iMo59236Bh != 3)) {
            return null;
        }
        alY.YFl(true, (View) new C6450Sg(context));
        return new C6461tN(wwa, alY, str, false);
    }

    public static String YFl(int i3) {
        if (i3 == 1) {
            return "embeded_ad";
        }
        if (i3 == 2) {
            return "banner_ad";
        }
        if (i3 == 3) {
            return "interaction";
        }
        if (i3 == 4) {
            return "open_ad";
        }
        if (i3 == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i3 != 7) {
            return null;
        }
        return "rewarded_video";
    }

    public static String YFl(Context context) {
        String strM59706Sg = C6800tN.YFl(context).m59706Sg("total_memory", (String) null);
        if (strM59706Sg == null || m60104Sg(strM59706Sg) <= 0) {
            strM59706Sg = m60124tN("MemTotal");
            if (m60104Sg(strM59706Sg) <= 0) {
                strM59706Sg = qsH();
            }
            C6800tN.YFl(context).YFl("total_memory", strM59706Sg);
        }
        return strM59706Sg;
    }

    public static String YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (wwa == null) {
            return null;
        }
        try {
            return m60123tN(wwa.mo59283Uv());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String YFl(@NonNull String str, boolean z2) {
        String str2;
        String strMo59672pq = C6707lG.AlY().mo59672pq();
        if (!TextUtils.isEmpty(strMo59672pq)) {
            String strYFl = "https://" + strMo59672pq + str;
            if (C6982pq.YFl() && !z2) {
                strYFl = C6982pq.YFl(strYFl);
            }
            return z2 ? YoT(strYFl) : strYFl;
        }
        int iRkt = rkt();
        if (iRkt == 1) {
            str2 = "https://pangolin16.sgsnssdk.com" + str;
        } else if (iRkt == 2) {
            str2 = "https://pangolin16.sgsnssdk.com" + str;
        } else {
            str2 = "https://pangolin16.isnssdk.com" + str;
        }
        return !z2 ? C6982pq.YFl(str2) : YoT(str2);
    }

    public static JSONObject YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, long j3, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
        if (wwa == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, wwa.mo59374zz());
            jSONObject.put("buffers_time", j3);
            C5500Sg c5500SgBPI = wwa.BPI();
            if (c5500SgBPI != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, c5500SgBPI.m55716K());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, c5500SgBPI.m55728i());
            }
            YFl(jSONObject, yFl);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", "getVideoAction json error", e3);
        }
        return jSONObject;
    }

    public static JSONObject YFl(boolean z2, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, long j3, long j4, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, wwa.mo59374zz());
            jSONObject.put("load_time", j3);
            C5500Sg c5500SgBPI = wwa.BPI();
            if (c5500SgBPI != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, c5500SgBPI.m55716K());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, c5500SgBPI.m55728i());
            }
            if (!z2) {
                jSONObject.put("error_code", j4);
                if (TextUtils.isEmpty(str)) {
                    str = "unknown";
                }
                jSONObject.put("error_message", str);
            }
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", "getVideoDownload json error", e3);
        }
        return jSONObject;
    }

    public static void YFl(@NonNull com.bytedance.sdk.openadsdk.core.model.Wwa wwa, @NonNull View view) {
    }

    public static void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, com.bytedance.sdk.component.NjR.AlY alY) {
        C6736wN c6736wNMo59333nc;
        if (wwa == null || alY == null) {
            return;
        }
        int iMo59236Bh = wwa.mo59236Bh();
        if (wwa.mo59311iY()) {
            if ((iMo59236Bh == 2 || iMo59236Bh == 3 || iMo59236Bh == 5) && (c6736wNMo59333nc = wwa.mo59333nc()) != null) {
                alY.YFl(true, c6736wNMo59333nc.AlY(), c6736wNMo59333nc.m59515wN(), c6736wNMo59333nc.m59514vc(), c6736wNMo59333nc.DSW(), c6736wNMo59333nc.m59512tN());
            }
        }
    }

    public static void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str) {
        if (wwa != null) {
            try {
                String strCqy = wwa.Cqy();
                if (TextUtils.isEmpty(strCqy) && wwa.mo59237Bn() != null && wwa.mo59237Bn().m59422tN() == 1 && !TextUtils.isEmpty(wwa.mo59237Bn().m59420Sg())) {
                    strCqy = wwa.mo59237Bn().m59420Sg();
                }
                String str2 = strCqy;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                C6708mn.YFl(C6707lG.YFl(), str2, wwa, YFl(str), str, false);
            } catch (Throwable unused) {
            }
        }
    }

    public static void YFl(String str, String str2, Context context) {
        if (TextUtils.isEmpty(str2) || !NjR(context)) {
            return;
        }
        int length = str2.length();
        int i3 = 1;
        int i4 = length % 3572 == 0 ? length / 3572 : (length / 3572) + 1;
        int i5 = 3572;
        int i6 = 0;
        while (i3 <= i4) {
            if (i5 >= length) {
                Log.d(str, i4 + "-" + i3 + StringUtils.PROCESS_POSTFIX_DELIMITER + str2.substring(i6));
                return;
            }
            Log.d(str, i4 + "-" + i3 + StringUtils.PROCESS_POSTFIX_DELIMITER + str2.substring(i6, i5));
            i3++;
            i6 = i5;
            i5 += 3572;
        }
    }

    public static void YFl(StringBuilder sb, String str, String str2) {
        int iIndexOf;
        if (sb == null || TextUtils.isEmpty(str) || (iIndexOf = sb.indexOf(str)) <= 0) {
            return;
        }
        sb.replace(iIndexOf, str.length() + iIndexOf, str2);
    }

    public static void YFl(JSONObject jSONObject) {
        int iIntValue;
        try {
            Pair<String, Long> pairAlY = com.bytedance.sdk.openadsdk.core.NjR.AlY("oem_store");
            int i3 = -1;
            if (pairAlY != null && ((iIntValue = Integer.valueOf((String) pairAlY.first).intValue()) != -2 || System.currentTimeMillis() - ((Long) pairAlY.second).longValue() < com.bytedance.sdk.openadsdk.aIu.YFl.YFl("oem_store_state_time", 259200000))) {
                i3 = iIntValue;
            }
            jSONObject.put("oem_store", i3);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", th.getMessage());
        }
    }

    private static void YFl(JSONObject jSONObject, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFl) {
        if (jSONObject.has(CampaignEx.JSON_KEY_VIDEO_RESOLUTION) || yFl == null) {
            return;
        }
        try {
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(yFl.AlY()), Integer.valueOf(yFl.mo55362wN())));
        } catch (Throwable unused) {
        }
    }

    public static boolean YFl() {
        return (C6594EH.YFl() == null || C6594EH.YFl().AlY()) ? false : true;
    }

    public static boolean YFl(Context context, Intent intent) {
        return m60120tN(context, intent) > 0;
    }

    /* JADX INFO: renamed from: YI */
    private static boolean m60110YI() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int YoT(Context context) {
        return DSW(C6124Ne.YFl(context, 0L));
    }

    private static String YoT(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter(C14107tj.SESSION_HISTORY_KEY_AD_ID, "1371").appendQueryParameter("device_platform", "android").appendQueryParameter("version_code", m60128vc()).toString();
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", e3.getMessage());
            return str;
        }
    }

    public static boolean YoT() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String aIu() {
        String str = pDU;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(YoT);
        pDU = str2;
        return str2;
    }

    /* JADX INFO: renamed from: eT */
    public static long m60112eT() {
        try {
            if (!m60110YI()) {
                return 0L;
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", th.getMessage());
            return 0L;
        }
    }

    /* JADX INFO: renamed from: eT */
    public static long m60113eT(Context context) {
        int i3 = -1;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                i3 = context.getApplicationInfo().minSdkVersion;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", th.getMessage());
        }
        return i3;
    }

    /* JADX INFO: renamed from: lG */
    public static int m60115lG() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    /* JADX INFO: renamed from: nc */
    public static int m60116nc(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", th.getMessage());
            return -1;
        }
    }

    /* JADX INFO: renamed from: nc */
    public static long m60117nc() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: nc */
    public static void m60118nc(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        com.bytedance.sdk.component.utils.YoT.m57490Sg("You should use method '" + str + "' on the asynchronous thread,it may cause anr, please check.");
    }

    public static int pDU(Context context) {
        List<ResolveInfo> listQueryIntentActivities;
        Integer num = YFl;
        if (num != null) {
            return num.intValue();
        }
        if (context == null || (listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com")), 0)) == null) {
            return 0;
        }
        int size = listQueryIntentActivities.size();
        YFl = Integer.valueOf(size);
        return size;
    }

    public static String pDU() {
        int iRkt = rkt();
        return (iRkt == 1 || iRkt == 2) ? "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/renderer/package_sg.json" : "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-va/renderer/package_va.json";
    }

    /* JADX INFO: renamed from: qO */
    public static boolean m60119qO() {
        return AlY.get() == 1;
    }

    public static String qsH() {
        try {
            ActivityManager activityManager = (ActivityManager) C6707lG.YFl().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            long j3 = memoryInfo.totalMem;
            if (j3 > 0) {
                return String.valueOf(j3 / 1024);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void qsH(final String str) {
        C6897tN.YFl();
        C6897tN.YFl("reportMultiLog", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.utils.Sco.2
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                if (Sco.f67531tN || !C6707lG.AlY().mo59632Ld()) {
                    return null;
                }
                boolean unused = Sco.f67531tN = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error", str);
                return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("reportMultiLog").m59842Sg(jSONObject.toString());
            }
        });
    }

    public static boolean qsH(int i3) {
        if (i3 <= 0) {
            return false;
        }
        return i3 >= 100 || new Random(System.currentTimeMillis()).nextInt(100) + 1 <= i3;
    }

    public static boolean qsH(Context context) {
        if (context != null) {
            return !(context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30);
        }
        throw new IllegalArgumentException("params context is null");
    }

    public static int rkt() {
        try {
            String id = TimeZone.getDefault().getID();
            if (f67530nc.contains(id)) {
                return 2;
            }
            if (id != null && id.startsWith("Asia/")) {
                return 2;
            }
            if (id == null || !id.startsWith("Europe/")) {
                return (id == null || !id.startsWith("America/") || f67529eT.contains(id)) ? 3 : 5;
            }
            return 4;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", th.toString());
            return 0;
        }
    }

    /* JADX INFO: renamed from: tN */
    public static int m60120tN(Context context, Intent intent) {
        if (intent == null) {
            return 0;
        }
        try {
            return context.getPackageManager().queryIntentActivities(intent, 65536).size();
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: tN */
    public static long m60121tN(Context context) {
        return C6800tN.YFl(context).m59705Sg("total_internal_storage", 0L).longValue();
    }

    /* JADX INFO: renamed from: tN */
    public static String m60122tN() {
        if (!TextUtils.isEmpty(f67533wN)) {
            return f67533wN;
        }
        C6885tN.YFl(C6707lG.YFl());
        String strYFl = com.bytedance.sdk.openadsdk.core.NjR.YFl("sdk_local_web_ua", 86400000L);
        f67533wN = strYFl;
        if (TextUtils.isEmpty(strYFl)) {
            ReentrantLock reentrantLock = f67532vc;
            try {
                if (reentrantLock.tryLock()) {
                    try {
                        if (TextUtils.isEmpty(f67533wN)) {
                            f67533wN = WebSettings.getDefaultUserAgent(C6707lG.YFl());
                        }
                        com.bytedance.sdk.openadsdk.core.NjR.YFl("sdk_local_web_ua", f67533wN);
                        reentrantLock.unlock();
                    } catch (Exception e3) {
                        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", "", e3);
                        f67532vc.unlock();
                    } catch (NoClassDefFoundError e4) {
                        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", "", e4);
                        f67532vc.unlock();
                    }
                }
            } catch (Throwable th) {
                f67532vc.unlock();
                throw th;
            }
        }
        return f67533wN;
    }

    /* JADX INFO: renamed from: tN */
    public static String m60123tN(int i3) {
        if (i3 == 1) {
            return "banner_ad";
        }
        if (i3 == 2) {
            return "interaction";
        }
        if (i3 == 3 || i3 == 4) {
            return "open_ad";
        }
        if (i3 != 7) {
            return i3 != 8 ? "embeded_ad" : "fullscreen_interstitial_ad";
        }
        return "rewarded_video";
    }

    /* JADX INFO: renamed from: tN */
    public static String m60124tN(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String line;
        try {
            fileReader = new FileReader(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO);
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", th.getMessage());
                            return null;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                        }
                    }
                } while (!line.contains(str));
                if (line == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused4) {
                    }
                    return null;
                }
                String str2 = line.split("\\s+")[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused5) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused6) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m60125tN(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(DriveFile.MODE_READ_ONLY);
                }
                C6125Sg.YFl(context, intent, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m60126tN(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (wwa == null) {
            return true;
        }
        int iMo59637Sg = C6707lG.AlY().mo59637Sg(wwa.mo59319kU());
        int iM57470tN = C6122EH.m57470tN(C6707lG.YFl());
        if (iMo59637Sg == 1) {
            return AlY(iM57470tN);
        }
        if (iMo59637Sg == 2) {
            return m60134wN(iM57470tN) || AlY(iM57470tN) || m60129vc(iM57470tN);
        }
        if (iMo59637Sg != 3) {
            return iMo59637Sg != 5 || AlY(iM57470tN) || m60129vc(iM57470tN);
        }
        return false;
    }

    /* JADX INFO: renamed from: vc */
    public static int m60127vc(Context context) {
        return C6800tN.YFl(context).m59704Sg("is_root", -1);
    }

    /* JADX INFO: renamed from: vc */
    public static synchronized String m60128vc() {
        try {
            if (TextUtils.isEmpty(qsH) && C6707lG.YFl() != null) {
                try {
                    PackageInfo packageInfo = C6707lG.YFl().getPackageManager().getPackageInfo(m60132wN(), 0);
                    qsH = String.valueOf(packageInfo.versionCode);
                    NjR = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", "ToolUtils getVersionCode throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return qsH;
    }

    /* JADX INFO: renamed from: vc */
    public static boolean m60129vc(int i3) {
        return i3 == 6;
    }

    /* JADX INFO: renamed from: vc */
    public static boolean m60130vc(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: wN */
    public static long m60131wN(Context context) {
        return C6800tN.YFl(context).m59705Sg("total_sdcard_storage", 0L).longValue();
    }

    /* JADX INFO: renamed from: wN */
    public static synchronized String m60132wN() {
        Context contextYFl;
        try {
            if (TextUtils.isEmpty(DSW) && (contextYFl = C6707lG.YFl()) != null) {
                try {
                    DSW = contextYFl.getPackageName();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAD.ToolUtils", "ToolUtils getPackageName throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return DSW;
    }

    /* JADX INFO: renamed from: wN */
    public static String m60133wN(String str) {
        if (TextUtils.isEmpty(str)) {
            str = C6707lG.AlY().mo59667mn();
        }
        if (TextUtils.isEmpty(str)) {
            return rkt() == 2 ? "https://log.sgsnssdk.com/service/2/app_log/" : "https://log-mva.isnssdk.com/service/2/app_log/";
        }
        return !str.startsWith("http") ? "https://".concat(str) : str;
    }

    /* JADX INFO: renamed from: wN */
    public static boolean m60134wN(int i3) {
        return i3 == 5;
    }

    public static String wXo() {
        String str = f67526EH;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(f67527GA);
        f67526EH = str2;
        return str2;
    }
}
