package com.applovin.impl;

import android.text.TextUtils;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.ba */
/* JADX INFO: loaded from: classes.dex */
public class C4207ba {

    /* JADX INFO: renamed from: b */
    private static final Set f53299b = new HashSet(32);

    /* JADX INFO: renamed from: c */
    private static final Set f53300c = new HashSet(16);

    /* JADX INFO: renamed from: d */
    public static final C4207ba f53301d = m46520a(ServiceProvider.NAMED_AD_REQ);

    /* JADX INFO: renamed from: e */
    public static final C4207ba f53302e = m46520a("ad_imp");

    /* JADX INFO: renamed from: f */
    public static final C4207ba f53303f = m46520a("max_ad_imp");

    /* JADX INFO: renamed from: g */
    public static final C4207ba f53304g = m46520a("ad_session_start");

    /* JADX INFO: renamed from: h */
    public static final C4207ba f53305h = m46520a("ad_imp_session");

    /* JADX INFO: renamed from: i */
    public static final C4207ba f53306i = m46520a("max_ad_imp_session");

    /* JADX INFO: renamed from: j */
    public static final C4207ba f53307j = m46520a("cached_files_expired");

    /* JADX INFO: renamed from: k */
    public static final C4207ba f53308k = m46520a("cache_drop_count");

    /* JADX INFO: renamed from: l */
    public static final C4207ba f53309l = m46521a("sdk_reset_state_count", true);

    /* JADX INFO: renamed from: m */
    public static final C4207ba f53310m = m46521a("ad_response_process_failures", true);

    /* JADX INFO: renamed from: n */
    public static final C4207ba f53311n = m46521a("response_process_failures", true);

    /* JADX INFO: renamed from: o */
    public static final C4207ba f53312o = m46521a("incent_failed_to_display_count", true);

    /* JADX INFO: renamed from: p */
    public static final C4207ba f53313p = m46520a("app_paused_and_resumed");

    /* JADX INFO: renamed from: q */
    public static final C4207ba f53314q = m46521a("ad_rendered_with_mismatched_sdk_key", true);

    /* JADX INFO: renamed from: r */
    public static final C4207ba f53315r = m46520a("ad_shown_outside_app_count");

    /* JADX INFO: renamed from: s */
    public static final C4207ba f53316s = m46520a("med_ad_req");

    /* JADX INFO: renamed from: t */
    public static final C4207ba f53317t = m46521a("med_ad_response_process_failures", true);

    /* JADX INFO: renamed from: u */
    public static final C4207ba f53318u = m46521a("med_waterfall_ad_no_fill", true);

    /* JADX INFO: renamed from: v */
    public static final C4207ba f53319v = m46521a("med_waterfall_ad_adapter_load_failed", true);

    /* JADX INFO: renamed from: w */
    public static final C4207ba f53320w = m46521a("med_waterfall_ad_invalid_response", true);

    /* JADX INFO: renamed from: a */
    private final String f53321a;

    static {
        m46520a("fullscreen_ad_nil_vc_count");
        m46520a("applovin_bundle_missing");
    }

    private C4207ba(String str) {
        this.f53321a = str;
    }

    /* JADX INFO: renamed from: a */
    private static C4207ba m46520a(String str) {
        return m46521a(str, false);
    }

    /* JADX INFO: renamed from: a */
    private static C4207ba m46521a(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No key name specified");
        }
        Set set = f53299b;
        if (set.contains(str)) {
            throw new IllegalArgumentException("Key has already been used: " + str);
        }
        set.add(str);
        C4207ba c4207ba = new C4207ba(str);
        if (z2) {
            f53300c.add(c4207ba);
        }
        return c4207ba;
    }

    /* JADX INFO: renamed from: a */
    public static Set m46522a() {
        return f53300c;
    }

    /* JADX INFO: renamed from: b */
    public String m46523b() {
        return this.f53321a;
    }
}
