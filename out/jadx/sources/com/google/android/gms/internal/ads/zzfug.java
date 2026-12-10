package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes12.dex */
final class zzfug extends zzfvj {
    private String zza;
    private String zzb;

    zzfug() {
    }

    @Override // com.google.android.gms.internal.ads.zzfvj
    public final zzfvj zza(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfvj
    public final zzfvj zzb(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfvj
    public final zzfvk zzc() {
        return new zzfui(this.zza, this.zzb, null);
    }
}
