package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
final class zzdkw implements zzgee {
    final /* synthetic */ zzdkx zza;

    zzdkw(zzdkx zzdkxVar) {
        this.zza = zzdkxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfl)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "omid native display exp");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final void zzb(List list) {
        try {
            zzcfk zzcfkVar = (zzcfk) list.get(0);
            if (zzcfkVar != null) {
                this.zza.zzb(zzcfkVar);
            }
        } catch (ClassCastException | IndexOutOfBoundsException e3) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfl)).booleanValue()) {
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "omid native display exp");
            }
        }
    }
}
