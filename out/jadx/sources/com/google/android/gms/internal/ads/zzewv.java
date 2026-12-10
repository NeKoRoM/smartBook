package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class zzewv implements zzevy {

    @VisibleForTesting
    final String zza;
    final int zzb;

    /* synthetic */ zzewv(String str, int i3, zzewu zzewuVar) {
        this.zza = str;
        this.zzb = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzevy
    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkb)).booleanValue()) {
            if (!TextUtils.isEmpty(this.zza)) {
                bundle.putString("topics", this.zza);
            }
            int i3 = this.zzb;
            if (i3 != -1) {
                bundle.putInt("atps", i3);
            }
        }
    }
}
