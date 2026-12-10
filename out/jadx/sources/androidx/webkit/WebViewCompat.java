package androidx.webkit;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.internal.ApiFeature;
import androidx.webkit.internal.ApiHelperForO;
import androidx.webkit.internal.WebViewFeatureInternal;
import androidx.webkit.internal.WebViewGlueCommunicator;
import androidx.webkit.internal.WebViewProviderAdapter;
import androidx.webkit.internal.WebViewProviderFactory;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class WebViewCompat {

    /* JADX INFO: renamed from: a */
    private static final Uri f48334a = Uri.parse("*");

    /* JADX INFO: renamed from: b */
    private static final Uri f48335b = Uri.parse("");

    /* JADX INFO: loaded from: classes14.dex */
    public interface VisualStateCallback {
        void onComplete(long j3);
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface WebMessageListener {
        void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z2, JavaScriptReplyProxy javaScriptReplyProxy);
    }

    /* JADX INFO: renamed from: a */
    public static void m41459a(WebView webView, String str, Set set, WebMessageListener webMessageListener) {
        if (!WebViewFeatureInternal.f48393U.mo41475c()) {
            throw WebViewFeatureInternal.m41562a();
        }
        m41464f(webView).m41571a(str, (String[]) set.toArray(new String[0]), webMessageListener);
    }

    /* JADX INFO: renamed from: b */
    private static WebViewProviderBoundaryInterface m41460b(WebView webView) {
        return m41462d().createWebView(webView);
    }

    /* JADX INFO: renamed from: c */
    public static PackageInfo m41461c() {
        if (Build.VERSION.SDK_INT >= 26) {
            return ApiHelperForO.m41508a();
        }
        try {
            return m41463e();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static WebViewProviderFactory m41462d() {
        return WebViewGlueCommunicator.m41568d();
    }

    /* JADX INFO: renamed from: e */
    private static PackageInfo m41463e() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    /* JADX INFO: renamed from: f */
    private static WebViewProviderAdapter m41464f(WebView webView) {
        return new WebViewProviderAdapter(m41460b(webView));
    }

    /* JADX INFO: renamed from: g */
    public static WebViewClient m41465g(WebView webView) {
        ApiFeature.C3504O c3504o = WebViewFeatureInternal.f48380H;
        if (c3504o.mo41474b()) {
            return ApiHelperForO.m41511d(webView);
        }
        if (c3504o.mo41475c()) {
            return m41464f(webView).m41572b();
        }
        throw WebViewFeatureInternal.m41562a();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m41466h() {
        if (WebViewFeatureInternal.f48390R.mo41475c()) {
            return m41462d().getStatics().isMultiProcessEnabled();
        }
        throw WebViewFeatureInternal.m41562a();
    }

    /* JADX INFO: renamed from: i */
    public static void m41467i(WebView webView, String str) {
        if (!WebViewFeatureInternal.f48393U.mo41475c()) {
            throw WebViewFeatureInternal.m41562a();
        }
        m41464f(webView).m41573c(str);
    }

    /* JADX INFO: renamed from: j */
    public static void m41468j(WebView webView, boolean z2) {
        if (!WebViewFeatureInternal.f48410f0.mo41475c()) {
            throw WebViewFeatureInternal.m41562a();
        }
        m41464f(webView).m41574d(z2);
    }
}
