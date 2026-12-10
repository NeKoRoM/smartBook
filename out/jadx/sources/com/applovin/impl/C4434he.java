package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import com.applovin.impl.mediation.C4680g;
import com.applovin.impl.sdk.C5018j;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.he */
/* JADX INFO: loaded from: classes7.dex */
public class C4434he extends AbstractC4360fe implements InterfaceC4465i8 {

    /* JADX INFO: renamed from: A */
    private boolean f54941A;

    /* JADX INFO: renamed from: v */
    private final Bundle f54942v;

    /* JADX INFO: renamed from: w */
    private final AtomicReference f54943w;

    /* JADX INFO: renamed from: x */
    private final AtomicBoolean f54944x;

    /* JADX INFO: renamed from: y */
    private final AtomicBoolean f54945y;

    /* JADX INFO: renamed from: z */
    private boolean f54946z;

    public C4434he(int i3, Map map, JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
        super(i3, map, jSONObject, jSONObject2, null, c5018j);
        this.f54942v = new Bundle();
        this.f54945y = new AtomicBoolean();
        this.f54943w = new AtomicReference();
        this.f54944x = new AtomicBoolean();
    }

    private C4434he(C4434he c4434he, C4680g c4680g) {
        super(c4434he.m47975J(), c4434he.m50529i(), c4434he.m50504a(), c4434he.m50526g(), c4680g, c4434he.f57189a);
        this.f54942v = new Bundle();
        this.f54945y = new AtomicBoolean();
        this.f54943w = c4434he.f54943w;
        this.f54944x = c4434he.f54944x;
    }

    /* JADX INFO: renamed from: g0 */
    private long m48514g0() {
        long jM50499a = m50499a("ad_expiration_ms", -1L);
        return jM50499a < 0 ? m50509b("ad_expiration_ms", ((Long) this.f57189a.m52027a(AbstractC5166ue.f59610g7)).longValue()) : jM50499a;
    }

    @Override // com.applovin.impl.AbstractC4360fe
    /* JADX INFO: renamed from: a */
    public AbstractC4360fe mo47991a(C4680g c4680g) {
        return new C4434he(this, c4680g);
    }

    @Override // com.applovin.impl.AbstractC4360fe
    /* JADX INFO: renamed from: a */
    public void mo47993a(Bundle bundle) {
        Bundle bundle2;
        super.mo47993a(bundle);
        if (bundle == null || (bundle2 = bundle.getBundle("applovin_ad_view_info")) == null) {
            return;
        }
        this.f54942v.putBundle("applovin_ad_view_info", bundle2);
    }

    /* JADX INFO: renamed from: a */
    public void m48515a(C4326eh c4326eh) {
        this.f54943w.set(c4326eh);
    }

    /* JADX INFO: renamed from: a */
    public void m48516a(boolean z2) {
        this.f54946z = z2;
    }

    /* JADX INFO: renamed from: f0 */
    public void m48517f0() {
        this.f54944x.set(true);
    }

    @Override // com.applovin.impl.InterfaceC4465i8
    public long getTimeToLiveMillis() {
        return m48514g0() - (SystemClock.elapsedRealtime() - m47976K());
    }

    /* JADX INFO: renamed from: h0 */
    public long m48518h0() {
        return m50499a("ahdm", ((Long) this.f57189a.m52027a(AbstractC5166ue.f59604a7)).longValue());
    }

    /* JADX INFO: renamed from: i0 */
    public long m48519i0() {
        long jM50499a = m50499a("ad_hidden_on_ad_dismiss_callback_delay_ms", -1L);
        return jM50499a >= 0 ? jM50499a : m50509b("ad_hidden_on_ad_dismiss_callback_delay_ms", ((Long) this.f57189a.m52027a(AbstractC5166ue.f59618o7)).longValue());
    }

    /* JADX INFO: renamed from: j0 */
    public long m48520j0() {
        long jM50499a = m50499a("ad_hidden_timeout_ms", -1L);
        return jM50499a >= 0 ? jM50499a : m50509b("ad_hidden_timeout_ms", ((Long) this.f57189a.m52027a(AbstractC5166ue.f59615l7)).longValue());
    }

    /* JADX INFO: renamed from: k0 */
    public C4326eh m48521k0() {
        return (C4326eh) this.f54943w.getAndSet(null);
    }

    /* JADX INFO: renamed from: l0 */
    public long m48522l0() {
        if (m47976K() > 0) {
            return SystemClock.elapsedRealtime() - m47976K();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: m0 */
    public Bundle m48523m0() {
        return this.f54942v;
    }

    /* JADX INFO: renamed from: n0 */
    public long m48524n0() {
        long jM50499a = m50499a("fullscreen_display_delay_ms", -1L);
        return jM50499a >= 0 ? jM50499a : ((Long) this.f57189a.m52027a(AbstractC5166ue.f59602Y6)).longValue();
    }

    /* JADX INFO: renamed from: o0 */
    public String m48525o0() {
        return m50512b("mcode", "");
    }

    /* JADX INFO: renamed from: p0 */
    public AtomicBoolean m48526p0() {
        return this.f54945y;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m48527q0() {
        return this.f54946z;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m48528r0() {
        return this.f54944x.get();
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m48529s0() {
        if (m50500a("schedule_ad_hidden_on_ad_dismiss", Boolean.FALSE).booleanValue()) {
            return true;
        }
        return m50510b("schedule_ad_hidden_on_ad_dismiss", (Boolean) this.f57189a.m52027a(AbstractC5166ue.f59616m7)).booleanValue();
    }

    @Override // com.applovin.impl.InterfaceC4465i8
    public void setExpired() {
        this.f54941A = true;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m48530t0() {
        if (m50500a("schedule_ad_hidden_on_single_task_app_relaunch", Boolean.FALSE).booleanValue()) {
            return true;
        }
        return m50510b("schedule_ad_hidden_on_single_task_app_relaunch", (Boolean) this.f57189a.m52027a(AbstractC5166ue.f59617n7)).booleanValue();
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m48531u0() {
        return m50500a("susaode", (Boolean) this.f57189a.m52027a(AbstractC5166ue.f59603Z6)).booleanValue();
    }
}
