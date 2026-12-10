package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes5.dex */
public final class zzhfq {
    public static final zzhfq zza = new zzhfq(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final zzhfq zzb = new zzhfq(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final zzhfq zzc = new zzhfq(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final zzhfq zzd = new zzhfq(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public final double zze;
    public final double zzf;
    public final double zzg;
    public final double zzh;
    public final double zzi;
    public final double zzj;
    public final double zzk;
    public final double zzl;
    public final double zzm;

    public zzhfq(double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11) {
        this.zze = d7;
        this.zzf = d8;
        this.zzg = d9;
        this.zzh = d3;
        this.zzi = d4;
        this.zzj = d5;
        this.zzk = d6;
        this.zzl = d10;
        this.zzm = d11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzhfq.class != obj.getClass()) {
            return false;
        }
        zzhfq zzhfqVar = (zzhfq) obj;
        return Double.compare(zzhfqVar.zzh, this.zzh) == 0 && Double.compare(zzhfqVar.zzi, this.zzi) == 0 && Double.compare(zzhfqVar.zzj, this.zzj) == 0 && Double.compare(zzhfqVar.zzk, this.zzk) == 0 && Double.compare(zzhfqVar.zzl, this.zzl) == 0 && Double.compare(zzhfqVar.zzm, this.zzm) == 0 && Double.compare(zzhfqVar.zze, this.zze) == 0 && Double.compare(zzhfqVar.zzf, this.zzf) == 0 && Double.compare(zzhfqVar.zzg, this.zzg) == 0;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.zze);
        long j3 = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.zzf);
        long j4 = jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32);
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.zzg);
        long j5 = jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32);
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.zzh);
        long j6 = jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32);
        long jDoubleToLongBits5 = Double.doubleToLongBits(this.zzi);
        long j7 = jDoubleToLongBits5 ^ (jDoubleToLongBits5 >>> 32);
        long jDoubleToLongBits6 = Double.doubleToLongBits(this.zzj);
        long j8 = jDoubleToLongBits6 ^ (jDoubleToLongBits6 >>> 32);
        long jDoubleToLongBits7 = Double.doubleToLongBits(this.zzk);
        long j9 = jDoubleToLongBits7 ^ (jDoubleToLongBits7 >>> 32);
        long jDoubleToLongBits8 = Double.doubleToLongBits(this.zzl);
        long j10 = jDoubleToLongBits8 ^ (jDoubleToLongBits8 >>> 32);
        long jDoubleToLongBits9 = Double.doubleToLongBits(this.zzm);
        return (((((((((((((((((int) j3) * 31) + ((int) j4)) * 31) + ((int) j5)) * 31) + ((int) j6)) * 31) + ((int) j7)) * 31) + ((int) j8)) * 31) + ((int) j9)) * 31) + ((int) j10)) * 31) + ((int) (jDoubleToLongBits9 ^ (jDoubleToLongBits9 >>> 32)));
    }

    public final String toString() {
        if (equals(zza)) {
            return "Rotate 0°";
        }
        if (equals(zzb)) {
            return "Rotate 90°";
        }
        if (equals(zzc)) {
            return "Rotate 180°";
        }
        if (equals(zzd)) {
            return "Rotate 270°";
        }
        double d3 = this.zze;
        double d4 = this.zzf;
        double d5 = this.zzg;
        double d6 = this.zzh;
        double d7 = this.zzi;
        double d8 = this.zzj;
        double d9 = this.zzk;
        double d10 = this.zzl;
        double d11 = this.zzm;
        StringBuilder sb = new StringBuilder(260);
        sb.append("Matrix{u=");
        sb.append(d3);
        sb.append(", v=");
        sb.append(d4);
        sb.append(", w=");
        sb.append(d5);
        sb.append(", a=");
        sb.append(d6);
        sb.append(", b=");
        sb.append(d7);
        sb.append(", c=");
        sb.append(d8);
        sb.append(", d=");
        sb.append(d9);
        sb.append(", tx=");
        sb.append(d10);
        sb.append(", ty=");
        sb.append(d11);
        sb.append("}");
        return sb.toString();
    }
}
