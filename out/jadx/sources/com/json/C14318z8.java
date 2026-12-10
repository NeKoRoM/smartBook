package com.json;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.z8 */
/* JADX INFO: loaded from: classes9.dex */
public class C14318z8 {

    /* JADX INFO: renamed from: a */
    public static final String f104845a = "SSA_CORE.SDKController.runFunction";

    /* JADX INFO: renamed from: a */
    public static String m99135a(C12914a9 c12914a9) {
        return String.format("%1$s('%2$s%3$s'%4$s)", f104845a, c12914a9.m90701b(), m99136a(c12914a9.m90702c()), m99137b(c12914a9));
    }

    /* JADX INFO: renamed from: a */
    private static String m99136a(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0) ? "" : jSONObject.toString();
    }

    /* JADX INFO: renamed from: b */
    private static String m99137b(C12914a9 c12914a9) {
        return (c12914a9.m90703d() == null || c12914a9.m90700a() == null) ? "" : String.format(", '%1$s', '%2$s'", c12914a9.m90703d(), c12914a9.m90700a());
    }
}
