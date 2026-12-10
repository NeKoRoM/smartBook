package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.C6706hQ;

/* JADX INFO: loaded from: classes9.dex */
public class rkt {
    public static String YFl(WebView webView, int i3) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i3;
    }

    public static void YFl(Uri uri, C6706hQ c6706hQ) {
        if (c6706hQ == null || !c6706hQ.YFl(uri)) {
            return;
        }
        try {
            c6706hQ.m59175Sg(uri);
        } catch (Exception e3) {
            e3.toString();
        }
    }
}
