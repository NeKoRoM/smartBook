package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class zzghj extends zzggt {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final zzghh zze;
    private final zzghg zzf;

    /* synthetic */ zzghj(int i3, int i4, int i5, int i6, zzghh zzghhVar, zzghg zzghgVar, zzghi zzghiVar) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = i5;
        this.zzd = i6;
        this.zze = zzghhVar;
        this.zzf = zzghgVar;
    }

    public static zzghf zzf() {
        return new zzghf(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzghj)) {
            return false;
        }
        zzghj zzghjVar = (zzghj) obj;
        return zzghjVar.zza == this.zza && zzghjVar.zzb == this.zzb && zzghjVar.zzc == this.zzc && zzghjVar.zzd == this.zzd && zzghjVar.zze == this.zze && zzghjVar.zzf == this.zzf;
    }

    public final int hashCode() {
        return Objects.hash(zzghj.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), this.zze, this.zzf);
    }

    public final String toString() {
        zzghg zzghgVar = this.zzf;
        return "AesCtrHmacAead Parameters (variant: " + String.valueOf(this.zze) + ", hashType: " + String.valueOf(zzghgVar) + ", " + this.zzc + "-byte IV, and " + this.zzd + "-byte tags, and " + this.zza + "-byte AES key, and " + this.zzb + "-byte HMAC key)";
    }

    @Override // com.google.android.gms.internal.ads.zzggj
    public final boolean zza() {
        return this.zze != zzghh.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final int zzd() {
        return this.zzc;
    }

    public final int zze() {
        return this.zzd;
    }

    public final zzghg zzg() {
        return this.zzf;
    }

    public final zzghh zzh() {
        return this.zze;
    }
}
