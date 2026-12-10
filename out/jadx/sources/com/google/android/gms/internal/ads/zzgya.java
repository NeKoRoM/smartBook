package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes11.dex */
final class zzgya extends zzgxx {
    private final OutputStream zzg;

    zzgya(OutputStream outputStream, int i3) {
        super(i3);
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.zzg = outputStream;
    }

    private final void zzI() throws IOException {
        this.zzg.write(this.zza, 0, this.zzc);
        this.zzc = 0;
    }

    private final void zzJ(int i3) throws IOException {
        if (this.zzb - this.zzc < i3) {
            zzI();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzK() throws IOException {
        if (this.zzc > 0) {
            zzI();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzL(byte b3) throws IOException {
        if (this.zzc == this.zzb) {
            zzI();
        }
        zzc(b3);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzM(int i3, boolean z2) throws IOException {
        zzJ(11);
        zzf(i3 << 3);
        zzc(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzN(int i3, zzgxp zzgxpVar) throws IOException {
        zzu((i3 << 3) | 2);
        zzu(zzgxpVar.zzd());
        zzgxpVar.zzo(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc, com.google.android.gms.internal.ads.zzgxg
    public final void zza(byte[] bArr, int i3, int i4) throws IOException {
        zzr(bArr, i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzh(int i3, int i4) throws IOException {
        zzJ(14);
        zzf((i3 << 3) | 5);
        zzd(i4);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzi(int i3) throws IOException {
        zzJ(4);
        zzd(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzj(int i3, long j3) throws IOException {
        zzJ(18);
        zzf((i3 << 3) | 1);
        zze(j3);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzk(long j3) throws IOException {
        zzJ(8);
        zze(j3);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzl(int i3, int i4) throws IOException {
        zzJ(20);
        zzf(i3 << 3);
        if (i4 >= 0) {
            zzf(i4);
        } else {
            zzg(i4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzm(int i3) throws IOException {
        if (i3 >= 0) {
            zzu(i3);
        } else {
            zzw(i3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    final void zzn(int i3, zzhai zzhaiVar, zzhbb zzhbbVar) throws IOException {
        zzu((i3 << 3) | 2);
        zzu(((zzgwy) zzhaiVar).zzaM(zzhbbVar));
        zzhbbVar.zzj(zzhaiVar, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzo(int i3, zzhai zzhaiVar) throws IOException {
        zzu(11);
        zzt(2, i3);
        zzu(26);
        zzu(zzhaiVar.zzaY());
        zzhaiVar.zzda(this);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzp(int i3, zzgxp zzgxpVar) throws IOException {
        zzu(11);
        zzt(2, i3);
        zzN(3, zzgxpVar);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzq(int i3, String str) throws IOException {
        zzu((i3 << 3) | 2);
        zzx(str);
    }

    public final void zzr(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.zzb;
        int i6 = this.zzc;
        int i7 = i5 - i6;
        if (i7 >= i4) {
            System.arraycopy(bArr, i3, this.zza, i6, i4);
            this.zzc += i4;
            this.zzd += i4;
            return;
        }
        System.arraycopy(bArr, i3, this.zza, i6, i7);
        int i8 = i3 + i7;
        this.zzc = this.zzb;
        this.zzd += i7;
        zzI();
        int i9 = i4 - i7;
        if (i9 <= this.zzb) {
            System.arraycopy(bArr, i8, this.zza, 0, i9);
            this.zzc = i9;
        } else {
            this.zzg.write(bArr, i8, i9);
        }
        this.zzd += i9;
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzs(int i3, int i4) throws IOException {
        zzu((i3 << 3) | i4);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzt(int i3, int i4) throws IOException {
        zzJ(20);
        zzf(i3 << 3);
        zzf(i4);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzu(int i3) throws IOException {
        zzJ(5);
        zzf(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzv(int i3, long j3) throws IOException {
        zzJ(20);
        zzf(i3 << 3);
        zzg(j3);
    }

    @Override // com.google.android.gms.internal.ads.zzgyc
    public final void zzw(long j3) throws IOException {
        zzJ(10);
        zzg(j3);
    }

    public final void zzx(String str) throws IOException {
        int iZze;
        try {
            int length = str.length() * 3;
            int iZzD = zzgyc.zzD(length);
            int i3 = iZzD + length;
            int i4 = this.zzb;
            if (i3 > i4) {
                byte[] bArr = new byte[length];
                int iZzd = zzhbz.zzd(str, bArr, 0, length);
                zzu(iZzd);
                zzr(bArr, 0, iZzd);
                return;
            }
            if (i3 > i4 - this.zzc) {
                zzI();
            }
            int iZzD2 = zzgyc.zzD(str.length());
            int i5 = this.zzc;
            try {
                if (iZzD2 == iZzD) {
                    int i6 = i5 + iZzD2;
                    this.zzc = i6;
                    int iZzd2 = zzhbz.zzd(str, this.zza, i6, this.zzb - i6);
                    this.zzc = i5;
                    iZze = (iZzd2 - i5) - iZzD2;
                    zzf(iZze);
                    this.zzc = iZzd2;
                } else {
                    iZze = zzhbz.zze(str);
                    zzf(iZze);
                    this.zzc = zzhbz.zzd(str, this.zza, this.zzc, iZze);
                }
                this.zzd += iZze;
            } catch (zzhby e3) {
                this.zzd -= this.zzc - i5;
                this.zzc = i5;
                throw e3;
            } catch (ArrayIndexOutOfBoundsException e4) {
                throw new zzgxz(e4);
            }
        } catch (zzhby e5) {
            zzG(str, e5);
        }
    }
}
