package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzazd implements Runnable {
    final /* synthetic */ zzaze zza;

    zzazd(zzaze zzazeVar) {
        this.zza = zzazeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zza.zzc) {
            zzaze zzazeVar = this.zza;
            if (zzazeVar.zzd && zzazeVar.zze) {
                zzazeVar.zzd = false;
                com.google.android.gms.ads.internal.util.client.zzm.zze("App went background");
                Iterator it = this.zza.zzf.iterator();
                while (it.hasNext()) {
                    try {
                        ((zzazf) it.next()).zza(false);
                    } catch (Exception e3) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
                    }
                }
            } else {
                com.google.android.gms.ads.internal.util.client.zzm.zze("App is still foreground");
            }
        }
    }
}
