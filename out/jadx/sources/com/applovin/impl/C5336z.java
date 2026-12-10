package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.z */
/* JADX INFO: loaded from: classes7.dex */
public class C5336z implements Comparable {

    /* JADX INFO: renamed from: a */
    private final String f60738a;

    /* JADX INFO: renamed from: b */
    private final String f60739b;

    /* JADX INFO: renamed from: c */
    private final MaxAdFormat f60740c;

    /* JADX INFO: renamed from: d */
    private final C4119a0 f60741d;

    /* JADX INFO: renamed from: f */
    private final List f60742f;

    public C5336z(JSONObject jSONObject, Map map, C5018j c5018j) {
        this.f60738a = JsonUtils.getString(jSONObject, "name", "");
        this.f60739b = JsonUtils.getString(jSONObject, "display_name", "");
        this.f60740c = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, "format", null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "waterfalls", new JSONArray());
        this.f60742f = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
            if (jSONObject2 != null) {
                this.f60742f.add(new C4119a0(jSONObject2, map, this.f60740c, c5018j));
            }
        }
        this.f60741d = this.f60742f.isEmpty() ? null : (C4119a0) this.f60742f.get(0);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C5336z c5336z) {
        return this.f60739b.compareToIgnoreCase(c5336z.f60739b);
    }

    /* JADX INFO: renamed from: a */
    public MaxAdFormat m54293a() {
        return this.f60740c;
    }

    /* JADX INFO: renamed from: b */
    public String m54294b() {
        MaxAdFormat maxAdFormat = this.f60740c;
        return maxAdFormat != null ? maxAdFormat.getLabel() : "Unknown";
    }

    /* JADX INFO: renamed from: c */
    public String m54295c() {
        return this.f60738a;
    }

    /* JADX INFO: renamed from: d */
    public String m54296d() {
        return this.f60739b;
    }

    /* JADX INFO: renamed from: e */
    public String m54297e() {
        return "\n---------- " + this.f60739b + " ----------\nIdentifier - " + this.f60738a + "\nFormat     - " + m54294b();
    }

    /* JADX INFO: renamed from: f */
    public C4119a0 m54298f() {
        return this.f60741d;
    }

    /* JADX INFO: renamed from: g */
    public List m54299g() {
        return this.f60742f;
    }
}
