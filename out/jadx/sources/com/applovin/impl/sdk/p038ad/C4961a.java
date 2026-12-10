package com.applovin.impl.sdk.p038ad;

import android.net.Uri;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import com.applovin.impl.C4721mg;
import com.applovin.impl.C5136tl;
import com.applovin.impl.InterfaceC4437hh;
import com.applovin.impl.adview.AbstractC4145e;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.ad.a */
/* JADX INFO: loaded from: classes13.dex */
public final class C4961a extends AbstractC4963b implements InterfaceC4437hh {

    /* JADX INFO: renamed from: l */
    private final String f58142l;

    /* JADX INFO: renamed from: m */
    private final String f58143m;

    /* JADX INFO: renamed from: n */
    private final String f58144n;

    /* JADX INFO: renamed from: o */
    private final C4721mg f58145o;

    public C4961a(JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
        super(jSONObject, jSONObject2, c5018j);
        this.f58142l = m51620l1();
        this.f58143m = m51624q1();
        this.f58144n = m51615p1();
        this.f58145o = new C4721mg(this);
    }

    /* JADX INFO: renamed from: a */
    public static C4961a m51613a(JSONObject jSONObject, C5018j c5018j) {
        JSONObject jSONObject2;
        if (jSONObject == null || (jSONObject2 = JsonUtils.getJSONObject(jSONObject, "full_response", (JSONObject) null)) == null) {
            return null;
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject2, AbstractC16378b.JSON_KEY_ADS, new JSONArray()), 0, (JSONObject) null);
        if (jSONObject3 == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject3, "html", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String string2 = JsonUtils.getString(jSONObject3, "video", "");
        JsonUtils.putString(jSONObject3, "html", JsonUtils.getString(jSONObject, "original_html_source", ""));
        JsonUtils.putString(jSONObject3, "video", JsonUtils.getString(jSONObject, "original_video_uri_string", ""));
        C4961a c4961a = new C4961a(jSONObject3, jSONObject2, c5018j);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "cached_ad_html_resources_urls", new JSONArray());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray, i3, null);
            if (objectAtIndex instanceof String) {
                String str = (String) objectAtIndex;
                if (!TextUtils.isEmpty(str)) {
                    c4961a.m51737a(Uri.parse(str));
                }
            }
        }
        c4961a.m51617b(string);
        if (StringUtils.isValidString(string2)) {
            c4961a.m51618d(Uri.parse(string2));
        }
        return c4961a;
    }

    /* JADX INFO: renamed from: p1 */
    private String m51615p1() {
        return getStringFromAdObject("stream_url", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public /* synthetic */ void m51616w(C5136tl c5136tl) {
        c5136tl.m52684b("html", this.f58142l);
        c5136tl.m52684b("stream_url", this.f58144n);
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: G0 */
    public boolean mo46252G0() {
        return getBooleanFromFullResponse("is_persisted_ad", false);
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: K0 */
    public boolean mo46254K0() {
        return containsKeyForAdObject("stream_url");
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: N0 */
    public void mo46255N0() {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            c5136tl.m52676a(new Consumer() { // from class: com.applovin.impl.sdk.ad.d
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    this.f58177b.m51616w((C5136tl) obj);
                }
            });
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html", this.f58142l);
            JsonUtils.putString(this.adObject, "stream_url", this.f58144n);
        }
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: Q */
    public String mo46256Q() {
        return this.f58143m;
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "original_html_source", this.f58142l);
        JsonUtils.putString(jSONObject, "original_video_uri_string", this.f58143m);
        JsonUtils.putString(jSONObject, "original_video_stream_uri_string", this.f58144n);
        ArrayList arrayList = new ArrayList();
        Iterator it = m51767i().iterator();
        while (it.hasNext()) {
            arrayList.add(((Uri) it.next()).toString());
        }
        JsonUtils.putJsonArray(jSONObject, "cached_ad_html_resources_urls", new JSONArray((Collection) arrayList));
        C5136tl c5136tl = this.synchronizedFullResponse;
        if (c5136tl != null) {
            JsonUtils.putJSONObject(jSONObject, "full_response", c5136tl.m52674a());
        } else {
            synchronized (this.fullResponseLock) {
                JsonUtils.putJSONObject(jSONObject, "full_response", this.fullResponse);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public void m51617b(String str) {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            c5136tl.m52684b("html", str);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html", str);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m51618d(Uri uri) {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            c5136tl.m52684b("video", uri.toString());
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "video", uri.toString());
        }
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public C4721mg getAdEventTracker() {
        return this.f58145o;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        JSONObject jSONObjectDeepCopy;
        JSONObject jSONObjectM52674a;
        C5136tl c5136tl = this.synchronizedFullResponse;
        if (c5136tl != null) {
            jSONObjectM52674a = c5136tl.m52674a();
        } else {
            synchronized (this.fullResponseLock) {
                jSONObjectDeepCopy = JsonUtils.deepCopy(this.fullResponse);
            }
            jSONObjectM52674a = jSONObjectDeepCopy;
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObjectM52674a, AbstractC16378b.JSON_KEY_ADS, new JSONArray());
        if (jSONArray.length() > 0) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, 0, new JSONObject());
            JsonUtils.putString(jSONObject, "html", this.f58142l);
            JsonUtils.putString(jSONObject, "video", this.f58143m);
            JsonUtils.putString(jSONObject, "stream_url", this.f58144n);
        }
        return jSONObjectM52674a;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        return mo46271u0() != null;
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public boolean isOpenMeasurementEnabled() {
        if (this.sdk.m52022V().m50692e()) {
            return true;
        }
        return getBooleanFromAdObject("omsdk_enabled", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: j */
    public Uri mo46261j() {
        String stringFromAdObject = getStringFromAdObject(CampaignEx.JSON_KEY_CLICK_URL, "");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* JADX INFO: renamed from: k1 */
    public AbstractC4145e.a m51619k1() {
        return m51735a(getIntFromAdObject("expandable_style", AbstractC4145e.a.INVISIBLE.m45997b()));
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: l0 */
    public Uri mo46263l0() {
        String stringFromAdObject = getStringFromAdObject("video_click_url", "");
        return StringUtils.isValidString(stringFromAdObject) ? Uri.parse(stringFromAdObject) : mo46261j();
    }

    /* JADX INFO: renamed from: l1 */
    public String m51620l1() {
        return getStringFromAdObject("html", "");
    }

    /* JADX INFO: renamed from: m1 */
    public String m51621m1() {
        return getStringFromAdObject(AbstractC16378b.JSON_KEY_HTML_URL, "");
    }

    /* JADX INFO: renamed from: n1 */
    public float m51622n1() {
        return getFloatFromAdObject("mraid_close_delay_graphic", 0.0f);
    }

    /* JADX INFO: renamed from: o1 */
    public String m51623o1() {
        return this.f58144n;
    }

    /* JADX INFO: renamed from: q1 */
    public String m51624q1() {
        return getStringFromAdObject("video", "");
    }

    /* JADX INFO: renamed from: r1 */
    public boolean m51625r1() {
        if (this.adObject.has("close_button_expandable_hidden")) {
            return getBooleanFromAdObject("close_button_expandable_hidden", Boolean.FALSE);
        }
        return true;
    }

    /* JADX INFO: renamed from: s1 */
    public void m51626s1() {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            c5136tl.m52685c("stream_url");
            return;
        }
        synchronized (this.adObjectLock) {
            this.adObject.remove("stream_url");
        }
    }

    /* JADX INFO: renamed from: t1 */
    public boolean m51627t1() {
        return getBooleanFromAdObject("should_cache_html_url_contents", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: u0 */
    public Uri mo46271u0() {
        String strM51615p1 = m51615p1();
        if (StringUtils.isValidString(strM51615p1)) {
            return Uri.parse(strM51615p1);
        }
        String strM51624q1 = m51624q1();
        if (StringUtils.isValidString(strM51624q1)) {
            return Uri.parse(strM51624q1);
        }
        return null;
    }

    /* JADX INFO: renamed from: u1 */
    public boolean m51628u1() {
        return getBooleanFromAdObject("should_respect_whitelist_when_retrieving_html_from_url", Boolean.FALSE);
    }
}
