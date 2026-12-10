package androidx.webkit.internal;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes14.dex */
public class WebMessageListenerAdapter implements WebMessageListenerBoundaryInterface {

    /* JADX INFO: renamed from: b */
    private WebViewCompat.WebMessageListener f48365b;

    public WebMessageListenerAdapter(WebViewCompat.WebMessageListener webMessageListener) {
        this.f48365b = webMessageListener;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z2, InvocationHandler invocationHandler2) {
        WebMessageCompat webMessageCompatM41553b = WebMessageAdapter.m41553b((WebMessageBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(WebMessageBoundaryInterface.class, invocationHandler));
        if (webMessageCompatM41553b != null) {
            this.f48365b.onPostMessage(webView, webMessageCompatM41553b, uri, z2, JavaScriptReplyProxyImpl.m41546a(invocationHandler2));
        }
    }
}
