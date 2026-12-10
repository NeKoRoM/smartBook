package com.google.android.gms.internal.mlkit_language_id;

/* JADX INFO: loaded from: classes.dex */
public final class zzjt {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private zzs zze;
    private String zzf;
    private Boolean zzg;
    private Boolean zzh;
    private Boolean zzi;
    private Integer zzj;
    private Integer zzk;

    public final zzjt zzb(String str) {
        this.zza = str;
        return this;
    }

    public final zzjt zzc(String str) {
        this.zzb = str;
        return this;
    }

    public final zzjt zzd(Integer num) {
        this.zzj = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final zzjt zze(Boolean bool) {
        this.zzg = bool;
        return this;
    }

    public final zzjt zzf(Boolean bool) {
        this.zzi = bool;
        return this;
    }

    public final zzjt zzg(Boolean bool) {
        this.zzh = bool;
        return this;
    }

    public final zzjt zzh(zzs zzsVar) {
        this.zze = zzsVar;
        return this;
    }

    public final zzjt zzi(String str) {
        this.zzf = str;
        return this;
    }

    public final zzjt zzj(String str) {
        this.zzc = str;
        return this;
    }

    public final zzjt zzk(Integer num) {
        this.zzk = num;
        return this;
    }

    public final zzjt zzl(String str) {
        this.zzd = str;
        return this;
    }

    public final zzjv zzm() {
        return new zzjv(this, null);
    }
}
