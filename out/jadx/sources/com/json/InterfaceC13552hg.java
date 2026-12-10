package com.json;

import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.hg */
/* JADX INFO: loaded from: classes9.dex */
public interface InterfaceC13552hg {

    /* JADX INFO: renamed from: com.ironsource.hg$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo95170a(String str);

        /* JADX INFO: renamed from: b */
        void mo95171b(String str);
    }

    /* JADX INFO: renamed from: a */
    void mo95165a(String str, String str2);

    /* JADX INFO: renamed from: a */
    void mo95166a(String str, String str2, String str3);

    /* JADX INFO: renamed from: a */
    void mo95167a(JSONObject jSONObject, String str, String str2);

    /* JADX INFO: renamed from: b */
    void mo95168b(JSONObject jSONObject, String str, String str2);

    /* JADX INFO: renamed from: c */
    void mo95169c(JSONObject jSONObject, String str, String str2) throws JSONException;

    WebView getPresentingView();
}
