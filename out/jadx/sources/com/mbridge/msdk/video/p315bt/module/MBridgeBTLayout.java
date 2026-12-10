package com.mbridge.msdk.video.p315bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Base64;
import android.webkit.WebView;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.video.p315bt.p316a.C17200d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class MBridgeBTLayout extends BTBaseView {

    /* JADX INFO: renamed from: p */
    private WebView f125923p;

    public MBridgeBTLayout(Context context) {
        super(context);
    }

    public MBridgeBTLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.f125923p != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", BTBaseView.f125801n);
                jSONObject2.put("id", getInstanceId());
                jSONObject2.put(C14170v8.h.f104181j0, str);
                jSONObject2.put("data", jSONObject);
                C16633g.m113557a().m113559a(this.f125923p, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                C17200d.m114947c().m114901a(this.f125923p, "broadcast", getInstanceId());
            }
        }
    }

    public WebView getBtWebView() {
        return this.f125923p;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void init(Context context) {
    }

    public void notifyEvent(String str) {
        WebView webView = this.f125923p;
        if (webView != null) {
            BTBaseView.m114949a(webView, str, this.f125806d);
        }
    }

    public void onBackPressed() {
        if (this.f125923p != null) {
            C17200d.m114947c().m114901a(this.f125923p, "onSystemBackPressed", this.f125806d);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (this.f125923p != null) {
            try {
                CampaignEx campaignEx = this.f125804b;
                if (campaignEx == null || !campaignEx.isDynamicView()) {
                    JSONObject jSONObject = new JSONObject();
                    if (configuration.orientation == 2) {
                        jSONObject.put("orientation", C14170v8.h.f104129C);
                    } else {
                        jSONObject.put("orientation", C14170v8.h.f104131D);
                    }
                    jSONObject.put("instanceId", this.f125806d);
                    C16633g.m113557a().m113559a(this.f125923p, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void onDestory() {
    }

    public void setWebView(WebView webView) {
        this.f125923p = webView;
    }
}
