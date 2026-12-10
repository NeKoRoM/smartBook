package com.bytedance.sdk.openadsdk.core.widget.YFl;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.component.adexpress.p125wN.C6105wN;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.utils.rkt;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.YFl.Sg */
/* JADX INFO: loaded from: classes14.dex */
public class C6832Sg implements YFl {

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.sdk.component.NjR.AlY f67093Sg;
    C6706hQ YFl;

    /* JADX INFO: renamed from: tN */
    private AtomicInteger f67094tN = null;
    private boolean AlY = false;

    private void YFl(com.bytedance.sdk.component.NjR.AlY alY) {
        if (alY == null || alY.getWebView() == null) {
            return;
        }
        try {
            C6833tN.YFl(C6707lG.YFl()).YFl(false).YFl(alY.getWebView());
            alY.setVerticalScrollBarEnabled(false);
            alY.setHorizontalScrollBarEnabled(false);
            alY.YFl(true);
            alY.m56776nc();
            alY.setUserAgentString(rkt.YFl(alY.getWebView(), BuildConfig.VERSION_CODE));
            alY.setMixedContentMode(0);
            alY.setJavaScriptEnabled(true);
            alY.setJavaScriptCanOpenWindowsAutomatically(true);
            alY.setDomStorageEnabled(true);
            alY.setDatabaseEnabled(true);
            alY.setAppCacheEnabled(true);
            alY.setAllowFileAccess(false);
            alY.setSupportZoom(true);
            alY.setBuiltInZoomControls(true);
            alY.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            alY.setUseWideViewPort(true);
        } catch (Exception e3) {
            YoT.YFl("WebViewPool", e3.toString());
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m59759Sg() {
        AtomicInteger atomicInteger = this.f67094tN;
        if (atomicInteger == null || atomicInteger.get() > 0) {
            try {
                this.f67094tN.get();
            } catch (Exception unused) {
            }
            String strAlY = C5991Sg.AlY(null);
            if (this.AlY) {
                String strAlY2 = C5991Sg.AlY("v3");
                if (strAlY != null && strAlY.equals(strAlY2)) {
                    return;
                } else {
                    strAlY = strAlY2;
                }
            }
            if (TextUtils.isEmpty(strAlY)) {
                return;
            }
            try {
                com.bytedance.sdk.component.NjR.AlY alY = new com.bytedance.sdk.component.NjR.AlY(new MutableContextWrapper(C6707lG.YFl()));
                this.f67093Sg = alY;
                if (alY.getWebView() == null) {
                    return;
                }
                this.f67093Sg.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.YFl.Sg.1
                    @Override // android.webkit.WebViewClient
                    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                        return true;
                    }
                });
                YFl(this.f67093Sg);
                Uri uriBuild = Uri.parse(strAlY).buildUpon().appendQueryParameter("isPreLoad", "1").build();
                C6706hQ c6706hQ = new C6706hQ(this.f67093Sg.getContext());
                this.YFl = c6706hQ;
                c6706hQ.m59171Sg(this.f67093Sg).YFl(this).YFl(this.f67093Sg);
                C6105wN.YFl().YFl(this.f67093Sg, this.YFl);
                this.f67093Sg.m56772a_(uriBuild.toString());
            } catch (Exception unused2) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.YFl
    public void YFl() {
        if (this.AlY) {
            C6105wN.YFl().m57408Sg(this.f67093Sg);
        } else {
            C6105wN.YFl().m57410tN(this.f67093Sg);
        }
        AtomicInteger atomicInteger = this.f67094tN;
        if (atomicInteger != null) {
            atomicInteger.get();
            this.f67094tN.decrementAndGet();
            if (this.f67094tN.get() > 0) {
                m59759Sg();
            }
        }
    }

    public void YFl(boolean z2) {
        this.AlY = z2;
        if (z2) {
            this.f67094tN = new AtomicInteger(C6707lG.AlY().mo59679tQ());
        } else {
            this.f67094tN = new AtomicInteger(C6707lG.AlY().mo59636RX());
        }
    }
}
