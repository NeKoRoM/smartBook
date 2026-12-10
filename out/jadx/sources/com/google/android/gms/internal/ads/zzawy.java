package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final class zzawy implements Callable {
    private final zzawf zza;
    private final zzasf zzb;

    public zzawy(zzawf zzawfVar, zzasf zzasfVar) {
        this.zza = zzawfVar;
        this.zzb = zzasfVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        if (this.zza.zzl() != null) {
            this.zza.zzl().get();
        }
        zzata zzataVarZzc = this.zza.zzc();
        if (zzataVarZzc == null) {
            return null;
        }
        try {
            synchronized (this.zzb) {
                try {
                    this.zzb.zzaY(zzataVarZzc.zzaV(), zzgyh.zza());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        } catch (zzgzm | NullPointerException unused) {
            return null;
        }
    }
}
