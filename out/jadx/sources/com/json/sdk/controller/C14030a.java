package com.json.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.json.C13582i9;
import com.json.C13639ju;
import com.json.C13910pf;
import com.json.C14224wp;
import com.json.InterfaceC13661kf;
import com.json.InterfaceC13803mj;
import com.json.InterfaceC14266xu;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.a */
/* JADX INFO: loaded from: classes7.dex */
public class C14030a implements InterfaceC13661kf {

    /* JADX INFO: renamed from: d */
    private static final String f103044d = "loadWithUrl";

    /* JADX INFO: renamed from: e */
    private static final String f103045e = "sendMessage";

    /* JADX INFO: renamed from: f */
    public static final String f103046f = "removeAdView";

    /* JADX INFO: renamed from: g */
    public static final String f103047g = "webviewAction";

    /* JADX INFO: renamed from: h */
    public static final String f103048h = "handleGetViewVisibility";

    /* JADX INFO: renamed from: i */
    private static final String f103049i = "functionName";

    /* JADX INFO: renamed from: j */
    private static final String f103050j = "functionParams";

    /* JADX INFO: renamed from: k */
    private static final String f103051k = "success";

    /* JADX INFO: renamed from: l */
    private static final String f103052l = "fail";

    /* JADX INFO: renamed from: m */
    public static final String f103053m = "errMsg";

    /* JADX INFO: renamed from: n */
    private static final String f103054n = "%s | unsupported AdViews API";

    /* JADX INFO: renamed from: a */
    private InterfaceC14266xu f103055a;

    /* JADX INFO: renamed from: b */
    private C13910pf f103056b = C13910pf.m97425a();

    /* JADX INFO: renamed from: c */
    private Context f103057c;

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.a$b */
    /* JADX INFO: loaded from: classes8.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        String f103058a;

        /* JADX INFO: renamed from: b */
        JSONObject f103059b;

        /* JADX INFO: renamed from: c */
        String f103060c;

        /* JADX INFO: renamed from: d */
        String f103061d;

        private b() {
        }
    }

    public C14030a(Context context) {
        this.f103057c = context;
    }

    /* JADX INFO: renamed from: a */
    private b m97884a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f103058a = jSONObject.optString("functionName");
        bVar.f103059b = jSONObject.optJSONObject("functionParams");
        bVar.f103060c = jSONObject.optString("success");
        bVar.f103061d = jSONObject.optString("fail");
        return bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m97885a(InterfaceC14266xu interfaceC14266xu) {
        this.f103055a = interfaceC14266xu;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    void m97886a(String str, InterfaceC13803mj interfaceC13803mj) throws Exception {
        byte b3;
        b bVarM97884a = m97884a(str);
        C14224wp c14224wp = new C14224wp();
        try {
            String str2 = bVarM97884a.f103058a;
            switch (str2.hashCode()) {
                case -1384357108:
                    if (!str2.equals(f103046f)) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case 691453791:
                    if (!str2.equals("sendMessage")) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case 842351363:
                    if (!str2.equals("loadWithUrl")) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case 1182065477:
                    if (!str2.equals("handleGetViewVisibility")) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case 1491535759:
                    if (!str2.equals(f103047g)) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                this.f103056b.m97430a(this, bVarM97884a.f103059b, this.f103057c, bVarM97884a.f103060c, bVarM97884a.f103061d);
                return;
            }
            if (b3 == 1) {
                this.f103056b.m97435d(bVarM97884a.f103059b, bVarM97884a.f103060c, bVarM97884a.f103061d);
                return;
            }
            if (b3 == 2) {
                this.f103056b.m97434c(bVarM97884a.f103059b, bVarM97884a.f103060c, bVarM97884a.f103061d);
            } else if (b3 == 3) {
                this.f103056b.m97431a(bVarM97884a.f103059b, bVarM97884a.f103060c, bVarM97884a.f103061d);
            } else {
                if (b3 != 4) {
                    throw new IllegalArgumentException(String.format(f103054n, bVarM97884a.f103058a));
                }
                this.f103056b.m97432b(bVarM97884a.f103059b, bVarM97884a.f103060c, bVarM97884a.f103061d);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            c14224wp.m98795b("errMsg", e3.getMessage());
            String strM97433c = this.f103056b.m97433c(bVarM97884a.f103059b);
            if (!TextUtils.isEmpty(strM97433c)) {
                c14224wp.m98795b("adViewId", strM97433c);
            }
            interfaceC13803mj.mo96976a(false, bVarM97884a.f103061d, c14224wp);
        }
    }

    @Override // com.json.InterfaceC13661kf
    /* JADX INFO: renamed from: a */
    public void mo95703a(String str, String str2, String str3) {
        mo95704a(str, C13639ju.m95575a(str2, str3));
    }

    @Override // com.json.InterfaceC13661kf
    /* JADX INFO: renamed from: a */
    public void mo95704a(String str, JSONObject jSONObject) {
        if (this.f103055a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f103055a.mo98195a(str, jSONObject);
    }
}
