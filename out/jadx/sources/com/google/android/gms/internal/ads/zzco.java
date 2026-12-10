package com.google.android.gms.internal.ads;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
final class zzco {
    private final int zza;
    private final int zzb;
    private final float zzc;
    private final float zzd;
    private final float zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final short[] zzi;
    private short[] zzj;
    private int zzk;
    private short[] zzl;
    private int zzm;
    private short[] zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private int zzu;
    private int zzv;

    public zzco(int i3, int i4, float f3, float f4, int i5) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = f3;
        this.zzd = f4;
        this.zze = i3 / i5;
        this.zzf = i3 / CommonGatewayClient.CODE_400;
        int i6 = i3 / 65;
        this.zzg = i6;
        int i7 = i6 + i6;
        this.zzh = i7;
        this.zzi = new short[i7];
        int i8 = i7 * i4;
        this.zzj = new short[i8];
        this.zzl = new short[i8];
        this.zzn = new short[i8];
    }

    private final int zzg(short[] sArr, int i3, int i4, int i5) {
        int i6 = 1;
        int i7 = 255;
        int i8 = 0;
        int i9 = 0;
        while (i4 <= i5) {
            int iAbs = 0;
            for (int i10 = 0; i10 < i4; i10++) {
                int i11 = this.zzb * i3;
                iAbs += Math.abs(sArr[i11 + i10] - sArr[(i11 + i4) + i10]);
            }
            int i12 = iAbs * i8;
            int i13 = i6 * i4;
            if (i12 < i13) {
                i6 = iAbs;
            }
            if (i12 < i13) {
                i8 = i4;
            }
            int i14 = iAbs * i7;
            int i15 = i9 * i4;
            if (i14 > i15) {
                i9 = iAbs;
            }
            if (i14 > i15) {
                i7 = i4;
            }
            i4++;
        }
        this.zzu = i6 / i8;
        this.zzv = i9 / i7;
        return i8;
    }

    private final void zzh(short[] sArr, int i3, int i4) {
        short[] sArrZzl = zzl(this.zzl, this.zzm, i4);
        this.zzl = sArrZzl;
        int i5 = this.zzm;
        int i6 = this.zzb;
        System.arraycopy(sArr, i3 * i6, sArrZzl, i5 * i6, i4 * i6);
        this.zzm += i4;
    }

    private final void zzi(short[] sArr, int i3, int i4) {
        int i5;
        for (int i6 = 0; i6 < this.zzh / i4; i6++) {
            int i7 = 0;
            int i8 = 0;
            while (true) {
                int i9 = this.zzb;
                i5 = i9 * i4;
                if (i7 < i5) {
                    i8 += sArr[(i9 * i3) + (i5 * i6) + i7];
                    i7++;
                }
            }
            this.zzi[i6] = (short) (i8 / i5);
        }
    }

    private static void zzj(int i3, int i4, short[] sArr, int i5, short[] sArr2, int i6, short[] sArr3, int i7) {
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = (i6 * i4) + i8;
            int i10 = (i7 * i4) + i8;
            int i11 = (i5 * i4) + i8;
            for (int i12 = 0; i12 < i3; i12++) {
                sArr[i11] = (short) (((sArr2[i9] * (i3 - i12)) + (sArr3[i10] * i12)) / i3);
                i11 += i4;
                i9 += i4;
                i10 += i4;
            }
        }
    }

    private final void zzk() {
        int iZzg;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        float f3 = this.zzc / this.zzd;
        double d3 = f3;
        int i10 = this.zzm;
        if (d3 > 1.00001d || d3 < 0.99999d) {
            int i11 = this.zzk;
            if (i11 >= this.zzh) {
                int i12 = 0;
                do {
                    int i13 = this.zzr;
                    if (i13 > 0) {
                        int iMin = Math.min(this.zzh, i13);
                        zzh(this.zzj, i12, iMin);
                        this.zzr -= iMin;
                        i12 += iMin;
                    } else {
                        short[] sArr = this.zzj;
                        int i14 = this.zza;
                        int i15 = i14 > 4000 ? i14 / 4000 : 1;
                        if (this.zzb == 1 && i15 == 1) {
                            iZzg = zzg(sArr, i12, this.zzf, this.zzg);
                        } else {
                            zzi(sArr, i12, i15);
                            int iZzg2 = zzg(this.zzi, 0, this.zzf / i15, this.zzg / i15);
                            if (i15 != 1) {
                                int i16 = iZzg2 * i15;
                                int i17 = i15 * 4;
                                int i18 = this.zzf;
                                int i19 = i16 - i17;
                                if (i19 >= i18) {
                                    i18 = i19;
                                }
                                int i20 = i16 + i17;
                                int i21 = this.zzg;
                                if (i20 > i21) {
                                    i20 = i21;
                                }
                                if (this.zzb == 1) {
                                    iZzg = zzg(sArr, i12, i18, i20);
                                } else {
                                    zzi(sArr, i12, 1);
                                    iZzg = zzg(this.zzi, 0, i18, i20);
                                }
                            } else {
                                iZzg = iZzg2;
                            }
                        }
                        int i22 = this.zzu;
                        int i23 = (i22 == 0 || (i5 = this.zzs) == 0 || this.zzv > i22 * 3 || i22 + i22 <= this.zzt * 3) ? iZzg : i5;
                        int i24 = i12 + i23;
                        this.zzt = i22;
                        this.zzs = iZzg;
                        float f4 = i23;
                        if (d3 > 1.0d) {
                            short[] sArr2 = this.zzj;
                            float f5 = (-1.0f) + f3;
                            if (f3 >= 2.0f) {
                                i4 = (int) (f4 / f5);
                            } else {
                                this.zzr = (int) ((f4 * (2.0f - f3)) / f5);
                                i4 = i23;
                            }
                            short[] sArrZzl = zzl(this.zzl, this.zzm, i4);
                            this.zzl = sArrZzl;
                            int i25 = i4;
                            zzj(i4, this.zzb, sArrZzl, this.zzm, sArr2, i12, sArr2, i24);
                            this.zzm += i25;
                            i12 += i23 + i25;
                        } else {
                            int i26 = i23;
                            short[] sArr3 = this.zzj;
                            float f6 = 1.0f - f3;
                            if (f3 < 0.5f) {
                                i3 = (int) ((f4 * f3) / f6);
                            } else {
                                this.zzr = (int) ((f4 * ((f3 + f3) - 1.0f)) / f6);
                                i3 = i26;
                            }
                            int i27 = i26 + i3;
                            short[] sArrZzl2 = zzl(this.zzl, this.zzm, i27);
                            this.zzl = sArrZzl2;
                            int i28 = this.zzb;
                            System.arraycopy(sArr3, i12 * i28, sArrZzl2, this.zzm * i28, i28 * i26);
                            zzj(i3, this.zzb, this.zzl, this.zzm + i26, sArr3, i24, sArr3, i12);
                            this.zzm += i27;
                            i12 += i3;
                        }
                    }
                } while (this.zzh + i12 <= i11);
                int i29 = this.zzk - i12;
                short[] sArr4 = this.zzj;
                int i30 = this.zzb;
                System.arraycopy(sArr4, i12 * i30, sArr4, 0, i30 * i29);
                this.zzk = i29;
            }
        } else {
            zzh(this.zzj, 0, this.zzk);
            this.zzk = 0;
        }
        float f7 = this.zze * this.zzd;
        if (f7 == 1.0f || this.zzm == i10) {
            return;
        }
        int i31 = this.zza;
        int i32 = (int) (i31 / f7);
        while (true) {
            if (i32 <= 16384 && i31 <= 16384) {
                break;
            }
            i32 /= 2;
            i31 /= 2;
        }
        int i33 = this.zzm - i10;
        short[] sArrZzl3 = zzl(this.zzn, this.zzo, i33);
        this.zzn = sArrZzl3;
        short[] sArr5 = this.zzl;
        int i34 = this.zzb;
        System.arraycopy(sArr5, i10 * i34, sArrZzl3, this.zzo * i34, i34 * i33);
        this.zzm = i10;
        this.zzo += i33;
        int i35 = 0;
        while (true) {
            i6 = this.zzo;
            i7 = i6 - 1;
            if (i35 >= i7) {
                break;
            }
            while (true) {
                i8 = this.zzp + 1;
                int i36 = i8 * i32;
                i9 = this.zzq;
                if (i36 <= i9 * i31) {
                    break;
                }
                this.zzl = zzl(this.zzl, this.zzm, 1);
                int i37 = 0;
                while (true) {
                    int i38 = this.zzb;
                    if (i37 < i38) {
                        short[] sArr6 = this.zzl;
                        int i39 = this.zzm * i38;
                        short[] sArr7 = this.zzn;
                        int i40 = (i35 * i38) + i37;
                        short s2 = sArr7[i40];
                        short s3 = sArr7[i40 + i38];
                        int i41 = this.zzq * i31;
                        int i42 = this.zzp;
                        int i43 = i42 * i32;
                        int i44 = (i42 + 1) * i32;
                        int i45 = i44 - i41;
                        int i46 = i44 - i43;
                        sArr6[i39 + i37] = (short) (((s2 * i45) + ((i46 - i45) * s3)) / i46);
                        i37++;
                    }
                }
                this.zzq++;
                this.zzm++;
            }
            this.zzp = i8;
            if (i8 == i31) {
                this.zzp = 0;
                zzdb.zzf(i9 == i32);
                this.zzq = 0;
            }
            i35++;
        }
        if (i7 != 0) {
            short[] sArr8 = this.zzn;
            int i47 = this.zzb;
            System.arraycopy(sArr8, i7 * i47, sArr8, 0, (i6 - i7) * i47);
            this.zzo -= i7;
        }
    }

    private final short[] zzl(short[] sArr, int i3, int i4) {
        int length = sArr.length;
        int i5 = this.zzb;
        int i6 = length / i5;
        return i3 + i4 <= i6 ? sArr : Arrays.copyOf(sArr, (((i6 * 3) / 2) + i4) * i5);
    }

    public final int zza() {
        int i3 = this.zzm * this.zzb;
        return i3 + i3;
    }

    public final int zzb() {
        int i3 = this.zzk * this.zzb;
        return i3 + i3;
    }

    public final void zzc() {
        this.zzk = 0;
        this.zzm = 0;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = 0;
        this.zzu = 0;
        this.zzv = 0;
    }

    public final void zzd(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.zzb, this.zzm);
        shortBuffer.put(this.zzl, 0, this.zzb * iMin);
        int i3 = this.zzm - iMin;
        this.zzm = i3;
        int i4 = this.zzb;
        short[] sArr = this.zzl;
        System.arraycopy(sArr, iMin * i4, sArr, 0, i3 * i4);
    }

    public final void zze() {
        int i3;
        int i4 = this.zzk;
        int i5 = this.zzm;
        float f3 = this.zzo;
        float f4 = this.zzc;
        float f5 = this.zze;
        float f6 = this.zzd;
        int i6 = i5 + ((int) ((((i4 / (f4 / f6)) + f3) / (f5 * f6)) + 0.5f));
        int i7 = this.zzh;
        this.zzj = zzl(this.zzj, i4, i7 + i7 + i4);
        int i8 = 0;
        while (true) {
            int i9 = this.zzh;
            int i10 = this.zzb;
            i3 = i9 + i9;
            if (i8 >= i3 * i10) {
                break;
            }
            this.zzj[(i10 * i4) + i8] = 0;
            i8++;
        }
        this.zzk += i3;
        zzk();
        if (this.zzm > i6) {
            this.zzm = i6;
        }
        this.zzk = 0;
        this.zzr = 0;
        this.zzo = 0;
    }

    public final void zzf(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i3 = this.zzb;
        int i4 = iRemaining / i3;
        int i5 = i3 * i4;
        short[] sArrZzl = zzl(this.zzj, this.zzk, i4);
        this.zzj = sArrZzl;
        shortBuffer.get(sArrZzl, this.zzk * this.zzb, (i5 + i5) / 2);
        this.zzk += i4;
        zzk();
    }
}
