package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class zzami implements zzamm {
    private static final byte[] zza = {73, 68, 51};
    private final boolean zzb;
    private final zzec zzc = new zzec(new byte[7], 7);
    private final zzed zzd = new zzed(Arrays.copyOf(zza, 10));

    @Nullable
    private final String zze;
    private final int zzf;
    private String zzg;
    private zzadx zzh;
    private zzadx zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private boolean zzm;
    private boolean zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private boolean zzr;
    private long zzs;
    private int zzt;
    private long zzu;
    private zzadx zzv;
    private long zzw;

    public zzami(boolean z2, @Nullable String str, int i3) {
        zzh();
        this.zzo = -1;
        this.zzp = -1;
        this.zzs = C16907C.TIME_UNSET;
        this.zzu = C16907C.TIME_UNSET;
        this.zzb = z2;
        this.zze = str;
        this.zzf = i3;
    }

    public static boolean zzf(int i3) {
        return (i3 & 65526) == 65520;
    }

    private final void zzg() {
        this.zzn = false;
        zzh();
    }

    private final void zzh() {
        this.zzj = 0;
        this.zzk = 0;
        this.zzl = 256;
    }

    private final void zzi() {
        this.zzj = 3;
        this.zzk = 0;
    }

    private final void zzj(zzadx zzadxVar, long j3, int i3, int i4) {
        this.zzj = 4;
        this.zzk = i3;
        this.zzv = zzadxVar;
        this.zzw = j3;
        this.zzt = i4;
    }

    private final boolean zzk(zzed zzedVar, byte[] bArr, int i3) {
        int iMin = Math.min(zzedVar.zzb(), i3 - this.zzk);
        zzedVar.zzH(bArr, this.zzk, iMin);
        int i4 = this.zzk + iMin;
        this.zzk = i4;
        return i4 == i3;
    }

    private static final boolean zzl(byte b3, byte b4) {
        return zzf((b4 & 255) | 65280);
    }

    private static final boolean zzm(zzed zzedVar, byte[] bArr, int i3) {
        if (zzedVar.zzb() < i3) {
            return false;
        }
        zzedVar.zzH(bArr, 0, i3);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0290  */
    /* JADX WARN: Code duplicated, block: B:110:0x0294  */
    /* JADX WARN: Code duplicated, block: B:112:0x0298  */
    /* JADX WARN: Code duplicated, block: B:114:0x029c  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:118:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:120:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:157:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x02ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x01da  */
    /* JADX WARN: Code duplicated, block: B:73:0x021b  */
    /* JADX WARN: Code duplicated, block: B:75:0x022b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0236  */
    /* JADX WARN: Code duplicated, block: B:79:0x023a  */
    /* JADX WARN: Code duplicated, block: B:81:0x023d  */
    /* JADX WARN: Code duplicated, block: B:86:0x024c  */
    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zza(zzed zzedVar) throws zzbh {
        int i3;
        int i4;
        int i5;
        int iZzd;
        byte[] bArrZzN;
        int iZze;
        int i6;
        byte b3;
        int i7;
        int i8;
        int i9;
        byte b4;
        int i10 = 0;
        int i11 = 2;
        this.zzh.getClass();
        int i12 = zzen.zza;
        while (zzedVar.zzb() > 0) {
            int i13 = this.zzj;
            int i14 = 13;
            if (i13 == 0) {
                byte[] bArrZzN2 = zzedVar.zzN();
                int iZzd2 = zzedVar.zzd();
                int iZze2 = zzedVar.zze();
                while (true) {
                    if (iZzd2 < iZze2) {
                        int i15 = iZzd2 + 1;
                        byte b5 = bArrZzN2[iZzd2];
                        int i16 = b5 & 255;
                        if (this.zzl == 512 && zzl((byte) -1, (byte) i16)) {
                            if (!this.zzn) {
                                int i17 = iZzd2 - 1;
                                zzedVar.zzL(iZzd2);
                                if (zzm(zzedVar, this.zzc.zza, 1)) {
                                    this.zzc.zzl(4);
                                    int iZzd3 = this.zzc.zzd(1);
                                    int i18 = this.zzo;
                                    if (i18 == -1 || iZzd3 == i18) {
                                        if (this.zzp == -1) {
                                            if (zzm(zzedVar, this.zzc.zza, 4)) {
                                                this.zzc.zzl(14);
                                                iZzd = this.zzc.zzd(i14);
                                                if (iZzd >= 7) {
                                                    bArrZzN = zzedVar.zzN();
                                                    iZze = zzedVar.zze();
                                                    i6 = i17 + iZzd;
                                                    if (i6 >= iZze) {
                                                        b3 = bArrZzN[i6];
                                                        if (b3 == -1) {
                                                            i9 = i6 + 1;
                                                            if (i9 != iZze) {
                                                                b4 = bArrZzN[i9];
                                                                if (zzl((byte) -1, b4) || ((b4 & 8) >> 3) != iZzd3) {
                                                                }
                                                            }
                                                        } else if (b3 == 73 || ((i7 = i6 + 1) != iZze && (bArrZzN[i7] != 68 || ((i8 = i6 + 2) != iZze && bArrZzN[i8] != 51)))) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (zzm(zzedVar, this.zzc.zza, 1)) {
                                            this.zzc.zzl(i11);
                                            if (this.zzc.zzd(4) == this.zzp) {
                                                zzedVar.zzL(iZzd2 + 1);
                                                if (zzm(zzedVar, this.zzc.zza, 4)) {
                                                    this.zzc.zzl(14);
                                                    iZzd = this.zzc.zzd(i14);
                                                    if (iZzd >= 7) {
                                                        bArrZzN = zzedVar.zzN();
                                                        iZze = zzedVar.zze();
                                                        i6 = i17 + iZzd;
                                                        if (i6 >= iZze) {
                                                            b3 = bArrZzN[i6];
                                                            if (b3 == -1) {
                                                                i9 = i6 + 1;
                                                                if (i9 != iZze) {
                                                                    b4 = bArrZzN[i9];
                                                                    if (zzl((byte) -1, b4)) {
                                                                    }
                                                                }
                                                            } else if (b3 == 73) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = this.zzl;
                                i4 = i3 | i16;
                                if (i4 != 329) {
                                    i5 = 768;
                                } else if (i4 != 511) {
                                    if (i4 != 836) {
                                        i5 = 1024;
                                    } else if (i4 != 1075) {
                                        this.zzj = 2;
                                        this.zzk = 3;
                                        this.zzt = 0;
                                        this.zzd.zzL(0);
                                        zzedVar.zzL(i15);
                                    } else if (i3 != 256) {
                                        this.zzl = 256;
                                    } else {
                                        iZzd2 = i15;
                                    }
                                    i14 = 13;
                                    i11 = 2;
                                } else {
                                    i5 = 512;
                                }
                                this.zzl = i5;
                                iZzd2 = i15;
                                i14 = 13;
                                i11 = 2;
                            }
                            this.zzq = (b5 & 8) >> 3;
                            this.zzm = 1 == ((b5 & 1) ^ 1);
                            if (this.zzn) {
                                zzi();
                            } else {
                                this.zzj = 1;
                                this.zzk = 0;
                            }
                            zzedVar.zzL(i15);
                        } else {
                            i3 = this.zzl;
                            i4 = i3 | i16;
                            if (i4 != 329) {
                                i5 = 768;
                            } else if (i4 != 511) {
                                if (i4 != 836) {
                                    i5 = 1024;
                                } else if (i4 != 1075) {
                                    this.zzj = 2;
                                    this.zzk = 3;
                                    this.zzt = 0;
                                    this.zzd.zzL(0);
                                    zzedVar.zzL(i15);
                                } else if (i3 != 256) {
                                    this.zzl = 256;
                                } else {
                                    iZzd2 = i15;
                                }
                                i14 = 13;
                                i11 = 2;
                            } else {
                                i5 = 512;
                            }
                            this.zzl = i5;
                            iZzd2 = i15;
                            i14 = 13;
                            i11 = 2;
                        }
                    } else {
                        zzedVar.zzL(iZzd2);
                    }
                    i10 = 0;
                    i11 = 2;
                }
            } else if (i13 != 1) {
                if (i13 != i11) {
                    if (i13 != 3) {
                        int iMin = Math.min(zzedVar.zzb(), this.zzt - this.zzk);
                        this.zzv.zzq(zzedVar, iMin);
                        int i19 = this.zzk + iMin;
                        this.zzk = i19;
                        if (i19 == this.zzt) {
                            zzdb.zzf(this.zzu != C16907C.TIME_UNSET);
                            this.zzv.zzs(this.zzu, 1, this.zzt, 0, null);
                            this.zzu += this.zzw;
                            zzh();
                        }
                    } else {
                        if (zzk(zzedVar, this.zzc.zza, true != this.zzm ? 5 : 7)) {
                            this.zzc.zzl(i10);
                            if (this.zzr) {
                                this.zzc.zzn(10);
                            } else {
                                int iZzd4 = this.zzc.zzd(i11) + 1;
                                if (iZzd4 != i11) {
                                    zzdt.zzf("AdtsReader", "Detected audio object type: " + iZzd4 + ", but assuming AAC LC.");
                                }
                                this.zzc.zzn(5);
                                int iZzd5 = this.zzc.zzd(3);
                                int i20 = this.zzp;
                                byte[] bArr = new byte[i11];
                                bArr[i10] = (byte) (((i20 >> 1) & 7) | 16);
                                bArr[1] = (byte) (((iZzd5 << 3) & 120) | ((i20 << 7) & 128));
                                zzabm zzabmVarZza = zzabo.zza(bArr);
                                zzab zzabVar = new zzab();
                                zzabVar.zzL(this.zzg);
                                zzabVar.zzZ(MimeTypes.AUDIO_AAC);
                                zzabVar.zzA(zzabmVarZza.zzc);
                                zzabVar.zzz(zzabmVarZza.zzb);
                                zzabVar.zzaa(zzabmVarZza.zza);
                                zzabVar.zzM(Collections.singletonList(bArr));
                                zzabVar.zzP(this.zze);
                                zzabVar.zzX(this.zzf);
                                zzad zzadVarZzaf = zzabVar.zzaf();
                                this.zzs = 1024000000 / ((long) zzadVarZzaf.zzD);
                                this.zzh.zzl(zzadVarZzaf);
                                this.zzr = true;
                            }
                            this.zzc.zzn(4);
                            int iZzd6 = this.zzc.zzd(13);
                            zzj(this.zzh, this.zzs, 0, this.zzm ? iZzd6 - 9 : iZzd6 - 7);
                        }
                    }
                } else if (zzk(zzedVar, this.zzd.zzN(), 10)) {
                    this.zzi.zzq(this.zzd, 10);
                    this.zzd.zzL(6);
                    zzj(this.zzi, 0L, 10, this.zzd.zzl() + 10);
                }
            } else if (zzedVar.zzb() != 0) {
                zzec zzecVar = this.zzc;
                zzecVar.zza[i10] = zzedVar.zzN()[zzedVar.zzd()];
                zzecVar.zzl(i11);
                int iZzd7 = this.zzc.zzd(4);
                int i21 = this.zzp;
                if (i21 == -1 || iZzd7 == i21) {
                    if (!this.zzn) {
                        this.zzn = true;
                        this.zzo = this.zzq;
                        this.zzp = iZzd7;
                    }
                    zzi();
                } else {
                    zzg();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzb(zzacu zzacuVar, zzaoa zzaoaVar) {
        zzaoaVar.zzc();
        this.zzg = zzaoaVar.zzb();
        zzadx zzadxVarZzw = zzacuVar.zzw(zzaoaVar.zza(), 1);
        this.zzh = zzadxVarZzw;
        this.zzv = zzadxVarZzw;
        if (!this.zzb) {
            this.zzi = new zzacm();
            return;
        }
        zzaoaVar.zzc();
        zzadx zzadxVarZzw2 = zzacuVar.zzw(zzaoaVar.zza(), 5);
        this.zzi = zzadxVarZzw2;
        zzab zzabVar = new zzab();
        zzabVar.zzL(zzaoaVar.zzb());
        zzabVar.zzZ(MimeTypes.APPLICATION_ID3);
        zzadxVarZzw2.zzl(zzabVar.zzaf());
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzc(boolean z2) {
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzd(long j3, int i3) {
        this.zzu = j3;
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zze() {
        this.zzu = C16907C.TIME_UNSET;
        zzg();
    }
}
