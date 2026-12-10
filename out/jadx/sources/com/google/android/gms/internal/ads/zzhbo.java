package com.google.android.gms.internal.ads;

import com.json.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhbo {
    private static final zzhbo zza = new zzhbo(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzhbo() {
        this(0, new int[8], new Object[8], true);
    }

    private zzhbo(int i3, int[] iArr, Object[] objArr, boolean z2) {
        this.zze = -1;
        this.zzb = i3;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z2;
    }

    public static zzhbo zzc() {
        return zza;
    }

    static zzhbo zze(zzhbo zzhboVar, zzhbo zzhboVar2) {
        int i3 = zzhboVar.zzb + zzhboVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzhboVar.zzc, i3);
        System.arraycopy(zzhboVar2.zzc, 0, iArrCopyOf, zzhboVar.zzb, zzhboVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzhboVar.zzd, i3);
        System.arraycopy(zzhboVar2.zzd, 0, objArrCopyOf, zzhboVar.zzb, zzhboVar2.zzb);
        return new zzhbo(i3, iArrCopyOf, objArrCopyOf, true);
    }

    static zzhbo zzf() {
        return new zzhbo();
    }

    private final void zzn(int i3) {
        int[] iArr = this.zzc;
        if (i3 > iArr.length) {
            int i4 = this.zzb;
            int i5 = i4 + (i4 / 2);
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 < 8) {
                i3 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i3);
            this.zzd = Arrays.copyOf(this.zzd, i3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzhbo)) {
            return false;
        }
        zzhbo zzhboVar = (zzhbo) obj;
        int i3 = this.zzb;
        if (i3 == zzhboVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzhboVar.zzc;
            for (int i4 = 0; i4 < i3; i4++) {
                if (iArr[i4] == iArr2[i4]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzhboVar.zzd;
            int i5 = this.zzb;
            for (int i6 = 0; i6 < i5; i6++) {
                if (objArr[i6].equals(objArr2[i6])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.zzb;
        int i4 = i3 + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = ((i4 * 31) + i5) * 31;
        Object[] objArr = this.zzd;
        int i8 = this.zzb;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode = (iHashCode * 31) + objArr[i9].hashCode();
        }
        return i7 + iHashCode;
    }

    public final int zza() {
        int iZzD;
        int iZzE;
        int iZzD2;
        int i3 = this.zze;
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzb; i5++) {
            int i6 = this.zzc[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i8 != 0) {
                if (i8 == 1) {
                    ((Long) this.zzd[i5]).longValue();
                    iZzD2 = zzgyc.zzD(i7 << 3) + 8;
                } else if (i8 == 2) {
                    int i9 = i7 << 3;
                    zzgxp zzgxpVar = (zzgxp) this.zzd[i5];
                    int iZzD3 = zzgyc.zzD(i9);
                    int iZzd = zzgxpVar.zzd();
                    iZzD2 = iZzD3 + zzgyc.zzD(iZzd) + iZzd;
                } else if (i8 == 3) {
                    int iZzD4 = zzgyc.zzD(i7 << 3);
                    iZzD = iZzD4 + iZzD4;
                    iZzE = ((zzhbo) this.zzd[i5]).zza();
                } else {
                    if (i8 != 5) {
                        throw new IllegalStateException(new zzgzl("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.zzd[i5]).intValue();
                    iZzD2 = zzgyc.zzD(i7 << 3) + 4;
                }
                i4 += iZzD2;
            } else {
                int i10 = i7 << 3;
                long jLongValue = ((Long) this.zzd[i5]).longValue();
                iZzD = zzgyc.zzD(i10);
                iZzE = zzgyc.zzE(jLongValue);
            }
            iZzD2 = iZzD + iZzE;
            i4 += iZzD2;
        }
        this.zze = i4;
        return i4;
    }

    public final int zzb() {
        int i3 = this.zze;
        if (i3 != -1) {
            return i3;
        }
        int iZzD = 0;
        for (int i4 = 0; i4 < this.zzb; i4++) {
            int i5 = this.zzc[i4] >>> 3;
            zzgxp zzgxpVar = (zzgxp) this.zzd[i4];
            int iZzD2 = zzgyc.zzD(8);
            int iZzD3 = zzgyc.zzD(16) + zzgyc.zzD(i5);
            int iZzD4 = zzgyc.zzD(24);
            int iZzd = zzgxpVar.zzd();
            iZzD += iZzD2 + iZzD2 + iZzD3 + iZzD4 + zzgyc.zzD(iZzd) + iZzd;
        }
        this.zze = iZzD;
        return iZzD;
    }

    final zzhbo zzd(zzhbo zzhboVar) {
        if (zzhboVar.equals(zza)) {
            return this;
        }
        zzg();
        int i3 = this.zzb + zzhboVar.zzb;
        zzn(i3);
        System.arraycopy(zzhboVar.zzc, 0, this.zzc, this.zzb, zzhboVar.zzb);
        System.arraycopy(zzhboVar.zzd, 0, this.zzd, this.zzb, zzhboVar.zzb);
        this.zzb = i3;
        return this;
    }

    final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    final void zzi(StringBuilder sb, int i3) {
        for (int i4 = 0; i4 < this.zzb; i4++) {
            zzhak.zzb(sb, i3, String.valueOf(this.zzc[i4] >>> 3), this.zzd[i4]);
        }
    }

    final void zzj(int i3, Object obj) {
        zzg();
        zzn(this.zzb + 1);
        int[] iArr = this.zzc;
        int i4 = this.zzb;
        iArr[i4] = i3;
        this.zzd[i4] = obj;
        this.zzb = i4 + 1;
    }

    final void zzk(zzhcc zzhccVar) throws IOException {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzhccVar.zzw(this.zzc[i3] >>> 3, this.zzd[i3]);
        }
    }

    public final void zzl(zzhcc zzhccVar) throws IOException {
        if (this.zzb != 0) {
            for (int i3 = 0; i3 < this.zzb; i3++) {
                int i4 = this.zzc[i3];
                Object obj = this.zzd[i3];
                int i5 = i4 & 7;
                int i6 = i4 >>> 3;
                if (i5 == 0) {
                    zzhccVar.zzt(i6, ((Long) obj).longValue());
                } else if (i5 == 1) {
                    zzhccVar.zzm(i6, ((Long) obj).longValue());
                } else if (i5 == 2) {
                    zzhccVar.zzd(i6, (zzgxp) obj);
                } else if (i5 == 3) {
                    zzhccVar.zzF(i6);
                    ((zzhbo) obj).zzl(zzhccVar);
                    zzhccVar.zzh(i6);
                } else {
                    if (i5 != 5) {
                        throw new RuntimeException(new zzgzl("Protocol message tag had invalid wire type."));
                    }
                    zzhccVar.zzk(i6, ((Integer) obj).intValue());
                }
            }
        }
    }

    final boolean zzm(int i3, zzgxv zzgxvVar) throws IOException {
        int iZzl;
        zzg();
        int i4 = i3 & 7;
        if (i4 == 0) {
            zzj(i3, Long.valueOf(zzgxvVar.zzo()));
            return true;
        }
        if (i4 == 1) {
            zzj(i3, Long.valueOf(zzgxvVar.zzn()));
            return true;
        }
        if (i4 == 2) {
            zzj(i3, zzgxvVar.zzv());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw new zzgzl("Protocol message tag had invalid wire type.");
            }
            zzj(i3, Integer.valueOf(zzgxvVar.zzf()));
            return true;
        }
        zzhbo zzhboVar = new zzhbo();
        do {
            iZzl = zzgxvVar.zzl();
            if (iZzl == 0) {
                break;
            }
        } while (zzhboVar.zzm(iZzl, zzgxvVar));
        zzgxvVar.zzy(4 | ((i3 >>> 3) << 3));
        zzj(i3, zzhboVar);
        return true;
    }
}
