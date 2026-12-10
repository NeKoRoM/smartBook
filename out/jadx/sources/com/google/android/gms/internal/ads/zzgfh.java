package com.google.android.gms.internal.ads;

import com.json.C14170v8;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes12.dex */
final class zzgfh extends zzgdy implements RunnableFuture {

    @CheckForNull
    private volatile zzgeq zza;

    zzgfh(zzgdo zzgdoVar) {
        this.zza = new zzgff(this, zzgdoVar);
    }

    zzgfh(Callable callable) {
        this.zza = new zzgfg(this, callable);
    }

    static zzgfh zze(Runnable runnable, Object obj) {
        return new zzgfh(Executors.callable(runnable, obj));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        zzgeq zzgeqVar = this.zza;
        if (zzgeqVar != null) {
            zzgeqVar.run();
        }
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgcy
    @CheckForNull
    protected final String zza() {
        zzgeq zzgeqVar = this.zza;
        if (zzgeqVar == null) {
            return super.zza();
        }
        return "task=[" + zzgeqVar.toString() + C14170v8.i.f104248e;
    }

    @Override // com.google.android.gms.internal.ads.zzgcy
    protected final void zzb() {
        zzgeq zzgeqVar;
        if (zzt() && (zzgeqVar = this.zza) != null) {
            zzgeqVar.zzh();
        }
        this.zza = null;
    }
}
