package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.json.mediationsdk.metadata.C13781a;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzcmp implements zzclr {
    private final zzdvk zza;

    zzcmp(zzdvk zzdvkVar) {
        this.zza = zzdvkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzclr
    public final void zza(Map map) {
        String str = (String) map.get("test_mode_enabled");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.zza.zzo(str.equals(C13781a.f101796g));
    }
}
