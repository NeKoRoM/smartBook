package com.mbridge.msdk.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p260g.C16417a;
import com.mbridge.msdk.foundation.same.report.C16466i;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.p285b.C16588b;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.video.signal.factory.C17503b;
import com.mbridge.msdk.videocommon.download.C17523d;
import com.mbridge.msdk.videocommon.download.C17524e;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;

/* JADX INFO: loaded from: classes13.dex */
public class MBridgeAlertWebview extends MBridgeH5EndCardView {

    /* JADX INFO: renamed from: w */
    private String f126292w;

    public MBridgeAlertWebview(Context context) {
        super(context);
    }

    public MBridgeAlertWebview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* JADX INFO: renamed from: a */
    protected final String mo115305a() {
        if (TextUtils.isEmpty(this.unitId)) {
            return "";
        }
        C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.unitId, false);
        String str = C17519c.f127097a;
        this.f126292w = str;
        return !TextUtils.isEmpty(str) ? C17523d.m115960a().m115961a(this.f126292w) : "";
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* JADX INFO: renamed from: b */
    protected final RelativeLayout.LayoutParams mo115306b() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        return layoutParams;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void preLoadData(C17503b c17503b) {
        String strMo115305a = mo115305a();
        if (!this.f126298e || this.f126295b == null || TextUtils.isEmpty(strMo115305a)) {
            this.notifyListener.mo115024a(101, "");
            return;
        }
        C16417a c16417a = new C16417a(this.f126295b);
        c16417a.m112558a(this.f126295b.getAppName());
        this.f126381p.setDownloadListener(c16417a);
        this.f126381p.setCampaignId(this.f126295b.getId());
        setCloseVisible(8);
        this.f126381p.setApiManagerJSFactory(c17503b);
        this.f126381p.setWebViewListener(new C16588b() { // from class: com.mbridge.msdk.video.module.MBridgeAlertWebview.1
            @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
            /* JADX INFO: renamed from: a */
            public final void mo113442a(WebView webView, int i3) {
                String str;
                super.mo113442a(webView, i3);
                C16489af.m112967b("MBridgeAlertWebview", "readyState  :  " + i3);
                MBridgeAlertWebview mBridgeAlertWebview = MBridgeAlertWebview.this;
                if (mBridgeAlertWebview.f126385t) {
                    return;
                }
                boolean z2 = i3 == 1;
                mBridgeAlertWebview.f126384s = z2;
                if (z2) {
                    str = "readyState state is " + i3;
                } else {
                    str = "";
                }
                String str2 = str;
                MBridgeAlertWebview mBridgeAlertWebview2 = MBridgeAlertWebview.this;
                C16466i.m112821a(mBridgeAlertWebview2.f126294a, mBridgeAlertWebview2.f126295b, mBridgeAlertWebview2.f126292w, MBridgeAlertWebview.this.unitId, i3, str2, 1);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
            /* JADX INFO: renamed from: a */
            public final void mo113375a(WebView webView, int i3, String str, String str2) {
                super.mo113375a(webView, i3, str, str2);
                C16489af.m112967b("MBridgeAlertWebview", "onReceivedError");
                if (MBridgeAlertWebview.this.f126385t) {
                    return;
                }
                C16489af.m112964a(MBridgeBaseView.TAG, "onReceivedError,url:" + str2);
                MBridgeAlertWebview mBridgeAlertWebview = MBridgeAlertWebview.this;
                C16466i.m112821a(mBridgeAlertWebview.f126294a, mBridgeAlertWebview.f126295b, mBridgeAlertWebview.f126292w, MBridgeAlertWebview.this.unitId, 2, str, 1);
                MBridgeAlertWebview.this.f126385t = true;
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
            /* JADX INFO: renamed from: a */
            public final void mo113376a(WebView webView, String str) {
                super.mo113376a(webView, str);
                C16489af.m112967b("MBridgeAlertWebview", "finish+" + str);
                C16633g.m113557a().m113558a(webView);
            }
        });
        setHtmlSource(C17524e.m115962a().m115965b(strMo115305a));
        this.f126384s = false;
        if (TextUtils.isEmpty(this.f126383r)) {
            C16489af.m112964a(MBridgeBaseView.TAG, "load url:" + strMo115305a);
            this.f126381p.loadUrl(strMo115305a);
        } else {
            C16489af.m112964a(MBridgeBaseView.TAG, "load html...");
            this.f126381p.loadDataWithBaseURL(strMo115305a, this.f126383r, "text/html", C16907C.UTF8_NAME, null);
        }
        this.f126381p.setBackgroundColor(0);
        setBackgroundColor(0);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void webviewshow() {
        RelativeLayout relativeLayout = this.f126379n;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(0);
        }
        super.webviewshow();
        C16466i.m112819a(this.f126294a, this.f126295b, this.f126292w, this.unitId, 2, 1);
    }
}
