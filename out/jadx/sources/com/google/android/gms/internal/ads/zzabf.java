package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzabf {

    @Nullable
    private final Handler zza;

    @Nullable
    private final zzabg zzb;

    public zzabf(@Nullable Handler handler, @Nullable zzabg zzabgVar) {
        this.zza = zzabgVar == null ? null : handler;
        this.zzb = zzabgVar;
    }

    public final void zza(final String str, final long j3, final long j4) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaav
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzg(str, j3, j4);
                }
            });
        }
    }

    public final void zzb(final String str) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzabe
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzh(str);
                }
            });
        }
    }

    public final void zzc(final zzhx zzhxVar) {
        zzhxVar.zza();
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzabd
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzi(zzhxVar);
                }
            });
        }
    }

    public final void zzd(final int i3, final long j3) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaax
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzj(i3, j3);
                }
            });
        }
    }

    public final void zze(final zzhx zzhxVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzabb
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzk(zzhxVar);
                }
            });
        }
    }

    public final void zzf(final zzad zzadVar, @Nullable final zzhy zzhyVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzabc
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzl(zzadVar, zzhyVar);
                }
            });
        }
    }

    final /* synthetic */ void zzg(String str, long j3, long j4) {
        int i3 = zzen.zza;
        this.zzb.zzp(str, j3, j4);
    }

    final /* synthetic */ void zzh(String str) {
        int i3 = zzen.zza;
        this.zzb.zzq(str);
    }

    final /* synthetic */ void zzi(zzhx zzhxVar) {
        zzhxVar.zza();
        int i3 = zzen.zza;
        this.zzb.zzr(zzhxVar);
    }

    final /* synthetic */ void zzj(int i3, long j3) {
        int i4 = zzen.zza;
        this.zzb.zzl(i3, j3);
    }

    final /* synthetic */ void zzk(zzhx zzhxVar) {
        int i3 = zzen.zza;
        this.zzb.zzs(zzhxVar);
    }

    final /* synthetic */ void zzl(zzad zzadVar, zzhy zzhyVar) {
        int i3 = zzen.zza;
        this.zzb.zzu(zzadVar, zzhyVar);
    }

    final /* synthetic */ void zzm(Object obj, long j3) {
        int i3 = zzen.zza;
        this.zzb.zzm(obj, j3);
    }

    final /* synthetic */ void zzn(long j3, int i3) {
        int i4 = zzen.zza;
        this.zzb.zzt(j3, i3);
    }

    final /* synthetic */ void zzo(Exception exc) {
        int i3 = zzen.zza;
        this.zzb.zzo(exc);
    }

    final /* synthetic */ void zzp(zzci zzciVar) {
        int i3 = zzen.zza;
        this.zzb.zzv(zzciVar);
    }

    public final void zzq(final Object obj) {
        Handler handler = this.zza;
        if (handler != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaay
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzm(obj, jElapsedRealtime);
                }
            });
        }
    }

    public final void zzr(final long j3, final int i3) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaaz
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzn(j3, i3);
                }
            });
        }
    }

    public final void zzs(final Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaba
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzo(exc);
                }
            });
        }
    }

    public final void zzt(final zzci zzciVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaaw
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzp(zzciVar);
                }
            });
        }
    }
}
