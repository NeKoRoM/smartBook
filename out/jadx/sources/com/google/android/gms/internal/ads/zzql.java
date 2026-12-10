package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import androidx.media3.exoplayer.audio.AbstractC2740n0;

/* JADX INFO: loaded from: classes12.dex */
final class zzql {
    public final zzad zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final zzcj zzi;
    public final boolean zzj = false;
    public final boolean zzk = false;
    public final boolean zzl = false;

    public zzql(zzad zzadVar, int i3, int i4, int i5, int i6, int i7, int i8, int i9, zzcj zzcjVar, boolean z2, boolean z3, boolean z4) {
        this.zza = zzadVar;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = i7;
        this.zzg = i8;
        this.zzh = i9;
        this.zzi = zzcjVar;
    }

    public final AudioTrack zza(zzg zzgVar, int i3) throws zzpq {
        AudioTrack audioTrack;
        try {
            if (zzen.zza >= 29) {
                AudioFormat audioFormatZzx = zzen.zzx(this.zze, this.zzf, this.zzg);
                AudioAttributes audioAttributes = zzgVar.zza().zza;
                AbstractC10325f0.m74659a();
                audioTrack = AbstractC2740n0.m34850a().setAudioAttributes(audioAttributes).setAudioFormat(audioFormatZzx).setTransferMode(1).setBufferSizeInBytes(this.zzh).setSessionId(i3).setOffloadedPlayback(this.zzc == 1).build();
            } else {
                audioTrack = new AudioTrack(zzgVar.zza().zza, zzen.zzx(this.zze, this.zzf, this.zzg), this.zzh, 1, i3);
            }
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new zzpq(state, this.zze, this.zzf, this.zzh, this.zza, zzc(), null);
        } catch (IllegalArgumentException e3) {
            e = e3;
            throw new zzpq(0, this.zze, this.zzf, this.zzh, this.zza, zzc(), e);
        } catch (UnsupportedOperationException e4) {
            e = e4;
            throw new zzpq(0, this.zze, this.zzf, this.zzh, this.zza, zzc(), e);
        }
    }

    public final zzpo zzb() {
        boolean z2 = this.zzc == 1;
        return new zzpo(this.zzg, this.zze, this.zzf, false, z2, this.zzh);
    }

    public final boolean zzc() {
        return this.zzc == 1;
    }
}
