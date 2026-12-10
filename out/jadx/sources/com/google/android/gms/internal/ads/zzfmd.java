package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdFormat;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes9.dex */
public final class zzfmd {
    private final zzdsm zza;

    zzfmd(zzdsm zzdsmVar) {
        this.zza = zzdsmVar;
    }

    public final void zza(AdFormat adFormat, long j3, Optional optional) {
        final zzdsl zzdslVarZza = this.zza.zza();
        zzdslVarZza.zzb("plaac_ts", Long.toString(j3));
        zzdslVarZza.zzb("ad_format", adFormat.name());
        zzdslVarZza.zzb("action", "is_ad_available");
        optional.ifPresent(new Consumer() { // from class: com.google.android.gms.internal.ads.zzfmc
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                zzdslVarZza.zzb("plaay_ts", Long.toString(((Long) obj).longValue()));
            }
        });
        zzdslVarZza.zzf();
    }
}
