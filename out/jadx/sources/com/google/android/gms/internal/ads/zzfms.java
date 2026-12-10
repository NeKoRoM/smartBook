package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes11.dex */
public final class zzfms extends zzfmo {
    public zzfms(ClientApi clientApi, Context context, int i3, zzbpg zzbpgVar, com.google.android.gms.ads.internal.client.zzft zzftVar, com.google.android.gms.ads.internal.client.zzcf zzcfVar, ScheduledExecutorService scheduledExecutorService, zzflx zzflxVar, Clock clock) {
        super(clientApi, context, i3, zzbpgVar, zzftVar, zzcfVar, scheduledExecutorService, zzflxVar, clock);
    }

    @Override // com.google.android.gms.internal.ads.zzfmo
    protected final ListenableFuture zza() {
        ClientApi clientApi = this.zza;
        zzgfa zzgfaVarZze = zzgfa.zze();
        zzbxc zzbxcVarZzp = clientApi.zzp(ObjectWrapper.wrap(this.zzb), this.zze.zza, this.zzd, this.zzc);
        zzfmr zzfmrVar = new zzfmr(this, zzgfaVarZze, zzbxcVarZzp);
        if (zzbxcVarZzp != null) {
            try {
                zzbxcVarZzp.zzf(this.zze.zzc, zzfmrVar);
            } catch (RemoteException unused) {
                com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to load rewarded ad.");
                zzgfaVarZze.zzd(new zzflt(1, "remote exception"));
            }
        } else {
            zzgfaVarZze.zzd(new zzflt(1, "Failed to create a rewarded ad."));
        }
        return zzgfaVarZze;
    }
}
