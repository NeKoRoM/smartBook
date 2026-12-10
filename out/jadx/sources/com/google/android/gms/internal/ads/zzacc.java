package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class zzacc {
    protected final zzabw zza;
    protected final zzacb zzb;

    @Nullable
    protected zzaby zzc;
    private final int zzd;

    protected zzacc(zzabz zzabzVar, zzacb zzacbVar, long j3, long j4, long j5, long j6, long j7, long j8, int i3) {
        this.zzb = zzacbVar;
        this.zzd = i3;
        this.zza = new zzabw(zzabzVar, j3, 0L, j5, j6, j7, j8);
    }

    protected static final int zzf(zzacs zzacsVar, long j3, zzadn zzadnVar) {
        if (j3 == zzacsVar.zzf()) {
            return 0;
        }
        zzadnVar.zza = j3;
        return 1;
    }

    protected static final boolean zzg(zzacs zzacsVar, long j3) throws IOException {
        long jZzf = j3 - zzacsVar.zzf();
        if (jZzf < 0 || jZzf > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        zzacsVar.zzk((int) jZzf);
        return true;
    }

    public final int zza(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        while (true) {
            zzaby zzabyVar = this.zzc;
            zzdb.zzb(zzabyVar);
            long j3 = zzabyVar.zzf;
            long j4 = zzabyVar.zzg;
            long j5 = zzabyVar.zzh;
            if (j4 - j3 <= this.zzd) {
                zzc(false, j3);
                return zzf(zzacsVar, j3, zzadnVar);
            }
            if (!zzg(zzacsVar, j5)) {
                return zzf(zzacsVar, j5, zzadnVar);
            }
            zzacsVar.zzj();
            zzaca zzacaVarZza = this.zzb.zza(zzacsVar, zzabyVar.zzb);
            int i3 = zzacaVarZza.zzb;
            if (i3 == -3) {
                zzc(false, j5);
                return zzf(zzacsVar, j5, zzadnVar);
            }
            if (i3 == -2) {
                zzaby.zzh(zzabyVar, zzacaVarZza.zzc, zzacaVarZza.zzd);
            } else {
                if (i3 != -1) {
                    zzg(zzacsVar, zzacaVarZza.zzd);
                    zzc(true, zzacaVarZza.zzd);
                    return zzf(zzacsVar, zzacaVarZza.zzd, zzadnVar);
                }
                zzaby.zzg(zzabyVar, zzacaVarZza.zzc, zzacaVarZza.zzd);
            }
        }
    }

    public final zzadq zzb() {
        return this.zza;
    }

    protected final void zzc(boolean z2, long j3) {
        this.zzc = null;
        this.zzb.zzb();
    }

    public final void zzd(long j3) {
        zzaby zzabyVar = this.zzc;
        if (zzabyVar == null || zzabyVar.zza != j3) {
            zzabw zzabwVar = this.zza;
            this.zzc = new zzaby(j3, zzabwVar.zzf(j3), 0L, zzabwVar.zzc, zzabwVar.zzd, zzabwVar.zze, zzabwVar.zzf);
        }
    }

    public final boolean zze() {
        return this.zzc != null;
    }
}
