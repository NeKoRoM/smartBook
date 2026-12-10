package com.bytedance.sdk.openadsdk.core.qsH;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.AlY.C5976nc;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.openadsdk.AlY.C6244eT;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.qsH.YFl.C6757Sg;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.nc */
/* JADX INFO: loaded from: classes8.dex */
public class C6765nc extends C6835wN {

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.sdk.openadsdk.core.model.Wwa f66871Sg;
    public ArrayList<Integer> YFl;

    /* JADX INFO: renamed from: nc */
    private C5982GA f66872nc;

    public C6765nc(Context context, C6706hQ c6706hQ, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, C6244eT c6244eT, C5982GA c5982ga) {
        super(context, c6706hQ, wwa.mo59374zz(), c6244eT, false);
        this.YFl = new ArrayList<>();
        this.f66871Sg = wwa;
        this.f66872nc = c5982ga;
    }

    private WebResourceResponse YFl(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream inputStreamYFl = com.bytedance.sdk.openadsdk.NjR.AlY.YFl(str, str2);
            if (inputStreamYFl == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(C5976nc.YFl.IMAGE.YFl(), C13832nb.f102272N, inputStreamYFl);
            try {
                YFl(webResourceResponse2);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        com.bytedance.sdk.component.utils.YoT.YFl("ExpressClient", "get image WebResourceResponse error", th);
        return webResourceResponse;
    }

    private com.bytedance.sdk.component.adexpress.YFl.p117Sg.YFl YFl(WebView webView, String str) {
        C6709EH c6709eh = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.Wwa.YFl yFlMo59327lu = this.f66871Sg.mo59327lu();
        if (yFlMo59327lu != null && !TextUtils.isEmpty(str) && str.equals(yFlMo59327lu.AlY())) {
            com.bytedance.sdk.component.adexpress.YFl.p117Sg.YFl yFl = new com.bytedance.sdk.component.adexpress.YFl.p117Sg.YFl();
            yFl.YFl(5);
            WebResourceResponse webResourceResponseM59570wN = m59570wN(str);
            yFl.YFl(webResourceResponseM59570wN);
            com.bytedance.sdk.openadsdk.core.AlY.YFl.YFl().YFl(webResourceResponseM59570wN != null);
            return yFl;
        }
        C5976nc.YFl YFl = C5976nc.YFl(str);
        if (YFl != C5976nc.YFl.IMAGE) {
            for (C6709EH c6709eh2 : this.f66871Sg.mo59284VB()) {
                if (!TextUtils.isEmpty(c6709eh2.YFl()) && !TextUtils.isEmpty(str)) {
                    String strYFl = c6709eh2.YFl();
                    if (strYFl.startsWith(HttpRequest.DEFAULT_SCHEME)) {
                        strYFl = strYFl.replaceFirst(HttpRequest.DEFAULT_SCHEME, "http");
                    }
                    if ((str.startsWith(HttpRequest.DEFAULT_SCHEME) ? str.replaceFirst(HttpRequest.DEFAULT_SCHEME, "http") : str).equals(strYFl)) {
                        c6709eh = c6709eh2;
                        break;
                    }
                }
            }
        }
        if (YFl != C5976nc.YFl.IMAGE && c6709eh == null) {
            return C5991Sg.YFl(str, YFl, "", m59569tN());
        }
        com.bytedance.sdk.component.adexpress.YFl.p117Sg.YFl yFl2 = new com.bytedance.sdk.component.adexpress.YFl.p117Sg.YFl();
        yFl2.YFl(5);
        yFl2.YFl(YFl(str, C6757Sg.YFl(this.f66871Sg, str)));
        return yFl2;
    }

    private void YFl(long j3, long j4, String str, int i3) {
        C6244eT c6244eT = this.f67121vc;
        if (c6244eT == null || c6244eT.m57884Sg() == null) {
            return;
        }
        C5976nc.YFl YFl = C5976nc.YFl(str);
        if (YFl == C5976nc.YFl.HTML) {
            this.f67121vc.m57884Sg().YFl(str, j3, j4, i3);
        } else if (YFl == C5976nc.YFl.JS) {
            this.f67121vc.m57884Sg().mo57832Sg(str, j3, j4, i3);
        }
    }

    private void YFl(WebResourceResponse webResourceResponse) {
        if (webResourceResponse == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("Access-Control-Allow-Origin", "*");
        webResourceResponse.setResponseHeaders(map);
    }

    /* JADX INFO: renamed from: tN */
    private String m59569tN() {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66871Sg;
        if (wwa == null) {
            return null;
        }
        if (wwa.mo59327lu() != null) {
            return this.f66871Sg.mo59327lu().m59387GA();
        }
        if (this.f66871Sg.mo59280UI() != null) {
            return "v3";
        }
        return null;
    }

    /* JADX INFO: renamed from: wN */
    private WebResourceResponse m59570wN(String str) {
        InputStream inputStreamYFl;
        if (TextUtils.isEmpty(str) || (inputStreamYFl = com.bytedance.sdk.openadsdk.core.AlY.YFl.YFl().YFl(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("audio/*", C16907C.UTF8_NAME, inputStreamYFl);
        YFl(webResourceResponse);
        return webResourceResponse;
    }

    public int YFl() {
        for (Integer num : this.YFl) {
            if (num.intValue() == 3 || num.intValue() == 2 || num.intValue() == -1) {
                return num.intValue();
            }
        }
        return TextUtils.isEmpty(m59569tN()) ? -1 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.DSW = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.qsH = false;
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.adexpress.YFl.p117Sg.YFl YFl = YFl(webView, str);
            YFl(jCurrentTimeMillis, System.currentTimeMillis(), str, (YFl == null || YFl.YFl() == null) ? 2 : 1);
            if (YFl != null && YFl.m57027Sg() != 5) {
                YFl.m57027Sg();
                this.YFl.add(Integer.valueOf(YFl.m57027Sg()));
            }
            if (YFl != null && YFl.YFl() != null) {
                return YFl.YFl();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
