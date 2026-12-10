package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes.dex */
public final class zzett implements zzevy {
    public final Bundle zza;

    public zzett(Bundle bundle) {
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzevy
    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle bundleZza = zzfgc.zza(bundle, C14170v8.h.f104137G);
        bundleZza.putBundle("android_mem_info", this.zza);
        bundle.putBundle(C14170v8.h.f104137G, bundleZza);
    }
}
