package com.google.android.gms.internal.ads;

import com.json.C14170v8;

/* JADX INFO: loaded from: classes9.dex */
final class zzgew extends zzgcy.zzi implements Runnable {
    private final Runnable zza;

    public zzgew(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzd(th);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcy
    protected final String zza() {
        return "task=[" + this.zza.toString() + C14170v8.i.f104248e;
    }
}
