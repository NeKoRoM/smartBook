package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgzz implements zzhag {
    private final zzhag[] zza;

    zzgzz(zzhag... zzhagVarArr) {
        this.zza = zzhagVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzhag
    public final zzhaf zzb(Class cls) {
        for (int i3 = 0; i3 < 2; i3++) {
            zzhag zzhagVar = this.zza[i3];
            if (zzhagVar.zzc(cls)) {
                return zzhagVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.ads.zzhag
    public final boolean zzc(Class cls) {
        for (int i3 = 0; i3 < 2; i3++) {
            if (this.zza[i3].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
