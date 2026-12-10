package com.applovin.impl;

import android.graphics.Color;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.bd */
/* JADX INFO: loaded from: classes4.dex */
public class C4210bd {

    /* JADX INFO: renamed from: a */
    private final JSONObject f53334a;

    public C4210bd(JSONObject jSONObject) {
        this.f53334a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public int m46537a() {
        String string = JsonUtils.getString(this.f53334a, "background_color", null);
        if (string != null) {
            return Color.parseColor(string);
        }
        return -16777216;
    }

    /* JADX INFO: renamed from: b */
    public long m46538b() {
        return JsonUtils.getLong(this.f53334a, "close_button_delay_ms", 3000L);
    }

    /* JADX INFO: renamed from: c */
    public int m46539c() {
        return JsonUtils.getInt(this.f53334a, "close_button_extended_touch_area_size", 10);
    }

    /* JADX INFO: renamed from: d */
    public int m46540d() {
        return JsonUtils.getInt(this.f53334a, "close_button_h_margin", 5);
    }

    /* JADX INFO: renamed from: e */
    public int m46541e() {
        return JsonUtils.getInt(this.f53334a, "close_button_size", 30);
    }

    /* JADX INFO: renamed from: f */
    public int m46542f() {
        return JsonUtils.getInt(this.f53334a, "close_button_top_margin", 20);
    }
}
