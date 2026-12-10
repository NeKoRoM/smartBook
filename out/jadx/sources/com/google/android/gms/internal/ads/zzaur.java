package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes9.dex */
final class zzaur implements zzfqs {
    final /* synthetic */ zzfpp zza;

    zzaur(zzfpp zzfppVar) {
        this.zza = zzfppVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfqs
    public final void zza(int i3, long j3) {
        this.zza.zzd(i3, System.currentTimeMillis() - j3);
    }

    @Override // com.google.android.gms.internal.ads.zzfqs
    public final void zzb(int i3, long j3, String str) {
        this.zza.zze(i3, System.currentTimeMillis() - j3, str);
    }
}
