package com.json.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.json.C13582i9;
import com.json.C14224wp;
import com.json.C14332zm;
import com.json.InterfaceC13803mj;
import com.json.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.o */
/* JADX INFO: loaded from: classes7.dex */
public class C14050o {

    /* JADX INFO: renamed from: c */
    private static final String f103247c = "o";

    /* JADX INFO: renamed from: d */
    private static final String f103248d = "activate";

    /* JADX INFO: renamed from: e */
    private static final String f103249e = "startSession";

    /* JADX INFO: renamed from: f */
    private static final String f103250f = "finishSession";

    /* JADX INFO: renamed from: g */
    private static final String f103251g = "impressionOccurred";

    /* JADX INFO: renamed from: h */
    private static final String f103252h = "getOmidData";

    /* JADX INFO: renamed from: i */
    private static final String f103253i = "omidFunction";

    /* JADX INFO: renamed from: j */
    private static final String f103254j = "omidParams";

    /* JADX INFO: renamed from: k */
    private static final String f103255k = "success";

    /* JADX INFO: renamed from: l */
    private static final String f103256l = "fail";

    /* JADX INFO: renamed from: m */
    private static final String f103257m = "%s | unsupported OMID API";

    /* JADX INFO: renamed from: a */
    private final Context f103258a;

    /* JADX INFO: renamed from: b */
    private final C14332zm f103259b = new C14332zm();

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.o$b */
    /* JADX INFO: loaded from: classes13.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        String f103260a;

        /* JADX INFO: renamed from: b */
        JSONObject f103261b;

        /* JADX INFO: renamed from: c */
        String f103262c;

        /* JADX INFO: renamed from: d */
        String f103263d;

        private b() {
        }
    }

    public C14050o(Context context) {
        this.f103258a = context;
    }

    /* JADX INFO: renamed from: a */
    private b m98010a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f103260a = jSONObject.optString(f103253i);
        bVar.f103261b = jSONObject.optJSONObject(f103254j);
        bVar.f103262c = jSONObject.optString("success");
        bVar.f103263d = jSONObject.optString("fail");
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    void m98011a(String str, InterfaceC13803mj interfaceC13803mj) throws Exception {
        byte b3;
        b bVarM98010a = m98010a(str);
        C14224wp c14224wp = new C14224wp();
        JSONObject jSONObject = bVarM98010a.f103261b;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(strOptString)) {
                c14224wp.m98795b("adViewId", strOptString);
            }
        }
        try {
            String str2 = bVarM98010a.f103260a;
            switch (str2.hashCode()) {
                case -1655974669:
                    if (!str2.equals(f103248d)) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case -984459207:
                    if (!str2.equals(f103252h)) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case 70701699:
                    if (!str2.equals(f103250f)) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case 1208109646:
                    if (!str2.equals(f103251g)) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case 1850541012:
                    if (!str2.equals(f103249e)) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 != 0) {
                if (b3 == 1) {
                    this.f103259b.m99197d(bVarM98010a.f103261b);
                } else if (b3 == 2) {
                    this.f103259b.m99195b(bVarM98010a.f103261b);
                } else if (b3 == 3) {
                    this.f103259b.m99196c(bVarM98010a.f103261b);
                } else if (b3 != 4) {
                    throw new IllegalArgumentException(String.format(f103257m, bVarM98010a.f103260a));
                }
                interfaceC13803mj.mo96976a(true, bVarM98010a.f103262c, c14224wp);
            }
            this.f103259b.m99193a(this.f103258a);
            c14224wp = this.f103259b.m99192a();
            interfaceC13803mj.mo96976a(true, bVarM98010a.f103262c, c14224wp);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            c14224wp.m98795b("errMsg", e3.getMessage());
            Logger.m98226i(f103247c, "OMIDJSAdapter " + bVarM98010a.f103260a + " Exception: " + e3.getMessage());
            interfaceC13803mj.mo96976a(false, bVarM98010a.f103263d, c14224wp);
        }
    }
}
