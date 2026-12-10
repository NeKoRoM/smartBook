package sberid.sdk.auth.network.webview;

import android.net.Uri;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.util.Log;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sberid.sdk.auth.utils.UriUtilsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001,B¨\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012O\u0010\u000e\u001aK\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0004\u0012!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\r0\u000f\u0012!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R]\u0010\u000e\u001aK\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R/\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\r0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R/\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\r0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006-"}, m150671d2 = {"Lsberid/sdk/auth/network/webview/SberIDWebViewClient;", "Landroid/webkit/WebViewClient;", "Ljavax/net/ssl/X509TrustManager;", "trustManager", "Lkotlin/Function3;", "Landroid/webkit/WebView;", "Lkotlin/ParameterName;", "name", "webView", "", "host", "", "isBackNavigation", "", "updateHost", "Lkotlin/Function1;", "Landroid/net/Uri;", "uri", "runDeepLink", "runCustomTabs", "<init>", "(Ljavax/net/ssl/X509TrustManager;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/webkit/SslErrorHandler;", "handler", "Landroid/net/http/SslError;", "error", "onReceivedSslError", "(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V", "url", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/WebResourceRequest;", "request", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "a", "Ljavax/net/ssl/X509TrustManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function3;", "c", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class SberIDWebViewClient extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final X509TrustManager trustManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function3 updateHost;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 runDeepLink;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function1 runCustomTabs;

    public SberIDWebViewClient(X509TrustManager x509TrustManager, Function3 updateHost, Function1 runDeepLink, Function1 runCustomTabs) {
        Intrinsics.m151744j(updateHost, "updateHost");
        Intrinsics.m151744j(runDeepLink, "runDeepLink");
        Intrinsics.m151744j(runCustomTabs, "runCustomTabs");
        this.trustManager = x509TrustManager;
        this.updateHost = updateHost;
        this.runDeepLink = runDeepLink;
        this.runCustomTabs = runCustomTabs;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        if (url == null || !URLUtil.isNetworkUrl(url)) {
            return;
        }
        super.onPageFinished(view, url);
        if (!StringsKt.m158007W(url, "https://docs.google.com/gview?embedded=true&url=", false, 2, null)) {
            this.updateHost.invoke(view, UriUtilsKt.m167420a(url), Boolean.FALSE);
            return;
        }
        Function3 function3 = this.updateHost;
        String queryParameter = Uri.parse(url).getQueryParameter("url");
        function3.invoke(view, queryParameter != null ? UriUtilsKt.m167420a(queryParameter) : null, Boolean.TRUE);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        SslCertificate certificate;
        X509Certificate x509Certificate;
        if (error != null) {
            try {
                certificate = error.getCertificate();
            } catch (Exception e3) {
                if (handler != null) {
                    handler.cancel();
                }
                Uri uri = Uri.parse(error != null ? error.getUrl() : null);
                Intrinsics.m151743i(uri, "Uri.parse(error?.url)");
                if (UriUtilsKt.m167421b(uri)) {
                    Function1 function1 = this.runCustomTabs;
                    Uri uri2 = Uri.parse(error != null ? error.getUrl() : null);
                    Intrinsics.m151743i(uri2, "Uri.parse(error?.url)");
                    function1.invoke(uri2);
                }
                Log.e("WevViewClient", "onReceivedSslError: " + e3.getMessage());
                return;
            }
        } else {
            certificate = null;
        }
        byte[] byteArray = SslCertificate.saveState(certificate).getByteArray("x509-certificate");
        if (byteArray != null) {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            Intrinsics.m151743i(certificateFactory, "CertificateFactory.getInstance(\"X.509\")");
            Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(new ByteArrayInputStream(byteArray));
            Intrinsics.m151743i(certificateGenerateCertificate, "certFactory.generateCert…eArrayInputStream(bytes))");
            if (certificateGenerateCertificate == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
            x509Certificate = (X509Certificate) certificateGenerateCertificate;
        } else {
            x509Certificate = null;
        }
        X509Certificate[] x509CertificateArr = {x509Certificate};
        X509TrustManager x509TrustManager = this.trustManager;
        Intrinsics.m151741g(x509TrustManager);
        x509TrustManager.checkServerTrusted(x509CertificateArr, "ECDH_RSA");
        if (handler != null) {
            handler.proceed();
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(request, "request");
        String url = request.getUrl().toString();
        Intrinsics.m151743i(url, "url");
        if (StringsKt.m158007W(url, ".pdf", false, 2, null) && !StringsKt.m158007W(url, "https://docs.google.com/gview?embedded=true&url=", false, 2, null)) {
            Function1 function1 = this.runCustomTabs;
            Uri url2 = request.getUrl();
            Intrinsics.m151743i(url2, "request.url");
            function1.invoke(url2);
            return true;
        }
        if (!URLUtil.isNetworkUrl(url)) {
            Function1 function2 = this.runDeepLink;
            Uri url3 = request.getUrl();
            Intrinsics.m151743i(url3, "request.url");
            function2.invoke(url3);
            return true;
        }
        Uri url4 = request.getUrl();
        Intrinsics.m151743i(url4, "request.url");
        if (UriUtilsKt.m167421b(url4)) {
            return false;
        }
        Function1 function3 = this.runCustomTabs;
        Uri url5 = request.getUrl();
        Intrinsics.m151743i(url5, "request.url");
        function3.invoke(url5);
        return true;
    }
}
