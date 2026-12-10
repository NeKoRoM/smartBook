package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzamk implements zzamm {
    private final zzed zza;

    @Nullable
    private final String zzc;
    private final int zzd;
    private String zze;
    private zzadx zzf;
    private int zzh;
    private int zzi;
    private long zzj;
    private zzad zzk;
    private int zzl;
    private int zzm;
    private int zzg = 0;
    private long zzp = C16907C.TIME_UNSET;
    private final AtomicInteger zzb = new AtomicInteger();
    private int zzn = -1;
    private int zzo = -1;

    public zzamk(@Nullable String str, int i3, int i4) {
        this.zza = new zzed(new byte[i4]);
        this.zzc = str;
        this.zzd = i3;
    }

    @RequiresNonNull
    private final void zzf(zzaco zzacoVar) {
        int i3;
        int i4 = zzacoVar.zzb;
        if (i4 == -2147483647 || (i3 = zzacoVar.zzc) == -1) {
            return;
        }
        zzad zzadVar = this.zzk;
        if (zzadVar != null && i3 == zzadVar.zzC && i4 == zzadVar.zzD && Objects.equals(zzacoVar.zza, zzadVar.zzo)) {
            return;
        }
        zzad zzadVar2 = this.zzk;
        zzab zzabVar = zzadVar2 == null ? new zzab() : zzadVar2.zzb();
        zzabVar.zzL(this.zze);
        zzabVar.zzZ(zzacoVar.zza);
        zzabVar.zzz(zzacoVar.zzc);
        zzabVar.zzaa(zzacoVar.zzb);
        zzabVar.zzP(this.zzc);
        zzabVar.zzX(this.zzd);
        zzad zzadVarZzaf = zzabVar.zzaf();
        this.zzk = zzadVarZzaf;
        this.zzf.zzl(zzadVarZzaf);
    }

    private final boolean zzg(zzed zzedVar, byte[] bArr, int i3) {
        int iMin = Math.min(zzedVar.zzb(), i3 - this.zzh);
        zzedVar.zzH(bArr, this.zzh, iMin);
        int i4 = this.zzh + iMin;
        this.zzh = i4;
        return i4 == i3;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01de  */
    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zza(zzed zzedVar) throws zzbh {
        int i3;
        int i4;
        byte b3;
        boolean z2;
        int i5;
        int i6;
        byte b4;
        int i7;
        byte b5;
        int i8;
        int i9;
        byte b6;
        int i10;
        zzdb.zzb(this.zzf);
        while (zzedVar.zzb() > 0) {
            int i11 = this.zzg;
            if (i11 == 0) {
                while (zzedVar.zzb() > 0) {
                    int i12 = this.zzi << 8;
                    this.zzi = i12;
                    int iZzm = i12 | zzedVar.zzm();
                    this.zzi = iZzm;
                    int i13 = zzacq.zza;
                    if (iZzm == 2147385345 || iZzm == -25230976 || iZzm == 536864768 || iZzm == -14745368) {
                        i10 = 1;
                    } else if (iZzm == 1683496997 || iZzm == 622876772) {
                        i10 = 2;
                    } else if (iZzm == 1078008818 || iZzm == -233094848) {
                        i10 = 3;
                    } else {
                        i10 = (iZzm == 1908687592 || iZzm == -398277519) ? 4 : 0;
                    }
                    this.zzm = i10;
                    if (i10 != 0) {
                        byte[] bArrZzN = this.zza.zzN();
                        int i14 = this.zzi;
                        bArrZzN[0] = (byte) ((i14 >> 24) & 255);
                        bArrZzN[1] = (byte) ((i14 >> 16) & 255);
                        bArrZzN[2] = (byte) ((i14 >> 8) & 255);
                        bArrZzN[3] = (byte) (i14 & 255);
                        this.zzh = 4;
                        this.zzi = 0;
                        if (i10 != 3 && i10 != 4) {
                            if (i10 != 1) {
                                this.zzg = 2;
                                break;
                            } else {
                                this.zzg = 1;
                                break;
                            }
                        }
                        this.zzg = 4;
                        break;
                    }
                }
            } else if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                int iMin = Math.min(zzedVar.zzb(), this.zzl - this.zzh);
                                this.zzf.zzq(zzedVar, iMin);
                                int i15 = this.zzh + iMin;
                                this.zzh = i15;
                                if (i15 == this.zzl) {
                                    zzdb.zzf(this.zzp != C16907C.TIME_UNSET);
                                    this.zzf.zzs(this.zzp, this.zzm == 4 ? 0 : 1, this.zzl, 0, null);
                                    this.zzp += this.zzj;
                                    this.zzg = 0;
                                }
                            } else if (zzg(zzedVar, this.zza.zzN(), this.zzo)) {
                                zzaco zzacoVarZze = zzacq.zze(this.zza.zzN(), this.zzb);
                                if (this.zzm == 3) {
                                    zzf(zzacoVarZze);
                                }
                                this.zzl = zzacoVarZze.zzd;
                                long j3 = zzacoVarZze.zze;
                                this.zzj = j3 != C16907C.TIME_UNSET ? j3 : 0L;
                                this.zza.zzL(0);
                                this.zzf.zzq(this.zza, this.zzo);
                                this.zzg = 6;
                            }
                        } else if (zzg(zzedVar, this.zza.zzN(), 6)) {
                            int iZzb = zzacq.zzb(this.zza.zzN());
                            this.zzo = iZzb;
                            int i16 = this.zzh;
                            if (i16 > iZzb) {
                                int i17 = i16 - iZzb;
                                this.zzh = i16 - i17;
                                zzedVar.zzL(zzedVar.zzd() - i17);
                            }
                            this.zzg = 5;
                        }
                    } else if (zzg(zzedVar, this.zza.zzN(), this.zzn)) {
                        zzaco zzacoVarZzd = zzacq.zzd(this.zza.zzN());
                        zzf(zzacoVarZzd);
                        this.zzl = zzacoVarZzd.zzd;
                        long j4 = zzacoVarZzd.zze;
                        this.zzj = j4 != C16907C.TIME_UNSET ? j4 : 0L;
                        this.zza.zzL(0);
                        this.zzf.zzq(this.zza, this.zzn);
                        this.zzg = 6;
                    }
                } else if (zzg(zzedVar, this.zza.zzN(), 7)) {
                    this.zzn = zzacq.zza(this.zza.zzN());
                    this.zzg = 3;
                }
            } else if (zzg(zzedVar, this.zza.zzN(), 18)) {
                byte[] bArrZzN2 = this.zza.zzN();
                if (this.zzk == null) {
                    zzad zzadVarZzc = zzacq.zzc(bArrZzN2, this.zze, this.zzc, this.zzd, null);
                    this.zzk = zzadVarZzc;
                    this.zzf.zzl(zzadVarZzc);
                }
                int i18 = zzacq.zza;
                byte b7 = bArrZzN2[0];
                if (b7 != -2) {
                    if (b7 == -1) {
                        i8 = (3 & bArrZzN2[7]) << 12;
                        i9 = (bArrZzN2[6] & 255) << 4;
                        b6 = bArrZzN2[9];
                    } else if (b7 != 31) {
                        i3 = (bArrZzN2[5] & 3) << 12;
                        i4 = (bArrZzN2[6] & 255) << 4;
                        b3 = bArrZzN2[7];
                    } else {
                        i8 = (3 & bArrZzN2[6]) << 12;
                        i9 = (bArrZzN2[7] & 255) << 4;
                        b6 = bArrZzN2[8];
                    }
                    i5 = (i8 | i9 | ((b6 & 60) >> 2)) + 1;
                    z2 = true;
                    if (z2) {
                        i5 = (i5 * 16) / 14;
                    }
                    this.zzl = i5;
                    if (b7 != -2) {
                        if (b7 != -1) {
                            i6 = (bArrZzN2[4] & 7) << 4;
                            b5 = bArrZzN2[7];
                        } else if (b7 != 31) {
                            i6 = (bArrZzN2[4] & 1) << 6;
                            b4 = bArrZzN2[5];
                        } else {
                            i6 = (bArrZzN2[5] & 7) << 4;
                            b5 = bArrZzN2[6];
                        }
                        i7 = b5 & 60;
                        this.zzj = zzgcr.zzb(zzen.zzt((((i7 >> 2) | i6) + 1) * 32, this.zzk.zzD));
                        this.zza.zzL(0);
                        this.zzf.zzq(this.zza, 18);
                        this.zzg = 6;
                    } else {
                        i6 = (bArrZzN2[5] & 1) << 6;
                        b4 = bArrZzN2[4];
                    }
                    i7 = b4 & 252;
                    this.zzj = zzgcr.zzb(zzen.zzt((((i7 >> 2) | i6) + 1) * 32, this.zzk.zzD));
                    this.zza.zzL(0);
                    this.zzf.zzq(this.zza, 18);
                    this.zzg = 6;
                } else {
                    i3 = (3 & bArrZzN2[4]) << 12;
                    i4 = (bArrZzN2[7] & 255) << 4;
                    b3 = bArrZzN2[6];
                }
                i5 = (i3 | i4 | ((b3 & 240) >> 4)) + 1;
                z2 = false;
                if (z2) {
                    i5 = (i5 * 16) / 14;
                }
                this.zzl = i5;
                if (b7 != -2) {
                    if (b7 != -1) {
                        i6 = (bArrZzN2[4] & 7) << 4;
                        b5 = bArrZzN2[7];
                    } else if (b7 != 31) {
                        i6 = (bArrZzN2[4] & 1) << 6;
                        b4 = bArrZzN2[5];
                    } else {
                        i6 = (bArrZzN2[5] & 7) << 4;
                        b5 = bArrZzN2[6];
                    }
                    i7 = b5 & 60;
                    this.zzj = zzgcr.zzb(zzen.zzt((((i7 >> 2) | i6) + 1) * 32, this.zzk.zzD));
                    this.zza.zzL(0);
                    this.zzf.zzq(this.zza, 18);
                    this.zzg = 6;
                } else {
                    i6 = (bArrZzN2[5] & 1) << 6;
                    b4 = bArrZzN2[4];
                }
                i7 = b4 & 252;
                this.zzj = zzgcr.zzb(zzen.zzt((((i7 >> 2) | i6) + 1) * 32, this.zzk.zzD));
                this.zza.zzL(0);
                this.zzf.zzq(this.zza, 18);
                this.zzg = 6;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzb(zzacu zzacuVar, zzaoa zzaoaVar) {
        zzaoaVar.zzc();
        this.zze = zzaoaVar.zzb();
        this.zzf = zzacuVar.zzw(zzaoaVar.zza(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzc(boolean z2) {
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzd(long j3, int i3) {
        this.zzp = j3;
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zze() {
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = 0;
        this.zzp = C16907C.TIME_UNSET;
        this.zzb.set(0);
    }
}
