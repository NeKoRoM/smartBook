package p000a;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: a.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C0205u extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0215v f1071a;

    public C0205u(C0215v c0215v) {
        this.f1071a = c0215v;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        C0186s0 c0186s0 = (C0186s0) this.f1071a.m148Z();
        String string = (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString();
        String str = (String) c0186s0.f1001i.getValue();
        if (str != null) {
            return StringsKt.m158007W(String.valueOf(string), str, false, 2, null);
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        String str2 = (String) ((C0186s0) this.f1071a.m148Z()).f1001i.getValue();
        if (str2 != null) {
            return StringsKt.m158007W(String.valueOf(str), str2, false, 2, null);
        }
        return false;
    }
}
