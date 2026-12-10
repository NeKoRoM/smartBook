package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class DSW {
    public boolean AlY;

    /* JADX INFO: renamed from: tN */
    public String f66953tN;

    /* JADX INFO: renamed from: vc */
    public boolean f66954vc;

    /* JADX INFO: renamed from: wN */
    public boolean f66955wN;
    public static final DSW YFl = new DSW(null);

    /* JADX INFO: renamed from: Sg */
    public static String f66952Sg = "";

    public DSW(String str) {
        this.f66953tN = "https://sf19-static.i18n-pglstatp.com/obj/ad-pattern-sg/3p_monitor.9db44671.js";
        this.AlY = true;
        this.f66955wN = true;
        this.f66954vc = true;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("performance_js");
            String strOptString = jSONObjectOptJSONObject.optString("url", "https://sf19-static.i18n-pglstatp.com/obj/ad-pattern-sg/3p_monitor.9db44671.js");
            if (!TextUtils.isEmpty(strOptString)) {
                this.f66953tN = strOptString;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("execute_time");
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i3));
            }
            this.AlY = arrayList.contains("load_finish");
            this.f66954vc = arrayList.contains("load_fail");
            this.f66955wN = arrayList.contains("load");
        } catch (Exception unused) {
        }
    }
}
