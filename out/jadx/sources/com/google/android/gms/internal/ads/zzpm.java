package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class zzpm {

    @Nullable
    private final Handler zza;

    @Nullable
    private final zzpn zzb;

    public zzpm(@Nullable Handler handler, @Nullable zzpn zzpnVar) {
        this.zza = zzpnVar == null ? null : handler;
        this.zzb = zzpnVar;
    }

    public final void zza(final Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpg
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzj(exc);
                }
            });
        }
    }

    public final void zzb(final Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzph
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzk(exc);
                }
            });
        }
    }

    public final void zzc(final zzpo zzpoVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpe
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzl(zzpoVar);
                }
            });
        }
    }

    public final void zzd(final zzpo zzpoVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpf
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzm(zzpoVar);
                }
            });
        }
    }

    public final void zze(final String str, final long j3, final long j4) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpk
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzn(str, j3, j4);
                }
            });
        }
    }

    public final void zzf(final String str) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpl
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzo(str);
                }
            });
        }
    }

    public final void zzg(final zzhx zzhxVar) {
        zzhxVar.zza();
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpb
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzp(zzhxVar);
                }
            });
        }
    }

    public final void zzh(final zzhx zzhxVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpa
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzq(zzhxVar);
                }
            });
        }
    }

    public final void zzi(final zzad zzadVar, @Nullable final zzhy zzhyVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpi
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzr(zzadVar, zzhyVar);
                }
            });
        }
    }

    final /* synthetic */ void zzj(Exception exc) {
        int i3 = zzen.zza;
        this.zzb.zza(exc);
    }

    final /* synthetic */ void zzk(Exception exc) {
        int i3 = zzen.zza;
        this.zzb.zzh(exc);
    }

    final /* synthetic */ void zzl(zzpo zzpoVar) {
        int i3 = zzen.zza;
        this.zzb.zzi(zzpoVar);
    }

    final /* synthetic */ void zzm(zzpo zzpoVar) {
        int i3 = zzen.zza;
        this.zzb.zzj(zzpoVar);
    }

    final /* synthetic */ void zzn(String str, long j3, long j4) {
        int i3 = zzen.zza;
        this.zzb.zzb(str, j3, j4);
    }

    final /* synthetic */ void zzo(String str) {
        int i3 = zzen.zza;
        this.zzb.zzc(str);
    }

    final /* synthetic */ void zzp(zzhx zzhxVar) {
        zzhxVar.zza();
        int i3 = zzen.zza;
        this.zzb.zzd(zzhxVar);
    }

    final /* synthetic */ void zzq(zzhx zzhxVar) {
        int i3 = zzen.zza;
        this.zzb.zze(zzhxVar);
    }

    final /* synthetic */ void zzr(zzad zzadVar, zzhy zzhyVar) {
        int i3 = zzen.zza;
        this.zzb.zzf(zzadVar, zzhyVar);
    }

    final /* synthetic */ void zzs(long j3) {
        int i3 = zzen.zza;
        this.zzb.zzg(j3);
    }

    final /* synthetic */ void zzt(boolean z2) {
        int i3 = zzen.zza;
        this.zzb.zzn(z2);
    }

    final /* synthetic */ void zzu(int i3, long j3, long j4) {
        int i4 = zzen.zza;
        this.zzb.zzk(i3, j3, j4);
    }

    public final void zzv(final long j3) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpc
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzs(j3);
                }
            });
        }
    }

    public final void zzw(final boolean z2) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpj
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzt(z2);
                }
            });
        }
    }

    public final void zzx(final int i3, final long j3, final long j4) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpd
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzu(i3, j3, j4);
                }
            });
        }
    }
}
