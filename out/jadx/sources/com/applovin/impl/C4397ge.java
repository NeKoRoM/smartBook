package com.applovin.impl;

import com.applovin.impl.mediation.C4680g;
import com.applovin.impl.sdk.C5018j;
import com.applovin.mediation.MaxAdFormat;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.ge */
/* JADX INFO: loaded from: classes4.dex */
public class C4397ge extends AbstractC4618me {
    public C4397ge(int i3, Map map, JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
        super(i3, map, jSONObject, jSONObject2, null, c5018j);
    }

    private C4397ge(C4397ge c4397ge, C4680g c4680g) {
        super(c4397ge.m47975J(), c4397ge.m50529i(), c4397ge.m50504a(), c4397ge.m50526g(), c4680g, c4397ge.f57189a);
    }

    @Override // com.applovin.impl.AbstractC4360fe
    /* JADX INFO: renamed from: a */
    public AbstractC4360fe mo47991a(C4680g c4680g) {
        return new C4397ge(this, c4680g);
    }

    /* JADX INFO: renamed from: n0 */
    public long m48263n0() {
        long jM50499a = m50499a("ad_refresh_ms", -1L);
        return jM50499a >= 0 ? jM50499a : m50509b("ad_refresh_ms", ((Long) this.f57189a.m52027a(AbstractC5166ue.f59591O6)).longValue());
    }

    /* JADX INFO: renamed from: o0 */
    public long m48264o0() {
        return AbstractC5325yp.m54265d(m50502a("bg_color", (String) null));
    }

    /* JADX INFO: renamed from: p0 */
    public int m48265p0() {
        int iM50498a = m50498a("ad_view_height", -2);
        if (iM50498a != -2) {
            return iM50498a;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getHeight();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    /* JADX INFO: renamed from: q0 */
    public long m48266q0() {
        return m50499a("viewability_imp_delay_ms", ((Long) this.f57189a.m52027a(C5097sj.f59072v1)).longValue());
    }

    /* JADX INFO: renamed from: r0 */
    public int m48267r0() {
        int iM50498a = m50498a("ad_view_width", -2);
        if (iM50498a != -2) {
            return iM50498a;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getWidth();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m48268s0() {
        return m48263n0() >= 0;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m48269t0() {
        return m50500a("proe", (Boolean) this.f57189a.m52027a(AbstractC5166ue.f59619p7)).booleanValue();
    }
}
