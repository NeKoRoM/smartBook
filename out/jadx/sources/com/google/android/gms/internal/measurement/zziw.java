package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zziw {
    private static volatile int zzd = 100;
    int zza;
    int zzb;
    zzjb zzc;

    private zziw() {
        this.zzb = zzd;
    }

    public static int zza(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    public static long zza(long j3) {
        return (-(j3 & 1)) ^ (j3 >>> 1);
    }

    static zziw zza(byte[] bArr, int i3, int i4, boolean z2) {
        zziz zzizVar = new zziz(bArr, i4);
        try {
            zzizVar.zzb(i4);
            return zzizVar;
        } catch (zzkb e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public abstract double zza() throws IOException;

    public abstract float zzb() throws IOException;

    public abstract int zzb(int i3) throws zzkb;

    public abstract int zzc();

    public abstract void zzc(int i3) throws zzkb;

    public abstract int zzd() throws IOException;

    public abstract void zzd(int i3);

    public abstract int zze() throws IOException;

    public abstract boolean zze(int i3) throws IOException;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract int zzi() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract long zzk() throws IOException;

    public abstract long zzl() throws IOException;

    abstract long zzm() throws IOException;

    public abstract long zzn() throws IOException;

    public abstract long zzo() throws IOException;

    public abstract long zzp() throws IOException;

    public abstract zzik zzq() throws IOException;

    public abstract String zzr() throws IOException;

    public abstract String zzs() throws IOException;

    public abstract boolean zzt() throws IOException;

    public abstract boolean zzu() throws IOException;
}
