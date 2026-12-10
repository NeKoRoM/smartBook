package com.google.android.gms.internal.ads;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
final class zzcbb implements Runnable {
    final /* synthetic */ MediaPlayer zza;
    final /* synthetic */ zzcbj zzb;

    zzcbb(zzcbj zzcbjVar, MediaPlayer mediaPlayer) {
        this.zza = mediaPlayer;
        this.zzb = zzcbjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbj.zzl(this.zzb, this.zza);
        zzcbj zzcbjVar = this.zzb;
        if (zzcbjVar.zzq != null) {
            zzcbjVar.zzq.zzf();
        }
    }
}
