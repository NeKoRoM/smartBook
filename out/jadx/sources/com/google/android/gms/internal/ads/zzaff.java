package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
final class zzaff implements zzacr {
    private zzacu zzb;
    private int zzc;
    private int zzd;
    private int zze;

    @Nullable
    private zzagz zzg;
    private zzacs zzh;
    private zzafi zzi;

    @Nullable
    private zzaiy zzj;
    private final zzed zza = new zzed(6);
    private long zzf = -1;

    private final int zza(zzacs zzacsVar) throws IOException {
        this.zza.zzI(2);
        ((zzacg) zzacsVar).zzm(this.zza.zzN(), 0, 2, false);
        return this.zza.zzq();
    }

    private final void zzg() {
        zzacu zzacuVar = this.zzb;
        zzacuVar.getClass();
        zzacuVar.zzD();
        this.zzb.zzO(new zzadp(C16907C.TIME_UNSET, 0L));
        this.zzc = 6;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    @Override // com.google.android.gms.internal.ads.zzacr
    public final int zzb(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        String strZzy;
        zzafh zzafhVarZza;
        zzagz zzagzVar;
        long j3;
        int i3 = this.zzc;
        long j4 = -1;
        if (i3 == 0) {
            this.zza.zzI(2);
            zzacsVar.zzi(this.zza.zzN(), 0, 2);
            int iZzq = this.zza.zzq();
            this.zzd = iZzq;
            if (iZzq == 65498) {
                if (this.zzf != -1) {
                    this.zzc = 4;
                    return 0;
                }
                zzg();
                return 0;
            }
            if ((iZzq >= 65488 && iZzq <= 65497) || iZzq == 65281) {
                return 0;
            }
            this.zzc = 1;
            return 0;
        }
        if (i3 == 1) {
            this.zza.zzI(2);
            zzacsVar.zzi(this.zza.zzN(), 0, 2);
            this.zze = this.zza.zzq() - 2;
            this.zzc = 2;
            return 0;
        }
        if (i3 != 2) {
            if (i3 != 4) {
                if (i3 != 5) {
                    if (i3 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.zzi == null || zzacsVar != this.zzh) {
                    this.zzh = zzacsVar;
                    this.zzi = new zzafi(zzacsVar, this.zzf);
                }
                zzaiy zzaiyVar = this.zzj;
                zzaiyVar.getClass();
                int iZzb = zzaiyVar.zzb(this.zzi, zzadnVar);
                if (iZzb == 1) {
                    zzadnVar.zza += this.zzf;
                }
                return iZzb;
            }
            long jZzf = zzacsVar.zzf();
            long j5 = this.zzf;
            if (jZzf != j5) {
                zzadnVar.zza = j5;
                return 1;
            }
            if (zzacsVar.zzm(this.zza.zzN(), 0, 1, true)) {
                zzacsVar.zzj();
                if (this.zzj == null) {
                    this.zzj = new zzaiy(zzakg.zza, 8);
                }
                zzafi zzafiVar = new zzafi(zzacsVar, this.zzf);
                this.zzi = zzafiVar;
                if (this.zzj.zzi(zzafiVar)) {
                    zzaiy zzaiyVar2 = this.zzj;
                    long j6 = this.zzf;
                    zzacu zzacuVar = this.zzb;
                    zzacuVar.getClass();
                    zzaiyVar2.zze(new zzafk(j6, zzacuVar));
                    zzagz zzagzVar2 = this.zzg;
                    zzagzVar2.getClass();
                    zzacu zzacuVar2 = this.zzb;
                    zzacuVar2.getClass();
                    zzadx zzadxVarZzw = zzacuVar2.zzw(1024, 4);
                    zzab zzabVar = new zzab();
                    zzabVar.zzC("image/jpeg");
                    zzabVar.zzS(new zzbd(C16907C.TIME_UNSET, zzagzVar2));
                    zzadxVarZzw.zzl(zzabVar.zzaf());
                    this.zzc = 5;
                } else {
                    zzg();
                }
            } else {
                zzg();
            }
            return 0;
        }
        if (this.zzd == 65505) {
            zzed zzedVar = new zzed(this.zze);
            zzacsVar.zzi(zzedVar.zzN(), 0, this.zze);
            if (this.zzg == null && "http://ns.adobe.com/xap/1.0/".equals(zzedVar.zzy((char) 0)) && (strZzy = zzedVar.zzy((char) 0)) != null) {
                long jZzd = zzacsVar.zzd();
                if (jZzd == -1 || (zzafhVarZza = zzafl.zza(strZzy)) == null || zzafhVarZza.zzb.size() < 2) {
                    zzagzVar = null;
                } else {
                    int size = zzafhVarZza.zzb.size() - 1;
                    long j7 = -1;
                    long j8 = -1;
                    long j9 = -1;
                    long j10 = -1;
                    boolean z2 = false;
                    while (size >= 0) {
                        zzafg zzafgVar = (zzafg) zzafhVarZza.zzb.get(size);
                        boolean zEquals = MimeTypes.VIDEO_MP4.equals(zzafgVar.zza) | z2;
                        if (size == 0) {
                            jZzd -= zzafgVar.zzc;
                            j3 = 0;
                        } else {
                            j3 = jZzd - zzafgVar.zzb;
                        }
                        long j11 = jZzd;
                        jZzd = j3;
                        if (!zEquals || jZzd == j11) {
                            z2 = zEquals;
                        } else {
                            j10 = j11 - jZzd;
                            j9 = jZzd;
                            z2 = false;
                        }
                        if (size == 0) {
                            j8 = j11;
                        }
                        if (size == 0) {
                            j7 = jZzd;
                        }
                        size--;
                        j4 = -1;
                    }
                    long j12 = j4;
                    if (j9 == j12 || j10 == j12 || j7 == j12 || j8 == j12) {
                        zzagzVar = null;
                    } else {
                        zzagzVar = new zzagz(j7, j8, zzafhVarZza.zza, j9, j10);
                    }
                }
                this.zzg = zzagzVar;
                if (zzagzVar != null) {
                    this.zzf = zzagzVar.zzd;
                }
            }
        } else {
            zzacsVar.zzk(this.zze);
        }
        this.zzc = 0;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ zzacr zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ List zzd() {
        return zzfzo.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zze(zzacu zzacuVar) {
        this.zzb = zzacuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zzf(long j3, long j4) {
        if (j3 == 0) {
            this.zzc = 0;
            this.zzj = null;
        } else if (this.zzc == 5) {
            zzaiy zzaiyVar = this.zzj;
            zzaiyVar.getClass();
            zzaiyVar.zzf(j3, j4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final boolean zzi(zzacs zzacsVar) throws IOException {
        if (zza(zzacsVar) != 65496) {
            return false;
        }
        int iZza = zza(zzacsVar);
        this.zzd = iZza;
        if (iZza == 65504) {
            this.zza.zzI(2);
            zzacg zzacgVar = (zzacg) zzacsVar;
            zzacgVar.zzm(this.zza.zzN(), 0, 2, false);
            zzacgVar.zzl(this.zza.zzq() - 2, false);
            iZza = zza(zzacsVar);
            this.zzd = iZza;
        }
        if (iZza == 65505) {
            zzacg zzacgVar2 = (zzacg) zzacsVar;
            zzacgVar2.zzl(2, false);
            this.zza.zzI(6);
            zzacgVar2.zzm(this.zza.zzN(), 0, 6, false);
            if (this.zza.zzu() == 1165519206 && this.zza.zzq() == 0) {
                return true;
            }
        }
        return false;
    }
}
