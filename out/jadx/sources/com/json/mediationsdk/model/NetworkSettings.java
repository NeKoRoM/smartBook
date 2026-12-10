package com.json.mediationsdk.model;

import android.text.TextUtils;
import com.json.C13582i9;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkSettings {

    /* JADX INFO: renamed from: r */
    private static final String f101808r = "customNetwork";

    /* JADX INFO: renamed from: s */
    private static final String f101809s = "customNetworkPackage";

    /* JADX INFO: renamed from: t */
    private static final String f101810t = "customNetworkAdapterName";

    /* JADX INFO: renamed from: a */
    private String f101811a;

    /* JADX INFO: renamed from: b */
    private String f101812b;

    /* JADX INFO: renamed from: c */
    private JSONObject f101813c;

    /* JADX INFO: renamed from: d */
    private JSONObject f101814d;

    /* JADX INFO: renamed from: e */
    private JSONObject f101815e;

    /* JADX INFO: renamed from: f */
    private JSONObject f101816f;

    /* JADX INFO: renamed from: g */
    private JSONObject f101817g;

    /* JADX INFO: renamed from: h */
    private String f101818h;

    /* JADX INFO: renamed from: i */
    private String f101819i;

    /* JADX INFO: renamed from: j */
    private boolean f101820j;

    /* JADX INFO: renamed from: k */
    private String f101821k;

    /* JADX INFO: renamed from: l */
    private int f101822l;

    /* JADX INFO: renamed from: m */
    private int f101823m;

    /* JADX INFO: renamed from: n */
    private int f101824n;

    /* JADX INFO: renamed from: o */
    private int f101825o;

    /* JADX INFO: renamed from: p */
    private String f101826p;

    /* JADX INFO: renamed from: q */
    private String f101827q;

    public NetworkSettings(NetworkSettings networkSettings) {
        this.f101811a = networkSettings.getProviderName();
        this.f101821k = networkSettings.getProviderName();
        this.f101812b = networkSettings.getProviderTypeForReflection();
        this.f101814d = networkSettings.getRewardedVideoSettings();
        this.f101815e = networkSettings.getInterstitialSettings();
        this.f101816f = networkSettings.getBannerSettings();
        this.f101817g = networkSettings.getNativeAdSettings();
        this.f101813c = networkSettings.getApplicationSettings();
        this.f101822l = networkSettings.getRewardedVideoPriority();
        this.f101823m = networkSettings.getInterstitialPriority();
        this.f101824n = networkSettings.getBannerPriority();
        this.f101825o = networkSettings.getNativeAdPriority();
        this.f101826p = networkSettings.getProviderDefaultInstance();
        this.f101827q = networkSettings.getProviderNetworkKey();
    }

    public NetworkSettings(String str) {
        this.f101811a = str;
        this.f101821k = str;
        this.f101812b = str;
        this.f101826p = str;
        this.f101827q = str;
        this.f101814d = new JSONObject();
        this.f101815e = new JSONObject();
        this.f101816f = new JSONObject();
        this.f101817g = new JSONObject();
        this.f101813c = new JSONObject();
        this.f101822l = -1;
        this.f101823m = -1;
        this.f101824n = -1;
        this.f101825o = -1;
    }

    public NetworkSettings(String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        this.f101811a = str;
        this.f101821k = str;
        this.f101812b = str2;
        this.f101826p = str3;
        this.f101827q = str4;
        this.f101814d = jSONObject2;
        this.f101815e = jSONObject3;
        this.f101816f = jSONObject4;
        this.f101817g = jSONObject5;
        this.f101813c = jSONObject;
        this.f101822l = -1;
        this.f101823m = -1;
        this.f101824n = -1;
        this.f101825o = -1;
    }

    public String getAdSourceNameForEvents() {
        return this.f101819i;
    }

    public JSONObject getApplicationSettings() {
        return this.f101813c;
    }

    public int getBannerPriority() {
        return this.f101824n;
    }

    public JSONObject getBannerSettings() {
        return this.f101816f;
    }

    public String getCustomNetwork() {
        JSONObject jSONObject = this.f101813c;
        if (jSONObject != null) {
            return jSONObject.optString("customNetwork");
        }
        return null;
    }

    public String getCustomNetworkAdapterName(IronSource.AD_UNIT ad_unit) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if ((ad_unit == null && (jSONObject2 = this.f101813c) != null) || ((ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO) && (jSONObject2 = this.f101814d) != null) || ((ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL) && (jSONObject2 = this.f101815e) != null) || (ad_unit.equals(IronSource.AD_UNIT.BANNER) && (jSONObject2 = this.f101816f) != null)))) {
            return jSONObject2.optString(f101810t);
        }
        if (!ad_unit.equals(IronSource.AD_UNIT.NATIVE_AD) || (jSONObject = this.f101817g) == null) {
            return null;
        }
        return jSONObject.optString(f101810t);
    }

    public String getCustomNetworkPackage() {
        JSONObject jSONObject = this.f101813c;
        return jSONObject != null ? jSONObject.optString(f101809s, "") : "";
    }

    public int getInstanceType(IronSource.AD_UNIT ad_unit) {
        JSONObject nativeAdSettings;
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            nativeAdSettings = getRewardedVideoSettings();
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            nativeAdSettings = getInterstitialSettings();
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            nativeAdSettings = getBannerSettings();
        } else {
            if (ad_unit != IronSource.AD_UNIT.NATIVE_AD) {
                return 1;
            }
            nativeAdSettings = getNativeAdSettings();
        }
        return nativeAdSettings.optInt("instanceType");
    }

    public int getInterstitialPriority() {
        return this.f101823m;
    }

    public JSONObject getInterstitialSettings() {
        return this.f101815e;
    }

    public int getMaxAdsPerSession(IronSource.AD_UNIT ad_unit) {
        JSONObject nativeAdSettings;
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            nativeAdSettings = getRewardedVideoSettings();
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            nativeAdSettings = getInterstitialSettings();
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            nativeAdSettings = getBannerSettings();
        } else {
            if (ad_unit != IronSource.AD_UNIT.NATIVE_AD) {
                return 99;
            }
            nativeAdSettings = getNativeAdSettings();
        }
        return nativeAdSettings.optInt("maxAdsPerSession", 99);
    }

    public int getNativeAdPriority() {
        return this.f101825o;
    }

    public JSONObject getNativeAdSettings() {
        return this.f101817g;
    }

    public String getProviderDefaultInstance() {
        return this.f101826p;
    }

    public String getProviderInstanceName() {
        return this.f101821k;
    }

    public String getProviderName() {
        return this.f101811a;
    }

    public String getProviderNetworkKey() {
        return this.f101827q;
    }

    public String getProviderTypeForReflection() {
        return this.f101812b;
    }

    public int getRewardedVideoPriority() {
        return this.f101822l;
    }

    public JSONObject getRewardedVideoSettings() {
        return this.f101814d;
    }

    public String getSubProviderId() {
        return this.f101818h;
    }

    public boolean isBidder(IronSource.AD_UNIT ad_unit) {
        return !isCustomNetwork() && getInstanceType(ad_unit) == 2;
    }

    public boolean isCustomNetwork() {
        return !TextUtils.isEmpty(getCustomNetwork());
    }

    public boolean isIronSource() {
        return getProviderTypeForReflection().equalsIgnoreCase("IronSource");
    }

    public boolean isMultipleInstances() {
        return this.f101820j;
    }

    public void setAdSourceNameForEvents(String str) {
        this.f101819i = str;
    }

    public void setApplicationSettings(JSONObject jSONObject) {
        this.f101813c = jSONObject;
    }

    public void setBannerPriority(int i3) {
        this.f101824n = i3;
    }

    public void setBannerSettings(String str, Object obj) {
        try {
            this.f101816f.put(str, obj);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    public void setBannerSettings(JSONObject jSONObject) {
        this.f101816f = jSONObject;
    }

    public void setInterstitialPriority(int i3) {
        this.f101823m = i3;
    }

    public void setInterstitialSettings(String str, Object obj) {
        try {
            this.f101815e.put(str, obj);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    public void setInterstitialSettings(JSONObject jSONObject) {
        this.f101815e = jSONObject;
    }

    public void setIsMultipleInstances(boolean z2) {
        this.f101820j = z2;
    }

    public void setNativeAdPriority(int i3) {
        this.f101825o = i3;
    }

    public void setNativeAdSettings(String str, Object obj) {
        try {
            this.f101817g.put(str, obj);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    public void setNativeAdSettings(JSONObject jSONObject) {
        this.f101817g = jSONObject;
    }

    public void setProviderNetworkKey(String str) {
        this.f101827q = str;
    }

    public void setRewardedVideoPriority(int i3) {
        this.f101822l = i3;
    }

    public void setRewardedVideoSettings(String str, Object obj) {
        try {
            this.f101814d.put(str, obj);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    public void setRewardedVideoSettings(JSONObject jSONObject) {
        this.f101814d = jSONObject;
    }

    public void setSubProviderId(String str) {
        this.f101818h = str;
    }

    public boolean shouldEarlyInit() {
        JSONObject jSONObject = this.f101813c;
        if (jSONObject != null) {
            return jSONObject.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
        }
        return false;
    }
}
