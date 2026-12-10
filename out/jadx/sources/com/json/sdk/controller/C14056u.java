package com.json.sdk.controller;

import android.content.Context;
import com.json.C13558hm;
import com.json.C13582i9;
import com.json.C13998rt;
import com.json.C14224wp;
import com.json.InterfaceC13803mj;
import com.json.environment.StringUtils;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.Logger;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.u */
/* JADX INFO: loaded from: classes7.dex */
public class C14056u {

    /* JADX INFO: renamed from: d */
    private static final String f103296d = "u";

    /* JADX INFO: renamed from: e */
    private static final String f103297e = "updateToken";

    /* JADX INFO: renamed from: f */
    private static final String f103298f = "getToken";

    /* JADX INFO: renamed from: g */
    private static final String f103299g = "functionName";

    /* JADX INFO: renamed from: h */
    private static final String f103300h = "functionParams";

    /* JADX INFO: renamed from: i */
    private static final String f103301i = "success";

    /* JADX INFO: renamed from: j */
    private static final String f103302j = "fail";

    /* JADX INFO: renamed from: b */
    private Context f103304b;

    /* JADX INFO: renamed from: a */
    private C13558hm f103303a = new C13558hm();

    /* JADX INFO: renamed from: c */
    private C13998rt f103305c = new C13998rt();

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.u$b */
    private static class b {

        /* JADX INFO: renamed from: a */
        String f103306a;

        /* JADX INFO: renamed from: b */
        JSONObject f103307b;

        /* JADX INFO: renamed from: c */
        String f103308c;

        /* JADX INFO: renamed from: d */
        String f103309d;

        private b() {
        }
    }

    public C14056u(Context context) {
        this.f103304b = context;
    }

    /* JADX INFO: renamed from: a */
    private b m98034a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f103306a = jSONObject.optString("functionName");
        bVar.f103307b = jSONObject.optJSONObject("functionParams");
        bVar.f103308c = jSONObject.optString("success");
        bVar.f103309d = jSONObject.optString("fail");
        return bVar;
    }

    /* JADX INFO: renamed from: a */
    private void m98035a(b bVar, InterfaceC13803mj interfaceC13803mj) {
        try {
            JSONObject jSONObjectM97786a = this.f103305c.m97786a();
            Iterator<String> itKeys = jSONObjectM97786a.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObjectM97786a.get(next);
                if (obj instanceof String) {
                    jSONObjectM97786a.put(next, StringUtils.encodeURI((String) obj));
                }
            }
            interfaceC13803mj.mo96978a(true, bVar.f103308c, jSONObjectM97786a);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            interfaceC13803mj.mo96977a(false, bVar.f103309d, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    void m98036a(String str, InterfaceC13803mj interfaceC13803mj) throws Exception {
        b bVarM98034a = m98034a(str);
        if (f103297e.equals(bVarM98034a.f103306a)) {
            m98037a(bVarM98034a.f103307b, bVarM98034a, interfaceC13803mj);
            return;
        }
        if (f103298f.equals(bVarM98034a.f103306a)) {
            m98035a(bVarM98034a, interfaceC13803mj);
            return;
        }
        Logger.m98226i(f103296d, "unhandled API request " + str);
    }

    /* JADX INFO: renamed from: a */
    public void m98037a(JSONObject jSONObject, b bVar, InterfaceC13803mj interfaceC13803mj) {
        C14224wp c14224wp = new C14224wp();
        try {
            this.f103303a.m95244a(jSONObject);
            interfaceC13803mj.mo96976a(true, bVar.f103308c, c14224wp);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            Logger.m98226i(f103296d, "updateToken exception " + e3.getMessage());
            interfaceC13803mj.mo96976a(false, bVar.f103309d, c14224wp);
        }
    }
}
