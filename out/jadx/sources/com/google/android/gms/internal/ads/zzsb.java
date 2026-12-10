package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.decoder.AbstractC2570c;
import androidx.media3.exoplayer.mediacodec.AbstractC2861f;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
@RequiresApi
final class zzsb implements zzso {

    @GuardedBy
    private static final ArrayDeque zza = new ArrayDeque();
    private static final Object zzb = new Object();
    private final MediaCodec zzc;
    private final HandlerThread zzd;
    private Handler zze;
    private final AtomicReference zzf;
    private final zzdf zzg;
    private boolean zzh;

    public zzsb(MediaCodec mediaCodec, HandlerThread handlerThread) {
        zzdf zzdfVar = new zzdf(zzdc.zza);
        this.zzc = mediaCodec;
        this.zzd = handlerThread;
        this.zzg = zzdfVar;
        this.zzf = new AtomicReference();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static /* bridge */ /* synthetic */ void zza(zzsb zzsbVar, Message message) {
        zzsa zzsaVar;
        ArrayDeque arrayDeque;
        int i3 = message.what;
        zzsa zzsaVar2 = null;
        if (i3 != 1) {
            if (i3 == 2) {
                zzsaVar = (zzsa) message.obj;
                int i4 = zzsaVar.zza;
                MediaCodec.CryptoInfo cryptoInfo = zzsaVar.zzd;
                long j3 = zzsaVar.zze;
                int i5 = zzsaVar.zzf;
                try {
                    synchronized (zzb) {
                        zzsbVar.zzc.queueSecureInputBuffer(i4, 0, cryptoInfo, j3, i5);
                    }
                } catch (RuntimeException e3) {
                    zzry.zza(zzsbVar.zzf, null, e3);
                }
            } else if (i3 == 3) {
                zzsbVar.zzg.zze();
            } else if (i3 != 4) {
                zzry.zza(zzsbVar.zzf, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                try {
                    zzsbVar.zzc.setParameters((Bundle) message.obj);
                } catch (RuntimeException e4) {
                    zzry.zza(zzsbVar.zzf, null, e4);
                }
            }
            if (zzsaVar2 != null) {
                arrayDeque = zza;
                synchronized (arrayDeque) {
                    arrayDeque.add(zzsaVar2);
                }
            }
        }
        zzsaVar = (zzsa) message.obj;
        try {
            zzsbVar.zzc.queueInputBuffer(zzsaVar.zza, 0, zzsaVar.zzc, zzsaVar.zze, zzsaVar.zzf);
        } catch (RuntimeException e5) {
            zzry.zza(zzsbVar.zzf, null, e5);
        }
        zzsaVar2 = zzsaVar;
        if (zzsaVar2 != null) {
            arrayDeque = zza;
            synchronized (arrayDeque) {
                arrayDeque.add(zzsaVar2);
            }
        }
    }

    private static zzsa zzi() {
        ArrayDeque arrayDeque = zza;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new zzsa();
                }
                return (zzsa) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    private static byte[] zzj(@Nullable byte[] bArr, @Nullable byte[] bArr2) {
        int length;
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < (length = bArr.length)) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    @Nullable
    private static int[] zzk(@Nullable int[] iArr, @Nullable int[] iArr2) {
        int length;
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < (length = iArr.length)) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, length);
        return iArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzb() {
        if (this.zzh) {
            try {
                Handler handler = this.zze;
                if (handler == null) {
                    throw null;
                }
                handler.removeCallbacksAndMessages(null);
                this.zzg.zzc();
                Handler handler2 = this.zze;
                if (handler2 == null) {
                    throw null;
                }
                handler2.obtainMessage(3).sendToTarget();
                this.zzg.zza();
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzc() {
        RuntimeException runtimeException = (RuntimeException) this.zzf.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzd(int i3, int i4, int i5, long j3, int i6) {
        zzc();
        zzsa zzsaVarZzi = zzi();
        zzsaVarZzi.zza(i3, 0, i5, j3, i6);
        Handler handler = this.zze;
        int i7 = zzen.zza;
        handler.obtainMessage(1, zzsaVarZzi).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zze(int i3, int i4, zzhj zzhjVar, long j3, int i5) {
        zzc();
        zzsa zzsaVarZzi = zzi();
        zzsaVarZzi.zza(i3, 0, 0, j3, 0);
        MediaCodec.CryptoInfo cryptoInfo = zzsaVarZzi.zzd;
        cryptoInfo.numSubSamples = zzhjVar.zzf;
        cryptoInfo.numBytesOfClearData = zzk(zzhjVar.zzd, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = zzk(zzhjVar.zze, cryptoInfo.numBytesOfEncryptedData);
        byte[] bArrZzj = zzj(zzhjVar.zzb, cryptoInfo.key);
        bArrZzj.getClass();
        cryptoInfo.key = bArrZzj;
        byte[] bArrZzj2 = zzj(zzhjVar.zza, cryptoInfo.iv);
        bArrZzj2.getClass();
        cryptoInfo.iv = bArrZzj2;
        cryptoInfo.mode = zzhjVar.zzc;
        if (zzen.zza >= 24) {
            AbstractC2861f.m35622a();
            cryptoInfo.setPattern(AbstractC2570c.m33394a(zzhjVar.zzg, zzhjVar.zzh));
        }
        this.zze.obtainMessage(2, zzsaVarZzi).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzf(Bundle bundle) {
        zzc();
        Handler handler = this.zze;
        int i3 = zzen.zza;
        handler.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzg() {
        if (this.zzh) {
            zzb();
            this.zzd.quit();
        }
        this.zzh = false;
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzh() {
        if (this.zzh) {
            return;
        }
        this.zzd.start();
        this.zze = new zzrz(this, this.zzd.getLooper());
        this.zzh = true;
    }
}
