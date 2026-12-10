package com.json.sdk.controller;

import android.content.Context;
import com.json.C13582i9;
import com.json.C14165v3;
import com.json.C14224wp;
import com.json.InterfaceC13803mj;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.q */
/* JADX INFO: loaded from: classes.dex */
public class C14052q {

    /* JADX INFO: renamed from: b */
    private static final String f103274b = "q";

    /* JADX INFO: renamed from: c */
    private static final String f103275c = "getPermissions";

    /* JADX INFO: renamed from: d */
    private static final String f103276d = "isPermissionGranted";

    /* JADX INFO: renamed from: e */
    private static final String f103277e = "permissions";

    /* JADX INFO: renamed from: f */
    private static final String f103278f = "permission";

    /* JADX INFO: renamed from: g */
    private static final String f103279g = "status";

    /* JADX INFO: renamed from: h */
    private static final String f103280h = "functionName";

    /* JADX INFO: renamed from: i */
    private static final String f103281i = "functionParams";

    /* JADX INFO: renamed from: j */
    private static final String f103282j = "success";

    /* JADX INFO: renamed from: k */
    private static final String f103283k = "fail";

    /* JADX INFO: renamed from: l */
    private static final String f103284l = "unhandledPermission";

    /* JADX INFO: renamed from: a */
    private Context f103285a;

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.q$b */
    /* JADX INFO: loaded from: classes12.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        String f103286a;

        /* JADX INFO: renamed from: b */
        JSONObject f103287b;

        /* JADX INFO: renamed from: c */
        String f103288c;

        /* JADX INFO: renamed from: d */
        String f103289d;

        private b() {
        }
    }

    public C14052q(Context context) {
        this.f103285a = context;
    }

    /* JADX INFO: renamed from: a */
    private b m98018a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f103286a = jSONObject.optString("functionName");
        bVar.f103287b = jSONObject.optJSONObject("functionParams");
        bVar.f103288c = jSONObject.optString("success");
        bVar.f103289d = jSONObject.optString("fail");
        return bVar;
    }

    /* JADX INFO: renamed from: a */
    void m98019a(String str, InterfaceC13803mj interfaceC13803mj) throws Exception {
        b bVarM98018a = m98018a(str);
        if (f103275c.equals(bVarM98018a.f103286a)) {
            m98020a(bVarM98018a.f103287b, bVarM98018a, interfaceC13803mj);
            return;
        }
        if (f103276d.equals(bVarM98018a.f103286a)) {
            m98021b(bVarM98018a.f103287b, bVarM98018a, interfaceC13803mj);
            return;
        }
        Logger.m98226i(f103274b, "PermissionsJSAdapter unhandled API request " + str);
    }

    /* JADX INFO: renamed from: a */
    public void m98020a(JSONObject jSONObject, b bVar, InterfaceC13803mj interfaceC13803mj) {
        C14224wp c14224wp = new C14224wp();
        try {
            c14224wp.m98792a(f103277e, C14165v3.m98616a(this.f103285a, jSONObject.getJSONArray(f103277e)));
            interfaceC13803mj.mo96976a(true, bVar.f103288c, c14224wp);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            Logger.m98226i(f103274b, "PermissionsJSAdapter getPermissions JSON Exception when getting permissions parameter " + e3.getMessage());
            c14224wp.m98795b("errMsg", e3.getMessage());
            interfaceC13803mj.mo96976a(false, bVar.f103289d, c14224wp);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m98021b(JSONObject jSONObject, b bVar, InterfaceC13803mj interfaceC13803mj) {
        String str;
        boolean z2;
        C14224wp c14224wp = new C14224wp();
        try {
            String string = jSONObject.getString(f103278f);
            c14224wp.m98795b(f103278f, string);
            if (C14165v3.m98623d(this.f103285a, string)) {
                c14224wp.m98795b("status", String.valueOf(C14165v3.m98621c(this.f103285a, string)));
                str = bVar.f103288c;
                z2 = true;
            } else {
                c14224wp.m98795b("status", f103284l);
                str = bVar.f103289d;
                z2 = false;
            }
            interfaceC13803mj.mo96976a(z2, str, c14224wp);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            c14224wp.m98795b("errMsg", e3.getMessage());
            interfaceC13803mj.mo96976a(false, bVar.f103289d, c14224wp);
        }
    }
}
