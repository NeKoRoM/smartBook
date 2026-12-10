package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
final class zzcns implements zzbjr {
    final /* synthetic */ zzcnt zza;

    zzcns(zzcnt zzcntVar) {
        this.zza = zzcntVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final void zza(Object obj, Map map) {
        if (zzcnt.zzg(this.zza, map)) {
            this.zza.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcnr
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza.zzd.zzj();
                }
            });
        }
    }
}
