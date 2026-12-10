package com.json.sdk.controller;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.json.C13400dj;
import com.json.C13581i8;
import com.json.C13582i9;
import com.json.C13950qi;
import com.json.C14170v8;
import com.json.C14191vt;
import com.json.C14299yq;
import com.json.InterfaceC13535h;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.Logger;
import com.json.sdk.utils.SDKUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public class OpenUrlActivity extends Activity {

    /* JADX INFO: renamed from: j */
    private static final String f103017j = "OpenUrlActivity";

    /* JADX INFO: renamed from: k */
    private static final int f103018k = SDKUtils.generateViewId();

    /* JADX INFO: renamed from: l */
    private static final int f103019l = SDKUtils.generateViewId();

    /* JADX INFO: renamed from: b */
    private C14057v f103021b;

    /* JADX INFO: renamed from: c */
    private ProgressBar f103022c;

    /* JADX INFO: renamed from: d */
    boolean f103023d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f103024e;

    /* JADX INFO: renamed from: f */
    private String f103025f;

    /* JADX INFO: renamed from: a */
    private WebView f103020a = null;

    /* JADX INFO: renamed from: g */
    private final Handler f103026g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h */
    private boolean f103027h = false;

    /* JADX INFO: renamed from: i */
    private final Runnable f103028i = new RunnableC14026b();

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.OpenUrlActivity$a */
    /* JADX INFO: loaded from: classes3.dex */
    class ViewOnSystemUiVisibilityChangeListenerC14025a implements View.OnSystemUiVisibilityChangeListener {
        ViewOnSystemUiVisibilityChangeListenerC14025a() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i3) {
            if ((i3 & 4098) == 0) {
                OpenUrlActivity.this.f103026g.removeCallbacks(OpenUrlActivity.this.f103028i);
                OpenUrlActivity.this.f103026g.postDelayed(OpenUrlActivity.this.f103028i, 500L);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.OpenUrlActivity$b */
    class RunnableC14026b implements Runnable {
        RunnableC14026b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenUrlActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(OpenUrlActivity.this.f103027h));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.OpenUrlActivity$c */
    /* JADX INFO: loaded from: classes10.dex */
    private class C14027c extends WebViewClient {
        private C14027c() {
        }

        /* synthetic */ C14027c(OpenUrlActivity openUrlActivity, ViewOnSystemUiVisibilityChangeListenerC14025a viewOnSystemUiVisibilityChangeListenerC14025a) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            OpenUrlActivity.this.f103022c.setVisibility(4);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            OpenUrlActivity.this.f103022c.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i3, String str, String str2) {
            super.onReceivedError(webView, i3, str, str2);
            try {
                C13581i8 featureFlagCatchUrlError = FeaturesManager.getInstance().getFeatureFlagCatchUrlError();
                if (featureFlagCatchUrlError.mo94386c()) {
                    if (featureFlagCatchUrlError.m95335e() && OpenUrlActivity.this.f103021b != null) {
                        OpenUrlActivity.this.f103021b.m98177d(str, str2);
                    }
                    if (featureFlagCatchUrlError.m95334d()) {
                        OpenUrlActivity.this.finish();
                    }
                }
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.m98224e(OpenUrlActivity.f103017j, "Chromium process crashed - detail.didCrash():" + renderProcessGoneDetail.didCrash());
            OpenUrlActivity.this.finish();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!new C14299yq(str, C13400dj.m94288e().m94296d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().mo94386c()).m99087a()) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            try {
                C14191vt.m98733a(OpenUrlActivity.this, str);
                OpenUrlActivity.this.f103021b.m98194z();
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                StringBuilder sb = new StringBuilder();
                sb.append(e3 instanceof ActivityNotFoundException ? C14170v8.c.f104040x : C14170v8.c.f104041y);
                if (OpenUrlActivity.this.f103021b != null) {
                    OpenUrlActivity.this.f103021b.m98177d(sb.toString(), str);
                }
            }
            OpenUrlActivity.this.finish();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.OpenUrlActivity$d */
    /* JADX INFO: loaded from: classes3.dex */
    static class C14028d {

        /* JADX INFO: renamed from: a */
        static final String f103032a = "is_store";

        /* JADX INFO: renamed from: b */
        static final String f103033b = "external_url";

        /* JADX INFO: renamed from: c */
        static final String f103034c = "secondary_web_view";

        /* JADX INFO: renamed from: d */
        static final String f103035d = "immersive";

        /* JADX INFO: renamed from: e */
        static final String f103036e = "no activity to handle url";

        /* JADX INFO: renamed from: f */
        static final String f103037f = "activity failed to open with unspecified reason";

        private C14028d() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.OpenUrlActivity$e */
    /* JADX INFO: loaded from: classes3.dex */
    public static class C14029e {

        /* JADX INFO: renamed from: a */
        private final InterfaceC13535h f103038a;

        /* JADX INFO: renamed from: b */
        private int f103039b;

        /* JADX INFO: renamed from: c */
        private String f103040c;

        /* JADX INFO: renamed from: d */
        private boolean f103041d = false;

        /* JADX INFO: renamed from: e */
        private boolean f103042e = false;

        /* JADX INFO: renamed from: f */
        private boolean f103043f = false;

        public C14029e(InterfaceC13535h interfaceC13535h) {
            this.f103038a = interfaceC13535h;
        }

        /* JADX INFO: renamed from: a */
        public Intent m97878a(Context context) {
            Intent intentMo94956a = this.f103038a.mo94956a(context);
            intentMo94956a.putExtra("external_url", this.f103040c);
            intentMo94956a.putExtra("secondary_web_view", this.f103041d);
            intentMo94956a.putExtra("is_store", this.f103042e);
            intentMo94956a.putExtra(C14170v8.h.f104204v, this.f103043f);
            if (!(context instanceof Activity)) {
                intentMo94956a.setFlags(this.f103039b);
            }
            return intentMo94956a;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        C14029e m97879a(int i3) {
            this.f103039b = i3;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public C14029e m97880a(String str) {
            this.f103040c = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        C14029e m97881a(boolean z2) {
            this.f103043f = z2;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public C14029e m97882b(boolean z2) {
            this.f103041d = z2;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public C14029e m97883c(boolean z2) {
            this.f103042e = z2;
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m97867a() {
        if (this.f103022c == null) {
            ProgressBar progressBar = new ProgressBar(new ContextThemeWrapper(this, R.style.Theme.Holo.Light.Dialog));
            this.f103022c = progressBar;
            progressBar.setId(f103019l);
        }
        if (findViewById(f103019l) == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.f103022c.setLayoutParams(layoutParams);
            this.f103022c.setVisibility(4);
            this.f103024e.addView(this.f103022c);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: b */
    private void m97869b() {
        if (this.f103020a == null) {
            WebView webView = new WebView(getApplicationContext());
            this.f103020a = webView;
            webView.setId(f103018k);
            this.f103020a.getSettings().setJavaScriptEnabled(true);
            this.f103020a.setWebViewClient(new C14027c(this, null));
            loadUrl(this.f103025f);
        }
        if (findViewById(f103018k) == null) {
            this.f103024e.addView(this.f103020a, new RelativeLayout.LayoutParams(-1, -1));
        }
        m97867a();
        C14057v c14057v = this.f103021b;
        if (c14057v != null) {
            c14057v.m98169a(true, C14170v8.h.f104161Y);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m97871c() {
        WebView webView = this.f103020a;
        if (webView != null) {
            webView.destroy();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m97873d() {
        getWindow().addFlags(16);
    }

    /* JADX INFO: renamed from: e */
    private void m97874e() {
        requestWindowFeature(1);
    }

    /* JADX INFO: renamed from: f */
    private void m97876f() {
        getWindow().setFlags(1024, 1024);
    }

    /* JADX INFO: renamed from: g */
    private void m97877g() {
        ViewGroup viewGroup;
        C14057v c14057v = this.f103021b;
        if (c14057v != null) {
            c14057v.m98169a(false, C14170v8.h.f104161Y);
            if (this.f103024e == null || (viewGroup = (ViewGroup) this.f103020a.getParent()) == null) {
                return;
            }
            if (viewGroup.findViewById(f103018k) != null) {
                viewGroup.removeView(this.f103020a);
            }
            if (viewGroup.findViewById(f103019l) != null) {
                viewGroup.removeView(this.f103022c);
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        C14057v c14057v;
        if (this.f103023d && (c14057v = this.f103021b) != null) {
            c14057v.m98175c(C14170v8.h.f104180j);
        }
        super.finish();
    }

    public void loadUrl(String str) {
        this.f103020a.stopLoading();
        this.f103020a.clearHistory();
        try {
            this.f103020a.loadUrl(str);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            Logger.m98224e(f103017j, "OpenUrlActivity:: loadUrl: " + th.toString());
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f103020a.canGoBack()) {
            this.f103020a.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.m98226i(f103017j, "onCreate()");
        try {
            this.f103021b = (C14057v) C13950qi.m97601a((Context) this).mo97616a().m97966j();
            m97874e();
            m97876f();
            Bundle extras = getIntent().getExtras();
            this.f103025f = extras.getString("external_url");
            this.f103023d = extras.getBoolean("secondary_web_view");
            boolean booleanExtra = getIntent().getBooleanExtra(C14170v8.h.f104204v, false);
            this.f103027h = booleanExtra;
            if (booleanExtra) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC14025a());
                runOnUiThread(this.f103028i);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f103024e = relativeLayout;
            setContentView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m97871c();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (this.f103027h && (i3 == 25 || i3 == 24)) {
            this.f103026g.postDelayed(this.f103028i, 500L);
        }
        return super.onKeyDown(i3, keyEvent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        m97877g();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        m97869b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (this.f103027h && z2) {
            runOnUiThread(this.f103028i);
        }
    }
}
