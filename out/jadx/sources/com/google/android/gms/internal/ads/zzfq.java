package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes13.dex */
public final class zzfq {
    private byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    public zzfq(byte[] bArr, int i3, int i4) {
        this.zza = bArr;
        this.zzc = i3;
        this.zzb = i4;
        zzj();
    }

    private final int zzi() {
        int i3 = 0;
        while (!zzh()) {
            i3++;
        }
        return ((1 << i3) - 1) + (i3 > 0 ? zza(i3) : 0);
    }

    private final void zzj() {
        int i3;
        int i4 = this.zzc;
        boolean z2 = false;
        if (i4 >= 0 && (i4 < (i3 = this.zzb) || (i4 == i3 && this.zzd == 0))) {
            z2 = true;
        }
        zzdb.zzf(z2);
    }

    private final boolean zzk(int i3) {
        if (i3 < 2 || i3 >= this.zzb) {
            return false;
        }
        byte[] bArr = this.zza;
        return bArr[i3] == 3 && bArr[i3 + (-2)] == 0 && bArr[i3 + (-1)] == 0;
    }

    public final int zza(int i3) {
        int i4;
        this.zzd += i3;
        int i5 = 0;
        while (true) {
            i4 = this.zzd;
            int i6 = 2;
            if (i4 <= 8) {
                break;
            }
            int i7 = i4 - 8;
            this.zzd = i7;
            byte[] bArr = this.zza;
            int i8 = this.zzc;
            i5 |= (bArr[i8] & 255) << i7;
            if (true != zzk(i8 + 1)) {
                i6 = 1;
            }
            this.zzc = i8 + i6;
        }
        byte[] bArr2 = this.zza;
        int i9 = this.zzc;
        int i10 = i5 | ((bArr2[i9] & 255) >> (8 - i4));
        int i11 = 32 - i3;
        if (i4 == 8) {
            this.zzd = 0;
            this.zzc = i9 + (true != zzk(i9 + 1) ? 1 : 2);
        }
        int i12 = ((-1) >>> i11) & i10;
        zzj();
        return i12;
    }

    public final int zzb() {
        int iZzi = zzi();
        return (iZzi % 2 == 0 ? -1 : 1) * ((iZzi + 1) / 2);
    }

    public final int zzc() {
        return zzi();
    }

    public final void zzd() {
        int i3 = this.zzd;
        if (i3 > 0) {
            zzf(8 - i3);
        }
    }

    public final void zze() {
        int i3 = this.zzd + 1;
        this.zzd = i3;
        if (i3 == 8) {
            this.zzd = 0;
            int i4 = this.zzc;
            this.zzc = i4 + (true == zzk(i4 + 1) ? 2 : 1);
        }
        zzj();
    }

    public final void zzf(int i3) {
        int i4 = this.zzc;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        this.zzc = i6;
        int i7 = this.zzd + (i3 - (i5 * 8));
        this.zzd = i7;
        if (i7 > 7) {
            this.zzc = i6 + 1;
            this.zzd = i7 - 8;
        }
        while (true) {
            i4++;
            if (i4 > this.zzc) {
                zzj();
                return;
            } else if (zzk(i4)) {
                this.zzc++;
                i4 += 2;
            }
        }
    }

    public final boolean zzg(int i3) {
        int i4 = this.zzc;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        int i7 = (this.zzd + i3) - (i5 * 8);
        if (i7 > 7) {
            i6++;
            i7 -= 8;
        }
        while (true) {
            i4++;
            if (i4 > i6 || i6 >= this.zzb) {
                break;
            }
            if (zzk(i4)) {
                i6++;
                i4 += 2;
            }
        }
        int i8 = this.zzb;
        if (i6 >= i8) {
            return i6 == i8 && i7 == 0;
        }
        return true;
    }

    public final boolean zzh() {
        int i3 = this.zza[this.zzc] & (128 >> this.zzd);
        zze();
        return i3 != 0;
    }
}
