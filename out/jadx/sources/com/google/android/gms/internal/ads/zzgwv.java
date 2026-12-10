package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgwv {
    private final zzgwu zza;

    private zzgwv(zzgwu zzgwuVar) {
        this.zza = zzgwuVar;
    }

    public static zzgwv zzb(byte[] bArr, zzggn zzggnVar) {
        return new zzgwv(zzgwu.zzb(bArr));
    }

    public static zzgwv zzc(int i3) {
        return new zzgwv(zzgwu.zzb(zzgoz.zzb(i3)));
    }

    public final int zza() {
        return this.zza.zza();
    }

    public final byte[] zzd(zzggn zzggnVar) {
        return this.zza.zzc();
    }
}
