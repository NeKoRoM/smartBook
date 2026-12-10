package com.google.android.gms.internal.ads;

import androidx.annotation.RequiresApi;
import com.google.android.gms.ads.p199h5.OnH5AdsEventListener;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public final class zzbkn extends zzbkp {
    private final OnH5AdsEventListener zza;

    public zzbkn(OnH5AdsEventListener onH5AdsEventListener) {
        this.zza = onH5AdsEventListener;
    }

    @Override // com.google.android.gms.internal.ads.zzbkq
    public final void zzb(String str) {
        this.zza.onH5AdsEvent(str);
    }
}
