package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public final class zzba {
    public static final zzba zza = new zzba(new zzay());

    @Nullable
    public final CharSequence zzb;

    @Nullable
    public final CharSequence zzc;

    @Nullable
    public final CharSequence zzd;

    @Nullable
    public final CharSequence zze;

    @Nullable
    public final CharSequence zzf;

    @Nullable
    public final byte[] zzg;

    @Nullable
    public final Integer zzh;

    @Nullable
    public final Integer zzi;

    @Nullable
    public final Integer zzj;

    @Nullable
    @Deprecated
    public final Integer zzk;

    @Nullable
    public final Boolean zzl;

    @Nullable
    @Deprecated
    public final Integer zzm;

    @Nullable
    public final Integer zzn;

    @Nullable
    public final Integer zzo;

    @Nullable
    public final Integer zzp;

    @Nullable
    public final Integer zzq;

    @Nullable
    public final Integer zzr;

    @Nullable
    public final Integer zzs;

    @Nullable
    public final CharSequence zzt;

    @Nullable
    public final CharSequence zzu;

    @Nullable
    public final CharSequence zzv;

    @Nullable
    public final CharSequence zzw;

    @Nullable
    public final CharSequence zzx;

    @Nullable
    public final Integer zzy;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
        Integer.toString(1000, 36);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    private zzba(zzay zzayVar) {
        Boolean boolValueOf = zzayVar.zzk;
        Integer numValueOf = zzayVar.zzj;
        Integer numValueOf2 = zzayVar.zzw;
        int i3 = 1;
        int i4 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                            break;
                        case 20:
                        default:
                            i3 = 0;
                            break;
                        case 21:
                            i3 = 2;
                            break;
                        case 22:
                            i3 = 3;
                            break;
                        case 23:
                            i3 = 4;
                            break;
                        case 24:
                            i3 = 5;
                            break;
                        case 25:
                            i3 = 6;
                            break;
                    }
                } else {
                    i3 = 0;
                }
                numValueOf = Integer.valueOf(i3);
            }
        } else if (numValueOf != null) {
            boolean z2 = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z2);
            if (z2 && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i4 = 21;
                        break;
                    case 3:
                        i4 = 22;
                        break;
                    case 4:
                        i4 = 23;
                        break;
                    case 5:
                        i4 = 24;
                        break;
                    case 6:
                        i4 = 25;
                        break;
                    default:
                        i4 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i4);
            }
        } else {
            numValueOf = null;
        }
        this.zzb = zzayVar.zza;
        this.zzc = zzayVar.zzb;
        this.zzd = zzayVar.zzc;
        this.zze = zzayVar.zzd;
        this.zzf = zzayVar.zze;
        this.zzg = zzayVar.zzf;
        this.zzh = zzayVar.zzg;
        this.zzi = zzayVar.zzh;
        this.zzj = zzayVar.zzi;
        this.zzk = numValueOf;
        this.zzl = boolValueOf;
        this.zzm = zzayVar.zzl;
        this.zzn = zzayVar.zzl;
        this.zzo = zzayVar.zzm;
        this.zzp = zzayVar.zzn;
        this.zzq = zzayVar.zzo;
        this.zzr = zzayVar.zzp;
        this.zzs = zzayVar.zzq;
        this.zzt = zzayVar.zzr;
        this.zzu = zzayVar.zzs;
        this.zzv = zzayVar.zzt;
        this.zzw = zzayVar.zzu;
        this.zzx = zzayVar.zzv;
        this.zzy = numValueOf2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzba.class == obj.getClass()) {
            zzba zzbaVar = (zzba) obj;
            if (Objects.equals(this.zzb, zzbaVar.zzb) && Objects.equals(this.zzc, zzbaVar.zzc) && Objects.equals(this.zzd, zzbaVar.zzd) && Objects.equals(this.zze, zzbaVar.zze) && Objects.equals(this.zzf, zzbaVar.zzf) && Arrays.equals(this.zzg, zzbaVar.zzg) && Objects.equals(this.zzh, zzbaVar.zzh) && Objects.equals(this.zzi, zzbaVar.zzi) && Objects.equals(this.zzj, zzbaVar.zzj) && Objects.equals(this.zzk, zzbaVar.zzk) && Objects.equals(this.zzl, zzbaVar.zzl) && Objects.equals(this.zzn, zzbaVar.zzn) && Objects.equals(this.zzo, zzbaVar.zzo) && Objects.equals(this.zzp, zzbaVar.zzp) && Objects.equals(this.zzq, zzbaVar.zzq) && Objects.equals(this.zzr, zzbaVar.zzr) && Objects.equals(this.zzs, zzbaVar.zzs) && Objects.equals(this.zzt, zzbaVar.zzt) && Objects.equals(this.zzu, zzbaVar.zzu) && Objects.equals(this.zzv, zzbaVar.zzv) && Objects.equals(this.zzw, zzbaVar.zzw) && Objects.equals(this.zzx, zzbaVar.zzx) && Objects.equals(this.zzy, zzbaVar.zzy)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zzb, this.zzc, this.zzd, this.zze, null, null, this.zzf, null, null, null, Integer.valueOf(Arrays.hashCode(this.zzg)), this.zzh, null, this.zzi, this.zzj, this.zzk, this.zzl, null, this.zzn, this.zzo, this.zzp, this.zzq, this.zzr, this.zzs, this.zzt, this.zzu, this.zzv, null, null, this.zzw, null, this.zzx, this.zzy, Boolean.TRUE});
    }

    public final zzay zza() {
        return new zzay(this, null);
    }
}
