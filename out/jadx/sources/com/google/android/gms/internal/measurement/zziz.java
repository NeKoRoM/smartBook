package com.google.android.gms.internal.measurement;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class zziz extends zziw {
    private final byte[] zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    private zziz(byte[] bArr, int i3, int i4, boolean z2) {
        super();
        this.zzj = Integer.MAX_VALUE;
        this.zzd = bArr;
        this.zze = i4 + i3;
        this.zzg = i3;
        this.zzh = i3;
    }

    private final void zzaa() {
        int i3 = this.zze + this.zzf;
        this.zze = i3;
        int i4 = i3 - this.zzh;
        int i5 = this.zzj;
        if (i4 <= i5) {
            this.zzf = 0;
            return;
        }
        int i6 = i4 - i5;
        this.zzf = i6;
        this.zze = i3 - i6;
    }

    private final void zzf(int i3) throws IOException {
        if (i3 >= 0) {
            int i4 = this.zze;
            int i5 = this.zzg;
            if (i3 <= i4 - i5) {
                this.zzg = i5 + i3;
                return;
            }
        }
        if (i3 >= 0) {
            throw zzkb.zzi();
        }
        throw zzkb.zzf();
    }

    private final byte zzv() throws IOException {
        int i3 = this.zzg;
        if (i3 == this.zze) {
            throw zzkb.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i3 + 1;
        return bArr[i3];
    }

    private final int zzw() throws IOException {
        int i3 = this.zzg;
        if (this.zze - i3 < 4) {
            throw zzkb.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i3 + 4;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    private final int zzx() throws IOException {
        int i3;
        int i4 = this.zzg;
        int i5 = this.zze;
        if (i5 != i4) {
            byte[] bArr = this.zzd;
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.zzg = i6;
                return b3;
            }
            if (i5 - i6 >= 9) {
                int i7 = i4 + 2;
                int i8 = (bArr[i6] << 7) ^ b3;
                if (i8 < 0) {
                    i3 = i8 ^ (-128);
                } else {
                    int i9 = i4 + 3;
                    int i10 = (bArr[i7] << Ascii.f52490SO) ^ i8;
                    if (i10 >= 0) {
                        i3 = i10 ^ 16256;
                    } else {
                        int i11 = i4 + 4;
                        int i12 = i10 ^ (bArr[i9] << Ascii.NAK);
                        if (i12 < 0) {
                            i3 = (-2080896) ^ i12;
                        } else {
                            i9 = i4 + 5;
                            byte b4 = bArr[i11];
                            int i13 = (i12 ^ (b4 << Ascii.f52483FS)) ^ 266354560;
                            if (b4 < 0) {
                                i11 = i4 + 6;
                                if (bArr[i9] < 0) {
                                    i9 = i4 + 7;
                                    if (bArr[i11] < 0) {
                                        i11 = i4 + 8;
                                        if (bArr[i9] < 0) {
                                            i9 = i4 + 9;
                                            if (bArr[i11] < 0) {
                                                int i14 = i4 + 10;
                                                if (bArr[i9] >= 0) {
                                                    i7 = i14;
                                                    i3 = i13;
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = i13;
                            }
                            i3 = i13;
                        }
                        i7 = i11;
                    }
                    i7 = i9;
                }
                this.zzg = i7;
                return i3;
            }
        }
        return (int) zzm();
    }

    private final long zzy() throws IOException {
        int i3 = this.zzg;
        if (this.zze - i3 < 8) {
            throw zzkb.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i3 + 8;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    private final long zzz() throws IOException {
        long j3;
        long j4;
        long j5;
        int i3 = this.zzg;
        int i4 = this.zze;
        if (i4 != i3) {
            byte[] bArr = this.zzd;
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.zzg = i5;
                return b3;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b3;
                if (i7 < 0) {
                    j3 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << Ascii.f52490SO) ^ i7;
                    if (i9 >= 0) {
                        j3 = i9 ^ 16256;
                        i6 = i8;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << Ascii.NAK);
                        if (i11 < 0) {
                            long j6 = (-2080896) ^ i11;
                            i6 = i10;
                            j3 = j6;
                        } else {
                            long j7 = i11;
                            i6 = i3 + 5;
                            long j8 = j7 ^ (((long) bArr[i10]) << 28);
                            if (j8 >= 0) {
                                j5 = 266354560;
                            } else {
                                int i12 = i3 + 6;
                                long j9 = j8 ^ (((long) bArr[i6]) << 35);
                                if (j9 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    i6 = i3 + 7;
                                    j8 = j9 ^ (((long) bArr[i12]) << 42);
                                    if (j8 >= 0) {
                                        j5 = 4363953127296L;
                                    } else {
                                        i12 = i3 + 8;
                                        j9 = j8 ^ (((long) bArr[i6]) << 49);
                                        if (j9 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            i6 = i3 + 9;
                                            long j10 = (j9 ^ (((long) bArr[i12]) << 56)) ^ 71499008037633920L;
                                            if (j10 < 0) {
                                                int i13 = i3 + 10;
                                                if (bArr[i6] >= 0) {
                                                    i6 = i13;
                                                }
                                            }
                                            j3 = j10;
                                        }
                                    }
                                }
                                j3 = j9 ^ j4;
                                i6 = i12;
                            }
                            j3 = j8 ^ j5;
                        }
                    }
                }
                this.zzg = i6;
                return j3;
            }
        }
        return zzm();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzy());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzw());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzb(int i3) throws zzkb {
        if (i3 < 0) {
            throw zzkb.zzf();
        }
        int iZzc = i3 + zzc();
        if (iZzc < 0) {
            throw zzkb.zzg();
        }
        int i4 = this.zzj;
        if (iZzc > i4) {
            throw zzkb.zzi();
        }
        this.zzj = iZzc;
        zzaa();
        return i4;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzc() {
        return this.zzg - this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final void zzc(int i3) throws zzkb {
        if (this.zzi != i3) {
            throw zzkb.zzb();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzd() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final void zzd(int i3) {
        this.zzj = i3;
        zzaa();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zze() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final boolean zze(int i3) throws IOException {
        boolean zZze;
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 == 0) {
            if (this.zze - this.zzg < 10) {
                while (i5 < 10) {
                    if (zzv() < 0) {
                        i5++;
                    }
                }
                throw zzkb.zze();
            }
            while (i5 < 10) {
                byte[] bArr = this.zzd;
                int i6 = this.zzg;
                this.zzg = i6 + 1;
                if (bArr[i6] < 0) {
                    i5++;
                }
            }
            throw zzkb.zze();
            return true;
        }
        if (i4 == 1) {
            zzf(8);
            return true;
        }
        if (i4 == 2) {
            zzf(zzx());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw zzkb.zza();
            }
            zzf(4);
            return true;
        }
        do {
            int iZzi = zzi();
            if (iZzi == 0) {
                break;
            }
            int i7 = this.zza;
            if (i7 >= this.zzb) {
                throw zzkb.zzh();
            }
            this.zza = i7 + 1;
            zZze = zze(iZzi);
            this.zza--;
        } while (zZze);
        zzc(((i3 >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzf() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzg() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzh() throws IOException {
        return zziw.zza(zzx());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzi() throws IOException {
        if (zzt()) {
            this.zzi = 0;
            return 0;
        }
        int iZzx = zzx();
        this.zzi = iZzx;
        if ((iZzx >>> 3) != 0) {
            return iZzx;
        }
        throw zzkb.zzc();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzj() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzk() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzl() throws IOException {
        return zzz();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    final long zzm() throws IOException {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            byte bZzv = zzv();
            j3 |= ((long) (bZzv & Ascii.DEL)) << i3;
            if ((bZzv & 128) == 0) {
                return j3;
            }
        }
        throw zzkb.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzn() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzo() throws IOException {
        return zziw.zza(zzz());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzp() throws IOException {
        return zzz();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    @Override // com.google.android.gms.internal.measurement.zziw
    public final zzik zzq() throws IOException {
        byte[] bArrCopyOfRange;
        int iZzx = zzx();
        if (iZzx > 0) {
            int i3 = this.zze;
            int i4 = this.zzg;
            if (iZzx <= i3 - i4) {
                zzik zzikVarZza = zzik.zza(this.zzd, i4, iZzx);
                this.zzg += iZzx;
                return zzikVarZza;
            }
        }
        if (iZzx == 0) {
            return zzik.zza;
        }
        if (iZzx > 0) {
            int i5 = this.zze;
            int i6 = this.zzg;
            if (iZzx <= i5 - i6) {
                int i7 = iZzx + i6;
                this.zzg = i7;
                bArrCopyOfRange = Arrays.copyOfRange(this.zzd, i6, i7);
            } else {
                if (iZzx <= 0) {
                    throw zzkb.zzi();
                }
                if (iZzx == 0) {
                    throw zzkb.zzf();
                }
                bArrCopyOfRange = zzjv.zzb;
            }
        } else {
            if (iZzx <= 0) {
                throw zzkb.zzi();
            }
            if (iZzx == 0) {
                throw zzkb.zzf();
            }
            bArrCopyOfRange = zzjv.zzb;
        }
        return zzik.zzb(bArrCopyOfRange);
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final String zzr() throws IOException {
        int iZzx = zzx();
        if (iZzx > 0) {
            int i3 = this.zze;
            int i4 = this.zzg;
            if (iZzx <= i3 - i4) {
                String str = new String(this.zzd, i4, iZzx, zzjv.zza);
                this.zzg += iZzx;
                return str;
            }
        }
        if (iZzx == 0) {
            return "";
        }
        if (iZzx < 0) {
            throw zzkb.zzf();
        }
        throw zzkb.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final String zzs() throws IOException {
        int iZzx = zzx();
        if (iZzx > 0) {
            int i3 = this.zze;
            int i4 = this.zzg;
            if (iZzx <= i3 - i4) {
                String strZzb = zzmp.zzb(this.zzd, i4, iZzx);
                this.zzg += iZzx;
                return strZzb;
            }
        }
        if (iZzx == 0) {
            return "";
        }
        if (iZzx <= 0) {
            throw zzkb.zzf();
        }
        throw zzkb.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final boolean zzt() throws IOException {
        return this.zzg == this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final boolean zzu() throws IOException {
        return zzz() != 0;
    }
}
