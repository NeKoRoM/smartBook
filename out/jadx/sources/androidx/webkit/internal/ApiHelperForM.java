package androidx.webkit.internal;

import android.net.Uri;
import android.os.Handler;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import androidx.webkit.WebViewCompat;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
public class ApiHelperForM {
    @DoNotInline
    /* JADX INFO: renamed from: a */
    public static void m41478a(@NonNull WebMessagePort webMessagePort) {
        webMessagePort.close();
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: b */
    public static WebMessage m41479b(@NonNull WebMessageCompat webMessageCompat) {
        AbstractC3533f.m41598a();
        return AbstractC3530e.m41595a(webMessageCompat.m41444c(), WebMessagePortImpl.m41555c(webMessageCompat.m41445d()));
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: c */
    public static WebMessagePort[] m41480c(@NonNull WebView webView) {
        return webView.createWebMessageChannel();
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: d */
    public static WebMessageCompat m41481d(@NonNull WebMessage webMessage) {
        return new WebMessageCompat(webMessage.getData(), WebMessagePortImpl.m41559g(webMessage.getPorts()));
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: e */
    public static CharSequence m41482e(@NonNull WebResourceError webResourceError) {
        return webResourceError.getDescription();
    }

    @DoNotInline
    /* JADX INFO: renamed from: f */
    public static int m41483f(@NonNull WebResourceError webResourceError) {
        return webResourceError.getErrorCode();
    }

    @DoNotInline
    /* JADX INFO: renamed from: g */
    public static boolean m41484g(@NonNull WebSettings webSettings) {
        return webSettings.getOffscreenPreRaster();
    }

    @DoNotInline
    /* JADX INFO: renamed from: h */
    public static void m41485h(@NonNull WebMessagePort webMessagePort, @NonNull WebMessage webMessage) {
        webMessagePort.postMessage(webMessage);
    }

    @DoNotInline
    /* JADX INFO: renamed from: i */
    public static void m41486i(@NonNull WebView webView, long j3, @NonNull final WebViewCompat.VisualStateCallback visualStateCallback) {
        webView.postVisualStateCallback(j3, new WebView.VisualStateCallback() { // from class: androidx.webkit.internal.ApiHelperForM.3
            @Override // android.webkit.WebView.VisualStateCallback
            public void onComplete(long j4) {
                visualStateCallback.onComplete(j4);
            }
        });
    }

    @DoNotInline
    /* JADX INFO: renamed from: j */
    public static void m41487j(@NonNull WebView webView, @NonNull WebMessage webMessage, @NonNull Uri uri) {
        webView.postWebMessage(webMessage, uri);
    }

    @DoNotInline
    /* JADX INFO: renamed from: k */
    public static void m41488k(@NonNull WebSettings webSettings, boolean z2) {
        webSettings.setOffscreenPreRaster(z2);
    }

    @DoNotInline
    /* JADX INFO: renamed from: l */
    public static void m41489l(@NonNull WebMessagePort webMessagePort, @NonNull final WebMessagePortCompat.WebMessageCallbackCompat webMessageCallbackCompat) {
        webMessagePort.setWebMessageCallback(new WebMessagePort.WebMessageCallback() { // from class: androidx.webkit.internal.ApiHelperForM.1
            @Override // android.webkit.WebMessagePort.WebMessageCallback
            public void onMessage(WebMessagePort webMessagePort2, WebMessage webMessage) {
                webMessageCallbackCompat.m41449a(new WebMessagePortImpl(webMessagePort2), WebMessagePortImpl.m41556d(webMessage));
            }
        });
    }

    @DoNotInline
    /* JADX INFO: renamed from: m */
    public static void m41490m(@NonNull WebMessagePort webMessagePort, @NonNull final WebMessagePortCompat.WebMessageCallbackCompat webMessageCallbackCompat, @Nullable Handler handler) {
        webMessagePort.setWebMessageCallback(new WebMessagePort.WebMessageCallback() { // from class: androidx.webkit.internal.ApiHelperForM.2
            @Override // android.webkit.WebMessagePort.WebMessageCallback
            public void onMessage(WebMessagePort webMessagePort2, WebMessage webMessage) {
                webMessageCallbackCompat.m41449a(new WebMessagePortImpl(webMessagePort2), WebMessagePortImpl.m41556d(webMessage));
            }
        }, handler);
    }
}
