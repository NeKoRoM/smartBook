package com.bytedance.sdk.component.utils;

import android.annotation.TargetApi;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.bytedance.sdk.component.utils.eT */
/* JADX INFO: loaded from: classes3.dex */
public class C6129eT {
    private static final YFl YFl = new Sg();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.eT$Sg */
    /* JADX INFO: loaded from: classes12.dex */
    @TargetApi(19)
    private static class Sg extends YFl {
        private Sg() {
            super();
        }

        @Override // com.bytedance.sdk.component.utils.C6129eT.YFl
        public void YFl(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            if (str != null && str.startsWith("javascript:")) {
                try {
                    webView.evaluateJavascript(str, null);
                    return;
                } catch (Throwable th) {
                    boolean z2 = th instanceof IllegalStateException;
                }
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.eT$YFl */
    /* JADX INFO: loaded from: classes12.dex */
    private static class YFl {
        private YFl() {
        }

        public void YFl(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    public static void YFl(WebView webView, String str) {
        YFl.YFl(webView, str);
    }
}
