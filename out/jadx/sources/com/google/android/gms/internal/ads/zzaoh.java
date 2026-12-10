package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class zzaoh implements zzacr {
    private zzacu zza;
    private zzadx zzb;
    private zzaof zze;
    private int zzc = 0;
    private long zzd = -1;
    private int zzf = -1;
    private long zzg = -1;

    /* JADX WARN: Code duplicated, block: B:47:0x00f5  */
    @Override // com.google.android.gms.internal.ads.zzacr
    public final int zzb(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        int iZzn;
        zzdb.zzb(this.zzb);
        int i3 = zzen.zza;
        int i4 = this.zzc;
        if (i4 == 0) {
            zzdb.zzf(zzacsVar.zzf() == 0);
            int i5 = this.zzf;
            if (i5 != -1) {
                zzacsVar.zzk(i5);
                this.zzc = 4;
            } else {
                if (!zzaok.zzc(zzacsVar)) {
                    throw zzbh.zza("Unsupported or unrecognized wav file type.", null);
                }
                zzacsVar.zzk((int) (zzacsVar.zze() - zzacsVar.zzf()));
                this.zzc = 1;
            }
            return 0;
        }
        long jZzr = -1;
        if (i4 == 1) {
            zzed zzedVar = new zzed(8);
            zzaoj zzaojVarZza = zzaoj.zza(zzacsVar, zzedVar);
            if (zzaojVarZza.zza != 1685272116) {
                zzacsVar.zzj();
            } else {
                zzacsVar.zzg(8);
                zzedVar.zzL(0);
                zzacsVar.zzh(zzedVar.zzN(), 0, 8);
                jZzr = zzedVar.zzr();
                zzacsVar.zzk(((int) zzaojVarZza.zzb) + 8);
            }
            this.zzd = jZzr;
            this.zzc = 2;
            return 0;
        }
        if (i4 == 2) {
            zzaoi zzaoiVarZzb = zzaok.zzb(zzacsVar);
            int i6 = zzaoiVarZzb.zza;
            if (i6 == 17) {
                this.zze = new zzaoe(this.zza, this.zzb, zzaoiVarZzb);
            } else if (i6 == 6) {
                this.zze = new zzaog(this.zza, this.zzb, zzaoiVarZzb, MimeTypes.AUDIO_ALAW, -1);
            } else if (i6 == 7) {
                this.zze = new zzaog(this.zza, this.zzb, zzaoiVarZzb, MimeTypes.AUDIO_MLAW, -1);
            } else {
                int i7 = zzaoiVarZzb.zze;
                if (i6 == 1) {
                    iZzn = zzen.zzn(i7);
                } else {
                    if (i6 != 3) {
                        if (i6 == 65534) {
                            iZzn = zzen.zzn(i7);
                        }
                    } else if (i7 == 32) {
                        iZzn = 4;
                    }
                    iZzn = 0;
                }
                if (iZzn == 0) {
                    throw zzbh.zzc("Unsupported WAV format type: " + i6);
                }
                this.zze = new zzaog(this.zza, this.zzb, zzaoiVarZzb, MimeTypes.AUDIO_RAW, iZzn);
            }
            this.zzc = 3;
            return 0;
        }
        if (i4 != 3) {
            zzdb.zzf(this.zzg != -1);
            long jZzf = this.zzg - zzacsVar.zzf();
            zzaof zzaofVar = this.zze;
            zzaofVar.getClass();
            return zzaofVar.zzc(zzacsVar, jZzf) ? -1 : 0;
        }
        Pair pairZza = zzaok.zza(zzacsVar);
        this.zzf = ((Long) pairZza.first).intValue();
        long jLongValue = ((Long) pairZza.second).longValue();
        long j3 = this.zzd;
        if (j3 != -1 && jLongValue == 4294967295L) {
            jLongValue = j3;
        }
        long j4 = ((long) this.zzf) + jLongValue;
        this.zzg = j4;
        long jZzd = zzacsVar.zzd();
        if (jZzd != -1 && j4 > jZzd) {
            zzdt.zzf("WavExtractor", "Data exceeds input length: " + j4 + ", " + jZzd);
            this.zzg = jZzd;
            j4 = jZzd;
        }
        zzaof zzaofVar2 = this.zze;
        zzaofVar2.getClass();
        zzaofVar2.zza(this.zzf, j4);
        this.zzc = 4;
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
        this.zza = zzacuVar;
        this.zzb = zzacuVar.zzw(0, 1);
        zzacuVar.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zzf(long j3, long j4) {
        this.zzc = j3 == 0 ? 0 : 4;
        zzaof zzaofVar = this.zze;
        if (zzaofVar != null) {
            zzaofVar.zzb(j4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final boolean zzi(zzacs zzacsVar) throws IOException {
        return zzaok.zzc(zzacsVar);
    }
}
