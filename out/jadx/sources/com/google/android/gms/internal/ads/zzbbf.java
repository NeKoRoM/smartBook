package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
final class zzbbf implements BaseGmsClient.BaseConnectionCallbacks {
    final /* synthetic */ zzbax zza;
    final /* synthetic */ zzcao zzb;
    final /* synthetic */ zzbbh zzc;

    zzbbf(zzbbh zzbbhVar, zzbax zzbaxVar, zzcao zzcaoVar) {
        this.zza = zzbaxVar;
        this.zzb = zzcaoVar;
        this.zzc = zzbbhVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(@Nullable Bundle bundle) {
        synchronized (this.zzc.zzd) {
            try {
                zzbbh zzbbhVar = this.zzc;
                if (zzbbhVar.zzb) {
                    return;
                }
                zzbbhVar.zzb = true;
                final zzbaw zzbawVar = this.zzc.zza;
                if (zzbawVar == null) {
                    return;
                }
                final ListenableFuture listenableFutureZza = zzcaj.zza.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbbc
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzbbf zzbbfVar = this.zza;
                        zzbaw zzbawVar2 = zzbawVar;
                        try {
                            zzbaz zzbazVarZzq = zzbawVar2.zzq();
                            zzbau zzbauVarZzg = zzbawVar2.zzp() ? zzbazVarZzq.zzg(zzbbfVar.zza) : zzbazVarZzq.zzf(zzbbfVar.zza);
                            if (!zzbauVarZzg.zze()) {
                                zzbbfVar.zzb.zzd(new RuntimeException("No entry contents."));
                                zzbbh.zze(zzbbfVar.zzc);
                                return;
                            }
                            zzbbe zzbbeVar = new zzbbe(zzbbfVar, zzbauVarZzg.zzc(), 1);
                            int i3 = zzbbeVar.read();
                            if (i3 == -1) {
                                throw new IOException("Unable to read from cache.");
                            }
                            zzbbeVar.unread(i3);
                            zzbbfVar.zzb.zzc(zzbbj.zzb(zzbbeVar, zzbauVarZzg.zzd(), zzbauVarZzg.zzg(), zzbauVarZzg.zza(), zzbauVarZzg.zzf()));
                        } catch (RemoteException e3) {
                            e = e3;
                            com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to obtain a cache service instance.", e);
                            zzbbfVar.zzb.zzd(e);
                            zzbbh.zze(zzbbfVar.zzc);
                        } catch (IOException e4) {
                            e = e4;
                            com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to obtain a cache service instance.", e);
                            zzbbfVar.zzb.zzd(e);
                            zzbbh.zze(zzbbfVar.zzc);
                        }
                    }
                });
                this.zzb.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbbd
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.zza.zzb.isCancelled()) {
                            listenableFutureZza.cancel(true);
                        }
                    }
                }, zzcaj.zzf);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i3) {
    }
}
