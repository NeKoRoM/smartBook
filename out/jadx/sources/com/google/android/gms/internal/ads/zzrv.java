package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public final class zzrv implements zzsl {
    private final zzfxg zza;
    private final zzfxg zzb;
    private boolean zzc;

    public zzrv(int i3) {
        zzrt zzrtVar = new zzrt(i3);
        zzru zzruVar = new zzru(i3);
        this.zza = zzrtVar;
        this.zzb = zzruVar;
        this.zzc = true;
    }

    static /* synthetic */ HandlerThread zza(int i3) {
        return new HandlerThread(zzrx.zzt(i3, "ExoPlayer:MediaCodecAsyncAdapter:"));
    }

    static /* synthetic */ HandlerThread zzb(int i3) {
        return new HandlerThread(zzrx.zzt(i3, "ExoPlayer:MediaCodecQueueingThread:"));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042 A[Catch: Exception -> 0x0037, TryCatch #1 {Exception -> 0x0037, blocks: (B:4:0x001d, B:6:0x0023, B:10:0x002e, B:15:0x0039, B:17:0x0054, B:16:0x0042), top: B:39:0x001d }] */
    public final zzrx zzc(zzsk zzskVar) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        zzso zzsbVar;
        int i3;
        String str = zzskVar.zza.zza;
        zzrx zzrxVar = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                if (this.zzc) {
                    zzad zzadVar = zzskVar.zzc;
                    int i4 = zzen.zza;
                    if (i4 >= 34 && (i4 >= 35 || zzbg.zzi(zzadVar.zzo))) {
                        zzsbVar = new zzto(mediaCodecCreateByCodecName);
                        i3 = 4;
                    } else {
                        zzsbVar = new zzsb(mediaCodecCreateByCodecName, zzb(((zzru) this.zzb).zza));
                        i3 = 0;
                    }
                } else {
                    zzsbVar = new zzsb(mediaCodecCreateByCodecName, zzb(((zzru) this.zzb).zza));
                    i3 = 0;
                }
                zzrx zzrxVar2 = new zzrx(mediaCodecCreateByCodecName, zza(((zzrt) this.zza).zza), zzsbVar, zzskVar.zzf, null);
                try {
                    Trace.endSection();
                    Surface surface = zzskVar.zzd;
                    if (surface == null && zzskVar.zza.zzh && zzen.zza >= 35) {
                        i3 |= 8;
                    }
                    zzrx.zzh(zzrxVar2, zzskVar.zzb, surface, null, i3);
                    return zzrxVar2;
                } catch (Exception e3) {
                    e = e3;
                    zzrxVar = zzrxVar2;
                    if (zzrxVar != null) {
                        zzrxVar.zzm();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            e = e5;
            mediaCodecCreateByCodecName = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsl
    public final /* bridge */ /* synthetic */ zzsn zzd(zzsk zzskVar) throws IOException {
        throw null;
    }

    public final void zze(boolean z2) {
        this.zzc = true;
    }
}
