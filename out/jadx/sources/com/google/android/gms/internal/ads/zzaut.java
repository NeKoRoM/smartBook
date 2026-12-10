package com.google.android.gms.internal.ads;

import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes7.dex */
final class zzaut implements Runnable {
    final /* synthetic */ zzauu zza;

    zzaut(zzauu zzauuVar) {
        this.zza = zzauuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zza.zzo) {
            if (this.zza.zzp) {
                return;
            }
            this.zza.zzp = true;
            try {
                zzauu.zzj(this.zza);
            } catch (Exception e3) {
                this.zza.zzh.zzc(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT, -1L, e3);
            }
            synchronized (this.zza.zzo) {
                this.zza.zzp = false;
            }
        }
    }
}
