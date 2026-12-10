package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.webview.ProgressBar;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.mbridge.msdk.mbsignalcommon.base.C16592b;
import com.unity3d.services.core.network.model.HttpRequest;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class CommonWebView extends LinearLayout {
    public static int DEFAULT_JUMP_TIMEOUT = 10000;

    /* JADX INFO: renamed from: a */
    protected ToolBar f124059a;

    /* JADX INFO: renamed from: b */
    protected ToolBar f124060b;

    /* JADX INFO: renamed from: c */
    protected ProgressBar f124061c;

    /* JADX INFO: renamed from: d */
    protected BaseWebView f124062d;

    /* JADX INFO: renamed from: e */
    private int f124063e;

    /* JADX INFO: renamed from: f */
    private int f124064f;

    /* JADX INFO: renamed from: g */
    private RelativeLayout f124065g;

    /* JADX INFO: renamed from: h */
    private View.OnClickListener f124066h;

    /* JADX INFO: renamed from: i */
    private C16614b f124067i;

    /* JADX INFO: renamed from: j */
    private C16613a f124068j;

    /* JADX INFO: renamed from: k */
    private View.OnClickListener f124069k;

    /* JADX INFO: renamed from: l */
    private View.OnClickListener f124070l;

    /* JADX INFO: renamed from: m */
    private View.OnClickListener f124071m;

    /* JADX INFO: renamed from: n */
    private View.OnClickListener f124072n;

    /* JADX INFO: renamed from: o */
    private Handler f124073o;

    /* JADX INFO: renamed from: p */
    private int f124074p;

    /* JADX INFO: renamed from: q */
    private WebViewClient f124075q;

    /* JADX INFO: renamed from: r */
    private String f124076r;

    /* JADX INFO: renamed from: s */
    private InterfaceC16610b f124077s;

    /* JADX INFO: renamed from: t */
    private boolean f124078t;

    /* JADX INFO: renamed from: u */
    private final Runnable f124079u;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView$a */
    /* JADX INFO: loaded from: classes10.dex */
    public interface InterfaceC16609a {
        /* JADX INFO: renamed from: a */
        void mo113497a();
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView$b */
    /* JADX INFO: loaded from: classes4.dex */
    public interface InterfaceC16610b {
        /* JADX INFO: renamed from: a */
        void mo113475a(String str);
    }

    public CommonWebView(Context context) {
        super(context);
        this.f124079u = new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.1
            @Override // java.lang.Runnable
            public final void run() {
                C16489af.m112967b("CommonWebView", "webview js!！超时上限：" + CommonWebView.this.f124074p + "ms");
                if (CommonWebView.this.f124077s != null) {
                    CommonWebView.this.f124078t = false;
                    CommonWebView.this.f124077s.mo113475a(CommonWebView.this.f124076r);
                }
            }
        };
        init();
    }

    public CommonWebView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f124079u = new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.1
            @Override // java.lang.Runnable
            public final void run() {
                C16489af.m112967b("CommonWebView", "webview js!！超时上限：" + CommonWebView.this.f124074p + "ms");
                if (CommonWebView.this.f124077s != null) {
                    CommonWebView.this.f124078t = false;
                    CommonWebView.this.f124077s.mo113475a(CommonWebView.this.f124076r);
                }
            }
        };
        init();
    }

    public CommonWebView(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f124079u = new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.1
            @Override // java.lang.Runnable
            public final void run() {
                C16489af.m112967b("CommonWebView", "webview js!！超时上限：" + CommonWebView.this.f124074p + "ms");
                if (CommonWebView.this.f124077s != null) {
                    CommonWebView.this.f124078t = false;
                    CommonWebView.this.f124077s.mo113475a(CommonWebView.this.f124076r);
                }
            }
        };
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113482a() {
        this.f124073o.postDelayed(this.f124079u, this.f124074p);
    }

    /* JADX INFO: renamed from: a */
    private void m113483a(ArrayList<ToolBar.C16612b> arrayList, boolean z2) {
        if (this.f124059a != null) {
            return;
        }
        ToolBar.C16611a c16611a = new ToolBar.C16611a();
        c16611a.f124090a = 40;
        ToolBar.C16611a.f124088b = 80;
        ToolBar toolBar = new ToolBar(getContext(), c16611a, arrayList);
        this.f124059a = toolBar;
        toolBar.setBackgroundColor(Color.argb(153, 255, 255, 255));
        if (!z2) {
            this.f124059a.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f124063e));
            addView(this.f124059a, 0);
        } else {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f124063e);
            layoutParams.addRule(10);
            this.f124059a.setLayoutParams(layoutParams);
            this.f124065g.addView(this.f124059a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m113484a(WebView webView, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri uri = Uri.parse(str);
            if (!uri.getScheme().equals("http") && !uri.getScheme().equals(HttpRequest.DEFAULT_SCHEME)) {
                if (uri.getScheme().equals("intent")) {
                    Intent uri2 = Intent.parseUri(str, 1);
                    try {
                        String str2 = uri2.getPackage();
                        if (!TextUtils.isEmpty(str2) && getContext().getPackageManager().getLaunchIntentForPackage(str2) != null) {
                            uri2.setComponent(null);
                            uri2.setSelector(null);
                            uri2.setFlags(DriveFile.MODE_READ_ONLY);
                            getContext().startActivity(uri2);
                            return true;
                        }
                        try {
                            String stringExtra = uri2.getStringExtra("browser_fallback_url");
                            if (!TextUtils.isEmpty(stringExtra)) {
                                Uri uri3 = Uri.parse(str);
                                if (!uri3.getScheme().equals("http") && !uri3.getScheme().equals(HttpRequest.DEFAULT_SCHEME)) {
                                    str = stringExtra;
                                }
                                webView.loadUrl(stringExtra);
                                return false;
                            }
                        } catch (Throwable th) {
                            C16489af.m112967b("CommonWebView", th.getMessage());
                        }
                    } catch (Throwable th2) {
                        C16489af.m112967b("CommonWebView", th2.getMessage());
                    }
                    C16489af.m112967b("CommonWebView", th.getMessage());
                    return false;
                }
                if (C16191c.m111610e(getContext(), str)) {
                    C16489af.m112967b("CommonWebView", "openDeepLink");
                    return true;
                }
                if (!TextUtils.isEmpty(str)) {
                    return !(str.startsWith("http") || str.startsWith(HttpRequest.DEFAULT_SCHEME));
                }
            }
            return false;
        } catch (Throwable th3) {
            C16489af.m112967b("CommonWebView", th3.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ void m113496k(CommonWebView commonWebView) {
        commonWebView.f124073o.removeCallbacks(commonWebView.f124079u);
    }

    public void addWebChromeClient(WebChromeClient webChromeClient) {
        this.f124068j.m113502a(webChromeClient);
    }

    public void addWebViewClient(WebViewClient webViewClient) {
        this.f124067i.m113504a(webViewClient);
    }

    public View findToolBarButton(String str) {
        ToolBar toolBar;
        ToolBar toolBar2 = this.f124059a;
        View item = toolBar2 != null ? toolBar2.getItem(str) : null;
        return (item != null || (toolBar = this.f124060b) == null) ? item : toolBar.getItem(str);
    }

    public String getUrl() {
        BaseWebView baseWebView = this.f124062d;
        return baseWebView == null ? "" : baseWebView.getUrl();
    }

    public WebView getWebView() {
        return this.f124062d;
    }

    public void hideCustomizedToolBar() {
        ToolBar toolBar = this.f124059a;
        if (toolBar != null) {
            toolBar.setVisibility(8);
        }
    }

    public void hideDefaultToolBar() {
        ToolBar toolBar = this.f124060b;
        if (toolBar != null) {
            toolBar.setVisibility(8);
        }
    }

    public void hideToolBarButton(String str) {
        View viewFindToolBarButton = findToolBarButton(str);
        if (viewFindToolBarButton != null) {
            viewFindToolBarButton.setVisibility(8);
        }
    }

    public void hideToolBarTitle() {
        this.f124059a.hideTitle();
    }

    public void init() {
        setOrientation(1);
        setGravity(17);
        this.f124065g = new RelativeLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        addView(this.f124065g, layoutParams);
        this.f124063e = C16494ak.m113019a(getContext(), 40.0f);
        this.f124064f = C16494ak.m113019a(getContext(), 40.0f);
        this.f124067i = new C16614b();
        this.f124068j = new C16613a();
        initWebview();
    }

    public void initWebview() {
        try {
            if (this.f124062d == null) {
                this.f124062d = new BaseWebView(getContext());
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            this.f124062d.setLayoutParams(layoutParams);
            BaseWebView baseWebView = this.f124062d;
            C16592b c16592b = baseWebView.mWebViewClient;
            baseWebView.setWebViewClient(this.f124067i);
            this.f124062d.setWebChromeClient(this.f124068j);
            addWebViewClient(c16592b);
        } catch (Throwable th) {
            C16489af.m112968b("CommonWebView", "webview is error", th);
        }
        this.f124065g.addView(this.f124062d);
    }

    public void loadUrl(String str) {
        this.f124062d.loadUrl(str);
        if (this.f124075q != null) {
            m113482a();
        }
    }

    public void onBackwardClicked(View.OnClickListener onClickListener) {
        this.f124069k = onClickListener;
    }

    public void onForwardClicked(View.OnClickListener onClickListener) {
        this.f124070l = onClickListener;
    }

    public void onOpenByBrowserClicked(View.OnClickListener onClickListener) {
        this.f124072n = onClickListener;
    }

    public void onRefreshClicked(View.OnClickListener onClickListener) {
        this.f124071m = onClickListener;
    }

    public void removeWebChromeClient(WebChromeClient webChromeClient) {
        this.f124068j.m113503b(webChromeClient);
    }

    public void removeWebViewClient(WebViewClient webViewClient) {
        this.f124067i.m113505b(webViewClient);
    }

    public void setCustomizedToolBarFloating() {
        ((ViewGroup) this.f124059a.getParent()).removeView(this.f124059a);
        this.f124065g.addView(this.f124059a);
    }

    public void setCustomizedToolBarUnfloating() {
        ((ViewGroup) this.f124059a.getParent()).removeView(this.f124059a);
        addView(this.f124059a, 0);
    }

    public void setExitsClickListener(View.OnClickListener onClickListener) {
        this.f124066h = onClickListener;
    }

    public void setPageLoadTimtout(int i3) {
        this.f124074p = i3;
        if (this.f124073o == null) {
            this.f124073o = new Handler(Looper.getMainLooper());
        }
        if (this.f124075q == null) {
            WebViewClient webViewClient = new WebViewClient() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.7
                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                    CommonWebView.this.f124078t = false;
                    CommonWebView.m113496k(CommonWebView.this);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    CommonWebView.this.f124076r = str;
                    if (CommonWebView.this.f124078t) {
                        return;
                    }
                    CommonWebView.this.f124078t = true;
                    CommonWebView.this.m113482a();
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, int i4, String str, String str2) {
                    CommonWebView.this.f124078t = false;
                    CommonWebView.m113496k(CommonWebView.this);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    CommonWebView.this.f124076r = str;
                    if (CommonWebView.this.f124078t) {
                        CommonWebView.m113496k(CommonWebView.this);
                    }
                    CommonWebView.this.f124078t = true;
                    CommonWebView.this.m113482a();
                    return false;
                }
            };
            this.f124075q = webViewClient;
            addWebViewClient(webViewClient);
        }
    }

    public void setPageLoadTimtoutListener(InterfaceC16610b interfaceC16610b) {
        this.f124077s = interfaceC16610b;
    }

    public void setToolBarTitle(String str) {
        this.f124059a.setTitle(str);
    }

    public void setToolBarTitle(String str, int i3) {
        this.f124059a.setTitle(str, i3);
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        addWebChromeClient(webChromeClient);
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        addWebViewClient(webViewClient);
    }

    public void showCustomizedToolBar() {
        ToolBar toolBar = this.f124059a;
        if (toolBar != null) {
            toolBar.setVisibility(0);
        }
    }

    public void showDefaultToolBar() {
        ToolBar toolBar = this.f124060b;
        if (toolBar != null) {
            toolBar.setVisibility(0);
        }
    }

    public void showToolBarButton(String str) {
        View viewFindToolBarButton = findToolBarButton(str);
        if (viewFindToolBarButton != null) {
            viewFindToolBarButton.setVisibility(0);
        }
    }

    public void showToolBarTitle() {
        this.f124059a.showTitle();
    }

    public void useCustomizedToolBar(ArrayList<ToolBar.C16612b> arrayList) {
        m113483a(arrayList, false);
    }

    public void useCustomizedToolBar(ArrayList<ToolBar.C16612b> arrayList, boolean z2) {
        m113483a(arrayList, z2);
    }

    public void useDeeplink() {
        addWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.6
            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (C16493aj.a.m113014b(str)) {
                    C16493aj.a.m113011a(CommonWebView.this.getContext(), str, null);
                }
                return CommonWebView.this.m113484a(webView, str);
            }
        });
    }

    public void useDefaultToolBar() {
        if (this.f124060b != null) {
            return;
        }
        this.f124060b = new ToolBar(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.f124064f);
        layoutParams.bottomMargin = 0;
        this.f124060b.setLayoutParams(layoutParams);
        this.f124060b.setBackgroundColor(-1);
        this.f124060b.setOnItemClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseWebView baseWebView = CommonWebView.this.f124062d;
                if (baseWebView != null) {
                    baseWebView.stopLoading();
                    String str = (String) view.getTag();
                    if (TextUtils.equals(str, ToolBar.BACKWARD)) {
                        CommonWebView.this.f124060b.getItem(ToolBar.FORWARD).setEnabled(true);
                        if (CommonWebView.this.f124062d.canGoBack()) {
                            CommonWebView.this.f124062d.goBack();
                        }
                        CommonWebView.this.f124060b.getItem(ToolBar.BACKWARD).setEnabled(CommonWebView.this.f124062d.canGoBack());
                        if (CommonWebView.this.f124069k != null) {
                            CommonWebView.this.f124069k.onClick(view);
                            return;
                        }
                        return;
                    }
                    if (TextUtils.equals(str, ToolBar.FORWARD)) {
                        CommonWebView.this.f124060b.getItem(ToolBar.BACKWARD).setEnabled(true);
                        if (CommonWebView.this.f124062d.canGoForward()) {
                            CommonWebView.this.f124062d.goForward();
                        }
                        CommonWebView.this.f124060b.getItem(ToolBar.FORWARD).setEnabled(CommonWebView.this.f124062d.canGoForward());
                        if (CommonWebView.this.f124070l != null) {
                            CommonWebView.this.f124070l.onClick(view);
                            return;
                        }
                        return;
                    }
                    if (TextUtils.equals(str, ToolBar.REFRESH)) {
                        CommonWebView.this.f124060b.getItem(ToolBar.BACKWARD).setEnabled(CommonWebView.this.f124062d.canGoBack());
                        CommonWebView.this.f124060b.getItem(ToolBar.FORWARD).setEnabled(CommonWebView.this.f124062d.canGoForward());
                        CommonWebView.this.f124062d.reload();
                        if (CommonWebView.this.f124071m != null) {
                            CommonWebView.this.f124071m.onClick(view);
                            return;
                        }
                        return;
                    }
                    if (TextUtils.equals(str, ToolBar.EXITS)) {
                        if (CommonWebView.this.f124066h != null) {
                            CommonWebView.this.f124066h.onClick(view);
                        }
                    } else if (TextUtils.equals(str, ToolBar.OPEN_BY_BROWSER)) {
                        if (CommonWebView.this.f124072n != null) {
                            CommonWebView.this.f124072n.onClick(view);
                        }
                        C16191c.m111609d(CommonWebView.this.getContext(), CommonWebView.this.f124062d.getUrl());
                    }
                }
            }
        });
        addWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.5
            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                CommonWebView.this.f124060b.getItem(ToolBar.BACKWARD).setEnabled(true);
                CommonWebView.this.f124060b.getItem(ToolBar.FORWARD).setEnabled(false);
                return false;
            }
        });
        addView(this.f124060b);
    }

    public void useProgressBar() {
        ProgressBar progressBar = new ProgressBar(getContext());
        this.f124061c = progressBar;
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        addWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.2
            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                C16489af.m112969c("CommonWebView", "newProgress! 开始! = " + str);
                CommonWebView.this.f124061c.setVisible(true);
                CommonWebView.this.f124061c.setProgressState(5);
            }
        });
        addWebChromeClient(new WebChromeClient() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.3
            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView, int i3) {
                C16489af.m112969c("CommonWebView", "newProgress! = " + i3);
                if (i3 == 100) {
                    CommonWebView.this.f124061c.setProgressState(7);
                    new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            CommonWebView.this.f124061c.setVisible(false);
                        }
                    }, 200L);
                }
            }
        });
        addView(this.f124061c);
        this.f124061c.initResource(true);
    }
}
