package com.applovin.impl;

import com.applovin.impl.mediation.C4680g;
import com.applovin.impl.sdk.C5018j;
import com.applovin.mediation.MaxAdFormat;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.me */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4618me extends AbstractC4360fe {
    protected AbstractC4618me(int i3, Map map, JSONObject jSONObject, JSONObject jSONObject2, C4680g c4680g, C5018j c5018j) {
        super(i3, map, jSONObject, jSONObject2, c4680g, c5018j);
    }

    /* JADX INFO: renamed from: f0 */
    public float m49737f0() {
        return m50507b("viewability_min_alpha", ((Float) this.f57189a.m52027a(C5097sj.f58753E1)).floatValue() / 100.0f);
    }

    /* JADX INFO: renamed from: g0 */
    public int m49738g0() {
        return m50498a("viewability_min_pixels", -1);
    }

    /* JADX INFO: renamed from: h0 */
    public int m49739h0() {
        C5097sj c5097sj;
        MaxAdFormat format = getFormat();
        if (format == MaxAdFormat.BANNER) {
            c5097sj = C5097sj.f59088x1;
        } else if (format == MaxAdFormat.MREC) {
            c5097sj = C5097sj.f59104z1;
        } else if (format == MaxAdFormat.LEADER) {
            c5097sj = C5097sj.f58730B1;
        } else {
            c5097sj = format == MaxAdFormat.NATIVE ? C5097sj.f58746D1 : null;
        }
        if (c5097sj != null) {
            return m50498a("viewability_min_height", ((Integer) this.f57189a.m52027a(c5097sj)).intValue());
        }
        return 0;
    }

    /* JADX INFO: renamed from: i0 */
    public float m49740i0() {
        return m50507b("viewability_min_percentage_dp", -1.0f);
    }

    /* JADX INFO: renamed from: j0 */
    public float m49741j0() {
        return m50507b("viewability_min_percentage_pixels", -1.0f);
    }

    /* JADX INFO: renamed from: k0 */
    public long m49742k0() {
        return m50499a("viewability_timer_min_visible_ms", ((Long) this.f57189a.m52027a(C5097sj.f58760F1)).longValue());
    }

    /* JADX INFO: renamed from: l0 */
    public int m49743l0() {
        C5097sj c5097sj;
        MaxAdFormat format = getFormat();
        if (format == MaxAdFormat.BANNER) {
            c5097sj = C5097sj.f59080w1;
        } else if (format == MaxAdFormat.MREC) {
            c5097sj = C5097sj.f59096y1;
        } else if (format == MaxAdFormat.LEADER) {
            c5097sj = C5097sj.f58722A1;
        } else {
            c5097sj = format == MaxAdFormat.NATIVE ? C5097sj.f58738C1 : null;
        }
        if (c5097sj != null) {
            return m50498a("viewability_min_width", ((Integer) this.f57189a.m52027a(c5097sj)).intValue());
        }
        return 0;
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m49744m0() {
        return m49738g0() >= 0 || m49740i0() >= 0.0f || m49741j0() >= 0.0f;
    }
}
