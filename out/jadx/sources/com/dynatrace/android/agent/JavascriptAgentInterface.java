package com.dynatrace.android.agent;

import android.webkit.JavascriptInterface;
import com.dynatrace.android.agent.conf.DataCollectionLevel;
import com.dynatrace.android.agent.conf.UserPrivacyOptions;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class JavascriptAgentInterface {

    /* JADX INFO: renamed from: a */
    private static final String f68525a = Global.f68522a + "JavascriptAgentInterface";

    @JavascriptInterface
    public void applyUserPrivacyOptions(int i3, boolean z2) {
        Dynatrace.m61037b(new UserPrivacyOptions.Builder().m61282f(z2).m61283g(DataCollectionLevel.m61121a(i3)).m61280d());
    }

    @JavascriptInterface
    public String getUserPrivacyOptions() {
        JSONObject jSONObject = new JSONObject();
        UserPrivacyOptions userPrivacyOptionsM61143c = Session.m61316b().m61325f().m61143c();
        try {
            jSONObject.put("dataCollectionLevel", userPrivacyOptionsM61143c.m61273f().m61122b());
            jSONObject.put("crashReportingOptedIn", userPrivacyOptionsM61143c.m61275h());
            return jSONObject.toString();
        } catch (JSONException e3) {
            if (!Global.f68523b) {
                return "";
            }
            Utility.m61509r(f68525a, "Exception while creating JSON object for UserPrivacyOptions: " + e3.getMessage());
            return "";
        }
    }

    @JavascriptInterface
    public void incrementActionCount() {
        if (Dynatrace.m61039d()) {
            Session.m61317c(false);
        }
    }
}
