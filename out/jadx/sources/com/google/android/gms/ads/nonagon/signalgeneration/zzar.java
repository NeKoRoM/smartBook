package com.google.android.gms.ads.nonagon.signalgeneration;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzdfa;
import com.google.android.gms.internal.ads.zzgee;

/* JADX INFO: loaded from: classes11.dex */
final class zzar implements zzgee {
    final /* synthetic */ zzdfa zza;

    zzar(zzdfa zzdfaVar) {
        this.zza = zzdfaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        this.zza.zzb(th.getMessage());
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* synthetic */ void zzb(@Nullable Object obj) {
        this.zza.zza((zzbd) obj);
    }
}
