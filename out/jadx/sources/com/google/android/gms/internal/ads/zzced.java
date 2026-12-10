package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes2.dex */
public final class zzced implements zzkl {
    private final zzys zza = new zzys(true, 65536);
    private long zzb = 15000000;
    private long zzc = 30000000;
    private long zzd = 2500000;
    private long zze = 5000000;
    private int zzf;
    private boolean zzg;

    zzced() {
    }

    @VisibleForTesting
    final void zza(boolean z2) {
        this.zzf = 0;
        this.zzg = false;
        if (z2) {
            this.zza.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkl
    public final long zzb(zzoj zzojVar) {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzkl
    public final void zzc(zzoj zzojVar) {
        zza(false);
    }

    @Override // com.google.android.gms.internal.ads.zzkl
    public final void zzd(zzoj zzojVar) {
        zza(true);
    }

    @Override // com.google.android.gms.internal.ads.zzkl
    public final void zze(zzoj zzojVar) {
        zza(true);
    }

    @Override // com.google.android.gms.internal.ads.zzkl
    public final void zzf(zzoj zzojVar, zzbv zzbvVar, zzur zzurVar, zzln[] zzlnVarArr, zzwr zzwrVar, zzyd[] zzydVarArr) {
        int i3 = 0;
        this.zzf = 0;
        while (true) {
            int length = zzlnVarArr.length;
            if (i3 >= 2) {
                this.zza.zzf(this.zzf);
                return;
            } else {
                if (zzydVarArr[i3] != null) {
                    this.zzf += zzlnVarArr[i3].zzb() != 1 ? 131072000 : C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
                }
                i3++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkl
    public final boolean zzg(zzoj zzojVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzkl
    public final boolean zzh(zzkk zzkkVar) {
        char c3;
        long j3 = zzkkVar.zzb;
        boolean z2 = true;
        if (j3 > this.zzc) {
            c3 = 0;
        } else {
            c3 = j3 < this.zzb ? (char) 2 : (char) 1;
        }
        int iZza = this.zza.zza();
        int i3 = this.zzf;
        if (c3 != 2 && (c3 != 1 || !this.zzg || iZza >= i3)) {
            z2 = false;
        }
        this.zzg = z2;
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.zzkl
    public final boolean zzi(zzkk zzkkVar) {
        long j3 = zzkkVar.zzd ? this.zze : this.zzd;
        return j3 <= 0 || zzkkVar.zzb >= j3;
    }

    @Override // com.google.android.gms.internal.ads.zzkl
    public final zzys zzj() {
        return this.zza;
    }

    public final synchronized void zzk(int i3) {
        this.zzd = ((long) i3) * 1000;
    }

    public final synchronized void zzl(int i3) {
        this.zze = ((long) i3) * 1000;
    }

    public final synchronized void zzm(int i3) {
        this.zzc = ((long) i3) * 1000;
    }

    public final synchronized void zzn(int i3) {
        this.zzb = ((long) i3) * 1000;
    }
}
