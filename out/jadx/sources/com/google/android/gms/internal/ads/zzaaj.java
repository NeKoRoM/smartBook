package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class zzaaj extends HandlerThread implements Handler.Callback {
    private zzdi zza;
    private Handler zzb;

    @Nullable
    private Error zzc;

    @Nullable
    private RuntimeException zzd;

    @Nullable
    private zzaal zze;

    public zzaaj() {
        super("ExoPlayer:PlaceholderSurface");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i3 = message.what;
        try {
            if (i3 == 1) {
                try {
                    int i4 = message.arg1;
                    zzdi zzdiVar = this.zza;
                    if (zzdiVar == null) {
                        throw null;
                    }
                    zzdiVar.zzb(i4);
                    this.zze = new zzaal(this, this.zza.zza(), i4 != 0, null);
                    synchronized (this) {
                        notify();
                    }
                } catch (zzdj e3) {
                    zzdt.zzd("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.zzd = new IllegalStateException(e3);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e4) {
                    zzdt.zzd("PlaceholderSurface", "Failed to initialize placeholder surface", e4);
                    this.zzc = e4;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e5) {
                    zzdt.zzd("PlaceholderSurface", "Failed to initialize placeholder surface", e5);
                    this.zzd = e5;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i3 == 2) {
                try {
                    zzdi zzdiVar2 = this.zza;
                    if (zzdiVar2 == null) {
                        throw null;
                    }
                    zzdiVar2.zzc();
                    return true;
                } catch (Throwable th) {
                    try {
                        zzdt.zzd("PlaceholderSurface", "Failed to release placeholder surface", th);
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }

    public final zzaal zza(int i3) {
        boolean z2;
        start();
        this.zzb = new Handler(getLooper(), this);
        this.zza = new zzdi(this.zzb, null);
        synchronized (this) {
            z2 = false;
            this.zzb.obtainMessage(1, i3, 0).sendToTarget();
            while (this.zze == null && this.zzd == null && this.zzc == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.zzd;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = this.zzc;
        if (error != null) {
            throw error;
        }
        zzaal zzaalVar = this.zze;
        zzaalVar.getClass();
        return zzaalVar;
    }

    public final void zzb() {
        Handler handler = this.zzb;
        handler.getClass();
        handler.sendEmptyMessage(2);
    }
}
