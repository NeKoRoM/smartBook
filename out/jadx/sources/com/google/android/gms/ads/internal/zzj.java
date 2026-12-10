package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzfqs;

/* JADX INFO: loaded from: classes2.dex */
final class zzj implements zzfqs {
    final /* synthetic */ zzk zza;

    zzj(zzk zzkVar) {
        this.zza = zzkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfqs
    public final void zza(int i3, long j3) {
        this.zza.zzi.zzd(i3, System.currentTimeMillis() - j3);
    }

    @Override // com.google.android.gms.internal.ads.zzfqs
    public final void zzb(int i3, long j3, String str) {
        this.zza.zzi.zze(i3, System.currentTimeMillis() - j3, str);
    }
}
