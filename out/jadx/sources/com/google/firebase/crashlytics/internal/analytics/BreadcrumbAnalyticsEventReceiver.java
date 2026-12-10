package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public class BreadcrumbAnalyticsEventReceiver implements AnalyticsEventReceiver, BreadcrumbSource {

    /* JADX INFO: renamed from: a */
    private BreadcrumbHandler f89127a;

    /* JADX INFO: renamed from: b */
    private static String m82721b(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
    /* JADX INFO: renamed from: a */
    public void mo82674a(BreadcrumbHandler breadcrumbHandler) {
        this.f89127a = breadcrumbHandler;
        Logger.m82701f().m82702b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void onEvent(String str, Bundle bundle) {
        BreadcrumbHandler breadcrumbHandler = this.f89127a;
        if (breadcrumbHandler != null) {
            try {
                breadcrumbHandler.mo82722a("$A$:" + m82721b(str, bundle));
            } catch (JSONException unused) {
                Logger.m82701f().m82710k("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
