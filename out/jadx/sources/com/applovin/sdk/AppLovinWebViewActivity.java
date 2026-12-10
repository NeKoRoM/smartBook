package com.applovin.sdk;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.C4834pi;
import com.applovin.impl.C5097sj;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class AppLovinWebViewActivity extends Activity {
    public static final String EVENT_DISMISSED_VIA_BACK_BUTTON = "dismissed_via_back_button";
    public static final String INTENT_EXTRA_KEY_IMMERSIVE_MODE_ON = "immersive_mode_on";
    public static final String INTENT_EXTRA_KEY_LOAD_URL = "load_url";
    public static final String INTENT_EXTRA_KEY_SDK_KEY = "sdk_key";
    public static final String URI_PATH_WEBVIEW_EVENT = "webview_event";

    /* JADX INFO: renamed from: a */
    private final AtomicBoolean f61092a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    private String f61093b;

    /* JADX INFO: renamed from: c */
    private WebView f61094c;

    /* JADX INFO: renamed from: d */
    private EventListener f61095d;

    /* JADX INFO: loaded from: classes9.dex */
    public interface EventListener {
        void onReceivedEvent(String str);
    }

    /* JADX INFO: renamed from: com.applovin.sdk.AppLovinWebViewActivity$a */
    /* JADX INFO: loaded from: classes9.dex */
    class C5387a extends C4834pi {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5018j f61096a;

        C5387a(C5018j c5018j) {
            this.f61096a = c5018j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m54611a(C5018j c5018j) {
            if (!((Boolean) c5018j.m52027a(C5097sj.f58764F5)).booleanValue() || !AppLovinWebViewActivity.this.f61092a.compareAndSet(false, true)) {
                AppLovinWebViewActivity.this.finish();
                return;
            }
            AppLovinWebViewActivity.this.m54606a(c5018j);
            if (StringUtils.isValidString(AppLovinWebViewActivity.this.f61093b)) {
                AppLovinWebViewActivity.this.f61094c.loadUrl(AppLovinWebViewActivity.this.f61093b);
            }
        }

        @Override // com.applovin.impl.C4834pi, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (AppLovinWebViewActivity.this.f61094c == webView) {
                AppLovinWebViewActivity.this.f61094c.destroy();
                AppLovinWebViewActivity.this.f61094c = null;
                AppLovinWebViewActivity appLovinWebViewActivity = AppLovinWebViewActivity.this;
                final C5018j c5018j = this.f61096a;
                appLovinWebViewActivity.runOnUiThread(new Runnable() { // from class: com.applovin.sdk.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61116b.m54611a(c5018j);
                    }
                });
            }
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            String path = uri.getPath();
            this.f61096a.m52003I();
            if (C5030n.m52216a()) {
                this.f61096a.m52003I().m52227a("AppLovinWebViewActivity", "Handling url load: " + str);
            }
            if (!"applovin".equalsIgnoreCase(scheme) || !"com.applovin.sdk".equalsIgnoreCase(host) || AppLovinWebViewActivity.this.f61095d == null) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            if (!path.endsWith(AppLovinWebViewActivity.URI_PATH_WEBVIEW_EVENT)) {
                return true;
            }
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            String str2 = queryParameterNames.isEmpty() ? "" : (String) queryParameterNames.toArray()[0];
            if (!StringUtils.isValidString(str2)) {
                this.f61096a.m52003I();
                if (!C5030n.m52216a()) {
                    return true;
                }
                this.f61096a.m52003I().m52230b("AppLovinWebViewActivity", "Failed to parse WebView event parameter");
                return true;
            }
            String queryParameter = uri.getQueryParameter(str2);
            this.f61096a.m52003I();
            if (C5030n.m52216a()) {
                this.f61096a.m52003I().m52227a("AppLovinWebViewActivity", "Parsed WebView event parameter name: " + str2 + " and value: " + queryParameter);
            }
            AppLovinWebViewActivity.this.f61095d.onReceivedEvent(queryParameter);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m54606a(C5018j c5018j) {
        WebView webViewM54247b = AbstractC5325yp.m54247b(this, "WebView Activity");
        this.f61094c = webViewM54247b;
        if (webViewM54247b == null) {
            finish();
            return;
        }
        setContentView(webViewM54247b);
        WebSettings settings = this.f61094c.getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        this.f61094c.setVerticalScrollBarEnabled(true);
        this.f61094c.setHorizontalScrollBarEnabled(true);
        this.f61094c.setScrollBarStyle(33554432);
        this.f61094c.setWebViewClient(new C5387a(c5018j));
    }

    public void loadUrl(String str, EventListener eventListener) {
        this.f61095d = eventListener;
        this.f61093b = str;
        this.f61092a.set(false);
        WebView webView = this.f61094c;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        EventListener eventListener = this.f61095d;
        if (eventListener != null) {
            eventListener.onReceivedEvent(EVENT_DISMISSED_VIA_BACK_BUTTON);
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra(INTENT_EXTRA_KEY_SDK_KEY);
        if (TextUtils.isEmpty(stringExtra)) {
            C5030n.m52223h("AppLovinWebViewActivity", "No SDK key specified");
            finish();
            return;
        }
        m54606a(AppLovinSdk.getInstance(stringExtra, new AppLovinSdkSettings(getApplicationContext()), getApplicationContext()).m54599a());
        if (getIntent().getBooleanExtra(INTENT_EXTRA_KEY_IMMERSIVE_MODE_ON, false)) {
            getWindow().getDecorView().setSystemUiVisibility(5894);
        }
        String stringExtra2 = getIntent().getStringExtra(INTENT_EXTRA_KEY_LOAD_URL);
        if (StringUtils.isValidString(stringExtra2)) {
            this.f61093b = stringExtra2;
        }
        if (StringUtils.isValidString(this.f61093b)) {
            this.f61094c.loadUrl(this.f61093b);
        }
    }
}
