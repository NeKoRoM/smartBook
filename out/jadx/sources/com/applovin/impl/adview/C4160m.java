package com.applovin.impl.adview;

import android.webkit.WebSettings;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.adview.m */
/* JADX INFO: loaded from: classes8.dex */
public final class C4160m {

    /* JADX INFO: renamed from: a */
    private final JSONObject f53034a;

    public C4160m(JSONObject jSONObject) {
        this.f53034a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    Integer m46023a() {
        String string = JsonUtils.getString(this.f53034a, "mixed_content_mode", null);
        if (StringUtils.isValidString(string)) {
            if ("always_allow".equalsIgnoreCase(string)) {
                return 0;
            }
            if ("never_allow".equalsIgnoreCase(string)) {
                return 1;
            }
            if ("compatibility_mode".equalsIgnoreCase(string)) {
                return 2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    WebSettings.PluginState m46024b() {
        String string = JsonUtils.getString(this.f53034a, "plugin_state", null);
        if (StringUtils.isValidString(string)) {
            if ("on".equalsIgnoreCase(string)) {
                return WebSettings.PluginState.ON;
            }
            if ("on_demand".equalsIgnoreCase(string)) {
                return WebSettings.PluginState.ON_DEMAND;
            }
            if ("off".equalsIgnoreCase(string)) {
                return WebSettings.PluginState.OFF;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    Boolean m46025c() {
        return JsonUtils.getBoolean(this.f53034a, "geolocation_enabled", null);
    }

    /* JADX INFO: renamed from: d */
    Boolean m46026d() {
        return JsonUtils.getBoolean(this.f53034a, "allow_content_access", null);
    }

    /* JADX INFO: renamed from: e */
    Boolean m46027e() {
        return JsonUtils.getBoolean(this.f53034a, "allow_file_access", null);
    }

    /* JADX INFO: renamed from: f */
    Boolean m46028f() {
        return JsonUtils.getBoolean(this.f53034a, "allow_file_access_from_file_urls", null);
    }

    /* JADX INFO: renamed from: g */
    Boolean m46029g() {
        return JsonUtils.getBoolean(this.f53034a, "allow_universal_access_from_file_urls", null);
    }

    /* JADX INFO: renamed from: h */
    Boolean m46030h() {
        return JsonUtils.getBoolean(this.f53034a, "display_zoom_controls", null);
    }

    /* JADX INFO: renamed from: i */
    Boolean m46031i() {
        return JsonUtils.getBoolean(this.f53034a, "load_with_overview_mode", null);
    }

    /* JADX INFO: renamed from: j */
    Boolean m46032j() {
        return JsonUtils.getBoolean(this.f53034a, "need_initial_focus", null);
    }

    /* JADX INFO: renamed from: k */
    Boolean m46033k() {
        return JsonUtils.getBoolean(this.f53034a, "offscreen_pre_raster", null);
    }

    /* JADX INFO: renamed from: l */
    Boolean m46034l() {
        return JsonUtils.getBoolean(this.f53034a, "save_form_data", null);
    }

    /* JADX INFO: renamed from: m */
    Boolean m46035m() {
        return JsonUtils.getBoolean(this.f53034a, "algorithmic_darkening_allowed", null);
    }

    /* JADX INFO: renamed from: n */
    Boolean m46036n() {
        return JsonUtils.getBoolean(this.f53034a, "block_network_image", null);
    }

    /* JADX INFO: renamed from: o */
    Boolean m46037o() {
        return JsonUtils.getBoolean(this.f53034a, "loads_images_automatically", null);
    }

    /* JADX INFO: renamed from: p */
    Boolean m46038p() {
        return JsonUtils.getBoolean(this.f53034a, "use_built_in_zoom_controls", null);
    }

    /* JADX INFO: renamed from: q */
    Boolean m46039q() {
        return JsonUtils.getBoolean(this.f53034a, "use_wide_view_port", null);
    }
}
