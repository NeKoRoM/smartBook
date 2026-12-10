package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes8.dex */
final class zzaix {
    public final zzaje zza;
    public final zzajh zzb;
    public final zzadx zzc;

    @Nullable
    public final zzady zzd;
    public int zze;

    public zzaix(zzaje zzajeVar, zzajh zzajhVar, zzadx zzadxVar) {
        this.zza = zzajeVar;
        this.zzb = zzajhVar;
        this.zzc = zzadxVar;
        this.zzd = MimeTypes.AUDIO_TRUEHD.equals(zzajeVar.zzf.zzo) ? new zzady() : null;
    }
}
