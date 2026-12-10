package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes11.dex */
public final class zzbk {
    private final zzx zza = new zzx();

    public final zzbk zza(int i3) {
        this.zza.zza(i3);
        return this;
    }

    public final zzbk zzb(zzbl zzblVar) {
        zzz zzzVar = zzblVar.zza;
        for (int i3 = 0; i3 < zzzVar.zzb(); i3++) {
            this.zza.zza(zzzVar.zza(i3));
        }
        return this;
    }

    public final zzbk zzc(int... iArr) {
        for (int i3 = 0; i3 < 20; i3++) {
            this.zza.zza(iArr[i3]);
        }
        return this;
    }

    public final zzbk zzd(int i3, boolean z2) {
        if (z2) {
            this.zza.zza(i3);
        }
        return this;
    }

    public final zzbl zze() {
        return new zzbl(this.zza.zzb(), null);
    }
}
