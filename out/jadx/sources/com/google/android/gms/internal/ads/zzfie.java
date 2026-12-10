package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfie {
    private final zzfhx zza;
    private final ListenableFuture zzb;
    private boolean zzc = false;
    private boolean zzd = false;

    public zzfie(final zzfhc zzfhcVar, final zzfhw zzfhwVar, final zzfhx zzfhxVar) {
        this.zza = zzfhxVar;
        this.zzb = zzgei.zzf(zzgei.zzn(zzfhwVar.zza(zzfhxVar), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzfic
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzb(zzfhwVar, zzfhcVar, zzfhxVar, (zzfhl) obj);
            }
        }, zzfhxVar.zzb()), Exception.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzfid
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzc(zzfhwVar, (Exception) obj);
            }
        }, zzfhxVar.zzb());
    }

    public final synchronized ListenableFuture zza(zzfhx zzfhxVar) {
        if (!this.zzd && !this.zzc && this.zza.zza() != null && zzfhxVar.zza() != null && this.zza.zza().equals(zzfhxVar.zza())) {
            this.zzc = true;
            return this.zzb;
        }
        return null;
    }

    final /* synthetic */ ListenableFuture zzb(zzfhw zzfhwVar, zzfhc zzfhcVar, zzfhx zzfhxVar, zzfhl zzfhlVar) throws Exception {
        synchronized (this) {
            try {
                this.zzd = true;
                zzfhwVar.zzb(zzfhlVar);
                if (this.zzc) {
                    return zzgei.zzh(new zzfhv(zzfhlVar, zzfhxVar));
                }
                zzfhcVar.zzd(zzfhxVar.zza(), zzfhlVar);
                return zzgei.zzh(null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ ListenableFuture zzc(zzfhw zzfhwVar, Exception exc) throws Exception {
        synchronized (this) {
            this.zzd = true;
            throw exc;
        }
    }

    public final synchronized void zzd(zzgee zzgeeVar) {
        zzgei.zzr(zzgei.zzn(this.zzb, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzfib
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzgei.zzi();
            }
        }, this.zza.zzb()), zzgeeVar, this.zza.zzb());
    }
}
