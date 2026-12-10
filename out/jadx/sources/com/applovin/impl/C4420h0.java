package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.h0 */
/* JADX INFO: loaded from: classes14.dex */
public final class C4420h0 {

    /* JADX INFO: renamed from: e */
    private static final Map f54813e = new HashMap();

    /* JADX INFO: renamed from: f */
    private static final Object f54814f = new Object();

    /* JADX INFO: renamed from: a */
    private JSONObject f54815a;

    /* JADX INFO: renamed from: b */
    private final String f54816b;

    /* JADX INFO: renamed from: c */
    private AppLovinAdSize f54817c;

    /* JADX INFO: renamed from: d */
    private AppLovinAdType f54818d;

    private C4420h0(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str, boolean z2, boolean z3) {
        String lowerCase;
        if (TextUtils.isEmpty(str) && (appLovinAdType == null || appLovinAdSize == null)) {
            throw new IllegalArgumentException("No zone identifier or type or size specified");
        }
        this.f54817c = appLovinAdSize;
        this.f54818d = appLovinAdType;
        if (StringUtils.isValidString(str)) {
            lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
        } else {
            lowerCase = (appLovinAdSize.getLabel() + "_" + appLovinAdType.getLabel()).toLowerCase(Locale.ENGLISH);
        }
        if (z2) {
            lowerCase = lowerCase + "_bidding";
        }
        if (z3) {
            lowerCase = lowerCase + "_direct_sold";
        }
        this.f54816b = lowerCase;
    }

    /* JADX INFO: renamed from: a */
    public static C4420h0 m48363a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType) {
        return m48364a(appLovinAdSize, appLovinAdType, null);
    }

    /* JADX INFO: renamed from: a */
    public static C4420h0 m48364a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str) {
        return m48365a(appLovinAdSize, appLovinAdType, str, false, false);
    }

    /* JADX INFO: renamed from: a */
    public static C4420h0 m48365a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str, boolean z2, boolean z3) {
        C4420h0 c4420h0 = new C4420h0(appLovinAdSize, appLovinAdType, str, z2, z3);
        synchronized (f54814f) {
            try {
                String str2 = c4420h0.f54816b;
                Map map = f54813e;
                if (map.containsKey(str2)) {
                    c4420h0 = (C4420h0) map.get(str2);
                } else {
                    map.put(str2, c4420h0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4420h0;
    }

    /* JADX INFO: renamed from: a */
    public static C4420h0 m48366a(String str) {
        return m48364a(null, null, str);
    }

    /* JADX INFO: renamed from: a */
    public static Collection m48367a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(7);
        Collections.addAll(linkedHashSet, m48371c(), m48374k(), m48373j(), m48376m(), m48369b(), m48372h(), m48375l());
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* JADX INFO: renamed from: a */
    public static void m48368a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("ad_size") && jSONObject.has("ad_type")) {
            synchronized (f54814f) {
                try {
                    C4420h0 c4420h0 = (C4420h0) f54813e.get(JsonUtils.getString(jSONObject, "zone_id", ""));
                    if (c4420h0 != null) {
                        c4420h0.f54817c = AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", ""));
                        c4420h0.f54818d = AppLovinAdType.fromString(JsonUtils.getString(jSONObject, "ad_type", ""));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C4420h0 m48369b() {
        return m48363a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.APP_OPEN);
    }

    /* JADX INFO: renamed from: b */
    public static C4420h0 m48370b(String str) {
        return m48364a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED, str);
    }

    /* JADX INFO: renamed from: c */
    public static C4420h0 m48371c() {
        return m48363a(AppLovinAdSize.BANNER, AppLovinAdType.REGULAR);
    }

    /* JADX INFO: renamed from: h */
    public static C4420h0 m48372h() {
        return m48363a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED);
    }

    /* JADX INFO: renamed from: j */
    public static C4420h0 m48373j() {
        return m48363a(AppLovinAdSize.LEADER, AppLovinAdType.REGULAR);
    }

    /* JADX INFO: renamed from: k */
    public static C4420h0 m48374k() {
        return m48363a(AppLovinAdSize.MREC, AppLovinAdType.REGULAR);
    }

    /* JADX INFO: renamed from: l */
    public static C4420h0 m48375l() {
        return m48363a(AppLovinAdSize.NATIVE, AppLovinAdType.NATIVE);
    }

    /* JADX INFO: renamed from: m */
    public static C4420h0 m48376m() {
        return m48363a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.REGULAR);
    }

    /* JADX INFO: renamed from: d */
    public MaxAdFormat m48377d() {
        AppLovinAdSize appLovinAdSizeM48379f = m48379f();
        if (appLovinAdSizeM48379f == AppLovinAdSize.BANNER) {
            return MaxAdFormat.BANNER;
        }
        if (appLovinAdSizeM48379f == AppLovinAdSize.LEADER) {
            return MaxAdFormat.LEADER;
        }
        if (appLovinAdSizeM48379f == AppLovinAdSize.MREC) {
            return MaxAdFormat.MREC;
        }
        if (appLovinAdSizeM48379f != AppLovinAdSize.INTERSTITIAL) {
            if (appLovinAdSizeM48379f == AppLovinAdSize.NATIVE) {
                return MaxAdFormat.NATIVE;
            }
            return null;
        }
        if (m48380g() == AppLovinAdType.REGULAR) {
            return MaxAdFormat.INTERSTITIAL;
        }
        if (m48380g() == AppLovinAdType.APP_OPEN) {
            return MaxAdFormat.APP_OPEN;
        }
        if (m48380g() == AppLovinAdType.INCENTIVIZED) {
            return MaxAdFormat.REWARDED;
        }
        if (m48380g() == AppLovinAdType.AUTO_INCENTIVIZED) {
            return MaxAdFormat.REWARDED_INTERSTITIAL;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public String m48378e() {
        return this.f54816b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4420h0.class != obj.getClass()) {
            return false;
        }
        return this.f54816b.equalsIgnoreCase(((C4420h0) obj).f54816b);
    }

    /* JADX INFO: renamed from: f */
    public AppLovinAdSize m48379f() {
        if (this.f54817c == null && JsonUtils.valueExists(this.f54815a, "ad_size")) {
            this.f54817c = AppLovinAdSize.fromString(JsonUtils.getString(this.f54815a, "ad_size", null));
        }
        return this.f54817c;
    }

    /* JADX INFO: renamed from: g */
    public AppLovinAdType m48380g() {
        if (this.f54818d == null && JsonUtils.valueExists(this.f54815a, "ad_type")) {
            this.f54818d = AppLovinAdType.fromString(JsonUtils.getString(this.f54815a, "ad_type", null));
        }
        return this.f54818d;
    }

    public int hashCode() {
        return this.f54816b.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m48381i() {
        return m48367a().contains(this);
    }

    public String toString() {
        return "AdZone{id=" + this.f54816b + ", zoneObject=" + this.f54815a + '}';
    }
}
