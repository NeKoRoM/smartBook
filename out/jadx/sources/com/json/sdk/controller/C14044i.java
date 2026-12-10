package com.json.sdk.controller;

import android.content.Context;
import com.json.C13439el;
import com.json.C14170v8;
import com.json.C14224wp;
import com.json.InterfaceC13358ce;
import com.json.InterfaceC13803mj;
import com.json.sdk.utils.Logger;
import com.json.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.i */
/* JADX INFO: loaded from: classes7.dex */
public class C14044i {

    /* JADX INFO: renamed from: c */
    private static final String f103192c = "i";

    /* JADX INFO: renamed from: d */
    private static final String f103193d = "getDeviceData";

    /* JADX INFO: renamed from: e */
    private static final String f103194e = "deviceDataFunction";

    /* JADX INFO: renamed from: f */
    private static final String f103195f = "deviceDataParams";

    /* JADX INFO: renamed from: g */
    private static final String f103196g = "success";

    /* JADX INFO: renamed from: h */
    private static final String f103197h = "fail";

    /* JADX INFO: renamed from: a */
    private Context f103198a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC13358ce f103199b = C13439el.m94407N().mo94422f();

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.i$b */
    /* JADX INFO: loaded from: classes10.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        String f103200a;

        /* JADX INFO: renamed from: b */
        JSONObject f103201b;

        /* JADX INFO: renamed from: c */
        String f103202c;

        /* JADX INFO: renamed from: d */
        String f103203d;

        private b() {
        }
    }

    public C14044i(Context context) {
        this.f103198a = context;
    }

    /* JADX INFO: renamed from: a */
    private b m97995a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f103200a = jSONObject.optString(f103194e);
        bVar.f103201b = jSONObject.optJSONObject(f103195f);
        bVar.f103202c = jSONObject.optString("success");
        bVar.f103203d = jSONObject.optString("fail");
        return bVar;
    }

    /* JADX INFO: renamed from: a */
    private C14224wp m97996a() {
        C14224wp c14224wp = new C14224wp();
        c14224wp.m98795b(SDKUtils.encodeString(C14170v8.i.f104257i0), SDKUtils.encodeString(String.valueOf(this.f103199b.mo93920c())));
        c14224wp.m98795b(SDKUtils.encodeString(C14170v8.i.f104259j0), SDKUtils.encodeString(String.valueOf(this.f103199b.mo93931h(this.f103198a))));
        c14224wp.m98795b(SDKUtils.encodeString(C14170v8.i.f104261k0), SDKUtils.encodeString(String.valueOf(this.f103199b.mo93909G(this.f103198a))));
        c14224wp.m98795b(SDKUtils.encodeString(C14170v8.i.f104263l0), SDKUtils.encodeString(String.valueOf(this.f103199b.mo93938l(this.f103198a))));
        c14224wp.m98795b(SDKUtils.encodeString(C14170v8.i.f104265m0), SDKUtils.encodeString(String.valueOf(this.f103199b.mo93921c(this.f103198a))));
        c14224wp.m98795b(SDKUtils.encodeString(C14170v8.i.f104267n0), SDKUtils.encodeString(String.valueOf(this.f103199b.mo93923d(this.f103198a))));
        return c14224wp;
    }

    /* JADX INFO: renamed from: a */
    void m97997a(String str, InterfaceC13803mj interfaceC13803mj) throws Exception {
        b bVarM97995a = m97995a(str);
        if (f103193d.equals(bVarM97995a.f103200a)) {
            interfaceC13803mj.mo96976a(true, bVarM97995a.f103202c, m97996a());
            return;
        }
        Logger.m98226i(f103192c, "unhandled API request " + str);
    }
}
