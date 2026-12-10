package androidx.webkit.internal;

import android.webkit.WebViewClient;
import androidx.webkit.WebViewCompat;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes.dex */
public class WebViewProviderAdapter {

    /* JADX INFO: renamed from: a */
    WebViewProviderBoundaryInterface f48434a;

    public WebViewProviderAdapter(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f48434a = webViewProviderBoundaryInterface;
    }

    /* JADX INFO: renamed from: a */
    public void m41571a(String str, String[] strArr, WebViewCompat.WebMessageListener webMessageListener) {
        this.f48434a.addWebMessageListener(str, strArr, BoundaryInterfaceReflectionUtil.m163604c(new WebMessageListenerAdapter(webMessageListener)));
    }

    /* JADX INFO: renamed from: b */
    public WebViewClient m41572b() {
        return this.f48434a.getWebViewClient();
    }

    /* JADX INFO: renamed from: c */
    public void m41573c(String str) {
        this.f48434a.removeWebMessageListener(str);
    }

    /* JADX INFO: renamed from: d */
    public void m41574d(boolean z2) {
        this.f48434a.setAudioMuted(z2);
    }
}
