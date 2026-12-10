package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
final class zzrx implements zzsn {
    private final MediaCodec zza;
    private final zzsd zzb;
    private final zzso zzc;

    @Nullable
    private final zzsj zzd;
    private boolean zze;
    private int zzf = 0;

    /* synthetic */ zzrx(MediaCodec mediaCodec, HandlerThread handlerThread, zzso zzsoVar, zzsj zzsjVar, zzrw zzrwVar) {
        this.zza = mediaCodec;
        this.zzb = new zzsd(handlerThread);
        this.zzc = zzsoVar;
        this.zzd = zzsjVar;
    }

    static /* bridge */ /* synthetic */ void zzh(zzrx zzrxVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i3) {
        zzsj zzsjVar;
        zzrxVar.zzb.zzf(zzrxVar.zza);
        Trace.beginSection("configureCodec");
        zzrxVar.zza.configure(mediaFormat, surface, (MediaCrypto) null, i3);
        Trace.endSection();
        zzrxVar.zzc.zzh();
        Trace.beginSection("startCodec");
        zzrxVar.zza.start();
        Trace.endSection();
        if (zzen.zza >= 35 && (zzsjVar = zzrxVar.zzd) != null) {
            zzsjVar.zza(zzrxVar.zza);
        }
        zzrxVar.zzf = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzt(int i3, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i3 == 1) {
            sb.append("Audio");
        } else if (i3 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i3);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final int zza() {
        this.zzc.zzc();
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final int zzb(MediaCodec.BufferInfo bufferInfo) {
        this.zzc.zzc();
        return this.zzb.zzb(bufferInfo);
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final MediaFormat zzc() {
        return this.zzb.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    @Nullable
    public final ByteBuffer zzf(int i3) {
        return this.zza.getInputBuffer(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    @Nullable
    public final ByteBuffer zzg(int i3) {
        return this.zza.getOutputBuffer(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    @RequiresApi
    public final void zzi() {
        this.zza.detachOutputSurface();
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final void zzj() {
        this.zzc.zzb();
        this.zza.flush();
        this.zzb.zze();
        this.zza.start();
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final void zzk(int i3, int i4, int i5, long j3, int i6) {
        this.zzc.zzd(i3, 0, i5, j3, i6);
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final void zzl(int i3, int i4, zzhj zzhjVar, long j3, int i5) {
        this.zzc.zze(i3, 0, zzhjVar, j3, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final void zzm() {
        zzsj zzsjVar;
        zzsj zzsjVar2;
        try {
            try {
                if (this.zzf == 1) {
                    this.zzc.zzg();
                    this.zzb.zzh();
                }
                this.zzf = 2;
            } finally {
                if (!this.zze) {
                    int i3 = zzen.zza;
                    if (i3 >= 30 && i3 < 33) {
                        this.zza.stop();
                    }
                    if (i3 >= 35 && (zzsjVar2 = this.zzd) != null) {
                        zzsjVar2.zzc(this.zza);
                    }
                    this.zza.release();
                    this.zze = true;
                }
            }
        } catch (Throwable th) {
            if (zzen.zza >= 35 && (zzsjVar = this.zzd) != null) {
                zzsjVar.zzc(this.zza);
            }
            this.zza.release();
            this.zze = true;
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final void zzn(int i3, long j3) {
        this.zza.releaseOutputBuffer(i3, j3);
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final void zzo(int i3, boolean z2) {
        this.zza.releaseOutputBuffer(i3, false);
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final void zzp(Surface surface) {
        this.zza.setOutputSurface(surface);
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final void zzq(Bundle bundle) {
        this.zzc.zzf(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final void zzr(int i3) {
        this.zza.setVideoScalingMode(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzsn
    public final boolean zzs(zzsm zzsmVar) {
        this.zzb.zzg(zzsmVar);
        return true;
    }
}
