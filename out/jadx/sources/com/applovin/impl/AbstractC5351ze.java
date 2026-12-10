package com.applovin.impl;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.AdSize;
import com.json.mediationsdk.logger.IronSourceError;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.ze */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC5351ze {

    /* JADX INFO: renamed from: a */
    private static final TreeMap f60895a;

    /* JADX INFO: renamed from: b */
    private static final Map f60896b;

    /* JADX INFO: renamed from: c */
    private static final List f60897c;

    /* JADX INFO: renamed from: d */
    private static JSONArray f60898d;

    /* JADX INFO: renamed from: e */
    private static final Map f60899e = new HashMap();

    /* JADX INFO: renamed from: f */
    private static final Object f60900f = new Object();

    /* JADX INFO: renamed from: g */
    private static final Map f60901g = Collections.synchronizedMap(new HashMap(1));

    static {
        TreeMap treeMap = new TreeMap();
        f60895a = treeMap;
        treeMap.put("com.applovin.mediation.adapters.AdjoeAdsMediationAdapter", "adjoe Ads");
        treeMap.put("com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter", "Amazon Publisher Services");
        treeMap.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", "AppLovin");
        treeMap.put("com.applovin.mediation.adapters.BidMachineMediationAdapter", "BidMachine");
        treeMap.put("com.applovin.mediation.adapters.BigoAdsMediationAdapter", "Bigo Ads");
        treeMap.put("com.applovin.mediation.adapters.ByteDanceMediationAdapter", "Pangle");
        treeMap.put("com.applovin.mediation.adapters.ChartboostMediationAdapter", "Chartboost");
        treeMap.put("com.applovin.mediation.adapters.CSJMediationAdapter", "CSJ");
        treeMap.put("com.applovin.mediation.adapters.DataseatMediationAdapter", "Dataseat");
        treeMap.put("com.applovin.mediation.adapters.FacebookMediationAdapter", "Facebook");
        treeMap.put("com.applovin.mediation.adapters.GoogleMediationAdapter", "AdMob");
        treeMap.put("com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter", "Google Ad Manager");
        treeMap.put("com.applovin.mediation.adapters.HyprMXMediationAdapter", "HyprMX");
        treeMap.put("com.applovin.mediation.adapters.InMobiMediationAdapter", "InMobi");
        treeMap.put("com.applovin.mediation.adapters.InneractiveMediationAdapter", "Fyber");
        treeMap.put("com.applovin.mediation.adapters.IronSourceMediationAdapter", "ironSource");
        treeMap.put("com.applovin.mediation.adapters.LineMediationAdapter", "LINE");
        treeMap.put("com.applovin.mediation.adapters.MaioMediationAdapter", "Maio");
        treeMap.put("com.applovin.mediation.adapters.MintegralMediationAdapter", "Mintegral");
        treeMap.put("com.applovin.mediation.adapters.MobileFuseMediationAdapter", "MobileFuse");
        treeMap.put("com.applovin.mediation.adapters.MolocoMediationAdapter", "Moloco");
        treeMap.put("com.applovin.mediation.adapters.MyTargetMediationAdapter", "myTarget");
        treeMap.put("com.applovin.mediation.adapters.OguryMediationAdapter", "Ogury");
        treeMap.put("com.applovin.mediation.adapters.OguryPresageMediationAdapter", "Ogury Presage");
        treeMap.put("com.applovin.mediation.adapters.PangleMediationAdapter", "Pangle");
        treeMap.put("com.applovin.mediation.adapters.PubMaticMediationAdapter", "PubMatic");
        treeMap.put("com.applovin.mediation.adapters.SayGamesMediationAdapter", "SayGames");
        treeMap.put("com.applovin.mediation.adapters.SmaatoMediationAdapter", "Smaato");
        treeMap.put("com.applovin.mediation.adapters.TencentMediationAdapter", "Tencent");
        treeMap.put("com.applovin.mediation.adapters.UnityAdsMediationAdapter", "Unity Ads");
        treeMap.put("com.applovin.mediation.adapters.VerveMediationAdapter", "Verve");
        treeMap.put("com.applovin.mediation.adapters.VungleMediationAdapter", "Vungle");
        treeMap.put("com.applovin.mediation.adapters.YandexMediationAdapter", "Yandex");
        treeMap.put("com.applovin.mediation.adapters.LinkedInDSPAdapter", "LinkedIn");
        treeMap.put("com.applovin.mediation.adapters.AdColonyMediationAdapter", "AdColony");
        treeMap.put("com.applovin.mediation.adapters.AmazonMediationAdapter", "Amazon");
        treeMap.put("com.applovin.mediation.adapters.AmazonPublisherServicesMediationAdapter", "Amazon Publisher Services");
        treeMap.put("com.applovin.mediation.adapters.CriteoMediationAdapter", "Criteo");
        treeMap.put("com.applovin.mediation.adapters.NendMediationAdapter", "Nend");
        treeMap.put("com.applovin.mediation.adapters.SnapMediationAdapter", "Snap");
        treeMap.put("com.applovin.mediation.adapters.TapjoyMediationAdapter", "Tapjoy");
        treeMap.put("com.applovin.mediation.adapters.VerizonAdsMediationAdapter", "Verizon");
        treeMap.put("com.applovin.mediation.adapters.YahooMediationAdapter", "Yahoo");
        treeMap.put("com.applovin.mediation.ALYsoNetworkMediationAdapter", "YSO Network");
        treeMap.put("com.applovin.mediation.adapters.YsoNetworkMediationAdapter", "YSO Network");
        f60897c = new ArrayList(treeMap.keySet());
        HashMap map = new HashMap();
        f60896b = map;
        map.put("com.applovin.mediation.adapters.BidMachineMediationAdapter", "3.0.1.1");
        map.put("com.applovin.mediation.adapters.ByteDanceMediationAdapter", "6.2.0.5.2");
        map.put("com.applovin.mediation.adapters.ChartboostMediationAdapter", "9.7.0.3");
        map.put("com.applovin.mediation.adapters.FacebookMediationAdapter", "6.17.0.1");
        map.put("com.applovin.mediation.adapters.GoogleMediationAdapter", "23.3.0.1");
        map.put("com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter", "23.3.0.1");
        map.put("com.applovin.mediation.adapters.HyprMXMediationAdapter", "6.4.2.1");
        map.put("com.applovin.mediation.adapters.InMobiMediationAdapter", "10.7.7.1");
        map.put("com.applovin.mediation.adapters.InneractiveMediationAdapter", "8.3.1.1");
        map.put("com.applovin.mediation.adapters.IronSourceMediationAdapter", "8.3.0.0.2");
        map.put("com.applovin.mediation.adapters.LineMediationAdapter", "2024.8.27.1");
        map.put("com.applovin.mediation.adapters.MintegralMediationAdapter", "16.8.51.1");
        map.put("com.applovin.mediation.adapters.MobileFuseMediationAdapter", "1.7.6.1");
        map.put("com.applovin.mediation.adapters.MolocoMediationAdapter", "3.1.0.1");
        map.put("com.applovin.mediation.adapters.MyTargetMediationAdapter", "5.22.1.1");
        map.put("com.applovin.mediation.adapters.PubMaticMediationAdapter", "3.9.0.2");
        map.put("com.applovin.mediation.adapters.SmaatoMediationAdapter", "22.7.0.1");
        map.put("com.applovin.mediation.adapters.UnityAdsMediationAdapter", "4.12.2.1");
        map.put("com.applovin.mediation.adapters.VerveMediationAdapter", "3.0.4.1");
        map.put("com.applovin.mediation.adapters.VungleMediationAdapter", "7.4.1.1");
        map.put("com.applovin.mediation.adapters.YandexMediationAdapter", "7.4.0.1");
    }

    /* JADX INFO: renamed from: a */
    public static MaxMediatedNetworkInfo m54457a(String str) {
        MaxMediatedNetworkInfo maxMediatedNetworkInfo;
        synchronized (f60900f) {
            maxMediatedNetworkInfo = (MaxMediatedNetworkInfo) f60899e.get(str);
        }
        if (maxMediatedNetworkInfo != null) {
            return maxMediatedNetworkInfo;
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "class", str);
        return new MaxMediatedNetworkInfoImpl(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static MaxAdapter m54458a(String str, C5018j c5018j) {
        if (TextUtils.isEmpty(str)) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("AppLovinSdk", "Failed to create adapter instance. No class name provided");
            }
            return null;
        }
        try {
            Class<?> cls = Class.forName(str);
            if (MaxAdapter.class.isAssignableFrom(cls)) {
                return (MaxAdapter) cls.getConstructor(AppLovinSdk.class).newInstance(c5018j.m52080q0());
            }
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("AppLovinSdk", str + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");
            }
            return null;
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("AppLovinSdk", "Failed to load: " + str, th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static AppLovinSdkUtils.Size m54459a(int i3, MaxAdFormat maxAdFormat, Context context) {
        if (i3 < 0) {
            try {
                i3 = AppLovinSdkUtils.pxToDp(context, AbstractC5340z3.m54342a(context).x);
            } catch (Throwable unused) {
                return maxAdFormat.getSize();
            }
        }
        Map map = f60901g;
        AppLovinSdkUtils.Size size = (AppLovinSdkUtils.Size) map.get(Integer.valueOf(i3));
        if (size != null) {
            return size;
        }
        int i4 = AdSize.FULL_WIDTH;
        Method method = AdSize.class.getMethod("getCurrentOrientationAnchoredAdaptiveBannerAdSize", Context.class, Integer.TYPE);
        Method method2 = AdSize.class.getMethod("getWidth", null);
        Method method3 = AdSize.class.getMethod("getHeight", null);
        Object objInvoke = method.invoke(null, context, Integer.valueOf(i3));
        AppLovinSdkUtils.Size size2 = new AppLovinSdkUtils.Size(((Integer) method2.invoke(objInvoke, null)).intValue(), ((Integer) method3.invoke(objInvoke, null)).intValue());
        map.put(Integer.valueOf(i3), size2);
        return size2;
    }

    /* JADX INFO: renamed from: a */
    public static String m54460a(MaxAdapter maxAdapter) {
        try {
            return StringUtils.emptyIfNull(maxAdapter.getSdkVersion());
        } catch (Throwable th) {
            C5030n.m52220c("MediationUtils", "Failed to retrieve SDK version for adapter: " + maxAdapter, th);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m54461a(C5018j c5018j) {
        synchronized (f60900f) {
            try {
                if (f60898d != null) {
                    m54465b(c5018j);
                    return f60898d;
                }
                f60898d = new JSONArray();
                for (String str : f60897c) {
                    MaxAdapter maxAdapterM54458a = m54458a(str, c5018j);
                    if (maxAdapterM54458a != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("name", f60895a.get(str));
                            jSONObject.put("class", str);
                            jSONObject.put("sdk_version", m54460a(maxAdapterM54458a));
                            jSONObject.put("version", maxAdapterM54458a.getAdapterVersion());
                            jSONObject.put("is_supported", m54462a(maxAdapterM54458a, (String) f60896b.get(str)));
                        } catch (Throwable unused) {
                        }
                        f60898d.put(jSONObject);
                        f60899e.put(str, new MaxMediatedNetworkInfoImpl(jSONObject));
                    }
                }
                return f60898d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m54462a(MaxAdapter maxAdapter, String str) {
        return TextUtils.isEmpty(str) || AbstractC5325yp.m54196a(maxAdapter.getAdapterVersion(), str) >= 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54463a(Object obj) {
        return (obj instanceof AbstractC4963b) && StringUtils.isValidString(((AbstractC4963b) obj).m51704I());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54464a(JSONObject jSONObject, String str, C5018j c5018j) {
        if (!JsonUtils.containsJSONObjectContainingInt(jSONObject.optJSONArray("no_fill_reason"), IronSourceError.ERROR_IS_LOAD_FAILED_NO_CANDIDATES, "code")) {
            return false;
        }
        c5018j.m51997D().m49511a(C4540ka.f55754V, "invalid_or_disabled_ad_unit_id", CollectionUtils.hashMap("ad_unit_id", str), "invalid_or_disabled_ad_unit_id" + str);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static void m54465b(C5018j c5018j) {
        MaxAdapter maxAdapterM54458a;
        synchronized (f60900f) {
            for (int i3 = 0; i3 < f60898d.length(); i3++) {
                try {
                    JSONObject jSONObject = JsonUtils.getJSONObject(f60898d, i3, (JSONObject) null);
                    String string = JsonUtils.getString(jSONObject, "class", "");
                    if (!StringUtils.isValidString(JsonUtils.getString(jSONObject, "sdk_version", "")) && (maxAdapterM54458a = m54458a(string, c5018j)) != null) {
                        String strM54460a = m54460a(maxAdapterM54458a);
                        if (StringUtils.isValidString(strM54460a)) {
                            JsonUtils.putString(jSONObject, "sdk_version", strM54460a);
                            f60899e.put(string, new MaxMediatedNetworkInfoImpl(jSONObject));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m54466b(Object obj) {
        return (obj instanceof AbstractC4360fe) && "APPLOVIN".equals(((AbstractC4360fe) obj).m50530k());
    }
}
