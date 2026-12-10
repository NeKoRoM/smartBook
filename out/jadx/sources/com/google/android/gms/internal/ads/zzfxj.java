package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes8.dex */
final class zzfxj implements zzfxg {
    private static final zzfxg zza = new zzfxg() { // from class: com.google.android.gms.internal.ads.zzfxi
        @Override // com.google.android.gms.internal.ads.zzfxg
        public final Object zza() {
            throw new IllegalStateException();
        }
    };
    private final zzfxn zzb = new zzfxn();
    private volatile zzfxg zzc;

    @CheckForNull
    private Object zzd;

    zzfxj(zzfxg zzfxgVar) {
        this.zzc = zzfxgVar;
    }

    public final String toString() {
        Object obj = this.zzc;
        if (obj == zza) {
            obj = "<supplier that returned " + String.valueOf(this.zzd) + ">";
        }
        return "Suppliers.memoize(" + String.valueOf(obj) + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzfxg
    public final Object zza() {
        zzfxg zzfxgVar = this.zzc;
        zzfxg zzfxgVar2 = zza;
        if (zzfxgVar != zzfxgVar2) {
            synchronized (this.zzb) {
                try {
                    if (this.zzc != zzfxgVar2) {
                        Object objZza = this.zzc.zza();
                        this.zzd = objZza;
                        this.zzc = zzfxgVar2;
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzd;
    }
}
