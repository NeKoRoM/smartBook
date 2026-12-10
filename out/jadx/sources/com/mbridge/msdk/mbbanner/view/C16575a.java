package com.mbridge.msdk.mbbanner.view;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.p233b.C16190a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.mbridge.msdk.mbsignalcommon.base.C16592b;
import com.mbridge.msdk.p229c.p231b.C16174a;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.view.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C16575a extends C16592b {

    /* JADX INFO: renamed from: a */
    String f123980a;

    /* JADX INFO: renamed from: b */
    List<CampaignEx> f123981b;

    /* JADX INFO: renamed from: c */
    InterfaceC16556a f123982c;

    /* JADX INFO: renamed from: d */
    private final String f123983d = "BannerWebViewClient";

    public C16575a(String str, List<CampaignEx> list, InterfaceC16556a interfaceC16556a) {
        this.f123980a = str;
        this.f123981b = list;
        this.f123982c = interfaceC16556a;
    }

    /* JADX INFO: renamed from: a */
    private void m113411a(WebView webView, String str) {
        webView.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.mbridge.msdk.mbbanner.view.a.1
            @Override // android.webkit.ValueCallback
            public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        CampaignEx campaignEx;
        super.onPageStarted(webView, str, bitmap);
        try {
            m113411a(webView, "javascript:" + C16174a.m111405a().m111410b());
            List<CampaignEx> list = this.f123981b;
            if (list == null || list.isEmpty() || (campaignEx = this.f123981b.get(0)) == null || !campaignEx.isActiveOm()) {
                return;
            }
            m113411a(webView, "javascript:" + MBridgeConstans.OMID_JS_SERVICE_CONTENT);
        } catch (Throwable th) {
            C16489af.m112968b("BannerWebViewClient", "onPageStarted", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.base.C16592b, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            C16489af.m112967b("BannerWebViewClient", "Use html to open url.");
            BaseWebView baseWebView = (BaseWebView) webView;
            if (System.currentTimeMillis() - baseWebView.lastTouchTime > C16190a.f121974c && C16190a.m111600a(this.f123981b.get(0), baseWebView.getUrl(), C16190a.f121973b)) {
                return false;
            }
            if (this.f123981b.size() > 1) {
                C16315c.m112030m().m111984c().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            InterfaceC16556a interfaceC16556a = this.f123982c;
            if (interfaceC16556a != null) {
                interfaceC16556a.mo113296a(false, str);
            }
            return true;
        } catch (Throwable th) {
            C16489af.m112968b("BannerWebViewClient", "shouldOverrideUrlLoading", th);
            return false;
        }
    }
}
