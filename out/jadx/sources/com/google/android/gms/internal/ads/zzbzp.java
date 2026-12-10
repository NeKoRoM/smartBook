package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzbzp implements Runnable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzcao zzb;

    zzbzp(zzbzq zzbzqVar, Context context, zzcao zzcaoVar) {
        this.zza = context;
        this.zzb = zzcaoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.zzc(AdvertisingIdClient.getAdvertisingIdInfo(this.zza));
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e3) {
            this.zzb.zzd(e3);
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception while getting advertising Id info", e3);
        }
    }
}
