package com.google.android.gms.internal.games;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzfn {
    private final Handler zza;
    private boolean zzc;
    final Object zzb = new Object();
    private final HashMap zzd = new HashMap();

    public zzfn(Looper looper, int i3) {
        this.zza = new zzfu(looper);
    }

    static /* bridge */ /* synthetic */ void zzb(zzfn zzfnVar) {
        synchronized (zzfnVar.zzb) {
            zzfnVar.zzc = false;
            zzfnVar.zzd();
        }
    }

    protected abstract void zza(String str, int i3);

    public final void zzc(String str, int i3) {
        synchronized (this.zzb) {
            try {
                if (!this.zzc) {
                    this.zzc = true;
                    this.zza.postDelayed(new zzfm(this), 1000L);
                }
                AtomicInteger atomicInteger = (AtomicInteger) this.zzd.get(str);
                if (atomicInteger == null) {
                    atomicInteger = new AtomicInteger();
                    this.zzd.put(str, atomicInteger);
                }
                atomicInteger.addAndGet(i3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzd() {
        synchronized (this.zzb) {
            try {
                for (Map.Entry entry : this.zzd.entrySet()) {
                    zza((String) entry.getKey(), ((AtomicInteger) entry.getValue()).get());
                }
                this.zzd.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
