package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
final class zzhaa implements zzhbc {
    private static final zzhag zza = new zzgzy();
    private final zzhag zzb;

    public zzhaa() {
        zzgyq zzgyqVarZza = zzgyq.zza();
        int i3 = zzhas.zza;
        zzgzz zzgzzVar = new zzgzz(zzgyqVarZza, zza);
        byte[] bArr = zzgzk.zzb;
        this.zzb = zzgzzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbc
    public final zzhbb zza(Class cls) {
        int i3 = zzhbd.zza;
        if (!zzgyx.class.isAssignableFrom(cls)) {
            int i4 = zzhas.zza;
        }
        zzhaf zzhafVarZzb = this.zzb.zzb(cls);
        if (zzhafVarZzb.zzb()) {
            int i5 = zzhas.zza;
            return zzham.zzc(zzhbd.zzm(), zzgyk.zza(), zzhafVarZzb.zza());
        }
        int i6 = zzhas.zza;
        return zzhal.zzm(cls, zzhafVarZzb, zzhap.zza(), zzgzw.zza(), zzhbd.zzm(), zzhafVarZzb.zzc() + (-1) != 1 ? zzgyk.zza() : null, zzhae.zza());
    }
}
