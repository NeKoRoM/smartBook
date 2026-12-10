package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.zj */
/* JADX INFO: loaded from: classes14.dex */
public class C5356zj extends C4793oe {
    public C5356zj(Map map, JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
        super(map, jSONObject, jSONObject2, c5018j);
    }

    /* JADX INFO: renamed from: A */
    public boolean m54487A() {
        return m50500a("use_cached_adapter", Boolean.TRUE).booleanValue();
    }

    /* JADX INFO: renamed from: t */
    public C5282xj.b m54488t() {
        return C5282xj.b.values()[m50498a("signal_cache_level", ((Integer) this.f57189a.m52027a(AbstractC5166ue.f59609f7)).intValue())];
    }

    @Override // com.applovin.impl.C4793oe
    public String toString() {
        return "SignalProviderSpec{adObject=" + m50504a() + '}';
    }

    /* JADX INFO: renamed from: u */
    public long m54489u() {
        return m50499a("signal_expiration_ms", ((Long) this.f57189a.m52027a(AbstractC5166ue.f59608e7)).longValue());
    }

    /* JADX INFO: renamed from: v */
    public boolean m54490v() {
        return m50500a("only_collect_signal_when_initialized", Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public boolean m54491w() {
        return m50500a("prefer_collect_signal_when_initialized", Boolean.TRUE).booleanValue();
    }

    /* JADX INFO: renamed from: x */
    public boolean m54492x() {
        return m50500a("fail_collection_for_empty_signal", (Boolean) this.f57189a.m52027a(AbstractC5166ue.f59586L7)).booleanValue();
    }

    /* JADX INFO: renamed from: y */
    public boolean m54493y() {
        return m50500a("ignore_init_failure", Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: renamed from: z */
    public boolean m54494z() {
        return m50500a("initialize_before_collecting_signal", Boolean.TRUE).booleanValue();
    }
}
