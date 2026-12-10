package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzdk;

/* JADX INFO: loaded from: classes14.dex */
final class zzau extends zzdk {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzax zzb;

    zzau(zzax zzaxVar, Context context) {
        this.zza = context;
        this.zzb = zzaxVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdl
    public final void zze(@Nullable com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (zzeVar == null) {
            return;
        }
        this.zzb.zzi(this.zza, zzeVar.zzb, true, true);
    }
}
