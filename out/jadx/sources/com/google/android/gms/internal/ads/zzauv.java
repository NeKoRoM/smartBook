package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes8.dex */
final class zzauv implements Runnable {
    final /* synthetic */ zzauw zza;

    zzauv(zzauw zzauwVar) {
        this.zza = zzauwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        if (this.zza.zzb != null) {
            return;
        }
        synchronized (zzauw.zzc) {
            if (this.zza.zzb != null) {
                return;
            }
            boolean z2 = false;
            try {
                zBooleanValue = ((Boolean) zzbcn.zzcE.zze()).booleanValue();
            } catch (IllegalStateException unused) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                try {
                    zzauw.zza = zzfrr.zzb(this.zza.zze.zza, "ADSHIELD", null);
                } catch (Throwable unused2) {
                }
            }
            z2 = zBooleanValue;
            this.zza.zzb = Boolean.valueOf(z2);
            zzauw.zzc.open();
        }
    }
}
