package com.google.android.gms.internal.ads;

import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class zzhfs {
    final LinkedHashMap zza;

    zzhfs(int i3) {
        this.zza = zzhfu.zzb(i3);
    }

    final zzhfs zza(Object obj, zzhgg zzhggVar) {
        zzhgf.zza(obj, C14170v8.h.f104159W);
        zzhgf.zza(zzhggVar, IronSourceConstants.EVENTS_PROVIDER);
        this.zza.put(obj, zzhggVar);
        return this;
    }
}
