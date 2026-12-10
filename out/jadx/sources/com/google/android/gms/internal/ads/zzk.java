package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class zzk {
    private int zza;
    private int zzb;
    private int zzc;

    @Nullable
    private byte[] zzd;
    private int zze;
    private int zzf;

    public zzk() {
        this.zza = -1;
        this.zzb = -1;
        this.zzc = -1;
        this.zze = -1;
        this.zzf = -1;
    }

    /* synthetic */ zzk(zzm zzmVar, zzl zzlVar) {
        this.zza = zzmVar.zzb;
        this.zzb = zzmVar.zzc;
        this.zzc = zzmVar.zzd;
        this.zzd = zzmVar.zze;
        this.zze = zzmVar.zzf;
        this.zzf = zzmVar.zzg;
    }

    public final zzk zza(int i3) {
        this.zzf = i3;
        return this;
    }

    public final zzk zzb(int i3) {
        this.zzb = i3;
        return this;
    }

    public final zzk zzc(int i3) {
        this.zza = i3;
        return this;
    }

    public final zzk zzd(int i3) {
        this.zzc = i3;
        return this;
    }

    public final zzk zze(@Nullable byte[] bArr) {
        this.zzd = bArr;
        return this;
    }

    public final zzk zzf(int i3) {
        this.zze = i3;
        return this;
    }

    public final zzm zzg() {
        return new zzm(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
    }
}
