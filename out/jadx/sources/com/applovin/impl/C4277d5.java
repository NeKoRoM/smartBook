package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.d5 */
/* JADX INFO: loaded from: classes3.dex */
public class C4277d5 {

    /* JADX INFO: renamed from: a */
    private final JSONObject f53810a;

    public C4277d5(JSONObject jSONObject) {
        this.f53810a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    protected Integer m47090a() {
        return JsonUtils.getInteger(this.f53810a, "dark_mode_toolbar_color", null);
    }

    /* JADX INFO: renamed from: b */
    protected String m47091b() {
        return JsonUtils.getString(this.f53810a, "digital_asset_link_url", null);
    }

    /* JADX INFO: renamed from: c */
    protected Boolean m47092c() {
        return JsonUtils.getBoolean(this.f53810a, "instant_apps_enabled", null);
    }

    /* JADX INFO: renamed from: d */
    protected String m47093d() {
        return JsonUtils.getString(this.f53810a, "referrer", null);
    }

    /* JADX INFO: renamed from: e */
    protected Integer m47094e() {
        return JsonUtils.getInteger(this.f53810a, "session_url_relation", null);
    }

    /* JADX INFO: renamed from: f */
    protected Integer m47095f() {
        return JsonUtils.getInteger(this.f53810a, "share_state", null);
    }

    /* JADX INFO: renamed from: g */
    protected Boolean m47096g() {
        return JsonUtils.getBoolean(this.f53810a, "should_show_title", null);
    }

    /* JADX INFO: renamed from: h */
    protected Integer m47097h() {
        return JsonUtils.getInteger(this.f53810a, "toolbar_color", null);
    }

    /* JADX INFO: renamed from: i */
    protected Boolean m47098i() {
        return JsonUtils.getBoolean(this.f53810a, "url_bar_hiding_enabled", null);
    }
}
