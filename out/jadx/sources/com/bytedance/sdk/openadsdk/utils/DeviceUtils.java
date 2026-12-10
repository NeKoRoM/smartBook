package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.C6123GA;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6800tN;
import com.bytedance.sdk.openadsdk.core.NjR.C6637tN;
import com.bytedance.sdk.openadsdk.core.settings.AbstractC6776EH;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.json.C12918ad;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceUtils {

    /* JADX INFO: renamed from: GA */
    private static int f67428GA = 0;
    private static int NjR = 0;
    public static String YFl = "";
    private static int YoT;

    /* JADX INFO: renamed from: eT */
    private static int f67430eT;

    /* JADX INFO: renamed from: nc */
    private static int f67431nc;
    private static int qsH;

    /* JADX INFO: renamed from: Sg */
    private static volatile long f67429Sg = System.currentTimeMillis();

    /* JADX INFO: renamed from: tN */
    private static volatile boolean f67432tN = false;
    private static volatile boolean AlY = false;

    /* JADX INFO: renamed from: wN */
    private static volatile boolean f67434wN = false;

    /* JADX INFO: renamed from: vc */
    private static volatile boolean f67433vc = true;
    private static long DSW = 0;
    private static AtomicBoolean pDU = new AtomicBoolean(false);

    /* JADX INFO: loaded from: classes12.dex */
    public static class AudioInfoReceiver extends BroadcastReceiver {
        static final CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.YoT.DSW> YFl = new CopyOnWriteArrayList<>();

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Sg */
        public static void m60072Sg(Context context) {
            if (DeviceUtils.AlY || context == null) {
                return;
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                context.registerReceiver(new AudioInfoReceiver(), intentFilter);
                boolean unused = DeviceUtils.AlY = true;
            } catch (Throwable unused2) {
            }
        }

        /* JADX INFO: renamed from: Sg */
        public static void m60073Sg(com.bytedance.sdk.openadsdk.YoT.DSW dsw) {
            if (dsw == null) {
                return;
            }
            YFl.remove(dsw);
        }

        public static void YFl(com.bytedance.sdk.openadsdk.YoT.DSW dsw) {
            if (dsw != null) {
                CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.YoT.DSW> copyOnWriteArrayList = YFl;
                if (copyOnWriteArrayList.contains(dsw)) {
                    return;
                }
                copyOnWriteArrayList.add(dsw);
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            try {
                if (!"android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction())) {
                    if ("android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
                        int unused = DeviceUtils.YoT = intent.getIntExtra("state", 0);
                    }
                } else if (intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
                    int unused2 = DeviceUtils.f67431nc = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0);
                    Iterator<com.bytedance.sdk.openadsdk.YoT.DSW> it = YFl.iterator();
                    while (it.hasNext()) {
                        it.next().YFl(DeviceUtils.f67431nc);
                    }
                    if (DeviceUtils.NjR != 0) {
                        int unused3 = DeviceUtils.f67430eT = (int) ((((double) DeviceUtils.f67431nc) / ((double) DeviceUtils.NjR)) * 100.0d);
                    }
                }
            } catch (Exception unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.DeviceUtils$Sg */
    /* JADX INFO: loaded from: classes13.dex */
    static class C6953Sg extends BroadcastReceiver {
        C6953Sg() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                boolean unused = DeviceUtils.f67433vc = true;
            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                boolean unused2 = DeviceUtils.f67433vc = false;
            } else if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                long unused3 = DeviceUtils.f67429Sg = System.currentTimeMillis();
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class YFl extends BroadcastReceiver {
        private YFl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Sg */
        public static void m60074Sg(Context context) {
            int i3 = Build.VERSION.SDK_INT;
            if (context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                intentFilter.addAction("huawei.intent.action.POWER_MODE_CHANGED_ACTION");
                if (i3 >= 33) {
                    context.registerReceiver(new YFl(), intentFilter, 2);
                } else {
                    context.registerReceiver(new YFl(), intentFilter);
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || context == null) {
                return;
            }
            if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(intent.getAction())) {
                DeviceUtils.m60064qO(context);
            } else if ("huawei.intent.action.POWER_MODE_CHANGED_ACTION".equals(intent.getAction())) {
                int unused = DeviceUtils.f67428GA = intent.getIntExtra("state", 0) == 1 ? 1 : 0;
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.DeviceUtils$tN */
    public static class RunnableC6954tN implements Runnable {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v6, types: [com.bytedance.sdk.openadsdk.core.tN] */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1, types: [int] */
        /* JADX WARN: Type inference failed for: r3v3 */
        @Override // java.lang.Runnable
        public void run() {
            ?? r3;
            try {
                final AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(C6707lG.YFl());
                if (advertisingIdInfo != null) {
                    boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                    DeviceUtils.m60054Sg(advertisingIdInfo);
                    com.bytedance.sdk.openadsdk.core.settings.rkt.YFl(new AbstractC6776EH.YFl() { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.tN.1
                        @Override // com.bytedance.sdk.openadsdk.core.settings.AbstractC6776EH.YFl
                        /* JADX INFO: renamed from: Sg */
                        public void mo59620Sg() {
                            DeviceUtils.m60054Sg(advertisingIdInfo);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.settings.AbstractC6776EH.YFl
                        public void YFl() {
                            DeviceUtils.m60054Sg(advertisingIdInfo);
                        }
                    });
                    r3 = zIsLimitAdTrackingEnabled;
                } else {
                    r3 = -1;
                }
                if (r3 != -1) {
                    C6800tN.YFl(C6707lG.YFl()).YFl("limit_ad_track", r3);
                }
            } catch (IOException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.DeviceUtils", "getLmtTask error : signaling connection to Google Play Services failed.", e3);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.DeviceUtils", th.getMessage());
            }
        }
    }

    public static int AlY(Context context) {
        if (m60067tN(context)) {
            return 3;
        }
        return m60057Sg(context) ? 2 : 1;
    }

    public static String AlY() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    public static int DSW() {
        return f67431nc;
    }

    public static int DSW(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: EH */
    private static int m60049EH(Context context) {
        return YoT;
    }

    /* JADX INFO: renamed from: Ne */
    private static void m60052Ne(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        context.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/POWER_SAVE_MODE_OPEN"), false, new ContentObserver(null) { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.2
            @Override // android.database.ContentObserver
            public void onChange(boolean z2) {
                super.onChange(z2);
                DeviceUtils.m60064qO(applicationContext);
            }
        });
    }

    public static int NjR() {
        return NjR;
    }

    public static String NjR(Context context) {
        if (TextUtils.isEmpty(YFl)) {
            YFl = C6800tN.YFl(context).m59706Sg("framework_name", "");
        }
        return YFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m60054Sg(AdvertisingIdClient.Info info) {
        if (!C6707lG.AlY().dXO(C12918ad.f95392D0) || pDU.getAndSet(true)) {
            return;
        }
        String id = info.getId();
        if (TextUtils.isEmpty(id)) {
            return;
        }
        com.bytedance.sdk.openadsdk.Wwa.YFl.p152Sg.YFl.YFl().m58007Sg(id);
        com.bytedance.sdk.openadsdk.Wwa.YFl.p152Sg.YFl.YFl(id);
        C6637tN.YFl(id);
    }

    /* JADX INFO: renamed from: Sg */
    private static void m60055Sg(JSONObject jSONObject) throws JSONException {
        jSONObject.put("model", Build.MODEL);
        if (C6707lG.AlY().dXO(C12918ad.f95392D0)) {
            jSONObject.put(C12918ad.f95392D0, com.bytedance.sdk.openadsdk.Wwa.YFl.p152Sg.YFl.YFl().m58006Sg());
        }
    }

    @JProtect
    /* JADX INFO: renamed from: Sg */
    public static boolean m60056Sg() {
        if (SystemClock.elapsedRealtime() - DSW >= 20000) {
            DSW = SystemClock.elapsedRealtime();
            try {
                PowerManager powerManager = (PowerManager) C6707lG.YFl().getSystemService("power");
                if (powerManager != null) {
                    f67433vc = powerManager.isInteractive();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.DeviceUtils", th.getMessage());
            }
        }
        return f67433vc;
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m60057Sg(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void Wwa(Context context) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            NjR = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            f67431nc = streamVolume;
            f67430eT = (int) ((((double) streamVolume) / ((double) NjR)) * 100.0d);
        } catch (Throwable unused) {
        }
    }

    public static long YFl() {
        return f67429Sg;
    }

    @JProtect
    public static JSONObject YFl(Context context, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sys_adb_status", m60069vc(context));
            YFl(jSONObject);
            jSONObject.put("type", AlY(context));
            jSONObject.put(C12918ad.f95495y, 1);
            jSONObject.put(CommonUrlParts.OS_VERSION, Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("conn_type", Sco.YoT(context));
            jSONObject.put(CommonUrlParts.APP_SET_ID, com.bytedance.sdk.openadsdk.core.settings.AlY.m59613tN());
            jSONObject.put(CommonUrlParts.APP_SET_ID_SCOPE, com.bytedance.sdk.openadsdk.core.settings.AlY.m59611Sg());
            jSONObject.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.AlY.AlY());
            jSONObject.put(CommonUrlParts.SCREEN_WIDTH, C6957GS.m60089tN(context));
            jSONObject.put(CommonUrlParts.SCREEN_HEIGHT, C6957GS.AlY(context));
            jSONObject.put("sec_did", C6637tN.DSW());
            InterfaceC6798vc interfaceC6798vcAlY = C6707lG.AlY();
            if (interfaceC6798vcAlY.dXO("boot")) {
                jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                jSONObject.put("power_on_time", String.valueOf(SystemClock.elapsedRealtime()));
            }
            jSONObject.put(CommonUrlParts.UUID, com.bytedance.sdk.openadsdk.core.YoT.m58979tN(context));
            jSONObject.put("rom_version", C6973bZ.YFl());
            jSONObject.put("sys_compiling_time", com.bytedance.sdk.openadsdk.core.YoT.m58978Sg(context));
            jSONObject.put("timezone", Sco.Wwa());
            jSONObject.put("language", com.bytedance.sdk.openadsdk.core.YoT.YFl());
            jSONObject.put("carrier_name", C6969YI.YFl());
            jSONObject.put("total_mem", String.valueOf(Long.parseLong(z2 ? Sco.YFl(context) : Sco.m60108Sg(context)) * 1024));
            jSONObject.put("locale_language", AlY());
            jSONObject.put("screen_bright", Math.ceil(m60070wN() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !m60056Sg() ? 1 : 0);
            jSONObject.put("cpu_num", DSW.YFl(context));
            jSONObject.put("cpu_max_freq", DSW.m60047Sg(context));
            jSONObject.put("cpu_min_freq", DSW.m60048tN(context));
            C6986wN.YFl YFl2 = C6986wN.YFl();
            jSONObject.put("battery_remaining_pct", (int) YFl2.f67579Sg);
            jSONObject.put("is_charging", YFl2.YFl);
            jSONObject.put("total_space", String.valueOf(Sco.m60121tN(context)));
            jSONObject.put("free_space_in", String.valueOf(Sco.AlY(context)));
            jSONObject.put("sdcard_size", String.valueOf(Sco.m60131wN(context)));
            jSONObject.put("rooted", Sco.m60127vc(context));
            jSONObject.put("enable_assisted_clicking", m60068vc());
            jSONObject.put("force_language", C6133qO.YFl(context, "tt_choose_language"));
            jSONObject.put("airplane", DSW(context));
            jSONObject.put("darkmode", pDU(context));
            jSONObject.put("headset", m60049EH(context));
            jSONObject.put("ringmute", qsH(context));
            jSONObject.put("screenscale", rkt(context));
            jSONObject.put("volume", qsH());
            jSONObject.put("low_power_mode", m60061lG(context));
            if (interfaceC6798vcAlY.dXO("mnc")) {
                jSONObject.put("mnc", C6969YI.m60142tN());
            }
            if (interfaceC6798vcAlY.dXO("mcc")) {
                jSONObject.put("mcc", C6969YI.m60141Sg());
            }
            jSONObject.put("act", com.bytedance.sdk.openadsdk.core.act.YFl.m59079Sg(context));
            jSONObject.put("act_event", com.bytedance.sdk.openadsdk.core.act.YFl.YFl());
            String strAlY = C6637tN.AlY();
            C6637tN.m58947wN();
            if (!TextUtils.isEmpty(strAlY)) {
                jSONObject.put("sof_chara", strAlY);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static void YFl(Context context) {
        if (f67432tN) {
            return;
        }
        try {
            C6953Sg c6953Sg = new C6953Sg();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            context.getApplicationContext().registerReceiver(c6953Sg, intentFilter);
            f67432tN = true;
        } catch (Throwable unused) {
        }
    }

    private static void YFl(JSONObject jSONObject) throws JSONException {
        m60055Sg(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int aIu(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            String str = Build.MANUFACTURER;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("HUAWEI")) {
                return ((PowerManager) context.getSystemService("power")).isPowerSaveMode() ? 1 : 0;
            }
            return wXo(context);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: eT */
    public static void m60059eT() {
        try {
            int ringerMode = ((AudioManager) C6707lG.YFl().getSystemService("audio")).getRingerMode();
            if (ringerMode == 2) {
                qsH = 1;
            } else if (ringerMode == 1) {
                qsH = 2;
            } else {
                qsH = 0;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: eT */
    public static void m60060eT(Context context) {
        Context applicationContext;
        if (f67434wN || context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        try {
            if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
                m60052Ne(applicationContext);
            } else {
                YFl.m60074Sg(applicationContext);
            }
            f67434wN = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: lG */
    private static int m60061lG(Context context) {
        return f67428GA;
    }

    @JProtect
    /* JADX INFO: renamed from: nc */
    public static void m60062nc() {
        new RunnableC6954tN().run();
        Context contextYFl = C6707lG.YFl();
        if (contextYFl != null) {
            C6800tN.YFl(contextYFl).YFl("cpu_count", DSW.YFl());
            C6800tN.YFl(contextYFl).YFl("cpu_max_frequency", DSW.YFl(DSW.YFl()));
            C6800tN.YFl(contextYFl).YFl("cpu_min_frequency", DSW.m60046Sg(DSW.YFl()));
            String strNjR = Sco.NjR();
            if (strNjR != null) {
                C6800tN.YFl(contextYFl).YFl("total_memory", strNjR);
            }
            C6800tN.YFl(contextYFl).YFl("total_internal_storage", Sco.m60117nc());
            C6800tN.YFl(contextYFl).YFl("free_internal_storage", C6123GA.YFl());
            C6800tN.YFl(contextYFl).YFl("total_sdcard_storage", Sco.m60112eT());
            C6800tN.YFl(contextYFl).YFl("is_root", Sco.YoT() ? 1 : 0);
            if (TextUtils.isEmpty(NjR(contextYFl))) {
                try {
                    Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
                    YFl = "unity";
                } catch (ClassNotFoundException unused) {
                    YFl = "native";
                }
                C6800tN.YFl(contextYFl).YFl("framework_name", YFl);
            }
            m60059eT();
            Wwa(contextYFl);
            f67428GA = aIu(contextYFl);
        }
    }

    /* JADX INFO: renamed from: nc */
    public static void m60063nc(Context context) {
        AudioInfoReceiver.m60072Sg(context);
    }

    private static int pDU(Context context) {
        try {
            int i3 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
            if (i3 == 32) {
                return 1;
            }
            return i3 == 16 ? 0 : -1;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qO */
    public static void m60064qO(Context context) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        C6979mn.m60174Sg(new com.bytedance.sdk.component.qsH.qsH("DeviceUtils_get_low_power_mode") { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.1
            @Override // java.lang.Runnable
            public void run() {
                int unused = DeviceUtils.f67428GA = DeviceUtils.aIu(applicationContext);
            }
        });
    }

    public static int qsH() {
        return f67430eT;
    }

    public static int qsH(Context context) {
        return qsH;
    }

    private static float rkt(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: tN */
    public static int m60065tN() {
        return C6800tN.YFl(C6707lG.YFl()).m59704Sg("limit_ad_track", -1);
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m60067tN(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vc */
    public static int m60068vc() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) C6707lG.YFl().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        return accessibilityManager.isEnabled() ? 1 : 0;
    }

    /* JADX INFO: renamed from: vc */
    public static int m60069vc(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", -1);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.DeviceUtils", th.getMessage());
            return -1;
        }
    }

    /* JADX INFO: renamed from: wN */
    public static float m60070wN() {
        int i3 = -1;
        try {
            Context contextYFl = C6707lG.YFl();
            if (contextYFl != null) {
                i3 = Settings.System.getInt(contextYFl.getContentResolver(), "screen_brightness", -1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.DeviceUtils", th.getMessage());
        }
        if (i3 < 0) {
            return -1.0f;
        }
        return Math.round((i3 / 255.0f) * 10.0f) / 10.0f;
    }

    /* JADX INFO: renamed from: wN */
    public static JSONObject m60071wN(Context context) {
        return YFl(context, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    private static int wXo(Context context) {
        try {
            String str = Build.MANUFACTURER;
            int i3 = 1;
            if (str.equalsIgnoreCase("XIAOMI")) {
                if (Settings.System.getInt(context.getContentResolver(), "POWER_SAVE_MODE_OPEN") != 1) {
                    i3 = 0;
                }
            } else {
                if (!str.equalsIgnoreCase("HUAWEI")) {
                    return 0;
                }
                if (Settings.System.getInt(context.getContentResolver(), "SmartModeStatus") != 4) {
                    i3 = 0;
                }
            }
            return i3;
        } catch (Throwable unused) {
            return -1;
        }
    }
}
