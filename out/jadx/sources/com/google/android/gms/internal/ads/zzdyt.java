package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class zzdyt implements zzdyv {
    private final Map zza;
    private final zzges zzb;
    private final zzczh zzc;

    public zzdyt(Map map, zzges zzgesVar, zzczh zzczhVar) {
        this.zza = map;
        this.zzb = zzgesVar;
        this.zzc = zzczhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdyv
    public final ListenableFuture zzb(final zzbvx zzbvxVar) {
        this.zzc.zzdn(zzbvxVar);
        ListenableFuture listenableFutureZzg = zzgei.zzg(new zzdwn(3));
        for (String str : ((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhR)).split(StringUtils.COMMA)) {
            final zzhgp zzhgpVar = (zzhgp) this.zza.get(str.trim());
            if (zzhgpVar != null) {
                listenableFutureZzg = zzgei.zzf(listenableFutureZzg, zzdwn.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdyr
                    @Override // com.google.android.gms.internal.ads.zzgdp
                    public final ListenableFuture zza(Object obj) {
                        return ((zzdyv) zzhgpVar.zzb()).zzb(zzbvxVar);
                    }
                }, this.zzb);
            }
        }
        zzgei.zzr(listenableFutureZzg, new zzdys(this), zzcaj.zzf);
        return listenableFutureZzg;
    }
}
