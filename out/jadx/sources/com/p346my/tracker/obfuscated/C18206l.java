package com.p346my.tracker.obfuscated;

import android.content.Intent;
import android.net.Uri;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.l */
/* JADX INFO: loaded from: classes9.dex */
public final class C18206l {

    /* JADX INFO: renamed from: a */
    private final C18226p f129940a;

    private C18206l(C18226p c18226p) {
        this.f129940a = c18226p;
    }

    /* JADX INFO: renamed from: a */
    public static C18206l m118714a(C18226p c18226p) {
        return new C18206l(c18226p);
    }

    /* JADX INFO: renamed from: a */
    public String m118715a(Intent intent) {
        C18276z0.m119114a("DeeplinkHandler: handling deeplink");
        if (intent == null) {
            C18276z0.m119114a("DeeplinkHandler: intent is null");
            return null;
        }
        try {
            Uri data = intent.getData();
            if (data == null) {
                C18276z0.m119114a("DeeplinkHandler: intent data is null");
                return null;
            }
            C18276z0.m119114a("DeeplinkHandler: intent data: " + data);
            String queryParameter = data.getQueryParameter("mt_deeplink");
            String queryParameter2 = data.getQueryParameter("mt_click_id");
            if (queryParameter != null) {
                C18276z0.m119114a("DeeplinkHandler: found mt_deeplink in intent");
            } else {
                C18276z0.m119114a("DeeplinkHandler: mt_deeplink not found in intent");
                queryParameter = data.toString();
            }
            C18276z0.m119114a("DeeplinkHandler: deeplink " + queryParameter);
            C18276z0.m119114a("DeeplinkHandler: clickId " + queryParameter2);
            this.f129940a.m118827a(queryParameter, queryParameter2);
            return queryParameter;
        } catch (Throwable th) {
            C18276z0.m119119b("DeeplinkHandler error: ", th);
            return null;
        }
    }
}
