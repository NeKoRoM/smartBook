package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzauz;
import com.google.android.gms.internal.ads.zzavb;
import com.google.android.gms.internal.ads.zzavc;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes14.dex */
final class zzq implements Callable {
    final /* synthetic */ zzu zza;

    zzq(zzu zzuVar) {
        this.zza = zzuVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzu zzuVar = this.zza;
        return new zzavc(zzavb.zzu(zzuVar.zzd, new zzauz(zzuVar.zza.afmaVersion, false)));
    }
}
