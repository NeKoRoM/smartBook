package com.applovin.impl.sdk.p038ad;

import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.arch.core.util.Function;
import androidx.core.util.Consumer;
import com.applovin.impl.AbstractC4583lg;
import com.applovin.impl.AbstractC5105sr;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.C4277d5;
import com.applovin.impl.C4326eh;
import com.applovin.impl.C4885qq;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5136tl;
import com.applovin.impl.InterfaceC4437hh;
import com.applovin.impl.adview.AbstractC4145e;
import com.applovin.impl.adview.C4160m;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.ad.b */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC4963b extends AppLovinAdImpl implements InterfaceC4437hh {

    /* JADX INFO: renamed from: f */
    private final List f58146f;

    /* JADX INFO: renamed from: g */
    private final AtomicBoolean f58147g;

    /* JADX INFO: renamed from: h */
    private final AtomicBoolean f58148h;

    /* JADX INFO: renamed from: i */
    private final AtomicReference f58149i;

    /* JADX INFO: renamed from: j */
    private final Bundle f58150j;

    /* JADX INFO: renamed from: k */
    private d f58151k;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.ad.b$b */
    /* JADX INFO: loaded from: classes3.dex */
    public enum b {
        UNSPECIFIED,
        DISMISS,
        DO_NOT_DISMISS
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.ad.b$c */
    /* JADX INFO: loaded from: classes5.dex */
    public enum c {
        DEFAULT,
        ACTIVITY_PORTRAIT,
        ACTIVITY_LANDSCAPE
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.ad.b$d */
    /* JADX INFO: loaded from: classes9.dex */
    public class d {

        /* JADX INFO: renamed from: a */
        public final int f58160a;

        /* JADX INFO: renamed from: b */
        public final int f58161b;

        /* JADX INFO: renamed from: c */
        public final int f58162c;

        /* JADX INFO: renamed from: d */
        public final int f58163d;

        /* JADX INFO: renamed from: e */
        public final int f58164e;

        private d() {
            this.f58160a = AppLovinSdkUtils.dpToPx(C5018j.m51984m(), AbstractC4963b.this.m51775m());
            this.f58161b = AppLovinSdkUtils.dpToPx(C5018j.m51984m(), AbstractC4963b.this.m51779o());
            this.f58162c = AppLovinSdkUtils.dpToPx(C5018j.m51984m(), AbstractC4963b.this.m51772k());
            this.f58163d = AppLovinSdkUtils.dpToPx(C5018j.m51984m(), ((Integer) ((AppLovinAdBase) AbstractC4963b.this).sdk.m52027a(C5097sj.f59032q1)).intValue());
            this.f58164e = AppLovinSdkUtils.dpToPx(C5018j.m51984m(), ((Integer) ((AppLovinAdBase) AbstractC4963b.this).sdk.m52027a(C5097sj.f59024p1)).intValue());
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.ad.b$e */
    /* JADX INFO: loaded from: classes3.dex */
    public enum e {
        RESIZE_ASPECT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT
    }

    public AbstractC4963b(JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
        super(jSONObject, jSONObject2, c5018j);
        this.f58146f = CollectionUtils.synchronizedList();
        this.f58147g = new AtomicBoolean();
        this.f58148h = new AtomicBoolean();
        this.f58149i = new AtomicReference();
        this.f58150j = new Bundle();
    }

    /* JADX INFO: renamed from: K */
    private List m51639K() {
        return getIntegerListFromAdObject("multi_close_style", null);
    }

    /* JADX INFO: renamed from: a */
    private AbstractC4145e.a m51654a(boolean z2) {
        return z2 ? AbstractC4145e.a.WHITE_ON_TRANSPARENT : AbstractC4145e.a.WHITE_ON_BLACK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ List m51656a(MotionEvent motionEvent, boolean z2, C5136tl c5136tl) {
        return AbstractC5325yp.m54214a(c5136tl.m52675a("video_click_tracking_urls", new JSONObject()), m51661a(motionEvent, true, z2), null, m51717R(), m51726V0(), this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ List m51657a(MotionEvent motionEvent, boolean z2, boolean z3, C5136tl c5136tl) {
        return AbstractC5325yp.m54214a(c5136tl.m52675a("click_tracking_urls", new JSONObject()), m51661a(motionEvent, z2, z3), m51665c(motionEvent, z2, z3), m51717R(), m51726V0(), this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ List m51658a(Function function, C5136tl c5136tl) {
        return (List) function.apply(c5136tl.m52673a("omid_verification_script_resources", (JSONArray) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ List m51659a(C5136tl c5136tl) {
        return AbstractC5325yp.m54212a(c5136tl.m52675a("ad_closed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ List m51660a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
            try {
                URL url = new URL(JsonUtils.getString(jSONObject, "url", null));
                String string = JsonUtils.getString(jSONObject, "vendor_key", null);
                String string2 = JsonUtils.getString(jSONObject, "parameters", null);
                if (StringUtils.isValidString(string) && StringUtils.isValidString(string2)) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(string, url, string2));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                }
            } catch (Throwable th) {
                this.sdk.m52003I();
                if (C5030n.m52216a()) {
                    this.sdk.m52003I().m52228a("DirectAd", "Failed to parse OMID verification script resource", th);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private Map m51661a(MotionEvent motionEvent, boolean z2, boolean z3) {
        Point pointM54346b = AbstractC5340z3.m54346b(C5018j.m51984m());
        HashMap map = new HashMap(7);
        map.put("{CLCODE}", getClCode());
        map.put("{CLICK_X}", String.valueOf(motionEvent != null ? motionEvent.getRawX() : -1.0f));
        map.put("{CLICK_Y}", String.valueOf(motionEvent != null ? motionEvent.getRawY() : -1.0f));
        map.put("{SCREEN_WIDTH}", String.valueOf(pointM54346b.x));
        map.put("{SCREEN_HEIGHT}", String.valueOf(pointM54346b.y));
        map.put("{IS_VIDEO_CLICK}", String.valueOf(z2));
        map.put("{IS_INSTALL}", String.valueOf(z3));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m51662a(String str, C5136tl c5136tl) {
        JsonUtils.putString(c5136tl.m52675a("video_button_properties", (JSONObject) null), "video_button_html", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ List m51664b(C5136tl c5136tl) {
        return AbstractC5325yp.m54212a(c5136tl.m52675a("app_killed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: renamed from: c */
    private String m51665c(MotionEvent motionEvent, boolean z2, boolean z3) {
        String stringFromAdObject = getStringFromAdObject("click_tracking_url", null);
        Map mapM51661a = m51661a(motionEvent, z2, z3);
        if (stringFromAdObject != null) {
            return StringUtils.replace(stringFromAdObject, mapM51661a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ Map m51666c(C5136tl c5136tl) {
        try {
            return JsonUtils.toStringMap(c5136tl.m52675a("custom_tabs_http_headers", new JSONObject()));
        } catch (JSONException e3) {
            this.sdk.m52003I();
            if (C5030n.m52216a()) {
                this.sdk.m52003I().m52228a("DirectAd", "Failed to retrieve http headers for Custom Tabs", e3);
            }
            return new HashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ List m51667d(C5136tl c5136tl) {
        return AbstractC5325yp.m54212a(c5136tl.m52675a("custom_tabs_navigation_aborted_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ List m51668e(C5136tl c5136tl) {
        return AbstractC5325yp.m54212a(c5136tl.m52675a("custom_tabs_navigation_failed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ List m51669f(C5136tl c5136tl) {
        return AbstractC5325yp.m54212a(c5136tl.m52675a("custom_tabs_navigation_finished_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List m51670g(C5136tl c5136tl) {
        return AbstractC5325yp.m54212a(c5136tl.m52675a("custom_tabs_navigation_started_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ C4277d5 m51671h(C5136tl c5136tl) {
        JSONObject jSONObjectM52675a = c5136tl.m52675a("custom_tabs_settings", (JSONObject) null);
        if (jSONObjectM52675a != null) {
            return new C4277d5(jSONObjectM52675a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ List m51672i(C5136tl c5136tl) {
        return AbstractC5325yp.m54212a(c5136tl.m52675a("custom_tabs_tab_hidden_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public /* synthetic */ List m51673j(C5136tl c5136tl) {
        return AbstractC5325yp.m54212a(c5136tl.m52675a("custom_tabs_tab_shown_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Bundle m51674k(C5136tl c5136tl) {
        return JsonUtils.toBundle(c5136tl.m52675a("ah_parameters", (JSONObject) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ List m51675l(C5136tl c5136tl) {
        return AbstractC5325yp.m54213a(c5136tl.m52675a("imp_urls", new JSONObject()), getClCode(), null, null, m51717R(), m51726V0(), this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Map m51676m(C5136tl c5136tl) {
        try {
            return JsonUtils.toStringMap(c5136tl.m52675a("http_headers_for_postbacks", new JSONObject()));
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static /* synthetic */ String m51677n(C5136tl c5136tl) {
        return JsonUtils.getString(c5136tl.m52675a("video_button_properties", (JSONObject) null), "video_button_base_url", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static /* synthetic */ String m51678o(C5136tl c5136tl) {
        return JsonUtils.getString(c5136tl.m52675a("video_button_properties", (JSONObject) null), "video_button_html", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static /* synthetic */ String m51679p(C5136tl c5136tl) {
        return JsonUtils.getString(c5136tl.m52675a("video_button_properties", (JSONObject) null), "video_button_html_url", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ C4885qq m51680q(C5136tl c5136tl) {
        return new C4885qq(c5136tl.m52675a("video_button_properties", (JSONObject) null), this.sdk);
    }

    /* JADX INFO: renamed from: q0 */
    private String m51681q0() {
        String stringFromAdObject = getStringFromAdObject("video_end_url", null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ List m51682r(C5136tl c5136tl) {
        return AbstractC5325yp.m54212a(c5136tl.m52675a("video_end_urls", new JSONObject()), getClCode(), m51681q0(), this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static /* synthetic */ C4160m m51683s(C5136tl c5136tl) {
        JSONObject jSONObjectM52675a = c5136tl.m52675a("web_view_settings", (JSONObject) null);
        if (jSONObjectM52675a != null) {
            return new C4160m(jSONObjectM52675a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ Boolean m51684t(C5136tl c5136tl) {
        return JsonUtils.getBoolean(c5136tl.m52675a("video_button_properties", (JSONObject) null), "should_cache_video_button_html_assets", Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static /* synthetic */ Boolean m51685u(C5136tl c5136tl) {
        return JsonUtils.getBoolean(c5136tl.m52675a("video_button_properties", (JSONObject) null), "should_cache_video_button_html_url_contents", Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static /* synthetic */ Boolean m51686v(C5136tl c5136tl) {
        return JsonUtils.getBoolean(c5136tl.m52675a("video_button_properties", (JSONObject) null), "should_respect_whitelist_when_retrieving_video_button_html_from_url", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: A */
    public List m51690A() {
        return getStringListFromAdObject("custom_tabs_warmup_urls", Collections.emptyList());
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m51691A0() {
        return getBooleanFromAdObject("lhs_close_button", (Boolean) this.sdk.m52027a(C5097sj.f58851S1));
    }

    /* JADX INFO: renamed from: B */
    public boolean m51692B() {
        return getBooleanFromAdObject("dismiss_on_skip", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: B0 */
    public boolean m51693B0() {
        return getBooleanFromAdObject("custom_tabs_client_warmup_enabled", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: C */
    public int m51694C() {
        return getIntFromAdObject("poststitial_dismiss_forward_delay_millis", -1);
    }

    /* JADX INFO: renamed from: C0 */
    public boolean m51695C0() {
        return getBooleanFromAdObject("custom_tabs_enabled", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: D */
    public int m51696D() {
        return getIntFromAdObject("poststitial_shown_forward_delay_millis", -1);
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m51697D0() {
        return getBooleanFromAdObject("forward_lifecycle_events_to_webview", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: E */
    public int m51698E() {
        return AbstractC5325yp.m54194a(getIntFromAdObject("graphic_completion_percent", -1), 90);
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m51699E0() {
        return getBooleanFromAdObject("gase", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: F */
    public List mo46251F() {
        List listM54213a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.k
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58184a.m51675l((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54213a = AbstractC5325yp.m54213a(getJsonObjectFromAdObject("imp_urls", new JSONObject()), getClCode(), null, null, m51717R(), m51726V0(), this.sdk);
        }
        return listM54213a;
    }

    /* JADX INFO: renamed from: F0 */
    public boolean m51700F0() {
        return getBooleanFromAdObject("lock_current_orientation", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: G */
    public int m51701G() {
        return getIntFromAdObject("mdafra", ((Integer) this.sdk.m52027a(C5097sj.f58864U0)).intValue());
    }

    /* JADX INFO: renamed from: G0 */
    public abstract boolean mo46252G0();

    /* JADX INFO: renamed from: H */
    public boolean m51702H() {
        return getBooleanFromAdObject("playback_requires_user_action", Boolean.TRUE);
    }

    /* JADX INFO: renamed from: H0 */
    public AtomicBoolean m51703H0() {
        return this.f58147g;
    }

    /* JADX INFO: renamed from: I */
    public String m51704I() {
        return getStringFromFullResponse("event_id", null);
    }

    /* JADX INFO: renamed from: I0 */
    public boolean m51705I0() {
        return getBooleanFromAdObject("lhs_skip_button", (Boolean) this.sdk.m52027a(C5097sj.f58945f2));
    }

    /* JADX INFO: renamed from: J */
    public List m51706J() {
        List listM51639K = m51639K();
        if (listM51639K == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listM51639K.size());
        Iterator it = listM51639K.iterator();
        while (it.hasNext()) {
            arrayList.add(m51735a(((Integer) it.next()).intValue()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J0 */
    public boolean mo46253J0() {
        return getBooleanFromAdObject("video_clickable", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: K0 */
    public abstract boolean mo46254K0();

    /* JADX INFO: renamed from: L */
    public List m51707L() {
        return getIntegerListFromAdObject("multi_close_delay_graphic", null);
    }

    /* JADX INFO: renamed from: L0 */
    public boolean m51708L0() {
        return getBooleanFromAdObject("web_contents_debugging_enabled", Boolean.valueOf(AbstractC5325yp.m54280h(C5018j.m51984m()) || AbstractC5325yp.m54276f(C5018j.m51984m()) || ((Boolean) this.sdk.m52027a(C5097sj.f58949f6)).booleanValue()));
    }

    /* JADX INFO: renamed from: M */
    public Uri m51709M() {
        String stringFromAdObject = getStringFromAdObject("mute_image", "https://assets.applovin.com/sound_off.png");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    public boolean m51710M0() {
        return getBooleanFromAdObject("web_video", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: N */
    public String m51711N() {
        return getStringFromAdObject("nia_button_title", "");
    }

    /* JADX INFO: renamed from: N0 */
    public abstract void mo46255N0();

    /* JADX INFO: renamed from: O */
    public String m51712O() {
        return getStringFromAdObject("nia_message", "");
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m51713O0() {
        return getBooleanFromAdObject("should_apply_mute_setting_to_poststitial", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: P */
    public String m51714P() {
        return getStringFromAdObject("nia_title", "");
    }

    /* JADX INFO: renamed from: P0 */
    public boolean m51715P0() {
        return getBooleanFromAdObject("should_apply_web_view_settings_to_web_view_button", (Boolean) this.sdk.m52027a(C5097sj.f58981j6));
    }

    /* JADX INFO: renamed from: Q */
    public abstract String mo46256Q();

    /* JADX INFO: renamed from: Q0 */
    public boolean m51716Q0() {
        C5136tl c5136tl = this.synchronizedAdObject;
        return c5136tl != null ? ((Boolean) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.e
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4963b.m51684t((C5136tl) obj);
            }
        })).booleanValue() : JsonUtils.getBoolean(getJsonObjectFromAdObject("video_button_properties", null), "should_cache_video_button_html_assets", Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: renamed from: R */
    public Map m51717R() {
        HashMap map = new HashMap();
        try {
            C5136tl c5136tl = this.synchronizedAdObject;
            map.putAll(c5136tl != null ? (Map) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.o
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return AbstractC4963b.m51676m((C5136tl) obj);
                }
            }) : JsonUtils.toStringMap(getJsonObjectFromAdObject("http_headers_for_postbacks", new JSONObject())));
        } catch (JSONException e3) {
            this.sdk.m52003I();
            if (C5030n.m52216a()) {
                this.sdk.m52003I().m52228a("DirectAd", "Failed to retrieve http headers for postbacks", e3);
            }
        }
        if (getBooleanFromAdObject("use_webview_ua_for_postbacks", Boolean.FALSE)) {
            map.put("User-Agent", AbstractC5105sr.m52528a());
        }
        return map;
    }

    /* JADX INFO: renamed from: R0 */
    public boolean m51718R0() {
        C5136tl c5136tl = this.synchronizedAdObject;
        return c5136tl != null ? ((Boolean) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.g
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4963b.m51685u((C5136tl) obj);
            }
        })).booleanValue() : JsonUtils.getBoolean(getJsonObjectFromAdObject("video_button_properties", null), "should_cache_video_button_html_url_contents", Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: renamed from: S */
    public b m51719S() {
        String stringFromAdObject = getStringFromAdObject("poststitial_dismiss_type", null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            if ("dismiss".equalsIgnoreCase(stringFromAdObject)) {
                return b.DISMISS;
            }
            if ("no_dismiss".equalsIgnoreCase(stringFromAdObject)) {
                return b.DO_NOT_DISMISS;
            }
        }
        return b.UNSPECIFIED;
    }

    /* JADX INFO: renamed from: S0 */
    public boolean m51720S0() {
        return this.f58148h.get();
    }

    /* JADX INFO: renamed from: T */
    public int m51721T() {
        return getColorFromAdObject("postitial_progress_bar_color", -922746881);
    }

    /* JADX INFO: renamed from: T0 */
    public boolean m51722T0() {
        return getBooleanFromAdObject("custom_tabs_should_track_events", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: U */
    public long m51723U() {
        return getLongFromAdObject("postitial_progress_bar_total_ms", -1L);
    }

    /* JADX INFO: renamed from: U0 */
    public boolean m51724U0() {
        return getBooleanFromAdObject("serfaad", (Boolean) this.sdk.m52027a(C5097sj.f58857T0));
    }

    /* JADX INFO: renamed from: V */
    public long m51725V() {
        long longFromAdObject = getLongFromAdObject("report_reward_duration", -1L);
        if (longFromAdObject >= 0) {
            return TimeUnit.SECONDS.toMillis(longFromAdObject);
        }
        return -1L;
    }

    /* JADX INFO: renamed from: V0 */
    public boolean m51726V0() {
        return getBooleanFromAdObject("fire_postbacks_from_webview", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: W */
    public int m51727W() {
        return getIntFromAdObject("report_reward_percent", -1);
    }

    /* JADX INFO: renamed from: W0 */
    public boolean m51728W0() {
        return getBooleanFromAdObject("should_forward_close_button_tapped_to_poststitial", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: X */
    public List m51729X() {
        String stringFromAdObject = getStringFromAdObject("required_html_resources", null);
        return stringFromAdObject != null ? CollectionUtils.explode(stringFromAdObject) : Collections.emptyList();
    }

    /* JADX INFO: renamed from: X0 */
    public boolean m51730X0() {
        return getBooleanFromAdObject("fmsstwvoar", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: Y */
    public List m51731Y() {
        String stringFromAdObject = getStringFromAdObject("resource_cache_prefix", null);
        return stringFromAdObject != null ? CollectionUtils.explode(stringFromAdObject) : this.sdk.m52049c(C5097sj.f58759F0);
    }

    /* JADX INFO: renamed from: Y0 */
    public boolean m51732Y0() {
        return getBooleanFromAdObject("avoms", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: Z */
    public List m51733Z() {
        return getStringListFromAdObject("rea", m51729X());
    }

    /* JADX INFO: renamed from: Z0 */
    public boolean m51734Z0() {
        return getBooleanFromAdObject("report_reward_percent_include_close_delay", Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    protected AbstractC4145e.a m51735a(int i3) {
        if (i3 == 1) {
            return AbstractC4145e.a.WHITE_ON_TRANSPARENT;
        }
        if (i3 == 2) {
            return AbstractC4145e.a.INVISIBLE;
        }
        return i3 == 3 ? AbstractC4145e.a.TRANSPARENT_SKIP : AbstractC4145e.a.WHITE_ON_BLACK;
    }

    /* JADX INFO: renamed from: a */
    public List m51736a(final MotionEvent motionEvent, final boolean z2) {
        List listM54214a;
        List list;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            list = (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.b0
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58172a.m51656a(motionEvent, z2, (C5136tl) obj);
                }
            });
        } else {
            synchronized (this.adObjectLock) {
                listM54214a = AbstractC5325yp.m54214a(getJsonObjectFromAdObject("video_click_tracking_urls", new JSONObject()), m51661a(motionEvent, true, z2), null, m51717R(), m51726V0(), this.sdk);
            }
            list = listM54214a;
        }
        return list.isEmpty() ? m51742b(motionEvent, true, z2) : list;
    }

    /* JADX INFO: renamed from: a */
    public void m51737a(Uri uri) {
        this.f58146f.add(uri);
    }

    /* JADX INFO: renamed from: a */
    public void m51738a(C4326eh c4326eh) {
        this.f58149i.set(c4326eh);
    }

    /* JADX INFO: renamed from: a */
    public void m51739a(final String str) {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            c5136tl.m52676a(new Consumer() { // from class: com.applovin.impl.sdk.ad.h
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    AbstractC4963b.m51662a(str, (C5136tl) obj);
                }
            });
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_html", str);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public String m51740a0() {
        return getStringFromAdObject("text_rewarded_inter_alert_body", "");
    }

    /* JADX INFO: renamed from: a1 */
    public boolean m51741a1() {
        return getBooleanFromAdObject("require_interaction_for_click", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: b */
    public List m51742b(final MotionEvent motionEvent, final boolean z2, final boolean z3) {
        List listM54214a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.v
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58191a.m51657a(motionEvent, z2, z3, (C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54214a = AbstractC5325yp.m54214a(getJsonObjectFromAdObject("click_tracking_urls", new JSONObject()), m51661a(motionEvent, z2, z3), m51665c(motionEvent, z2, z3), m51717R(), m51726V0(), this.sdk);
        }
        return listM54214a;
    }

    /* JADX INFO: renamed from: b */
    public void m51743b(Uri uri) {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            c5136tl.m52684b("mute_image", uri.toString());
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "mute_image", uri.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51744b(boolean z2) {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            c5136tl.m52678a("html_resources_cached", z2);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putBoolean(this.adObject, "html_resources_cached", z2);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public String m51745b0() {
        return getStringFromAdObject("text_rewarded_inter_alert_ok_action", "OK!");
    }

    /* JADX INFO: renamed from: b1 */
    public boolean m51746b1() {
        return getBooleanFromAdObject("sruifwvc", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: c */
    public void m51747c() {
        this.f58148h.set(true);
    }

    /* JADX INFO: renamed from: c */
    public void m51748c(Uri uri) {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            c5136tl.m52684b("unmute_image", uri.toString());
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "unmute_image", uri.toString());
        }
    }

    /* JADX INFO: renamed from: c0 */
    public String m51749c0() {
        return getStringFromAdObject("text_rewarded_inter_alert_title", "Watch a video to earn a reward!");
    }

    /* JADX INFO: renamed from: c1 */
    public boolean m51750c1() {
        return getBooleanFromAdObject("respect_adview_fully_watched", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: d */
    public List m51751d() {
        List listM54212a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.z
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58196a.m51659a((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54212a = AbstractC5325yp.m54212a(getJsonObjectFromAdObject("ad_closed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return listM54212a;
    }

    /* JADX INFO: renamed from: d */
    public List m51752d(MotionEvent motionEvent, boolean z2, boolean z3) {
        List<String> stringListFromAdObject = getStringListFromAdObject("privacy_sandbox_click_attribution_urls", Collections.emptyList());
        if (stringListFromAdObject.isEmpty()) {
            return stringListFromAdObject;
        }
        Map mapM51661a = m51661a(motionEvent, z2, z3);
        ArrayList arrayList = new ArrayList(stringListFromAdObject.size());
        Iterator<String> it = stringListFromAdObject.iterator();
        while (it.hasNext()) {
            arrayList.add(StringUtils.replace(it.next(), mapM51661a));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d0 */
    public AbstractC4145e.a m51753d0() {
        int intFromAdObject = getIntFromAdObject("skip_style", -1);
        return intFromAdObject == -1 ? m51777n() : m51735a(intFromAdObject);
    }

    /* JADX INFO: renamed from: d1 */
    public boolean m51754d1() {
        C5136tl c5136tl = this.synchronizedAdObject;
        return c5136tl != null ? ((Boolean) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.r
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4963b.m51686v((C5136tl) obj);
            }
        })).booleanValue() : JsonUtils.getBoolean(getJsonObjectFromAdObject("video_button_properties", null), "should_respect_whitelist_when_retrieving_video_button_html_from_url", Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public Bundle m51755e() {
        return this.f58150j;
    }

    /* JADX INFO: renamed from: e0 */
    public List m51756e0() {
        return getStringListFromAdObject("substrings_for_disabled_click_logic", Collections.emptyList());
    }

    /* JADX INFO: renamed from: e1 */
    public boolean m51757e1() {
        return getBooleanFromAdObject("show_nia", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: f */
    public C4326eh m51758f() {
        return (C4326eh) this.f58149i.getAndSet(null);
    }

    /* JADX INFO: renamed from: f0 */
    public c m51759f0() {
        c cVar = c.DEFAULT;
        String upperCase = getStringFromAdObject("ad_target", cVar.toString()).toUpperCase(Locale.ENGLISH);
        if ("ACTIVITY_PORTRAIT".equalsIgnoreCase(upperCase)) {
            return c.ACTIVITY_PORTRAIT;
        }
        return "ACTIVITY_LANDSCAPE".equalsIgnoreCase(upperCase) ? c.ACTIVITY_LANDSCAPE : cVar;
    }

    /* JADX INFO: renamed from: f1 */
    public boolean m51760f1() {
        return getBooleanFromAdObject("show_rewarded_interstitial_overlay_alert", Boolean.valueOf(AppLovinAdType.AUTO_INCENTIVIZED == getType()));
    }

    /* JADX INFO: renamed from: g */
    public List m51761g() {
        List listM54212a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.q
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58188a.m51664b((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54212a = AbstractC5325yp.m54212a(getJsonObjectFromAdObject("app_killed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return listM54212a;
    }

    /* JADX INFO: renamed from: g0 */
    public Uri m51762g0() {
        String stringFromAdObject = getStringFromAdObject("unmute_image", "https://assets.applovin.com/sound_on.png");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* JADX INFO: renamed from: g1 */
    public boolean m51763g1() {
        return getBooleanFromAdObject("sscomt", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public abstract AbstractC4583lg getAdEventTracker();

    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", null);
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public Bundle getDirectDownloadParameters() {
        C5136tl c5136tl = this.synchronizedAdObject;
        return c5136tl != null ? (Bundle) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.y
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4963b.m51674k((C5136tl) obj);
            }
        }) : JsonUtils.toBundle(getJsonObjectFromAdObject("ah_parameters", null));
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public String getDirectDownloadToken() {
        return getStringFromAdObject("ah_dd_token", null);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", null);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public List getOpenMeasurementVerificationScriptResources() {
        List list;
        final Function function = new Function() { // from class: com.applovin.impl.sdk.ad.p
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return this.f58187a.m51660a((JSONArray) obj);
            }
        };
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.x
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return AbstractC4963b.m51658a(function, (C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            list = (List) function.apply(getJsonArrayFromAdObject("omid_verification_script_resources", null));
        }
        return list;
    }

    public List getPrivacySandboxImpressionAttributionUrls() {
        List<String> stringListFromAdObject = getStringListFromAdObject("privacy_sandbox_impression_attribution_urls", Collections.emptyList());
        if (stringListFromAdObject.isEmpty()) {
            return stringListFromAdObject;
        }
        ArrayList arrayList = new ArrayList(stringListFromAdObject.size());
        String clCode = getClCode();
        Iterator<String> it = stringListFromAdObject.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().replace("{CLCODE}", clCode));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public String m51764h() {
        String stringFromAdObject = getStringFromAdObject("base_url", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        if ("null".equalsIgnoreCase(stringFromAdObject)) {
            return null;
        }
        return stringFromAdObject;
    }

    /* JADX INFO: renamed from: h0 */
    public String m51765h0() {
        C5136tl c5136tl = this.synchronizedAdObject;
        return c5136tl != null ? (String) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.w
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4963b.m51677n((C5136tl) obj);
            }
        }) : JsonUtils.getString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_base_url", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
    }

    /* JADX INFO: renamed from: h1 */
    public boolean m51766h1() {
        return getBooleanFromAdObject("track_auto_redirects", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: i */
    public List m51767i() {
        return this.f58146f;
    }

    /* JADX INFO: renamed from: i0 */
    public String m51768i0() {
        C5136tl c5136tl = this.synchronizedAdObject;
        return c5136tl != null ? (String) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.n
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4963b.m51678o((C5136tl) obj);
            }
        }) : JsonUtils.getString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_html", "");
    }

    /* JADX INFO: renamed from: i1 */
    public boolean m51769i1() {
        String str = this.sdk.m52058f0().getExtraParameters().get("should_use_exoplayer_if_available");
        return StringUtils.isValidString(str) ? Boolean.parseBoolean(str) : getBooleanFromAdObject("suep", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(getDirectDownloadToken());
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public abstract boolean isOpenMeasurementEnabled();

    /* JADX INFO: renamed from: j */
    public abstract Uri mo46261j();

    /* JADX INFO: renamed from: j0 */
    public String m51770j0() {
        C5136tl c5136tl = this.synchronizedAdObject;
        return c5136tl != null ? (String) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.a0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AbstractC4963b.m51679p((C5136tl) obj);
            }
        }) : JsonUtils.getString(getJsonObjectFromAdObject("video_button_properties", null), "video_button_html_url", "");
    }

    /* JADX INFO: renamed from: j1 */
    public boolean m51771j1() {
        return getBooleanFromAdObject("upiosp", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: k */
    public int m51772k() {
        return getIntFromAdObject("close_button_horizontal_margin", ((Integer) this.sdk.m52027a(C5097sj.f58858T1)).intValue());
    }

    /* JADX INFO: renamed from: k0 */
    public C4885qq m51773k0() {
        C5136tl c5136tl = this.synchronizedAdObject;
        return c5136tl != null ? (C4885qq) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.t
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return this.f58190a.m51680q((C5136tl) obj);
            }
        }) : new C4885qq(getJsonObjectFromAdObject("video_button_properties", null), this.sdk);
    }

    /* JADX INFO: renamed from: l */
    public d m51774l() {
        if (this.f58151k == null) {
            this.f58151k = new d();
        }
        return this.f58151k;
    }

    /* JADX INFO: renamed from: l0 */
    public abstract Uri mo46263l0();

    /* JADX INFO: renamed from: m */
    public int m51775m() {
        return getIntFromAdObject("close_button_size", ((Integer) this.sdk.m52027a(C5097sj.f58865U1)).intValue());
    }

    /* JADX INFO: renamed from: m0 */
    public long m51776m0() {
        return getLongFromAdObject("close_delay", 0L);
    }

    /* JADX INFO: renamed from: n */
    public AbstractC4145e.a m51777n() {
        List listM51639K = m51639K();
        int intFromAdObject = getIntFromAdObject("close_style", (listM51639K == null || listM51639K.size() <= 0) ? -1 : ((Integer) listM51639K.get(0)).intValue());
        return intFromAdObject == -1 ? m51654a(hasVideoUrl()) : m51735a(intFromAdObject);
    }

    /* JADX INFO: renamed from: n0 */
    public long m51778n0() {
        return TimeUnit.SECONDS.toMillis(getLongFromAdObject("close_delay_max_buffering_time_seconds", 5L));
    }

    /* JADX INFO: renamed from: o */
    public int m51779o() {
        return getIntFromAdObject("close_button_top_margin", ((Integer) this.sdk.m52027a(C5097sj.f58872V1)).intValue());
    }

    /* JADX INFO: renamed from: o0 */
    public int m51780o0() {
        return AbstractC5325yp.m54193a(getIntFromAdObject("video_completion_percent", -1));
    }

    /* JADX INFO: renamed from: p */
    public long m51781p() {
        List listM51707L = m51707L();
        long longFromAdObject = getLongFromAdObject("close_delay_graphic", (listM51707L == null || listM51707L.size() <= 0) ? 0L : ((Integer) listM51707L.get(0)).intValue());
        if (longFromAdObject == -1 || longFromAdObject == -2) {
            return 0L;
        }
        return longFromAdObject;
    }

    /* JADX INFO: renamed from: p0 */
    public List m51782p0() {
        List listM54212a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.j
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58183a.m51682r((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54212a = AbstractC5325yp.m54212a(getJsonObjectFromAdObject("video_end_urls", new JSONObject()), getClCode(), m51681q0(), this.sdk);
        }
        return listM54212a;
    }

    /* JADX INFO: renamed from: q */
    public int m51783q() {
        return getColorFromAdObject("countdown_color", -922746881);
    }

    /* JADX INFO: renamed from: r */
    public int m51784r() {
        return getIntFromAdObject("countdown_length", 0);
    }

    /* JADX INFO: renamed from: r0 */
    public e m51785r0() {
        String stringFromAdObject = getStringFromAdObject("video_gravity", null);
        if ("top".equals(stringFromAdObject)) {
            return e.TOP;
        }
        if ("bottom".equals(stringFromAdObject)) {
            return e.BOTTOM;
        }
        if (TtmlNode.LEFT.equals(stringFromAdObject)) {
            return e.LEFT;
        }
        return TtmlNode.RIGHT.equals(stringFromAdObject) ? e.RIGHT : e.RESIZE_ASPECT;
    }

    /* JADX INFO: renamed from: s */
    public Bundle m51786s() {
        Map map;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            map = (Map) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.l
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58185a.m51666c((C5136tl) obj);
                }
            });
        } else {
            try {
                map = JsonUtils.toStringMap(getJsonObjectFromAdObject("custom_tabs_http_headers", new JSONObject()));
            } catch (JSONException e3) {
                this.sdk.m52003I();
                if (C5030n.m52216a()) {
                    this.sdk.m52003I().m52228a("DirectAd", "Failed to retrieve http headers for Custom Tabs", e3);
                }
                map = new HashMap();
            }
        }
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        if (getBooleanFromAdObject("custom_tabs_should_use_webview_ua", Boolean.FALSE)) {
            bundle.putString("User-Agent", AbstractC5105sr.m52528a());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: s0 */
    public int m51787s0() {
        return getColorFromAdObject("progress_bar_color", -922746881);
    }

    /* JADX INFO: renamed from: t */
    public List m51788t() {
        List listM54212a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.f
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58180a.m51667d((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54212a = AbstractC5325yp.m54212a(getJsonObjectFromAdObject("custom_tabs_navigation_aborted_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return listM54212a;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m51789t0() {
        return getBooleanFromAdObject("progress_bar_enabled", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: u */
    public List m51790u() {
        List listM54212a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.i
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58182a.m51668e((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54212a = AbstractC5325yp.m54212a(getJsonObjectFromAdObject("custom_tabs_navigation_failed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return listM54212a;
    }

    /* JADX INFO: renamed from: u0 */
    public abstract Uri mo46271u0();

    /* JADX INFO: renamed from: v */
    public List m51791v() {
        List listM54212a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.e0
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58179a.m51669f((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54212a = AbstractC5325yp.m54212a(getJsonObjectFromAdObject("custom_tabs_navigation_finished_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return listM54212a;
    }

    /* JADX INFO: renamed from: v0 */
    public int m51792v0() {
        int i3;
        if (AbstractC5325yp.m54237a(getSize())) {
            i3 = 1;
        } else {
            i3 = ((Boolean) this.sdk.m52027a(C5097sj.f58806L5)).booleanValue() ? 0 : -1;
        }
        return getIntFromAdObject("whalt", i3);
    }

    /* JADX INFO: renamed from: w */
    public List m51793w() {
        List listM54212a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.m
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58186a.m51670g((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54212a = AbstractC5325yp.m54212a(getJsonObjectFromAdObject("custom_tabs_navigation_started_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return listM54212a;
    }

    /* JADX INFO: renamed from: w0 */
    public C4160m m51794w0() {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (C4160m) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.c0
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return AbstractC4963b.m51683s((C5136tl) obj);
                }
            });
        }
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("web_view_settings", null);
        if (jsonObjectFromAdObject != null) {
            return new C4160m(jsonObjectFromAdObject);
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public C4277d5 m51795x() {
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (C4277d5) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.u
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return AbstractC4963b.m51671h((C5136tl) obj);
                }
            });
        }
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("custom_tabs_settings", null);
        if (jsonObjectFromAdObject != null) {
            return new C4277d5(jsonObjectFromAdObject);
        }
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public List m51796x0() {
        return CollectionUtils.explode(getStringFromAdObject("wlh", null));
    }

    /* JADX INFO: renamed from: y */
    public List m51797y() {
        List listM54212a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.s
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58189a.m51672i((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54212a = AbstractC5325yp.m54212a(getJsonObjectFromAdObject("custom_tabs_tab_hidden_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return listM54212a;
    }

    /* JADX INFO: renamed from: y0 */
    public List m51798y0() {
        return CollectionUtils.explode(getStringFromAdObject("wls", ""));
    }

    /* JADX INFO: renamed from: z */
    public List m51799z() {
        List listM54212a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.ad.d0
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58178a.m51673j((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54212a = AbstractC5325yp.m54212a(getJsonObjectFromAdObject("custom_tabs_tab_shown_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return listM54212a;
    }

    /* JADX INFO: renamed from: z0 */
    public boolean m51800z0() {
        return getBooleanFromAdObject("bvde", (Boolean) this.sdk.m52027a(C5097sj.f58848R5));
    }
}
