package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzffz implements zzgee {
    final /* synthetic */ zzfga zza;
    final /* synthetic */ int zzb;

    zzffz(zzfga zzfgaVar, int i3) {
        this.zzb = i3;
        this.zza = zzfgaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "BufferingUrlPinger.attributionReportingManager");
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        int i3 = this.zzb;
        this.zza.zzb((String) obj, i3);
    }
}
