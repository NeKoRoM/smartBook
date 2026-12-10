package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
final class zzdhc implements zzcrt {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final zzhgp zzd;
    private final zzdjj zze;

    zzdhc(Map map, Map map2, Map map3, zzhgp zzhgpVar, zzdjj zzdjjVar) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = map3;
        this.zzd = zzhgpVar;
        this.zze = zzdjjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcrt
    @Nullable
    public final zzefb zza(int i3, String str) {
        zzefb zzefbVarZza;
        zzefb zzefbVar = (zzefb) this.zza.get(str);
        if (zzefbVar != null) {
            return zzefbVar;
        }
        if (i3 != 1) {
            if (i3 != 4) {
                return null;
            }
            zzehp zzehpVar = (zzehp) this.zzc.get(str);
            if (zzehpVar != null) {
                return new zzefc(zzehpVar, new zzfwh() { // from class: com.google.android.gms.internal.ads.zzcrv
                    @Override // com.google.android.gms.internal.ads.zzfwh
                    public final Object apply(Object obj) {
                        return new zzcry((List) obj);
                    }
                });
            }
            zzefbVarZza = (zzefb) this.zzb.get(str);
            if (zzefbVarZza == null) {
                return null;
            }
        } else if (this.zze.zze() == null || (zzefbVarZza = ((zzcrt) this.zzd.zzb()).zza(i3, str)) == null) {
            return null;
        }
        return new zzefc(zzefbVarZza, new zzfwh() { // from class: com.google.android.gms.internal.ads.zzcrw
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                return new zzcry((zzcrq) obj);
            }
        });
    }
}
