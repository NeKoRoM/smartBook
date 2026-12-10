package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzbjp implements zzbjr {
    zzbjp() {
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfk zzcfkVar = (zzcfk) obj;
        if (map.keySet().contains("start")) {
            zzcfkVar.zzax(true);
        }
        if (map.keySet().contains("stop")) {
            zzcfkVar.zzax(false);
        }
    }
}
