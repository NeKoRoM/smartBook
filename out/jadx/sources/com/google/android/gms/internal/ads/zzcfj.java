package com.google.android.gms.internal.ads;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.unity3d.services.core.p349di.ServiceProvider;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class zzcfj extends WebChromeClient {
    private final zzcfk zza;

    public zzcfj(zzcfk zzcfkVar) {
        this.zza = zzcfkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Context zzb(WebView webView) {
        if (!(webView instanceof zzcfk)) {
            return webView.getContext();
        }
        zzcfk zzcfkVar = (zzcfk) webView;
        Activity activityZzi = zzcfkVar.zzi();
        return activityZzi != null ? activityZzi : zzcfkVar.getContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        if (!(webView instanceof zzcfk)) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Tried to close a WebView that wasn't an AdWebView.");
            return;
        }
        com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL = ((zzcfk) webView).zzL();
        if (zzmVarZzL == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Tried to close an AdWebView not associated with an overlay.");
        } else {
            zzmVarZzL.zzb();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String str = "JS: " + consoleMessage.message() + " (" + consoleMessage.sourceId() + StringUtils.PROCESS_POSTFIX_DELIMITER + consoleMessage.lineNumber() + ")";
        if (str.contains("Application Cache")) {
            return super.onConsoleMessage(consoleMessage);
        }
        int i3 = zzcfi.zza[consoleMessage.messageLevel().ordinal()];
        if (i3 == 1) {
            com.google.android.gms.ads.internal.util.client.zzm.zzg(str);
        } else if (i3 == 2) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj(str);
        } else if (i3 == 3 || i3 == 4 || i3 != 5) {
            com.google.android.gms.ads.internal.util.client.zzm.zzi(str);
        } else {
            com.google.android.gms.ads.internal.util.client.zzm.zze(str);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z2, boolean z3, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        WebView webView2 = new WebView(webView.getContext());
        if (this.zza.zzH() != null) {
            webView2.setWebViewClient(this.zza.zzH());
        }
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j3, long j4, long j5, WebStorage.QuotaUpdater quotaUpdater) {
        long j6 = ServiceProvider.HTTP_CACHE_DISK_SIZE - j5;
        if (j6 <= 0) {
            quotaUpdater.updateQuota(j3);
            return;
        }
        if (j3 == 0) {
            if (j4 > j6 || j4 > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                j4 = 0;
            }
        } else if (j4 == 0) {
            j4 = Math.min(j3 + Math.min(PlaybackStateCompat.ACTION_PREPARE_FROM_URI, j6), PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        } else {
            if (j4 <= Math.min(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED - j3, j6)) {
                j3 += j4;
            }
            j4 = j3;
        }
        quotaUpdater.updateQuota(j4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        boolean z2;
        if (callback != null) {
            zzcfk zzcfkVar = this.zza;
            com.google.android.gms.ads.internal.zzv.zzq();
            if (com.google.android.gms.ads.internal.util.zzs.zzA(zzcfkVar.getContext(), "android.permission.ACCESS_FINE_LOCATION")) {
                z2 = true;
            } else {
                zzcfk zzcfkVar2 = this.zza;
                com.google.android.gms.ads.internal.zzv.zzq();
                if (com.google.android.gms.ads.internal.util.zzs.zzA(zzcfkVar2.getContext(), "android.permission.ACCESS_COARSE_LOCATION")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            callback.invoke(str, z2, true);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL = this.zza.zzL();
        if (zzmVarZzL == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not get ad overlay when hiding custom view.");
        } else {
            zzmVarZzL.zzg();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return zza(zzb(webView), "alert", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return zza(zzb(webView), "onBeforeUnload", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return zza(zzb(webView), "confirm", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return zza(zzb(webView), "prompt", str, str2, str3, null, jsPromptResult, true);
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public final void onShowCustomView(View view, int i3, WebChromeClient.CustomViewCallback customViewCallback) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL = this.zza.zzL();
        if (zzmVarZzL == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not get ad overlay when showing custom view.");
            customViewCallback.onCustomViewHidden();
        } else {
            zzmVarZzL.zzC(view, customViewCallback);
            zzmVarZzL.zzA(i3);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, -1, customViewCallback);
    }

    protected final boolean zza(Context context, String str, String str2, String str3, String str4, JsResult jsResult, JsPromptResult jsPromptResult, boolean z2) {
        com.google.android.gms.ads.internal.zzb zzbVarZzd;
        try {
            zzcfk zzcfkVar = this.zza;
            if (zzcfkVar != null && zzcfkVar.zzN() != null && this.zza.zzN().zzd() != null && (zzbVarZzd = this.zza.zzN().zzd()) != null && !zzbVarZzd.zzc()) {
                zzbVarZzd.zzb("window." + str + "('" + str3 + "')");
                return false;
            }
            com.google.android.gms.ads.internal.zzv.zzq();
            AlertDialog.Builder builderZzK = com.google.android.gms.ads.internal.util.zzs.zzK(context);
            builderZzK.setTitle(str2);
            if (z2) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                textView.setText(str3);
                EditText editText = new EditText(context);
                editText.setText(str4);
                linearLayout.addView(textView);
                linearLayout.addView(editText);
                builderZzK.setView(linearLayout).setPositiveButton(R.string.ok, new zzcfh(jsPromptResult, editText)).setNegativeButton(R.string.cancel, new zzcfg(jsPromptResult)).setOnCancelListener(new zzcff(jsPromptResult)).create().show();
            } else {
                builderZzK.setMessage(str3).setPositiveButton(R.string.ok, new zzcfe(jsResult)).setNegativeButton(R.string.cancel, new zzcfd(jsResult)).setOnCancelListener(new zzcfc(jsResult)).create().show();
            }
            return true;
        } catch (WindowManager.BadTokenException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzk("Fail to display Dialog.", e3);
        }
    }
}
