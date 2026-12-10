package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes12.dex */
final class zzgo extends zzgr {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    zzgo(byte[] bArr, int i3, int i4) {
        super(null);
        int length = bArr.length;
        if (((length - i4) | i4) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i4)));
        }
        this.zzb = bArr;
        this.zzd = 0;
        this.zzc = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final int zza() {
        return this.zzc - this.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzb(byte b3) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i3 = this.zzd;
        try {
            int i4 = i3 + 1;
            try {
                this.zzb[i3] = b3;
                this.zzd = i4;
            } catch (IndexOutOfBoundsException e3) {
                indexOutOfBoundsException = e3;
                i3 = i4;
                throw new zzgp(i3, this.zzc, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    public final void zzc(byte[] bArr, int i3, int i4) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.zzb, this.zzd, i4);
            this.zzd += i4;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzgp(this.zzd, this.zzc, i4, e3);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzd(int i3, boolean z2) throws IOException {
        zzt(i3 << 3);
        zzb(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zze(int i3, zzgk zzgkVar) throws IOException {
        zzt((i3 << 3) | 2);
        zzt(zzgkVar.zzd());
        zzgkVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzf(int i3, int i4) throws IOException {
        zzt((i3 << 3) | 5);
        zzg(i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzg(int i3) throws IOException {
        int i4 = this.zzd;
        try {
            byte[] bArr = this.zzb;
            bArr[i4] = (byte) (i3 & 255);
            bArr[i4 + 1] = (byte) ((i3 >> 8) & 255);
            bArr[i4 + 2] = (byte) ((i3 >> 16) & 255);
            bArr[i4 + 3] = (byte) ((i3 >> 24) & 255);
            this.zzd = i4 + 4;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzgp(i4, this.zzc, 4, e3);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzh(int i3, long j3) throws IOException {
        zzt((i3 << 3) | 1);
        zzi(j3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzi(long j3) throws IOException {
        int i3 = this.zzd;
        try {
            byte[] bArr = this.zzb;
            bArr[i3] = (byte) (((int) j3) & 255);
            bArr[i3 + 1] = (byte) (((int) (j3 >> 8)) & 255);
            bArr[i3 + 2] = (byte) (((int) (j3 >> 16)) & 255);
            bArr[i3 + 3] = (byte) (((int) (j3 >> 24)) & 255);
            bArr[i3 + 4] = (byte) (((int) (j3 >> 32)) & 255);
            bArr[i3 + 5] = (byte) (((int) (j3 >> 40)) & 255);
            bArr[i3 + 6] = (byte) (((int) (j3 >> 48)) & 255);
            bArr[i3 + 7] = (byte) (((int) (j3 >> 56)) & 255);
            this.zzd = i3 + 8;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzgp(i3, this.zzc, 8, e3);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzj(int i3, int i4) throws IOException {
        zzt(i3 << 3);
        zzk(i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzk(int i3) throws IOException {
        if (i3 >= 0) {
            zzt(i3);
        } else {
            zzv(i3);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzl(byte[] bArr, int i3, int i4) throws IOException {
        zzc(bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    final void zzm(int i3, zzim zzimVar, zzix zzixVar) throws IOException {
        zzt((i3 << 3) | 2);
        zzt(((zzfv) zzimVar).zze(zzixVar));
        zzixVar.zzi(zzimVar, this.zza);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzn(int i3, zzim zzimVar) throws IOException {
        zzt(11);
        zzs(2, i3);
        zzt(26);
        zzt(zzimVar.zzk());
        zzimVar.zzJ(this);
        zzt(12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzo(int i3, zzgk zzgkVar) throws IOException {
        zzt(11);
        zzs(2, i3);
        zze(3, zzgkVar);
        zzt(12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzp(int i3, String str) throws IOException {
        zzt((i3 << 3) | 2);
        zzq(str);
    }

    public final void zzq(String str) throws IOException {
        int i3 = this.zzd;
        try {
            int iZzz = zzgr.zzz(str.length() * 3);
            int iZzz2 = zzgr.zzz(str.length());
            if (iZzz2 != iZzz) {
                zzt(zzjt.zzc(str));
                byte[] bArr = this.zzb;
                int i4 = this.zzd;
                this.zzd = zzjt.zzb(str, bArr, i4, this.zzc - i4);
                return;
            }
            int i5 = i3 + iZzz2;
            this.zzd = i5;
            int iZzb = zzjt.zzb(str, this.zzb, i5, this.zzc - i5);
            this.zzd = i3;
            zzt((iZzb - i3) - iZzz2);
            this.zzd = iZzb;
        } catch (zzjs e3) {
            this.zzd = i3;
            zzC(str, e3);
        } catch (IndexOutOfBoundsException e4) {
            throw new zzgp(e4);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzr(int i3, int i4) throws IOException {
        zzt((i3 << 3) | i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzs(int i3, int i4) throws IOException {
        zzt(i3 << 3);
        zzt(i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzt(int i3) throws IOException {
        while ((i3 & (-128)) != 0) {
            try {
                byte[] bArr = this.zzb;
                int i4 = this.zzd;
                this.zzd = i4 + 1;
                bArr[i4] = (byte) ((i3 | 128) & 255);
                i3 >>>= 7;
            } catch (IndexOutOfBoundsException e3) {
                throw new zzgp(this.zzd, this.zzc, 1, e3);
            }
        }
        byte[] bArr2 = this.zzb;
        int i5 = this.zzd;
        this.zzd = i5 + 1;
        bArr2[i5] = (byte) i3;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzu(int i3, long j3) throws IOException {
        zzt(i3 << 3);
        zzv(j3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzv(long j3) throws IOException {
        if (!zzgr.zzc || this.zzc - this.zzd < 10) {
            while ((j3 & (-128)) != 0) {
                try {
                    byte[] bArr = this.zzb;
                    int i3 = this.zzd;
                    this.zzd = i3 + 1;
                    bArr[i3] = (byte) ((((int) j3) | 128) & 255);
                    j3 >>>= 7;
                } catch (IndexOutOfBoundsException e3) {
                    throw new zzgp(this.zzd, this.zzc, 1, e3);
                }
            }
            byte[] bArr2 = this.zzb;
            int i4 = this.zzd;
            this.zzd = i4 + 1;
            bArr2[i4] = (byte) j3;
            return;
        }
        while (true) {
            int i5 = (int) j3;
            if ((j3 & (-128)) == 0) {
                byte[] bArr3 = this.zzb;
                int i6 = this.zzd;
                this.zzd = i6 + 1;
                zzjq.zzn(bArr3, i6, (byte) i5);
                return;
            }
            byte[] bArr4 = this.zzb;
            int i7 = this.zzd;
            this.zzd = i7 + 1;
            zzjq.zzn(bArr4, i7, (byte) ((i5 | 128) & 255));
            j3 >>>= 7;
        }
    }
}
