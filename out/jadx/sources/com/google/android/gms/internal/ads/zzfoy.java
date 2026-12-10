package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes7.dex */
final class zzfoy implements Runnable {
    zzfoy() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (zzfpb.zzc != null) {
            zzfpb.zzc.post(zzfpb.zzd);
            zzfpb.zzc.postDelayed(zzfpb.zze, 200L);
        }
    }
}
