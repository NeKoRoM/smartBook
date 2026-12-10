package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes7.dex */
final class zzgdv extends zzgdi {

    @CheckForNull
    private zzgdu zza;

    zzgdv(zzfzj zzfzjVar, boolean z2, Executor executor, Callable callable) {
        super(zzfzjVar, z2, false);
        this.zza = new zzgdt(this, callable, executor);
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzgdi
    final void zzf(int i3, @CheckForNull Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzgcy
    protected final void zzq() {
        zzgdu zzgduVar = this.zza;
        if (zzgduVar != null) {
            zzgduVar.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgdi
    final void zzu() {
        zzgdu zzgduVar = this.zza;
        if (zzgduVar != null) {
            zzgduVar.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgdi
    final void zzy(int i3) {
        super.zzy(i3);
        if (i3 == 1) {
            this.zza = null;
        }
    }
}
