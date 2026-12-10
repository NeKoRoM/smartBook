package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class zzgav extends zzfxq {
    final transient zzfxg zza;

    zzgav(Map map, zzfxg zzfxgVar) {
        super(map);
        this.zza = zzfxgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfxq, com.google.android.gms.internal.ads.zzfyh
    protected final /* bridge */ /* synthetic */ Collection zza() {
        return (List) this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzfyh, com.google.android.gms.internal.ads.zzfyk
    final Map zzj() {
        return zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzfyh, com.google.android.gms.internal.ads.zzfyk
    final Set zzl() {
        return zzm();
    }
}
