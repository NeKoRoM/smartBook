package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.gn */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4406gn extends AbstractC4480in {

    /* JADX INFO: renamed from: com.applovin.impl.gn$a */
    class a implements C4276d4.e {
        a() {
        }

        @Override // com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, JSONObject jSONObject) {
            AbstractC4406gn.this.mo47665a(i3);
        }

        @Override // com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, JSONObject jSONObject, int i3) {
            AbstractC4406gn.this.mo47667b(jSONObject);
        }
    }

    protected AbstractC4406gn(String str, C5018j c5018j) {
        super(str, c5018j);
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m48309a(C4326eh c4326eh) {
        JSONObject jSONObjectM48857e = m48857e();
        JsonUtils.putString(jSONObjectM48857e, "result", c4326eh.m47633b());
        Map mapM47632a = c4326eh.m47632a();
        if (mapM47632a != null) {
            JsonUtils.putJSONObject(jSONObjectM48857e, "params", new JSONObject(mapM47632a));
        }
        return jSONObjectM48857e;
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo47667b(JSONObject jSONObject);

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: g */
    protected int mo48310g() {
        return ((Integer) this.f60696a.m52027a(C5097sj.f58952g1)).intValue();
    }

    /* JADX INFO: renamed from: h */
    protected abstract C4326eh mo47669h();

    /* JADX INFO: renamed from: i */
    protected abstract void mo47670i();

    @Override // java.lang.Runnable
    public void run() {
        C4326eh c4326ehMo47669h = mo47669h();
        if (c4326ehMo47669h == null) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Pending reward not found");
            }
            mo47670i();
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Reporting pending reward: " + c4326ehMo47669h + "...");
        }
        m48856a(m48309a(c4326ehMo47669h), new a());
    }
}
