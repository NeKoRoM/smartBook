package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.mn */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4728mn extends AbstractC4480in {

    /* JADX INFO: renamed from: com.applovin.impl.mn$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements C4276d4.e {
        a() {
        }

        @Override // com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, JSONObject jSONObject) {
            if (AbstractC4728mn.this.mo49324h()) {
                C5030n c5030n = AbstractC4728mn.this.f60698c;
                if (C5030n.m52216a()) {
                    AbstractC4728mn abstractC4728mn = AbstractC4728mn.this;
                    abstractC4728mn.f60698c.m52230b(abstractC4728mn.f60697b, "Reward validation failed with error code " + i3 + " but task was cancelled already");
                    return;
                }
                return;
            }
            C5030n c5030n2 = AbstractC4728mn.this.f60698c;
            if (C5030n.m52216a()) {
                AbstractC4728mn abstractC4728mn2 = AbstractC4728mn.this;
                abstractC4728mn2.f60698c.m52230b(abstractC4728mn2.f60697b, "Reward validation failed with code " + i3 + " and error: " + str2);
            }
            AbstractC4728mn.this.mo47665a(i3);
        }

        @Override // com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, JSONObject jSONObject, int i3) {
            if (!AbstractC4728mn.this.mo49324h()) {
                C5030n c5030n = AbstractC4728mn.this.f60698c;
                if (C5030n.m52216a()) {
                    AbstractC4728mn abstractC4728mn = AbstractC4728mn.this;
                    abstractC4728mn.f60698c.m52227a(abstractC4728mn.f60697b, "Reward validation succeeded with code " + i3 + " and response: " + jSONObject);
                }
                AbstractC4728mn.this.m50160c(jSONObject);
                return;
            }
            C5030n c5030n2 = AbstractC4728mn.this.f60698c;
            if (C5030n.m52216a()) {
                AbstractC4728mn abstractC4728mn2 = AbstractC4728mn.this;
                abstractC4728mn2.f60698c.m52230b(abstractC4728mn2.f60697b, "Reward validation succeeded with code " + i3 + " but task was cancelled already");
            }
            C5030n c5030n3 = AbstractC4728mn.this.f60698c;
            if (C5030n.m52216a()) {
                AbstractC4728mn abstractC4728mn3 = AbstractC4728mn.this;
                abstractC4728mn3.f60698c.m52230b(abstractC4728mn3.f60697b, "Response: " + jSONObject);
            }
        }
    }

    protected AbstractC4728mn(String str, C5018j c5018j) {
        super(str, c5018j);
    }

    /* JADX INFO: renamed from: b */
    private C4326eh m50159b(JSONObject jSONObject) {
        Map<String, String> mapEmptyMap;
        String string;
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        AbstractC4313e4.m47470c(jSONObject2, this.f60696a);
        AbstractC4313e4.m47468b(jSONObject, this.f60696a);
        AbstractC4313e4.m47460a(jSONObject, this.f60696a);
        try {
            mapEmptyMap = JsonUtils.toStringMap((JSONObject) jSONObject2.get("params"));
        } catch (Throwable unused) {
            mapEmptyMap = Collections.emptyMap();
        }
        try {
            string = jSONObject2.getString("result");
        } catch (Throwable unused2) {
            string = "network_timeout";
        }
        return C4326eh.m47631a(string, mapEmptyMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m50160c(JSONObject jSONObject) {
        C4326eh c4326ehM50159b = m50159b(jSONObject);
        mo49323a(c4326ehM50159b);
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Pending reward handled: " + c4326ehM50159b);
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo49323a(C4326eh c4326eh);

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: g */
    protected int mo48310g() {
        return ((Integer) this.f60696a.m52027a(C5097sj.f58944f1)).intValue();
    }

    /* JADX INFO: renamed from: h */
    protected abstract boolean mo49324h();

    @Override // java.lang.Runnable
    public void run() {
        m48856a(m48857e(), new a());
    }
}
