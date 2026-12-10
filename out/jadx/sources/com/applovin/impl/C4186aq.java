package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.aq */
/* JADX INFO: loaded from: classes13.dex */
public class C4186aq extends AbstractC4963b implements InterfaceC4437hh {

    /* JADX INFO: renamed from: l */
    private final String f53154l;

    /* JADX INFO: renamed from: m */
    private final String f53155m;

    /* JADX INFO: renamed from: n */
    private final C4519jq f53156n;

    /* JADX INFO: renamed from: o */
    private final long f53157o;

    /* JADX INFO: renamed from: p */
    private final C4768nq f53158p;

    /* JADX INFO: renamed from: q */
    private final C4298dq f53159q;

    /* JADX INFO: renamed from: r */
    private final String f53160r;

    /* JADX INFO: renamed from: s */
    private final C4261cq f53161s;

    /* JADX INFO: renamed from: t */
    private final C4912rg f53162t;

    /* JADX INFO: renamed from: u */
    private final Set f53163u;

    /* JADX INFO: renamed from: v */
    private final Set f53164v;

    /* JADX INFO: renamed from: com.applovin.impl.aq$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private JSONObject f53165a;

        /* JADX INFO: renamed from: b */
        private JSONObject f53166b;

        /* JADX INFO: renamed from: c */
        private C5018j f53167c;

        /* JADX INFO: renamed from: d */
        private long f53168d;

        /* JADX INFO: renamed from: e */
        private String f53169e;

        /* JADX INFO: renamed from: f */
        private String f53170f;

        /* JADX INFO: renamed from: g */
        private C4519jq f53171g;

        /* JADX INFO: renamed from: h */
        private C4768nq f53172h;

        /* JADX INFO: renamed from: i */
        private C4298dq f53173i;

        /* JADX INFO: renamed from: j */
        private C4261cq f53174j;

        /* JADX INFO: renamed from: k */
        private Set f53175k;

        /* JADX INFO: renamed from: l */
        private Set f53176l;

        /* JADX INFO: renamed from: a */
        public b m46301a(long j3) {
            this.f53168d = j3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46302a(C4261cq c4261cq) {
            this.f53174j = c4261cq;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46303a(C4298dq c4298dq) {
            this.f53173i = c4298dq;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46304a(C4519jq c4519jq) {
            this.f53171g = c4519jq;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46305a(C4768nq c4768nq) {
            this.f53172h = c4768nq;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46306a(C5018j c5018j) {
            if (c5018j == null) {
                throw new IllegalArgumentException("No sdk specified.");
            }
            this.f53167c = c5018j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46307a(String str) {
            this.f53170f = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46308a(Set set) {
            this.f53176l = set;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m46309a(JSONObject jSONObject) {
            if (jSONObject == null) {
                throw new IllegalArgumentException("No ad object specified.");
            }
            this.f53165a = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C4186aq m46310a() {
            return new C4186aq(this);
        }

        /* JADX INFO: renamed from: b */
        public b m46311b(String str) {
            this.f53169e = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m46312b(Set set) {
            this.f53175k = set;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m46313b(JSONObject jSONObject) {
            if (jSONObject == null) {
                throw new IllegalArgumentException("No full ad response specified.");
            }
            this.f53166b = jSONObject;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.aq$c */
    /* JADX INFO: loaded from: classes5.dex */
    public enum c {
        COMPANION_AD,
        VIDEO
    }

    /* JADX INFO: renamed from: com.applovin.impl.aq$d */
    /* JADX INFO: loaded from: classes8.dex */
    public enum d {
        IMPRESSION,
        VIDEO_CLICK,
        COMPANION_CLICK,
        VIDEO,
        COMPANION,
        INDUSTRY_ICON_IMPRESSION,
        INDUSTRY_ICON_CLICK,
        ERROR
    }

    private C4186aq(b bVar) {
        super(bVar.f53165a, bVar.f53166b, bVar.f53167c);
        this.f53154l = bVar.f53169e;
        this.f53156n = bVar.f53171g;
        this.f53155m = bVar.f53170f;
        this.f53158p = bVar.f53172h;
        this.f53159q = bVar.f53173i;
        this.f53161s = bVar.f53174j;
        this.f53163u = bVar.f53175k;
        this.f53164v = bVar.f53176l;
        this.f53162t = new C4912rg(this);
        Uri uriMo46271u0 = mo46271u0();
        if (uriMo46271u0 != null) {
            this.f53160r = uriMo46271u0.toString();
        } else {
            this.f53160r = "";
        }
        this.f53157o = bVar.f53168d;
    }

    /* JADX INFO: renamed from: a */
    public static C4186aq m46239a(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "full_response", (JSONObject) null);
        if (jSONObject2 == null) {
            return null;
        }
        bVar.f53166b = jSONObject2;
        JSONObject jSONObject3 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject2, AbstractC16378b.JSON_KEY_ADS, new JSONArray()), 0, (JSONObject) null);
        if (jSONObject3 == null) {
            return null;
        }
        bVar.f53165a = jSONObject3;
        bVar.f53167c = c5018j;
        bVar.f53168d = JsonUtils.getLong(jSONObject, "created_at_millis", 0L);
        bVar.f53169e = JsonUtils.getString(jSONObject, "title", "");
        bVar.f53170f = JsonUtils.getString(jSONObject, "ad_description", "");
        bVar.f53171g = C4519jq.m49142a(JsonUtils.getJSONObject(jSONObject, "system_info", (JSONObject) null), c5018j);
        bVar.f53172h = C4768nq.m50321a(JsonUtils.getJSONObject(jSONObject, "video_creative", (JSONObject) null), c5018j);
        bVar.f53173i = C4298dq.m47387a(JsonUtils.getJSONObject(jSONObject, "companion_ad", (JSONObject) null), c5018j);
        bVar.f53174j = C4261cq.m47018a(JsonUtils.getJSONObject(jSONObject, "ad_verifications", (JSONObject) null), c5018j);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "impression_trackers", new JSONArray());
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            C4556kq c4556kqM49331a = C4556kq.m49331a(JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null), c5018j);
            if (c4556kqM49331a != null) {
                hashSet.add(c4556kqM49331a);
            }
        }
        bVar.f53175k = hashSet;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "error_trackers", new JSONArray());
        HashSet hashSet2 = new HashSet();
        for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
            C4556kq c4556kqM49331a2 = C4556kq.m49331a(JsonUtils.getJSONObject(jSONArray2, i4, (JSONObject) null), c5018j);
            if (c4556kqM49331a2 != null) {
                hashSet2.add(c4556kqM49331a2);
            }
        }
        bVar.f53176l = hashSet2;
        C4186aq c4186aq = new C4186aq(bVar);
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject, "cached_ad_html_resources_urls", new JSONArray());
        for (int i5 = 0; i5 < jSONArray3.length(); i5++) {
            Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray3, i5, null);
            if (objectAtIndex instanceof String) {
                String str = (String) objectAtIndex;
                if (!TextUtils.isEmpty(str)) {
                    c4186aq.m51737a(Uri.parse(str));
                }
            }
        }
        return c4186aq;
    }

    /* JADX INFO: renamed from: a */
    private Set m46240a(c cVar, String[] strArr) {
        C4298dq c4298dq;
        C4768nq c4768nq;
        if (strArr == null || strArr.length <= 0) {
            return Collections.emptySet();
        }
        Map mapM47390d = (cVar != c.VIDEO || (c4768nq = this.f53158p) == null) ? (cVar != c.COMPANION_AD || (c4298dq = this.f53159q) == null) ? null : c4298dq.m47390d() : c4768nq.m50328e();
        HashSet hashSet = new HashSet();
        if (mapM47390d != null && !mapM47390d.isEmpty()) {
            for (String str : strArr) {
                if (mapM47390d.containsKey(str)) {
                    hashSet.addAll((Collection) mapM47390d.get(str));
                }
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: m1 */
    private Set m46242m1() {
        C4298dq c4298dq = this.f53159q;
        return c4298dq != null ? c4298dq.m47388b() : Collections.emptySet();
    }

    /* JADX INFO: renamed from: q1 */
    private String m46243q1() {
        String stringFromAdObject = getStringFromAdObject("vimp_url", null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    /* JADX INFO: renamed from: u1 */
    private Set m46244u1() {
        C4768nq c4768nq = this.f53158p;
        return c4768nq != null ? c4768nq.m50325b() : Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public /* synthetic */ List m46245w(C5136tl c5136tl) {
        return AbstractC5325yp.m54213a(c5136tl.m52675a("vimp_urls", new JSONObject()), getClCode(), null, m46243q1(), m51717R(), m51726V0(), this.sdk);
    }

    /* JADX INFO: renamed from: A1 */
    public boolean m46246A1() {
        return getBooleanFromAdObject("cache_companion_ad", Boolean.TRUE);
    }

    /* JADX INFO: renamed from: B1 */
    public boolean m46247B1() {
        return getBooleanFromAdObject("cache_video", Boolean.TRUE);
    }

    /* JADX INFO: renamed from: C1 */
    public boolean m46248C1() {
        return getBooleanFromAdObject("vast_fire_click_trackers_on_html_clicks", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: D1 */
    public boolean m46249D1() {
        return getBooleanFromAdObject("iopms", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: E1 */
    public boolean m46250E1() {
        return getBooleanFromAdObject("iopmsfsr", Boolean.TRUE);
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: F */
    public List mo46251F() {
        List listM54213a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.us
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f59767a.m46245w((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54213a = AbstractC5325yp.m54213a(getJsonObjectFromAdObject("vimp_urls", new JSONObject()), getClCode(), null, m46243q1(), m51717R(), m51726V0(), this.sdk);
        }
        return listM54213a;
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: G0 */
    public boolean mo46252G0() {
        return getBooleanFromFullResponse("is_persisted_ad", false);
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: J0 */
    public boolean mo46253J0() {
        return getBooleanFromAdObject("video_clickable", Boolean.FALSE) && mo46261j() != null;
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: K0 */
    public boolean mo46254K0() {
        return getBooleanFromAdObject("vast_is_streaming", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: N0 */
    public void mo46255N0() {
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: Q */
    public String mo46256Q() {
        return this.f53160r;
    }

    /* JADX INFO: renamed from: a */
    public Set m46257a(d dVar, String str) {
        return m46258a(dVar, new String[]{str});
    }

    /* JADX INFO: renamed from: a */
    public Set m46258a(d dVar, String[] strArr) {
        this.sdk.m52003I();
        if (C5030n.m52216a()) {
            this.sdk.m52003I().m52227a("VastAd", "Retrieving trackers of type '" + dVar + "' and events '" + Arrays.toString(strArr) + "'...");
        }
        if (dVar == d.IMPRESSION) {
            return this.f53163u;
        }
        if (dVar == d.VIDEO_CLICK) {
            return m46244u1();
        }
        if (dVar == d.COMPANION_CLICK) {
            return m46242m1();
        }
        if (dVar == d.VIDEO) {
            return m46240a(c.VIDEO, strArr);
        }
        if (dVar == d.COMPANION) {
            return m46240a(c.COMPANION_AD, strArr);
        }
        if (dVar == d.INDUSTRY_ICON_CLICK) {
            return m46268r1().m48348b();
        }
        if (dVar == d.INDUSTRY_ICON_IMPRESSION) {
            return m46268r1().m48352f();
        }
        if (dVar == d.ERROR) {
            return this.f53164v;
        }
        this.sdk.m52003I();
        if (C5030n.m52216a()) {
            this.sdk.m52003I().m52230b("VastAd", "Failed to retrieve trackers of invalid type '" + dVar + "' and events '" + Arrays.toString(strArr) + "'");
        }
        return Collections.emptySet();
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "created_at_millis", this.f53157o);
        JsonUtils.putString(jSONObject, "title", this.f53154l);
        JsonUtils.putString(jSONObject, "ad_description", this.f53155m);
        C4519jq c4519jq = this.f53156n;
        if (c4519jq != null) {
            JsonUtils.putJSONObject(jSONObject, "system_info", c4519jq.mo46259a());
        }
        C4768nq c4768nq = this.f53158p;
        if (c4768nq != null) {
            JsonUtils.putJSONObject(jSONObject, "video_creative", c4768nq.mo46259a());
        }
        C4298dq c4298dq = this.f53159q;
        if (c4298dq != null) {
            JsonUtils.putJSONObject(jSONObject, "companion_ad", c4298dq.mo46259a());
        }
        C4261cq c4261cq = this.f53161s;
        if (c4261cq != null) {
            JsonUtils.putJSONObject(jSONObject, "ad_verifications", c4261cq.mo46259a());
        }
        if (this.f53163u != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f53163u.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C4556kq) it.next()).mo46259a());
            }
            JsonUtils.putJsonArray(jSONObject, "impression_trackers", jSONArray);
        }
        if (this.f53164v != null) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = this.f53164v.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((C4556kq) it2.next()).mo46259a());
            }
            JsonUtils.putJsonArray(jSONObject, "error_trackers", jSONArray2);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it3 = m51767i().iterator();
        while (it3.hasNext()) {
            arrayList.add(((Uri) it3.next()).toString());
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
    public void m46260b(String str) {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            c5136tl.m52684b("html_template", str);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html_template", str);
        }
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4186aq) || !super.equals(obj)) {
            return false;
        }
        C4186aq c4186aq = (C4186aq) obj;
        String str = this.f53154l;
        if (str == null ? c4186aq.f53154l != null : !str.equals(c4186aq.f53154l)) {
            return false;
        }
        String str2 = this.f53155m;
        if (str2 == null ? c4186aq.f53155m != null : !str2.equals(c4186aq.f53155m)) {
            return false;
        }
        C4519jq c4519jq = this.f53156n;
        if (c4519jq == null ? c4186aq.f53156n != null : !c4519jq.equals(c4186aq.f53156n)) {
            return false;
        }
        C4768nq c4768nq = this.f53158p;
        if (c4768nq == null ? c4186aq.f53158p != null : !c4768nq.equals(c4186aq.f53158p)) {
            return false;
        }
        C4298dq c4298dq = this.f53159q;
        if (c4298dq == null ? c4186aq.f53159q != null : !c4298dq.equals(c4186aq.f53159q)) {
            return false;
        }
        C4261cq c4261cq = this.f53161s;
        if (c4261cq == null ? c4186aq.f53161s != null : !c4261cq.equals(c4186aq.f53161s)) {
            return false;
        }
        Set set = this.f53163u;
        if (set == null ? c4186aq.f53163u != null : !set.equals(c4186aq.f53163u)) {
            return false;
        }
        Set set2 = this.f53164v;
        Set set3 = c4186aq.f53164v;
        if (set2 != null) {
            return set2.equals(set3);
        }
        return set3 == null;
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public C4912rg getAdEventTracker() {
        return this.f53162t;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        return this.f53157o;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        return this.fullResponse;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        List listM50330g;
        C4768nq c4768nq = this.f53158p;
        return (c4768nq == null || (listM50330g = c4768nq.m50330g()) == null || listM50330g.size() <= 0) ? false : true;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f53154l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f53155m;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        C4519jq c4519jq = this.f53156n;
        int iHashCode4 = (iHashCode3 + (c4519jq != null ? c4519jq.hashCode() : 0)) * 31;
        C4768nq c4768nq = this.f53158p;
        int iHashCode5 = (iHashCode4 + (c4768nq != null ? c4768nq.hashCode() : 0)) * 31;
        C4298dq c4298dq = this.f53159q;
        int iHashCode6 = (iHashCode5 + (c4298dq != null ? c4298dq.hashCode() : 0)) * 31;
        C4261cq c4261cq = this.f53161s;
        int iHashCode7 = (iHashCode6 + (c4261cq != null ? c4261cq.hashCode() : 0)) * 31;
        Set set = this.f53163u;
        int iHashCode8 = (iHashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        Set set2 = this.f53164v;
        return iHashCode8 + (set2 != null ? set2.hashCode() : 0);
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public boolean isOpenMeasurementEnabled() {
        return getBooleanFromAdObject("omsdk_enabled", Boolean.TRUE) && this.f53161s != null;
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: j */
    public Uri mo46261j() {
        C4768nq c4768nq = this.f53158p;
        if (c4768nq != null) {
            return c4768nq.m50326c();
        }
        return null;
    }

    /* JADX INFO: renamed from: k1 */
    public C4261cq m46262k1() {
        return this.f53161s;
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: l0 */
    public Uri mo46263l0() {
        return mo46261j();
    }

    /* JADX INFO: renamed from: l1 */
    public C4298dq m46264l1() {
        return this.f53159q;
    }

    /* JADX INFO: renamed from: n1 */
    public String m46265n1() {
        return getStringFromAdObject("html_template", "");
    }

    /* JADX INFO: renamed from: o1 */
    public Uri m46266o1() {
        String stringFromAdObject = getStringFromAdObject("html_template_url", null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* JADX INFO: renamed from: p1 */
    public c m46267p1() {
        return "companion_ad".equalsIgnoreCase(getStringFromAdObject("vast_first_caching_operation", "companion_ad")) ? c.COMPANION_AD : c.VIDEO;
    }

    /* JADX INFO: renamed from: r1 */
    public C4409gq m46268r1() {
        C4768nq c4768nq = this.f53158p;
        if (c4768nq != null) {
            return c4768nq.m50329f();
        }
        return null;
    }

    /* JADX INFO: renamed from: s1 */
    public long m46269s1() {
        return getLongFromAdObject("real_close_delay", 0L);
    }

    /* JADX INFO: renamed from: t1 */
    public C4519jq m46270t1() {
        return this.f53156n;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public String toString() {
        return "VastAd{title='" + this.f53154l + "', adDescription='" + this.f53155m + "', systemInfo=" + this.f53156n + ", videoCreative=" + this.f53158p + ", companionAd=" + this.f53159q + ", adVerifications=" + this.f53161s + ", impressionTrackers=" + this.f53163u + ", errorTrackers=" + this.f53164v + '}';
    }

    @Override // com.applovin.impl.sdk.p038ad.AbstractC4963b
    /* JADX INFO: renamed from: u0 */
    public Uri mo46271u0() {
        C4805oq c4805oqM46273w1 = m46273w1();
        if (c4805oqM46273w1 != null) {
            return c4805oqM46273w1.m50615e();
        }
        return null;
    }

    /* JADX INFO: renamed from: v1 */
    public C4768nq m46272v1() {
        return this.f53158p;
    }

    /* JADX INFO: renamed from: w1 */
    public C4805oq m46273w1() {
        Long lM47473f = AbstractC4313e4.m47473f(this.sdk);
        return this.f53158p.m50324a(lM47473f != null ? lM47473f.longValue() : 0L);
    }

    /* JADX INFO: renamed from: x1 */
    public boolean m46274x1() {
        return m46268r1() != null;
    }

    /* JADX INFO: renamed from: y1 */
    public boolean m46275y1() {
        return getBooleanFromAdObject("vast_immediate_ad_load", Boolean.TRUE);
    }

    /* JADX INFO: renamed from: z1 */
    public void m46276z1() {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            c5136tl.m52685c("vast_is_streaming");
            return;
        }
        synchronized (this.adObjectLock) {
            this.adObject.remove("vast_is_streaming");
        }
    }
}
