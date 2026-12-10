package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.Surface;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzzy implements zzabl, zzzr {
    final /* synthetic */ zzaaa zza;
    private final int zzb;
    private final ArrayList zzc;
    private final zzaan zzd;

    @Nullable
    private zzad zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzj;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private long zzn;
    private zzabi zzo;
    private Executor zzp;

    public zzzy(zzaaa zzaaaVar, Context context) {
        this.zza = zzaaaVar;
        this.zzb = true != zzen.zzK(context) ? 5 : 1;
        this.zzc = new ArrayList();
        this.zzd = new zzaan();
        this.zzk = C16907C.TIME_UNSET;
        this.zzo = zzabi.zzb;
        this.zzp = zzaaa.zza;
    }

    private final void zzz() {
        if (this.zze == null) {
            return;
        }
        new ArrayList(this.zzc);
        zzad zzadVar = this.zze;
        zzadVar.getClass();
        zzdb.zzb(null);
        zzm zzmVar = zzadVar.zzB;
        zzae zzaeVar = new zzae(zzaaa.zzw(zzmVar), zzadVar.zzu, zzadVar.zzv);
        zzaeVar.zza(zzadVar.zzy);
        zzaeVar.zzb();
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzzr
    public final void zza(zzaaa zzaaaVar) {
        final zzabi zzabiVar = this.zzo;
        this.zzp.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzzx
            @Override // java.lang.Runnable
            public final void run() {
                zzabiVar.zza(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzzr
    public final void zzb(zzaaa zzaaaVar) {
        final zzabi zzabiVar = this.zzo;
        this.zzp.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzzw
            @Override // java.lang.Runnable
            public final void run() {
                zzabiVar.zzb(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzzr
    public final void zzc(zzaaa zzaaaVar, final zzci zzciVar) {
        final zzabi zzabiVar = this.zzo;
        this.zzp.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzzv
            @Override // java.lang.Runnable
            public final void run() {
                zzabiVar.zzc(this.zza, zzciVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final Surface zzd() {
        zzdb.zzf(false);
        zzdb.zzb(null);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zze() {
        this.zza.zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzf() {
        this.zza.zzd.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzg(boolean z2) {
        this.zzl = false;
        this.zzk = C16907C.TIME_UNSET;
        zzaaa.zzm(this.zza);
        if (z2) {
            this.zza.zzd.zzi();
        }
        this.zzn = C16907C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzh(zzad zzadVar) throws zzabk {
        zzaaa.zzd(this.zza, zzadVar);
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzi(boolean z2) {
        this.zza.zzd.zzc(z2);
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzj(int i3, zzad zzadVar) {
        zzdb.zzf(false);
        this.zza.zzd.zzl(zzadVar.zzw);
        this.zze = zzadVar;
        if (this.zzl) {
            zzdb.zzf(this.zzk != C16907C.TIME_UNSET);
            this.zzm = true;
            this.zzn = this.zzk;
        } else {
            zzz();
            this.zzl = true;
            this.zzm = false;
            this.zzn = C16907C.TIME_UNSET;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzk() {
        this.zza.zzd.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzl(boolean z2) {
        this.zza.zzd.zze(z2);
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzm() {
        this.zza.zzd.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzn() {
        this.zza.zzd.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzo() {
        this.zza.zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzp(long j3, long j4) throws zzabk {
        try {
            zzaaa.zzo(this.zza, j3, j4);
        } catch (zzig e3) {
            zzad zzadVarZzaf = this.zze;
            if (zzadVarZzaf == null) {
                zzadVarZzaf = new zzab().zzaf();
            }
            throw new zzabk(e3, zzadVarZzaf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzq(int i3) {
        this.zza.zzd.zzj(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzr(zzabi zzabiVar, Executor executor) {
        this.zzo = zzabiVar;
        this.zzp = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzs(Surface surface, zzee zzeeVar) {
        this.zza.zzt(surface, zzeeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzt(@FloatRange float f3) {
        this.zza.zze.zzd(f3);
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzu(long j3, long j4, long j5, long j6) {
        boolean z2 = this.zzj;
        boolean z3 = true;
        if (this.zzg == j4 && this.zzh == j5) {
            z3 = false;
        }
        this.zzj = z2 | z3;
        this.zzf = j3;
        this.zzg = j4;
        this.zzh = j5;
        this.zzi = j6;
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzv(List list) {
        if (this.zzc.equals(list)) {
            return;
        }
        this.zzc.clear();
        this.zzc.addAll(list);
        zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final void zzw(zzaam zzaamVar) {
        this.zza.zzj = zzaamVar;
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final boolean zzx(long j3, boolean z2, long j4, long j5, zzabj zzabjVar) throws zzabk {
        zzdb.zzf(false);
        long j6 = j3 - this.zzh;
        try {
            if (this.zza.zzd.zza(j6, j4, j5, this.zzf, z2, this.zzd) != 4) {
                if (j6 < this.zzi && !z2) {
                    zzaaf zzaafVar = (zzaaf) zzabjVar;
                    zzaafVar.zzd.zzaQ(zzaafVar.zza, zzaafVar.zzb, zzaafVar.zzc);
                    return true;
                }
                zzp(j4, j5);
                if (this.zzm) {
                    long j7 = this.zzn;
                    if (j7 == C16907C.TIME_UNSET || zzaaa.zzu(this.zza, j7)) {
                        zzz();
                        this.zzm = false;
                        this.zzn = C16907C.TIME_UNSET;
                    }
                }
                zzdb.zzb(null);
                throw null;
            }
            return false;
        } catch (zzig e3) {
            zzad zzadVar = this.zze;
            zzdb.zzb(zzadVar);
            throw new zzabk(e3, zzadVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    public final boolean zzy(boolean z2) {
        return this.zza.zze.zzf(false);
    }
}
