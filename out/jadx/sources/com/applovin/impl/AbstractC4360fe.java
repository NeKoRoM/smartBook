package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.arch.core.util.Function;
import com.applovin.impl.mediation.C4680g;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.fe */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC4360fe extends C4793oe implements MaxAd {

    /* JADX INFO: renamed from: l */
    private final int f54429l;

    /* JADX INFO: renamed from: m */
    private final AtomicBoolean f54430m;

    /* JADX INFO: renamed from: n */
    private final AtomicBoolean f54431n;

    /* JADX INFO: renamed from: o */
    protected C4680g f54432o;

    /* JADX INFO: renamed from: p */
    private final String f54433p;

    /* JADX INFO: renamed from: q */
    private MaxAdWaterfallInfo f54434q;

    /* JADX INFO: renamed from: r */
    private long f54435r;

    /* JADX INFO: renamed from: s */
    private String f54436s;

    /* JADX INFO: renamed from: t */
    private String f54437t;

    /* JADX INFO: renamed from: u */
    private C4210bd f54438u;

    protected AbstractC4360fe(int i3, Map map, JSONObject jSONObject, JSONObject jSONObject2, C4680g c4680g, C5018j c5018j) {
        super(map, jSONObject, jSONObject2, c5018j);
        this.f54430m = new AtomicBoolean();
        this.f54431n = new AtomicBoolean();
        this.f54429l = i3;
        this.f54432o = c4680g;
        this.f54433p = c4680g != null ? c4680g.m50075b() : null;
    }

    /* JADX INFO: renamed from: L */
    private long m47950L() {
        return m50499a("load_started_time_ms", 0L);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4360fe m47951a(int i3, Map map, JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
        String string = JsonUtils.getString(jSONObject2, "ad_format", null);
        MaxAdFormat fromString = MaxAdFormat.formatFromString(string);
        Objects.requireNonNull(fromString, "Invalid ad format for string: " + string);
        if (fromString.isAdViewAd()) {
            return new C4397ge(i3, map, jSONObject, jSONObject2, c5018j);
        }
        if (fromString == MaxAdFormat.NATIVE) {
            return new C4471ie(i3, map, jSONObject, jSONObject2, c5018j);
        }
        if (fromString.isFullscreenAd()) {
            return new C4434he(i3, map, jSONObject, jSONObject2, c5018j);
        }
        throw new IllegalArgumentException("Unsupported ad format: " + string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ JSONObject m47952b(C5136tl c5136tl) {
        return JsonUtils.deepCopy(c5136tl.m52675a("ad_values", new JSONObject()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ Bundle m47953c(C5136tl c5136tl) {
        JSONObject jSONObjectM52675a;
        if (c5136tl.m52679a("credentials")) {
            jSONObjectM52675a = c5136tl.m52675a("credentials", new JSONObject());
        } else {
            jSONObjectM52675a = c5136tl.m52675a("server_parameters", new JSONObject());
            JsonUtils.putString(jSONObjectM52675a, "placement_id", m47984T());
        }
        return JsonUtils.toBundle(jSONObjectM52675a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C4210bd m47954d(C5136tl c5136tl) {
        return new C4210bd(c5136tl.m52675a("hybrid_ad_config", (JSONObject) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ JSONObject m47955e(C5136tl c5136tl) {
        return JsonUtils.deepCopy(c5136tl.m52675a("publisher_extra_info", new JSONObject()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Double m47956f(C5136tl c5136tl) {
        return Double.valueOf(JsonUtils.getDouble(c5136tl.m52675a("revenue_parameters", (JSONObject) null), ImpressionData.IMPRESSION_DATA_KEY_REVENUE, -1.0d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ JSONObject m47957g(C5136tl c5136tl) {
        return JsonUtils.deepCopy(c5136tl.m52675a("revenue_parameters", new JSONObject()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ String m47958h(C5136tl c5136tl) {
        return JsonUtils.getString(c5136tl.m52675a("revenue_parameters", (JSONObject) null), ImpressionData.IMPRESSION_DATA_KEY_PRECISION, "");
    }

    /* JADX INFO: renamed from: A */
    public C4680g m47966A() {
        return this.f54432o;
    }

    /* JADX INFO: renamed from: B */
    public String m47967B() {
        return m50502a("bcode", "");
    }

    /* JADX INFO: renamed from: C */
    public long m47968C() {
        return m50499a("bid_expiration_ms", BundleUtils.getLong("bid_expiration_ms", -1L, m50531l()));
    }

    /* JADX INFO: renamed from: D */
    public String m47969D() {
        return m50502a("bid_response", (String) null);
    }

    /* JADX INFO: renamed from: E */
    public long m47970E() {
        return m50499a("bwt_ms", ((Long) this.f57189a.m52027a(AbstractC5166ue.f59567B7)).longValue());
    }

    /* JADX INFO: renamed from: F */
    public Bundle m47971F() {
        JSONObject jSONObjectM50505a;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return (Bundle) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.vw
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f59922a.m47953c((C5136tl) obj);
                }
            });
        }
        if (m50519c("credentials")) {
            jSONObjectM50505a = m50505a("credentials", new JSONObject());
        } else {
            jSONObjectM50505a = m50505a("server_parameters", new JSONObject());
            JsonUtils.putString(jSONObjectM50505a, "placement_id", m47984T());
        }
        return JsonUtils.toBundle(jSONObjectM50505a);
    }

    /* JADX INFO: renamed from: G */
    public long m47972G() {
        if (m47950L() > 0) {
            return m47976K() - m47950L();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: H */
    public C4210bd m47973H() {
        C4210bd c4210bd = this.f54438u;
        if (c4210bd != null) {
            return c4210bd;
        }
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            this.f54438u = (C4210bd) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.tw
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return AbstractC4360fe.m47954d((C5136tl) obj);
                }
            });
        } else {
            this.f54438u = new C4210bd(m50505a("hybrid_ad_config", (JSONObject) null));
        }
        return this.f54438u;
    }

    /* JADX INFO: renamed from: I */
    public MaxAdFormat m47974I() {
        String strM50502a = m50502a("haf", (String) null);
        if (StringUtils.isValidString(strM50502a)) {
            return MaxAdFormat.formatFromString(strM50502a);
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public int m47975J() {
        return this.f54429l;
    }

    /* JADX INFO: renamed from: K */
    public long m47976K() {
        return m50499a("load_completed_time_ms", 0L);
    }

    /* JADX INFO: renamed from: M */
    public String m47977M() {
        return this.f54436s;
    }

    /* JADX INFO: renamed from: N */
    public double m47978N() {
        return m50497a("price", -1.0f);
    }

    /* JADX INFO: renamed from: O */
    public JSONObject m47979O() {
        C5136tl c5136tl = this.f57196i;
        return c5136tl != null ? (JSONObject) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sw
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4360fe.m47955e((C5136tl) obj);
            }
        }) : m50505a("publisher_extra_info", new JSONObject());
    }

    /* JADX INFO: renamed from: P */
    public String m47980P() {
        return JsonUtils.getString(m47981Q(), "revenue_event", "");
    }

    /* JADX INFO: renamed from: Q */
    public JSONObject m47981Q() {
        C5136tl c5136tl = this.f57196i;
        return c5136tl != null ? (JSONObject) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.ww
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4360fe.m47957g((C5136tl) obj);
            }
        }) : m50505a("revenue_parameters", new JSONObject());
    }

    /* JADX INFO: renamed from: R */
    public String m47982R() {
        return m50512b("event_id", "");
    }

    /* JADX INFO: renamed from: S */
    public long m47983S() {
        return m50499a("twt_ms", ((Long) this.f57189a.m52027a(AbstractC5166ue.f59568C7)).longValue());
    }

    /* JADX INFO: renamed from: T */
    public String m47984T() {
        return m50502a("third_party_ad_placement_id", (String) null);
    }

    /* JADX INFO: renamed from: U */
    public List m47985U() {
        return m50513b("mwf_info_urls");
    }

    /* JADX INFO: renamed from: V */
    public String m47986V() {
        return m50512b("waterfall_name", "");
    }

    /* JADX INFO: renamed from: W */
    public String m47987W() {
        return m50512b("waterfall_test_name", "");
    }

    /* JADX INFO: renamed from: X */
    public boolean m47988X() {
        return StringUtils.isValidString(m47969D());
    }

    /* JADX INFO: renamed from: Y */
    public boolean m47989Y() {
        return m47974I() != null;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m47990Z() {
        return m50500a("is_js_tag_ad", Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC4360fe mo47991a(C4680g c4680g);

    /* JADX INFO: renamed from: a */
    public void m47992a(long j3) {
        this.f54435r = j3;
    }

    /* JADX INFO: renamed from: a */
    public void mo47993a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("ad_values")) {
            m47995a(BundleUtils.toJSONObject(bundle.getBundle("ad_values")));
        }
        if (bundle.containsKey(CampaignEx.JSON_KEY_CREATIVE_ID) && !m50519c(CampaignEx.JSON_KEY_CREATIVE_ID)) {
            m50518c(CampaignEx.JSON_KEY_CREATIVE_ID, BundleUtils.getString(CampaignEx.JSON_KEY_CREATIVE_ID, bundle));
        }
        if (bundle.containsKey("ad_width") && !m50519c("ad_width") && bundle.containsKey("ad_height") && !m50519c("ad_height")) {
            int i3 = BundleUtils.getInt("ad_width", bundle);
            int i4 = BundleUtils.getInt("ad_height", bundle);
            m50516c("ad_width", i3);
            m50516c("ad_height", i4);
        }
        if (bundle.containsKey("publisher_extra_info")) {
            m47997b(BundleUtils.toJSONObject(bundle.getBundle("publisher_extra_info")));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47994a(MaxAdWaterfallInfo maxAdWaterfallInfo) {
        this.f54434q = maxAdWaterfallInfo;
    }

    /* JADX INFO: renamed from: a */
    public void m47995a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject jSONObjectM48008x = m48008x();
        JsonUtils.putAll(jSONObjectM48008x, jSONObject);
        m50506a("ad_values", (Object) jSONObjectM48008x);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m47996a0() {
        C4680g c4680g = this.f54432o;
        return c4680g != null && c4680g.m50085k() && this.f54432o.m50084j();
    }

    /* JADX INFO: renamed from: b */
    public void m47997b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject jSONObjectM47979O = m47979O();
        JsonUtils.putAll(jSONObjectM47979O, jSONObject);
        m50506a("publisher_extra_info", (Object) jSONObjectM47979O);
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m47998b0() {
        return m50500a("only_load_when_initialized", Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m47999c0() {
        return m50500a("prefer_load_when_initialized", Boolean.TRUE).booleanValue();
    }

    /* JADX INFO: renamed from: d0 */
    public void m48000d0() {
        m50517c("load_completed_time_ms", SystemClock.elapsedRealtime());
    }

    /* JADX INFO: renamed from: e0 */
    public void m48001e0() {
        m50517c("load_started_time_ms", SystemClock.elapsedRealtime());
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdReviewCreativeId() {
        return this.f54437t;
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdValue(String str) {
        return getAdValue(str, null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdValue(String str, String str2) {
        JSONObject jSONObjectM48008x = m48008x();
        if (jSONObjectM48008x.has(str)) {
            return JsonUtils.getString(jSONObjectM48008x, str, str2);
        }
        Bundle bundleM50531l = m50531l();
        if (bundleM50531l.containsKey(str)) {
            return bundleM50531l.getString(str);
        }
        JSONObject jSONObjectM47979O = m47979O();
        return jSONObjectM47979O.has(str) ? JsonUtils.getString(jSONObjectM47979O, str, str2) : m50502a(str, str2);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getCreativeId() {
        return m50502a(CampaignEx.JSON_KEY_CREATIVE_ID, (String) null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getDspId() {
        return m50502a("dsp_id", (String) null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getDspName() {
        return m50502a("dsp_name", (String) null);
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxAdFormat getFormat() {
        return MaxAdFormat.formatFromString(m50502a("ad_format", m50512b("ad_format", (String) null)));
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxNativeAd getNativeAd() {
        C4680g c4680g = this.f54432o;
        if (c4680g != null) {
            return c4680g.m50079e();
        }
        return null;
    }

    @Override // com.applovin.mediation.MaxAd
    public String getNetworkName() {
        return m50502a("network_name", "");
    }

    @Override // com.applovin.mediation.MaxAd
    public String getNetworkPlacement() {
        return StringUtils.emptyIfNull(m47984T());
    }

    @Override // com.applovin.mediation.MaxAd
    public long getRequestLatencyMillis() {
        return this.f54435r;
    }

    @Override // com.applovin.mediation.MaxAd
    public double getRevenue() {
        if (!((Boolean) this.f57189a.m52027a(AbstractC5166ue.f59628y7)).booleanValue() || !getFormat().isFullscreenAd() || m48005u().get()) {
            C5136tl c5136tl = this.f57196i;
            return c5136tl != null ? ((Double) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.xw
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return AbstractC4360fe.m47956f((C5136tl) obj);
                }
            })).doubleValue() : JsonUtils.getDouble(m50505a("revenue_parameters", (JSONObject) null), ImpressionData.IMPRESSION_DATA_KEY_REVENUE, -1.0d);
        }
        this.f57189a.m52003I();
        if (!C5030n.m52216a()) {
            return 0.0d;
        }
        this.f57189a.m52003I().m52230b("MediatedAd", "Attempting to retrieve revenue when not available yet");
        return 0.0d;
    }

    @Override // com.applovin.mediation.MaxAd
    public String getRevenuePrecision() {
        C5136tl c5136tl = this.f57196i;
        return c5136tl != null ? (String) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.yw
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4360fe.m47958h((C5136tl) obj);
            }
        }) : JsonUtils.getString(m50505a("revenue_parameters", (JSONObject) null), ImpressionData.IMPRESSION_DATA_KEY_PRECISION, "");
    }

    @Override // com.applovin.mediation.MaxAd
    public AppLovinSdkUtils.Size getSize() {
        int iM50498a = m50498a("ad_width", -3);
        int iM50498a2 = m50498a("ad_height", -3);
        return (iM50498a == -3 || iM50498a2 == -3) ? getFormat().getSize() : new AppLovinSdkUtils.Size(iM50498a, iM50498a2);
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxAdWaterfallInfo getWaterfall() {
        return this.f54434q;
    }

    /* JADX INFO: renamed from: h */
    public void m48002h(String str) {
        this.f54437t = str;
    }

    /* JADX INFO: renamed from: i */
    public void m48003i(String str) {
        this.f54436s = str;
    }

    /* JADX INFO: renamed from: t */
    public void m48004t() {
        this.f54432o = null;
        this.f54434q = null;
    }

    @Override // com.applovin.impl.C4793oe
    public String toString() {
        return "MediatedAd{thirdPartyAdPlacementId=" + m47984T() + ", adUnitId=" + getAdUnitId() + ", format=" + getFormat().getLabel() + ", networkName='" + getNetworkName() + "'}";
    }

    /* JADX INFO: renamed from: u */
    public AtomicBoolean m48005u() {
        return this.f54430m;
    }

    /* JADX INFO: renamed from: v */
    public String m48006v() {
        return m50502a("adomain", (String) null);
    }

    /* JADX INFO: renamed from: w */
    public AtomicBoolean m48007w() {
        return this.f54431n;
    }

    /* JADX INFO: renamed from: x */
    public JSONObject m48008x() {
        C5136tl c5136tl = this.f57196i;
        return c5136tl != null ? (JSONObject) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.uw
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4360fe.m47952b((C5136tl) obj);
            }
        }) : m50505a("ad_values", new JSONObject());
    }

    /* JADX INFO: renamed from: y */
    public View m48009y() {
        C4680g c4680g;
        if (!m47996a0() || (c4680g = this.f54432o) == null) {
            return null;
        }
        return c4680g.m50078d();
    }

    /* JADX INFO: renamed from: z */
    public String m48010z() {
        return this.f54433p;
    }
}
