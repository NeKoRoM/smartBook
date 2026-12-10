package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.C16489af;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class CollapsibleWebView extends CommonWebView {

    /* JADX INFO: renamed from: e */
    private CopyOnWriteArrayList<CommonWebView.InterfaceC16609a> f124048e;

    /* JADX INFO: renamed from: f */
    private CopyOnWriteArrayList<CommonWebView.InterfaceC16609a> f124049f;

    /* JADX INFO: renamed from: g */
    private CopyOnWriteArrayList<InterfaceC16601a> f124050g;

    /* JADX INFO: renamed from: h */
    private String f124051h;

    /* JADX INFO: renamed from: i */
    private String f124052i;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface InterfaceC16601a {
        /* JADX INFO: renamed from: a */
        void mo113476a(View view, String str);

        /* JADX INFO: renamed from: a */
        void mo113477a(View view, Map<String, String> map);

        /* JADX INFO: renamed from: b */
        void mo113478b(View view, String str);

        /* JADX INFO: renamed from: b */
        void mo113479b(View view, Map<String, String> map);
    }

    public CollapsibleWebView(Context context) {
        super(context);
    }

    public CollapsibleWebView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CollapsibleWebView(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m113469a(CollapsibleWebView collapsibleWebView) {
        Iterator<CommonWebView.InterfaceC16609a> it = collapsibleWebView.f124048e.iterator();
        while (it.hasNext()) {
            it.next().mo113497a();
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m113470a(CollapsibleWebView collapsibleWebView, View view, String str) {
        Iterator<InterfaceC16601a> it = collapsibleWebView.f124050g.iterator();
        while (it.hasNext()) {
            it.next().mo113478b(view, str);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m113471a(CollapsibleWebView collapsibleWebView, View view, Map map) {
        Iterator<InterfaceC16601a> it = collapsibleWebView.f124050g.iterator();
        while (it.hasNext()) {
            it.next().mo113477a(view, (Map<String, String>) map);
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m113472b(CollapsibleWebView collapsibleWebView) {
        Iterator<CommonWebView.InterfaceC16609a> it = collapsibleWebView.f124049f.iterator();
        while (it.hasNext()) {
            it.next().mo113497a();
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m113473b(CollapsibleWebView collapsibleWebView, View view, String str) {
        Iterator<InterfaceC16601a> it = collapsibleWebView.f124050g.iterator();
        while (it.hasNext()) {
            it.next().mo113476a(view, str);
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m113474b(CollapsibleWebView collapsibleWebView, View view, Map map) {
        Iterator<InterfaceC16601a> it = collapsibleWebView.f124050g.iterator();
        while (it.hasNext()) {
            it.next().mo113479b(view, (Map<String, String>) map);
        }
    }

    public String getCollapseIconName() {
        return this.f124051h;
    }

    public String getExpandIconName() {
        return this.f124052i;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView
    public void init() {
        super.init();
        this.f124048e = new CopyOnWriteArrayList<>();
        this.f124049f = new CopyOnWriteArrayList<>();
        this.f124050g = new CopyOnWriteArrayList<>();
        this.f124051h = "mbridge_arrow_down_white_blackbg";
        this.f124052i = "mbridge_arrow_up_white";
        useDeeplink();
        initWebViewListener();
        useProgressBar();
        ArrayList<ToolBar.C16612b> arrayList = new ArrayList<>();
        ToolBar.C16612b c16612b = new ToolBar.C16612b("doCollapse");
        c16612b.f124093c = false;
        c16612b.f124092b = "mbridge_arrow_down_white_blackbg";
        c16612b.f124094d = new View.OnClickListener() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollapsibleWebView.this.hideToolBarButton("doCollapse");
                CollapsibleWebView.this.showToolBarButton("doSpand");
                CollapsibleWebView.m113469a(CollapsibleWebView.this);
            }
        };
        arrayList.add(c16612b);
        ToolBar.C16612b c16612b2 = new ToolBar.C16612b("doSpand");
        c16612b2.f124092b = "mbridge_arrow_up_black";
        c16612b2.f124094d = new View.OnClickListener() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollapsibleWebView.this.hideToolBarButton("doSpand");
                CollapsibleWebView.this.showToolBarButton("doCollapse");
                CollapsibleWebView.m113472b(CollapsibleWebView.this);
            }
        };
        arrayList.add(c16612b2);
        useDefaultToolBar();
        useCustomizedToolBar(arrayList, true);
    }

    public void initWebViewListener() {
        setPageLoadTimtoutListener(new CommonWebView.InterfaceC16610b() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.3
            @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.InterfaceC16610b
            /* JADX INFO: renamed from: a */
            public final void mo113475a(String str) {
                CollapsibleWebView collapsibleWebView = CollapsibleWebView.this;
                CollapsibleWebView.m113470a(collapsibleWebView, (View) collapsibleWebView.f124062d, str);
            }
        });
        setPageLoadTimtout(CommonWebView.DEFAULT_JUMP_TIMEOUT);
        addWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.4

            /* JADX INFO: renamed from: a */
            Boolean f124056a = Boolean.FALSE;

            /* JADX INFO: renamed from: b */
            String f124057b = "";

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                if (this.f124056a.booleanValue()) {
                    return;
                }
                CollapsibleWebView.m113473b(CollapsibleWebView.this, webView, str);
                this.f124056a = Boolean.FALSE;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                this.f124057b = str;
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i3, String str, String str2) {
                HashMap map = new HashMap();
                map.put("type", "error");
                map.put("url", str2);
                map.put("description", str);
                if (!this.f124056a.booleanValue() && this.f124057b.equals(str2)) {
                    this.f124056a = Boolean.TRUE;
                    CollapsibleWebView.m113471a(CollapsibleWebView.this, webView, map);
                }
                CollapsibleWebView.m113474b(CollapsibleWebView.this, webView, map);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                HashMap map = new HashMap();
                map.put("type", "http");
                String str = webResourceRequest.getUrl() + "";
                map.put("url", str);
                map.put("statusCode", webResourceResponse.getStatusCode() + "");
                map.put("description", "http error");
                if (!this.f124056a.booleanValue() && (this.f124057b.equals(str) || TextUtils.isEmpty(this.f124057b))) {
                    this.f124056a = Boolean.TRUE;
                    CollapsibleWebView.m113471a(CollapsibleWebView.this, webView, map);
                }
                CollapsibleWebView.m113474b(CollapsibleWebView.this, webView, map);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                HashMap map = new HashMap();
                map.put("type", "ssl");
                map.put("url", sslError.getUrl());
                map.put("description", "ssl error");
                if (!this.f124056a.booleanValue()) {
                    if (this.f124057b.equals(sslError.getUrl() + "")) {
                        this.f124056a = Boolean.TRUE;
                        CollapsibleWebView.m113471a(CollapsibleWebView.this, webView, map);
                    }
                }
                CollapsibleWebView.m113474b(CollapsibleWebView.this, webView, map);
            }

            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                C16489af.m112967b("CollapsibleWebView", "WebView called onRenderProcessGone");
                return true;
            }
        });
    }

    public void setCollapseIconName(String str) {
        this.f124051h = str;
    }

    public void setCollapseListener(CommonWebView.InterfaceC16609a interfaceC16609a) {
        this.f124048e.add(interfaceC16609a);
    }

    public void setCustomizedToolBarMarginWidthPixel(int i3, int i4, int i5, int i6) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f124059a.getLayoutParams();
        layoutParams.setMargins(i3, i4, i5, i6);
        this.f124059a.setLayoutParams(layoutParams);
    }

    public void setExpandIconName(String str) {
        this.f124052i = str;
    }

    public void setExpandListener(CommonWebView.InterfaceC16609a interfaceC16609a) {
        this.f124049f.add(interfaceC16609a);
    }

    public void setPageLoadListener(InterfaceC16601a interfaceC16601a) {
        this.f124050g.add(interfaceC16601a);
    }
}
