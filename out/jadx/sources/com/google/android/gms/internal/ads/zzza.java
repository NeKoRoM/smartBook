package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes11.dex */
@SuppressLint({"HandlerLeak"})
final class zzza extends Handler implements Runnable {
    final /* synthetic */ zzzg zza;
    private final zzzb zzb;
    private final long zzc;

    @Nullable
    private zzyy zzd;

    @Nullable
    private IOException zze;
    private int zzf;

    @Nullable
    private Thread zzg;
    private boolean zzh;
    private volatile boolean zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzza(zzzg zzzgVar, Looper looper, zzzb zzzbVar, zzyy zzyyVar, int i3, long j3) {
        super(looper);
        this.zza = zzzgVar;
        this.zzb = zzzbVar;
        this.zzd = zzyyVar;
        this.zzc = j3;
    }

    private final void zzd() {
        SystemClock.elapsedRealtime();
        this.zzd.getClass();
        this.zze = null;
        zzzg zzzgVar = this.zza;
        Executor executor = zzzgVar.zzc;
        zzza zzzaVar = zzzgVar.zze;
        zzzaVar.getClass();
        executor.execute(zzzaVar);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.zzi) {
            return;
        }
        int i3 = message.what;
        if (i3 == 1) {
            zzd();
            return;
        }
        if (i3 == 4) {
            throw ((Error) message.obj);
        }
        this.zza.zze = null;
        long j3 = this.zzc;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = jElapsedRealtime - j3;
        zzyy zzyyVar = this.zzd;
        zzyyVar.getClass();
        if (this.zzh) {
            zzyyVar.zzJ(this.zzb, jElapsedRealtime, j4, false);
            return;
        }
        int i4 = message.what;
        if (i4 == 2) {
            try {
                zzyyVar.zzK(this.zzb, jElapsedRealtime, j4);
                return;
            } catch (RuntimeException e3) {
                zzdt.zzd("LoadTask", "Unexpected exception handling load completed", e3);
                this.zza.zzf = new zzze(e3);
                return;
            }
        }
        if (i4 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.zze = iOException;
        int i5 = this.zzf + 1;
        this.zzf = i5;
        zzyz zzyzVarZzu = zzyyVar.zzu(this.zzb, jElapsedRealtime, j4, iOException, i5);
        if (zzyzVarZzu.zza == 3) {
            this.zza.zzf = this.zze;
        } else if (zzyzVarZzu.zza != 2) {
            if (zzyzVarZzu.zza == 1) {
                this.zzf = 1;
            }
            zzc(zzyzVarZzu.zzb != C16907C.TIME_UNSET ? zzyzVarZzu.zzb : Math.min((this.zzf - 1) * 1000, 5000));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        try {
            synchronized (this) {
                z2 = this.zzh;
                this.zzg = Thread.currentThread();
            }
            if (!z2) {
                Trace.beginSection("load:" + this.zzb.getClass().getSimpleName());
                try {
                    this.zzb.zzh();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.zzg = null;
                Thread.interrupted();
            }
            if (this.zzi) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e3) {
            if (this.zzi) {
                return;
            }
            obtainMessage(3, e3).sendToTarget();
        } catch (Error e4) {
            if (!this.zzi) {
                zzdt.zzd("LoadTask", "Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        } catch (Exception e5) {
            if (this.zzi) {
                return;
            }
            zzdt.zzd("LoadTask", "Unexpected exception loading stream", e5);
            obtainMessage(3, new zzze(e5)).sendToTarget();
        } catch (OutOfMemoryError e6) {
            if (this.zzi) {
                return;
            }
            zzdt.zzd("LoadTask", "OutOfMemory error loading stream", e6);
            obtainMessage(3, new zzze(e6)).sendToTarget();
        }
    }

    public final void zza(boolean z2) {
        this.zzi = z2;
        this.zze = null;
        if (hasMessages(1)) {
            this.zzh = true;
            removeMessages(1);
            if (!z2) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.zzh = true;
                    this.zzb.zzg();
                    Thread thread = this.zzg;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z2) {
            this.zza.zze = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            zzyy zzyyVar = this.zzd;
            zzyyVar.getClass();
            zzyyVar.zzJ(this.zzb, jElapsedRealtime, jElapsedRealtime - this.zzc, true);
            this.zzd = null;
        }
    }

    public final void zzb(int i3) throws IOException {
        IOException iOException = this.zze;
        if (iOException != null && this.zzf > i3) {
            throw iOException;
        }
    }

    public final void zzc(long j3) {
        zzdb.zzf(this.zza.zze == null);
        this.zza.zze = this;
        if (j3 > 0) {
            sendEmptyMessageDelayed(1, j3);
        } else {
            zzd();
        }
    }
}
