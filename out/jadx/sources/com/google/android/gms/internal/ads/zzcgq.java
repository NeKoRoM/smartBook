package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;

/* JADX INFO: loaded from: classes12.dex */
public final class zzcgq {
    private final zzcgr zza;
    private final zzcgp zzb;

    public zzcgq(zzcgr zzcgrVar, zzcgp zzcgpVar) {
        this.zzb = zzcgpVar;
        this.zza = zzcgrVar;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.ads.internal.util.zze.zza("Click string is empty, not proceeding.");
            return "";
        }
        zzavc zzavcVarZzI = ((zzcgx) this.zza).zzI();
        if (zzavcVarZzI == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signal utils is empty, ignoring.");
            return "";
        }
        zzaux zzauxVarZzc = zzavcVarZzI.zzc();
        if (zzauxVarZzc == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signals object is empty, ignoring.");
            return "";
        }
        if (this.zza.getContext() == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Context is null, ignoring.");
            return "";
        }
        zzcgr zzcgrVar = this.zza;
        return zzauxVarZzc.zze(zzcgrVar.getContext(), str, ((zzcgz) zzcgrVar).zzF(), this.zza.zzi());
    }

    @JavascriptInterface
    public String getViewSignals() {
        zzavc zzavcVarZzI = ((zzcgx) this.zza).zzI();
        if (zzavcVarZzI == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signal utils is empty, ignoring.");
            return "";
        }
        zzaux zzauxVarZzc = zzavcVarZzI.zzc();
        if (zzauxVarZzc == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signals object is empty, ignoring.");
            return "";
        }
        if (this.zza.getContext() == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Context is null, ignoring.");
            return "";
        }
        zzcgr zzcgrVar = this.zza;
        return zzauxVarZzc.zzh(zzcgrVar.getContext(), ((zzcgz) zzcgrVar).zzF(), this.zza.zzi());
    }

    @JavascriptInterface
    public void notify(final String str) {
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("URL is empty, ignoring message");
        } else {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcgo
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza(str);
                }
            });
        }
    }

    final /* synthetic */ void zza(String str) {
        Uri uri = Uri.parse(str);
        zzcfs zzcfsVarZzaO = ((zzcgj) this.zzb.zza).zzaO();
        if (zzcfsVarZzaO == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzg("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
        } else {
            zzcfsVarZzaO.zzj(uri);
        }
    }
}
