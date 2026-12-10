package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class zzyp {
    private final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public final void zza(Handler handler, zzyq zzyqVar) {
        zzc(zzyqVar);
        this.zza.add(new zzyo(handler, zzyqVar));
    }

    public final void zzb(final int i3, final long j3, final long j4) {
        for (final zzyo zzyoVar : this.zza) {
            if (!zzyoVar.zzc) {
                zzyoVar.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyn
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzyoVar.zzb.zzY(i3, j3, j4);
                    }
                });
            }
        }
    }

    public final void zzc(zzyq zzyqVar) {
        for (zzyo zzyoVar : this.zza) {
            if (zzyoVar.zzb == zzyqVar) {
                zzyoVar.zzc();
                this.zza.remove(zzyoVar);
            }
        }
    }
}
