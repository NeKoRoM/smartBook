package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public final class zzamx implements zzamm {

    @Nullable
    private final String zza;
    private final int zzb;
    private final zzed zzc;
    private final zzec zzd;
    private zzadx zze;
    private String zzf;
    private zzad zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private long zzl;
    private boolean zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private boolean zzq;
    private long zzr;
    private int zzs;
    private long zzt;
    private int zzu;

    @Nullable
    private String zzv;

    public zzamx(@Nullable String str, int i3) {
        this.zza = str;
        this.zzb = i3;
        zzed zzedVar = new zzed(1024);
        this.zzc = zzedVar;
        byte[] bArrZzN = zzedVar.zzN();
        this.zzd = new zzec(bArrZzN, bArrZzN.length);
        this.zzl = C16907C.TIME_UNSET;
    }

    private final int zzf(zzec zzecVar) throws zzbh {
        int iZza = zzecVar.zza();
        zzabm zzabmVarZzb = zzabo.zzb(zzecVar, true);
        this.zzv = zzabmVarZzb.zzc;
        this.zzs = zzabmVarZzb.zza;
        this.zzu = zzabmVarZzb.zzb;
        return iZza - zzecVar.zza();
    }

    private static long zzg(zzec zzecVar) {
        return zzecVar.zzd((zzecVar.zzd(2) + 1) * 8);
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zza(zzed zzedVar) throws zzbh {
        int i3;
        int i4;
        int iZzd;
        boolean zZzp;
        zzdb.zzb(this.zze);
        while (zzedVar.zzb() > 0) {
            int i5 = this.zzh;
            if (i5 != 0) {
                if (i5 == 1) {
                    int iZzm = zzedVar.zzm();
                    if ((iZzm & 224) == 224) {
                        this.zzk = iZzm;
                        this.zzh = 2;
                    } else if (iZzm != 86) {
                        this.zzh = 0;
                    }
                } else if (i5 != 2) {
                    int iMin = Math.min(zzedVar.zzb(), this.zzj - this.zzi);
                    zzedVar.zzH(this.zzd.zza, this.zzi, iMin);
                    int i6 = this.zzi + iMin;
                    this.zzi = i6;
                    if (i6 == this.zzj) {
                        this.zzd.zzl(0);
                        zzec zzecVar = this.zzd;
                        if (zzecVar.zzp()) {
                            if (this.zzm) {
                            }
                            this.zzh = 0;
                        } else {
                            this.zzm = true;
                            int iZzd2 = zzecVar.zzd(1);
                            if (iZzd2 == 1) {
                                iZzd = zzecVar.zzd(1);
                                i4 = 1;
                            } else {
                                i4 = iZzd2;
                                iZzd = 0;
                            }
                            this.zzn = iZzd;
                            if (iZzd != 0) {
                                throw zzbh.zza(null, null);
                            }
                            if (i4 == 1) {
                                zzg(zzecVar);
                                i4 = 1;
                            }
                            if (!zzecVar.zzp()) {
                                throw zzbh.zza(null, null);
                            }
                            this.zzo = zzecVar.zzd(6);
                            int iZzd3 = zzecVar.zzd(4);
                            int iZzd4 = zzecVar.zzd(3);
                            if (iZzd3 != 0 || iZzd4 != 0) {
                                throw zzbh.zza(null, null);
                            }
                            if (i4 == 0) {
                                int iZzc = zzecVar.zzc();
                                int iZzf = zzf(zzecVar);
                                zzecVar.zzl(iZzc);
                                byte[] bArr = new byte[(iZzf + 7) / 8];
                                zzecVar.zzh(bArr, 0, iZzf);
                                zzab zzabVar = new zzab();
                                zzabVar.zzL(this.zzf);
                                zzabVar.zzZ(MimeTypes.AUDIO_AAC);
                                zzabVar.zzA(this.zzv);
                                zzabVar.zzz(this.zzu);
                                zzabVar.zzaa(this.zzs);
                                zzabVar.zzM(Collections.singletonList(bArr));
                                zzabVar.zzP(this.zza);
                                zzabVar.zzX(this.zzb);
                                zzad zzadVarZzaf = zzabVar.zzaf();
                                if (!zzadVarZzaf.equals(this.zzg)) {
                                    this.zzg = zzadVarZzaf;
                                    this.zzt = 1024000000 / ((long) zzadVarZzaf.zzD);
                                    this.zze.zzl(zzadVarZzaf);
                                }
                            } else {
                                zzecVar.zzn(((int) zzg(zzecVar)) - zzf(zzecVar));
                            }
                            int iZzd5 = zzecVar.zzd(3);
                            this.zzp = iZzd5;
                            if (iZzd5 == 0) {
                                zzecVar.zzn(8);
                            } else if (iZzd5 == 1) {
                                zzecVar.zzn(9);
                            } else if (iZzd5 == 3 || iZzd5 == 4 || iZzd5 == 5) {
                                zzecVar.zzn(6);
                            } else {
                                if (iZzd5 != 6 && iZzd5 != 7) {
                                    throw new IllegalStateException();
                                }
                                zzecVar.zzn(1);
                            }
                            boolean zZzp2 = zzecVar.zzp();
                            this.zzq = zZzp2;
                            this.zzr = 0L;
                            if (zZzp2) {
                                if (i4 != 1) {
                                    do {
                                        zZzp = zzecVar.zzp();
                                        this.zzr = (this.zzr << 8) + ((long) zzecVar.zzd(8));
                                    } while (zZzp);
                                } else {
                                    this.zzr = zzg(zzecVar);
                                }
                            }
                            if (zzecVar.zzp()) {
                                zzecVar.zzn(8);
                            }
                        }
                        if (this.zzn != 0) {
                            throw zzbh.zza(null, null);
                        }
                        if (this.zzo != 0) {
                            throw zzbh.zza(null, null);
                        }
                        if (this.zzp != 0) {
                            throw zzbh.zza(null, null);
                        }
                        int i7 = 0;
                        while (true) {
                            int iZzd6 = zzecVar.zzd(8);
                            i3 = i7 + iZzd6;
                            if (iZzd6 != 255) {
                                break;
                            } else {
                                i7 = i3;
                            }
                        }
                        int iZzc2 = zzecVar.zzc();
                        if ((iZzc2 & 7) == 0) {
                            this.zzc.zzL(iZzc2 >> 3);
                        } else {
                            zzecVar.zzh(this.zzc.zzN(), 0, i3 * 8);
                            this.zzc.zzL(0);
                        }
                        this.zze.zzq(this.zzc, i3);
                        zzdb.zzf(this.zzl != C16907C.TIME_UNSET);
                        this.zze.zzs(this.zzl, 1, i3, 0, null);
                        this.zzl += this.zzt;
                        if (this.zzq) {
                            zzecVar.zzn((int) this.zzr);
                        }
                        this.zzh = 0;
                    } else {
                        continue;
                    }
                } else {
                    int iZzm2 = ((this.zzk & (-225)) << 8) | zzedVar.zzm();
                    this.zzj = iZzm2;
                    zzed zzedVar2 = this.zzc;
                    if (iZzm2 > zzedVar2.zzN().length) {
                        zzedVar2.zzI(iZzm2);
                        zzec zzecVar2 = this.zzd;
                        byte[] bArrZzN = this.zzc.zzN();
                        zzecVar2.zzk(bArrZzN, bArrZzN.length);
                    }
                    this.zzi = 0;
                    this.zzh = 3;
                }
            } else if (zzedVar.zzm() == 86) {
                this.zzh = 1;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzb(zzacu zzacuVar, zzaoa zzaoaVar) {
        zzaoaVar.zzc();
        this.zze = zzacuVar.zzw(zzaoaVar.zza(), 1);
        this.zzf = zzaoaVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzc(boolean z2) {
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzd(long j3, int i3) {
        this.zzl = j3;
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zze() {
        this.zzh = 0;
        this.zzl = C16907C.TIME_UNSET;
        this.zzm = false;
    }
}
