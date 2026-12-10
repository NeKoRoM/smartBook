package com.google.android.gms.ads.nonagon.signalgeneration;

import android.graphics.Bitmap;
import android.os.Build;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.google.android.gms.internal.ads.zzbcn;
import com.google.android.gms.internal.ads.zzbkm;
import com.google.android.gms.internal.ads.zzges;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zze extends zzbkm {
    private final WebView zza;
    private final zza zzb;
    private final Executor zzc;

    @Nullable
    private WebViewClient zzd;

    public zze(WebView webView, zza zzaVar, @UiThread zzges zzgesVar) {
        this.zza = webView;
        this.zzb = zzaVar;
        this.zzc = zzgesVar;
    }

    private final void zzc() {
        this.zza.evaluateJavascript(String.format(Locale.getDefault(), (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjr), this.zzb.zza()), null);
    }

    @Override // com.google.android.gms.internal.ads.zzbkm
    @Nullable
    protected final WebViewClient getDelegate() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbkm, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        zzc();
        super.onPageFinished(webView, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbkm, android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        zzc();
        super.onPageStarted(webView, str, bitmap);
    }

    final /* synthetic */ void zza() {
        WebViewClient webViewClientM41465g;
        try {
            com.google.android.gms.ads.internal.zzv.zzq();
            WebView webView = this.zza;
            if (Build.VERSION.SDK_INT < 26) {
                if (WebViewFeature.m41469a("GET_WEB_VIEW_CLIENT")) {
                    try {
                        webViewClientM41465g = WebViewCompat.m41465g(webView);
                    } catch (RuntimeException e3) {
                        com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "AdUtil.getWebViewClient");
                    }
                }
                throw new IllegalStateException("getWebViewClient not supported");
            }
            webViewClientM41465g = webView.getWebViewClient();
            if (webViewClientM41465g == this) {
                return;
            }
            if (webViewClientM41465g != null) {
                this.zzd = webViewClientM41465g;
            }
            this.zza.setWebViewClient(this);
            zzc();
        } catch (IllegalStateException unused) {
        }
    }

    public final void zzb() {
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzc
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza();
            }
        });
    }
}
