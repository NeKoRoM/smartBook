package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes14.dex */
public final class zzbor {
    private final zzbnu zza;
    private ListenableFuture zzb;

    zzbor(zzbnu zzbnuVar) {
        this.zza = zzbnuVar;
    }

    private final void zzd() {
        if (this.zzb == null) {
            final zzcao zzcaoVar = new zzcao();
            this.zzb = zzcaoVar;
            this.zza.zzb(null).zzj(new zzcas() { // from class: com.google.android.gms.internal.ads.zzboo
                @Override // com.google.android.gms.internal.ads.zzcas
                public final void zza(Object obj) {
                    zzcaoVar.zzc((zzbnv) obj);
                }
            }, new zzcaq() { // from class: com.google.android.gms.internal.ads.zzbop
                @Override // com.google.android.gms.internal.ads.zzcaq
                public final void zza() {
                    zzcaoVar.zzd(new zzbnx("Cannot get Javascript Engine"));
                }
            });
        }
    }

    public final zzbou zza(String str, zzbob zzbobVar, zzboa zzboaVar) {
        zzd();
        return new zzbou(this.zzb, "google.afma.activeView.handleUpdate", zzbobVar, zzboaVar);
    }

    public final void zzb(final String str, final zzbjr zzbjrVar) {
        zzd();
        this.zzb = zzgei.zzn(this.zzb, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzboq
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                zzbnv zzbnvVar = (zzbnv) obj;
                zzbnvVar.zzq(str, zzbjrVar);
                return zzgei.zzh(zzbnvVar);
            }
        }, zzcaj.zzf);
    }

    public final void zzc(final String str, final zzbjr zzbjrVar) {
        this.zzb = zzgei.zzm(this.zzb, new zzfwh() { // from class: com.google.android.gms.internal.ads.zzbon
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                zzbnv zzbnvVar = (zzbnv) obj;
                zzbnvVar.zzr(str, zzbjrVar);
                return zzbnvVar;
            }
        }, zzcaj.zzf);
    }
}
