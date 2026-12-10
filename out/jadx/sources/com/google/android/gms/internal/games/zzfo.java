package com.google.android.gms.internal.games;

import androidx.compose.animation.core.AbstractC0565k;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzfo {
    private final AtomicReference zza = new AtomicReference();

    protected abstract zzfn zza();

    public final void zzb() {
        zzfn zzfnVar = (zzfn) this.zza.get();
        if (zzfnVar != null) {
            zzfnVar.zzd();
        }
    }

    public final void zzc(String str, int i3) {
        zzfn zzfnVar = (zzfn) this.zza.get();
        if (zzfnVar == null) {
            zzfn zzfnVarZza = zza();
            AtomicReference atomicReference = this.zza;
            while (!AbstractC0565k.m3758a(atomicReference, null, zzfnVarZza)) {
                if (atomicReference.get() != null) {
                    zzfnVar = (zzfn) this.zza.get();
                }
            }
            zzfnVar = zzfnVarZza;
        }
        zzfnVar.zzc(str, i3);
    }
}
