package com.iab.omid.library.applovin.utils;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.webkit.WebViewCompat;
import java.util.Set;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.utils.i */
/* JADX INFO: loaded from: classes10.dex */
public class C12657i {
    /* JADX INFO: renamed from: a */
    public void m89388a(@NonNull WebView webView, @NonNull String str) {
        WebViewCompat.m41467i(webView, str);
    }

    /* JADX INFO: renamed from: a */
    public void m89389a(@NonNull WebView webView, @NonNull String str, @NonNull Set<String> set, @NonNull WebViewCompat.WebMessageListener webMessageListener) {
        WebViewCompat.m41459a(webView, str, set, webMessageListener);
    }
}
