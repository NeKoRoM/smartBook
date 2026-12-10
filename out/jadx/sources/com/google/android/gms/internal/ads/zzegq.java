package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public final class zzegq implements zzefb {
    private final Context zza;
    private final zzdgn zzb;
    private final Executor zzc;
    private final zzfes zzd;

    public zzegq(Context context, Executor executor, zzdgn zzdgnVar, zzfes zzfesVar) {
        this.zza = context;
        this.zzb = zzdgnVar;
        this.zzc = executor;
        this.zzd = zzfesVar;
    }

    @Nullable
    private static String zzd(zzfet zzfetVar) {
        try {
            return zzfetVar.zzv.getString("tab_url");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzefb
    public final ListenableFuture zza(final zzfff zzfffVar, final zzfet zzfetVar) {
        String strZzd = zzd(zzfetVar);
        final Uri uri = strZzd != null ? Uri.parse(strZzd) : null;
        return zzgei.zzn(zzgei.zzh(null), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzego
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzc(uri, zzfffVar, zzfetVar, obj);
            }
        }, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzefb
    public final boolean zzb(zzfff zzfffVar, zzfet zzfetVar) {
        Context context = this.zza;
        return (context instanceof Activity) && zzbdo.zzg(context) && !TextUtils.isEmpty(zzd(zzfetVar));
    }

    final /* synthetic */ ListenableFuture zzc(Uri uri, zzfff zzfffVar, zzfet zzfetVar, Object obj) throws Exception {
        try {
            CustomTabsIntent customTabsIntentM2012a = new CustomTabsIntent.Builder().m2012a();
            customTabsIntentM2012a.f3736a.setData(uri);
            com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc(customTabsIntentM2012a.f3736a, null);
            final zzcao zzcaoVar = new zzcao();
            zzdfk zzdfkVarZze = this.zzb.zze(new zzcsg(zzfffVar, zzfetVar, null), new zzdfn(new zzdgv() { // from class: com.google.android.gms.internal.ads.zzegp
                @Override // com.google.android.gms.internal.ads.zzdgv
                public final void zza(boolean z2, Context context, zzcwz zzcwzVar) {
                    zzcao zzcaoVar2 = zzcaoVar;
                    try {
                        com.google.android.gms.ads.internal.zzv.zzj();
                        com.google.android.gms.ads.internal.overlay.zzn.zza(context, (AdOverlayInfoParcel) zzcaoVar2.get(), true);
                    } catch (Exception unused) {
                    }
                }
            }, null));
            zzcaoVar.zzc(new AdOverlayInfoParcel(zzcVar, null, zzdfkVarZze.zza(), null, new VersionInfoParcel(0, 0, false), null, null));
            this.zzd.zza();
            return zzgei.zzh(zzdfkVarZze.zzg());
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Error in CustomTabsAdRenderer", th);
            throw th;
        }
    }
}
