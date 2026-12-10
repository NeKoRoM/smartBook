package com.bytedance.sdk.openadsdk.core.widget.YFl;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.adexpress.p125wN.C6105wN;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.openadsdk.AlY.C6228Sg;
import com.bytedance.sdk.openadsdk.AlY.C6244eT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.C6290tN;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.C6292wN;
import com.bytedance.sdk.openadsdk.common.C6461tN;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.utils.C6983qO;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.google.android.gms.drive.DriveFile;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.YFl.wN */
/* JADX INFO: loaded from: classes8.dex */
public class C6835wN extends com.bytedance.sdk.component.NjR.AlY.YFl {
    private static final HashSet<String> Wwa;
    protected final Context AlY;
    protected boolean DSW;

    /* JADX INFO: renamed from: EH */
    private final Stack<String> f67114EH;

    /* JADX INFO: renamed from: GA */
    private C6461tN f67115GA;
    protected boolean NjR;

    /* JADX INFO: renamed from: Sg */
    private String f67116Sg;
    private final boolean YFl;
    private boolean YoT;

    /* JADX INFO: renamed from: eT */
    private Map<String, Object> f67117eT;

    /* JADX INFO: renamed from: lG */
    private Wwa f67118lG;

    /* JADX INFO: renamed from: nc */
    private C6717nc f67119nc;
    private String pDU;
    protected boolean qsH;
    private JSONObject rkt;

    /* JADX INFO: renamed from: tN */
    protected final C6706hQ f67120tN;

    /* JADX INFO: renamed from: vc */
    protected C6244eT f67121vc;

    /* JADX INFO: renamed from: wN */
    protected final String f67122wN;

    static {
        HashSet<String> hashSet = new HashSet<>();
        Wwa = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    public C6835wN(Context context, C6706hQ c6706hQ, String str, C6244eT c6244eT, boolean z2) {
        this.DSW = true;
        this.qsH = true;
        this.NjR = false;
        this.AlY = context;
        this.f67120tN = c6706hQ;
        this.f67122wN = str;
        this.f67121vc = c6244eT;
        this.YFl = z2;
        this.f67114EH = new Stack<>();
    }

    public C6835wN(Context context, C6706hQ c6706hQ, String str, C6461tN c6461tN, C6244eT c6244eT, boolean z2) {
        this(context, c6706hQ, str, c6244eT, z2);
        this.f67115GA = c6461tN;
    }

    protected static String AlY(String str) {
        int iLastIndexOf;
        String strSubstring;
        if (str == null || (iLastIndexOf = str.lastIndexOf(46)) < 0 || iLastIndexOf == str.length() - 1 || (strSubstring = str.substring(iLastIndexOf)) == null || !Wwa.contains(strSubstring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/".concat(strSubstring);
    }

    private void YFl(String str, String str2) {
        if ((m59773wN(str) || "market".equals(str)) && ((this.f67119nc != null || this.rkt != null) && m59775Sg(str2))) {
            m59774Sg();
        }
        this.f67119nc = null;
        this.rkt = null;
    }

    private boolean YFl(WebView webView, String str) {
        if (!Sco.AlY(this.f67118lG) || this.f67118lG.mo59333nc() == null || webView == null) {
            return false;
        }
        if (this.f67114EH.size() + 1 != this.f67118lG.mo59333nc().m59509Sg()) {
            return false;
        }
        C6983qO.YFl(this.AlY, str, this.f67118lG, C6228Sg.YFl.AlY);
        return true;
    }

    /* JADX INFO: renamed from: wN */
    private boolean m59773wN(String str) {
        if (rkt.DSW(this.f67118lG)) {
            return TextUtils.equals(this.f67118lG.mo59260LL(), str);
        }
        return false;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59774Sg() {
        if (TextUtils.isEmpty(this.f67116Sg) || !rkt.m59495vc(this.f67118lG) || this.YoT) {
            return;
        }
        C6717nc c6717nc = this.f67119nc;
        if (c6717nc != null) {
            C6247tN.YFl("click", this.f67118lG, c6717nc, this.f67116Sg, true, this.f67117eT, 1);
            this.YoT = true;
            return;
        }
        JSONObject jSONObject = this.rkt;
        if (jSONObject != null) {
            C6247tN.YFl(this.f67118lG, this.f67116Sg, "click", jSONObject);
            this.YoT = true;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m59775Sg(String str) {
        String strM59505tN;
        String strYFl;
        if (this.AlY == null) {
            return false;
        }
        Wwa wwa = this.f67118lG;
        if (wwa == null || wwa.mo59314in() == null) {
            strM59505tN = "";
            strYFl = "";
        } else {
            strM59505tN = this.f67118lG.mo59314in().m59505tN();
            strYFl = this.f67118lG.mo59314in().YFl();
        }
        if (!C6290tN.YFl()) {
            return com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.YFl.YFl(str, this.AlY, this.f67116Sg, this.f67118lG, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.YFl.YFl(this.f67118lG, strM59505tN, this.AlY, this.f67116Sg, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.AlY.YFl(this.AlY, strYFl, strM59505tN, this.f67116Sg, this.f67118lG);
        }
        Context context = this.AlY;
        Wwa wwa2 = this.f67118lG;
        return C6290tN.YFl(context, str, wwa2, Sco.m60103Sg(wwa2), null, true) || C6292wN.YFl(this.f67118lG, strM59505tN, this.AlY, this.f67116Sg, (Map<String, Object>) null) || C6292wN.YFl(this.AlY, strYFl, strM59505tN, this.f67116Sg, this.f67118lG);
    }

    public void YFl(Wwa wwa) {
        this.f67118lG = wwa;
    }

    public void YFl(C6717nc c6717nc) {
        this.f67119nc = c6717nc;
    }

    public void YFl(String str) {
        this.f67116Sg = str;
    }

    public void YFl(Map<String, Object> map) {
        this.f67117eT = map;
    }

    public void YFl(JSONObject jSONObject) {
        this.rkt = jSONObject;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C6244eT c6244eT = this.f67121vc;
        if (c6244eT != null) {
            c6244eT.YFl(webView, str, this.YFl);
        }
        C6461tN c6461tN = this.f67115GA;
        if (c6461tN != null) {
            c6461tN.m58288Sg(webView, str, this.YFl);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Wwa wwa;
        super.onPageStarted(webView, str, bitmap);
        C6244eT c6244eT = this.f67121vc;
        if (c6244eT != null) {
            c6244eT.YFl(webView, str, bitmap, this.YFl);
        }
        C6461tN c6461tN = this.f67115GA;
        if (c6461tN != null) {
            c6461tN.m58289tN(webView, str, this.YFl);
        }
        if (this.YFl && (wwa = this.f67118lG) != null && wwa.mo59311iY() && this.f67118lG.mo59333nc().m59509Sg() >= 2) {
            if (!TextUtils.isEmpty(str) && !str.equals(this.pDU)) {
                if (this.f67114EH.contains(str)) {
                    while (!str.equals(this.f67114EH.peek())) {
                        this.f67114EH.pop();
                    }
                } else {
                    this.f67114EH.push(str);
                }
            }
            this.pDU = str;
        }
        if (!this.qsH || this.NjR) {
            return;
        }
        this.NjR = true;
        C6833tN.YFl(this.AlY).YFl(true).m59761Sg(webView.getSettings().getBuiltInZoomControls()).YFl(webView);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i3, String str, String str2) {
        super.onReceivedError(webView, i3, str, str2);
        if (Build.VERSION.SDK_INT < 23 && this.f67121vc != null) {
            this.f67121vc.YFl(webView, i3, str, str2, AlY(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (Build.VERSION.SDK_INT < 23 || this.f67121vc == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.f67121vc.YFl(webView, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), string, str, webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.f67121vc == null || webResourceResponse == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.f67121vc.YFl(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), string, str, webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.f67121vc != null) {
            int primaryError = 0;
            String strConcat = "SslError: unknown";
            String url = null;
            if (sslError != null) {
                try {
                    primaryError = sslError.getPrimaryError();
                    strConcat = "SslError: ".concat(String.valueOf(sslError));
                    url = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            String str = url;
            this.f67121vc.YFl(webView, primaryError, strConcat, str, AlY(str), true);
        }
    }

    @Override // com.bytedance.sdk.component.NjR.AlY.YFl, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            C6105wN.YFl().m57406Sg();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        C6244eT c6244eT = this.f67121vc;
        if (c6244eT != null) {
            c6244eT.m57886Sg(webView, str, this.YFl);
        }
        C6461tN c6461tN = this.f67115GA;
        if (c6461tN != null) {
            c6461tN.YFl(webView, str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C6244eT c6244eT = this.f67121vc;
        if (c6244eT != null) {
            c6244eT.YFl(str, this.YFl);
        }
        C6461tN c6461tN = this.f67115GA;
        if (c6461tN != null) {
            c6461tN.YFl(webView, str, this.YFl);
        }
        if (YFl(webView, str)) {
            return true;
        }
        try {
            Uri uri = Uri.parse(str);
            String lowerCase = uri.getScheme().toLowerCase();
            if ("bytedance".equals(lowerCase)) {
                com.bytedance.sdk.openadsdk.utils.rkt.YFl(uri, this.f67120tN);
                return true;
            }
            if (m59776tN(str)) {
                return true;
            }
            if (!C6122EH.YFl(str)) {
                if (rkt.DSW(this.f67118lG)) {
                    YFl(lowerCase, str);
                    return true;
                }
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(uri);
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                    this.AlY.startActivity(intent);
                } catch (Throwable unused) {
                }
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        } catch (Throwable unused2) {
            C6706hQ c6706hQ = this.f67120tN;
            if (c6706hQ != null && c6706hQ.AlY()) {
                return true;
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    public boolean m59776tN(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if ("play.google.com".equals(uri.getHost())) {
                if (rkt.DSW(this.f67118lG) && this.rkt == null && this.f67119nc == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.AlY instanceof Activity)) {
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                }
                intent.setData(uri);
                intent.setPackage("com.android.vending");
                this.AlY.startActivity(intent);
                m59774Sg();
                this.rkt = null;
                this.f67119nc = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
