package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.json.C13293am;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.in */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC4480in extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: com.applovin.impl.in$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a extends AbstractC4295dn {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C4276d4.e f55288n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C5052a c5052a, C5018j c5018j, C4276d4.e eVar) {
            super(c5052a, c5018j);
            this.f55288n = eVar;
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, JSONObject jSONObject) {
            this.f55288n.mo47088a(str, i3, str2, jSONObject);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, JSONObject jSONObject, int i3) {
            this.f55288n.mo47089a(str, jSONObject, i3);
        }
    }

    protected AbstractC4480in(String str, C5018j c5018j) {
        super(str, c5018j);
    }

    /* JADX INFO: renamed from: a */
    protected void mo47665a(int i3) {
        AbstractC4313e4.m47459a(i3, this.f60696a);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo47666a(JSONObject jSONObject);

    /* JADX INFO: renamed from: a */
    void m48856a(JSONObject jSONObject, C4276d4.e eVar) {
        Map mapM47469c = AbstractC4313e4.m47469c(this.f60696a);
        if (((Boolean) this.f60696a.m52027a(C5097sj.f59068u5)).booleanValue() || ((Boolean) this.f60696a.m52027a(C5097sj.f59012n5)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) mapM47469c);
            mapM47469c = null;
        }
        a aVar = new a(C5052a.m52259a(this.f60696a).mo52290b(AbstractC4313e4.m47467b(mo47668f(), this.f60696a)).mo52284a(AbstractC4313e4.m47457a(mo47668f(), this.f60696a)).mo52291b(mapM47469c).mo52286a(jSONObject).mo52294c(C13293am.f99295b).mo52292b(((Boolean) this.f60696a.m52027a(C5097sj.f58750D5)).booleanValue()).mo52283a((Object) new JSONObject()).mo52281a(mo48310g()).mo52282a(AbstractC5207vi.a.m53191a(((Integer) this.f60696a.m52027a(C5097sj.f59004m5)).intValue())).mo52288a(), this.f60696a, eVar);
        aVar.m47372c(C5097sj.f59055t0);
        aVar.m47371b(C5097sj.f59063u0);
        this.f60696a.m52066i0().m52697a(aVar);
    }

    /* JADX INFO: renamed from: e */
    protected JSONObject m48857e() {
        JSONObject jSONObject = new JSONObject();
        String strM53605c = this.f60696a.m52076o0().m53605c();
        if (((Boolean) this.f60696a.m52027a(C5097sj.f58740C3)).booleanValue() && StringUtils.isValidString(strM53605c)) {
            JsonUtils.putString(jSONObject, "cuid", strM53605c);
        }
        if (((Boolean) this.f60696a.m52027a(C5097sj.f58755E3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.f60696a.m52081r());
        }
        if (((Boolean) this.f60696a.m52027a(C5097sj.f58769G3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.f60696a.m52026Z());
        }
        mo47666a(jSONObject);
        return jSONObject;
    }

    /* JADX INFO: renamed from: f */
    protected abstract String mo47668f();

    /* JADX INFO: renamed from: g */
    protected abstract int mo48310g();
}
