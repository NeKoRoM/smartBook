package com.mbridge.msdk.foundation.tools;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebEnvCheckEntry;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.f */
/* JADX INFO: loaded from: classes13.dex */
public class C16508f {

    /* JADX INFO: renamed from: a */
    public static volatile String f123604a = null;

    /* JADX INFO: renamed from: b */
    public static String f123605b = null;

    /* JADX INFO: renamed from: c */
    public static boolean f123606c = false;

    /* JADX INFO: renamed from: d */
    public static int f123607d = 0;

    /* JADX INFO: renamed from: e */
    private static String f123608e = "";

    /* JADX INFO: renamed from: f */
    private static boolean f123609f = false;

    /* JADX INFO: renamed from: g */
    private static String f123610g = "";

    /* JADX INFO: renamed from: h */
    private static boolean f123611h;

    /* JADX INFO: renamed from: i */
    private static boolean f123612i;

    /* JADX INFO: renamed from: a */
    public static int m113128a() {
        return f123607d;
    }

    /* JADX INFO: renamed from: a */
    public static void m113129a(int i3) {
        f123607d = i3;
    }

    /* JADX INFO: renamed from: a */
    public static void m113130a(final Context context) {
        new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.f.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID) && AbstractC16312b.m112004a()) {
                    try {
                        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                        C16508f.m113132a(advertisingIdInfo.getId());
                        C16508f.f123607d = advertisingIdInfo.isLimitAdTrackingEnabled() ? 1 : 0;
                        C16508f.m113131a(context, advertisingIdInfo.getId(), C16508f.f123607d);
                    } catch (Exception unused) {
                        C16489af.m112971d("DomainSameDiTool", "GET ADID ERROR TRY TO GET FROM GOOGLE PLAY APP");
                        try {
                            C16504b.a aVarM113118a = new C16504b().m113118a(context);
                            C16508f.m113132a(aVarM113118a.m113119a());
                            C16508f.f123607d = aVarM113118a.m113120b() ? 1 : 0;
                            C16508f.m113131a(context, aVarM113118a.m113119a(), C16508f.f123607d);
                        } catch (Exception unused2) {
                            C16489af.m112971d("DomainSameDiTool", "GET ADID FROM GOOGLE PLAY APP ERROR");
                        }
                    } catch (Throwable th) {
                        C16489af.m112967b("DomainSameDiTool", th.getMessage());
                    }
                }
            }
        }).start();
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m113131a(Context context, String str, int i3) {
        try {
            if (C16499ap.m113096b(str)) {
                C16497an.m113094b(context, MBridgeConstans.SP_GA_ID, str);
            }
            C16497an.m113094b(context, MBridgeConstans.SP_GA_ID_LIMIT, Integer.valueOf(i3));
        } catch (Exception e3) {
            C16489af.m112967b("DomainSameDiTool", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113132a(String str) {
        f123605b = C16528z.m113185b(str);
        f123604a = str;
    }

    /* JADX INFO: renamed from: b */
    public static String m113133b() {
        if (!C16313c.m112026k() || !C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!AbstractC16312b.m112004a()) {
            return TextUtils.isEmpty(f123605b) ? "" : f123605b;
        }
        if (!TextUtils.isEmpty(f123605b)) {
            return (AbstractC16312b.m112006b() || f123607d == 0) ? f123605b : "";
        }
        if (!f123606c) {
            m113130a(C16315c.m112030m().m111984c());
            f123606c = true;
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static void m113134b(Context context) {
        if (context == null) {
            return;
        }
        try {
            WebEnvCheckEntry.class.getMethod("check", Context.class).invoke(WebEnvCheckEntry.class.newInstance(), context);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m113135c() {
        if (!C16313c.m112026k() || !C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!AbstractC16312b.m112004a()) {
            return TextUtils.isEmpty(f123604a) ? "" : f123604a;
        }
        if (!TextUtils.isEmpty(f123604a)) {
            return (AbstractC16312b.m112006b() || f123607d == 0) ? f123604a : "";
        }
        C16485ab.m112909j();
        if (!f123606c) {
            m113130a(C16315c.m112030m().m111984c());
            f123606c = true;
        }
        return TextUtils.isEmpty(f123604a) ? "" : f123604a;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m113136c(Context context) {
        try {
            if (f123612i) {
                return f123611h;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                f123611h = context.getPackageManager().checkPermission(C16528z.m113184a("DkP3hrKuHoPMH+zwL+fALkK/WQc5x5zH+TcincKNNVfWNVJcVM=="), context.getPackageName()) == 0;
            } else {
                f123611h = true;
            }
            f123612i = true;
            return f123611h;
        } catch (Exception unused) {
            f123611h = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m113137d() {
        if (TextUtils.isEmpty(f123610g) && !f123609f) {
            m113138e();
        }
        return f123610g;
    }

    /* JADX INFO: renamed from: e */
    public static String m113138e() {
        if (!C16313c.m112026k() || !C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (f123609f) {
            return f123608e;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                ContentResolver contentResolver = C16315c.m112030m().m111984c().getContentResolver();
                int i3 = Settings.Secure.getInt(contentResolver, CommonUrlParts.LIMIT_AD_TRACKING);
                String string = Settings.Secure.getString(contentResolver, "advertising_id");
                jSONObject.put("status", i3);
                jSONObject.put("amazonId", string);
                String string2 = jSONObject.toString();
                if (!TextUtils.isEmpty(string2)) {
                    f123610g = string2;
                    f123608e = C16528z.m113185b(string2);
                }
            } catch (Settings.SettingNotFoundException e3) {
                C16489af.m112967b("DomainSameDiTool", e3.getMessage());
            }
        } catch (Throwable th) {
            C16489af.m112967b("DomainSameDiTool", th.getMessage());
        }
        f123609f = true;
        return f123608e;
    }
}
