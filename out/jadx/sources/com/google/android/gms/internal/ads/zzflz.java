package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes11.dex */
public final class zzflz extends zzfmo {
    public zzflz(ClientApi clientApi, Context context, int i3, zzbpg zzbpgVar, com.google.android.gms.ads.internal.client.zzft zzftVar, com.google.android.gms.ads.internal.client.zzcf zzcfVar, ScheduledExecutorService scheduledExecutorService, zzflx zzflxVar, Clock clock) {
        super(clientApi, context, i3, zzbpgVar, zzftVar, zzcfVar, scheduledExecutorService, zzflxVar, clock);
    }

    @Override // com.google.android.gms.internal.ads.zzfmo
    protected final ListenableFuture zza() {
        zzgfa zzgfaVarZze = zzgfa.zze();
        com.google.android.gms.ads.internal.client.zzby zzbyVarZze = this.zza.zze(ObjectWrapper.wrap(this.zzb), new com.google.android.gms.ads.internal.client.zzs(), this.zze.zza, this.zzd, this.zzc);
        if (zzbyVarZze != null) {
            try {
                zzbyVarZze.zzy(this.zze.zzc, new zzfly(this, zzgfaVarZze, zzbyVarZze));
            } catch (RemoteException e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to load interstitial ad.", e3);
                zzgfaVarZze.zzd(new zzflt(1, "remote exception"));
            }
        } else {
            zzgfaVarZze.zzd(new zzflt(1, "Failed to create an interstitial ad manager."));
        }
        return zzgfaVarZze;
    }
}
