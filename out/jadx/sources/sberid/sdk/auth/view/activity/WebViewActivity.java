package sberid.sdk.auth.view.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.view.ComponentActivity;
import androidx.view.OnBackPressedCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sberid.sdk.auth.R;
import sberid.sdk.auth.network.tsl.X509TrustManagerProviderKt;
import sberid.sdk.auth.network.webview.SberIDWebViewClient;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0015¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0013\u0010\u0003R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, m150671d2 = {"Lsberid/sdk/auth/view/activity/WebViewActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "Landroid/webkit/WebView;", "webView", "", "host", "", "backNavigation", "", "W", "(Landroid/webkit/WebView;Ljava/lang/String;Z)V", "X", "(Landroid/webkit/WebView;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroidx/appcompat/widget/Toolbar;", "f", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Landroid/view/ViewGroup;", "g", "Landroid/view/ViewGroup;", "rootView", "Landroid/widget/ProgressBar;", "h", "Landroid/widget/ProgressBar;", "progressBar", "i", "Landroid/webkit/WebView;", "j", "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class WebViewActivity extends ComponentActivity {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Toolbar toolbar;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private ViewGroup rootView;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private ProgressBar progressBar;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private WebView webView;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m150671d2 = {"Lsberid/sdk/auth/view/activity/WebViewActivity$Companion;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/net/Uri;Landroid/content/Context;)Landroid/content/Intent;", "", "GOOGLE_DOCS", "Ljava/lang/String;", "PDF_EXTENSION", "URI", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Intent m167454a(Uri uri, Context context) {
            Intrinsics.m151744j(uri, "uri");
            Intrinsics.m151744j(context, "context");
            Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
            intent.putExtra("uri", uri.toString());
            return intent;
        }
    }

    public WebViewActivity() {
        super(R.layout.f194404a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final void m167452W(final WebView webView, String host, final boolean backNavigation) {
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            Intrinsics.m151734B("rootView");
        }
        TransitionManager.beginDelayedTransition(viewGroup);
        ProgressBar progressBar = this.progressBar;
        if (progressBar == null) {
            Intrinsics.m151734B("progressBar");
        }
        progressBar.setVisibility(8);
        Toolbar toolbar = this.toolbar;
        if (toolbar == null) {
            Intrinsics.m151734B("toolbar");
        }
        toolbar.setSubtitle(host);
        Toolbar toolbar2 = this.toolbar;
        if (toolbar2 == null) {
            Intrinsics.m151734B("toolbar");
        }
        toolbar2.setNavigationIcon(backNavigation ? R.drawable.f194398d : R.drawable.f194399e);
        Toolbar toolbar3 = this.toolbar;
        if (toolbar3 == null) {
            Intrinsics.m151734B("toolbar");
        }
        toolbar3.setNavigationOnClickListener(new View.OnClickListener() { // from class: sberid.sdk.auth.view.activity.WebViewActivity$updateToolbar$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (!backNavigation) {
                    this.f194694b.finish();
                    return;
                }
                WebView webView2 = webView;
                if (webView2 != null) {
                    this.f194694b.m167453X(webView2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final void m167453X(WebView webView) {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            finish();
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View viewFindViewById = findViewById(R.id.f194401b);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.root_view)");
        this.rootView = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f194402c);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(R.id.toolbar)");
        Toolbar toolbar = (Toolbar) viewFindViewById2;
        this.toolbar = toolbar;
        if (toolbar == null) {
            Intrinsics.m151734B("toolbar");
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: sberid.sdk.auth.view.activity.WebViewActivity.onCreate.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebViewActivity.this.finish();
            }
        });
        View viewFindViewById3 = findViewById(R.id.f194400a);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(R.id.progress)");
        this.progressBar = (ProgressBar) viewFindViewById3;
        final WebView webView = (WebView) findViewById(R.id.f194403d);
        WebSettings settings = webView.getSettings();
        Intrinsics.m151743i(settings, "settings");
        final boolean z2 = true;
        settings.setJavaScriptEnabled(true);
        WebSettings settings2 = webView.getSettings();
        Intrinsics.m151743i(settings2, "settings");
        settings2.setAllowContentAccess(false);
        WebSettings settings3 = webView.getSettings();
        Intrinsics.m151743i(settings3, "settings");
        settings3.setAllowFileAccess(false);
        WebSettings settings4 = webView.getSettings();
        Intrinsics.m151743i(settings4, "settings");
        settings4.setDomStorageEnabled(true);
        WebSettings settings5 = webView.getSettings();
        Intrinsics.m151743i(settings5, "settings");
        settings5.setCacheMode(2);
        webView.clearHistory();
        webView.clearCache(true);
        webView.clearFormData();
        getOnBackPressedDispatcher().m313i(this, new OnBackPressedCallback(z2) { // from class: sberid.sdk.auth.view.activity.WebViewActivity$onCreate$$inlined$apply$lambda$1
            @Override // androidx.view.OnBackPressedCallback
            /* JADX INFO: renamed from: g */
            public void mo292g() {
                WebViewActivity webViewActivity = this;
                WebView webView2 = webView;
                Intrinsics.m151743i(webView2, "this@apply");
                webViewActivity.m167453X(webView2);
            }
        });
        Resources resources = webView.getResources();
        Intrinsics.m151743i(resources, "resources");
        webView.setWebViewClient(new SberIDWebViewClient(X509TrustManagerProviderKt.m167388f(resources, false), new Function3<WebView, String, Boolean, Unit>() { // from class: sberid.sdk.auth.view.activity.WebViewActivity$onCreate$$inlined$apply$lambda$2
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final void m167455b(WebView webView2, String str, boolean z3) {
                this.f194688g.m167452W(webView2, str, z3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m167455b((WebView) obj, (String) obj2, ((Boolean) obj3).booleanValue());
                return Unit.f175455a;
            }
        }, new Function1<Uri, Unit>() { // from class: sberid.sdk.auth.view.activity.WebViewActivity$onCreate$$inlined$apply$lambda$3
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m167456b(Uri uri) {
                Intrinsics.m151744j(uri, "uri");
                this.f194689g.startActivity(new Intent("android.intent.action.VIEW", uri));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m167456b((Uri) obj);
                return Unit.f175455a;
            }
        }, new WebViewActivity$onCreate$2$4(webView)));
        String stringExtra = getIntent().getStringExtra("uri");
        if (stringExtra != null) {
            webView.loadUrl(stringExtra);
        }
        Unit unit = Unit.f175455a;
        this.webView = webView;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        WebView webView = this.webView;
        if (webView != null) {
            webView.destroy();
        }
    }
}
