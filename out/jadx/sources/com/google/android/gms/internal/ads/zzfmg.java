package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfmg {
    private final ConcurrentMap zza = new ConcurrentHashMap();
    private final ConcurrentMap zzb = new ConcurrentHashMap();
    private final zzfmp zzc;
    private final zzfmd zzd;
    private final Clock zze;

    zzfmg(zzfmp zzfmpVar, zzfmd zzfmdVar, Clock clock) {
        this.zzc = zzfmpVar;
        this.zzd = zzfmdVar;
        this.zze = clock;
    }

    static String zzd(String str, @Nullable AdFormat adFormat) {
        return str + "#" + (adFormat == null ? "NULL" : adFormat.name());
    }

    private final synchronized List zzj(List list) {
        ArrayList arrayList;
        try {
            HashSet hashSet = new HashSet();
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.gms.ads.internal.client.zzft zzftVar = (com.google.android.gms.ads.internal.client.zzft) it.next();
                String strZzd = zzd(zzftVar.zza, AdFormat.getAdFormat(zzftVar.zzb));
                hashSet.add(strZzd);
                zzfmo zzfmoVar = (zzfmo) this.zza.get(strZzd);
                if (zzfmoVar == null) {
                    arrayList.add(zzftVar);
                } else if (!zzfmoVar.zze.equals(zzftVar)) {
                    this.zzb.put(strZzd, zzfmoVar);
                    this.zza.remove(strZzd);
                }
            }
            Iterator it2 = this.zza.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains((String) entry.getKey())) {
                    this.zzb.put((String) entry.getKey(), (zzfmo) entry.getValue());
                    it2.remove();
                }
            }
            Iterator it3 = this.zzb.entrySet().iterator();
            while (it3.hasNext()) {
                zzfmo zzfmoVar2 = (zzfmo) ((Map.Entry) it3.next()).getValue();
                zzfmoVar2.zzk();
                if (!zzfmoVar2.zzl()) {
                    it3.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    private final synchronized Optional zzk(final Class cls, String str, AdFormat adFormat) {
        ConcurrentMap concurrentMap = this.zza;
        String strZzd = zzd(str, adFormat);
        if (!concurrentMap.containsKey(strZzd) && !this.zzb.containsKey(strZzd)) {
            return Optional.empty();
        }
        zzfmo zzfmoVar = (zzfmo) this.zza.get(strZzd);
        if (zzfmoVar == null && (zzfmoVar = (zzfmo) this.zzb.get(strZzd)) == null) {
            return Optional.empty();
        }
        try {
            Optional optionalOfNullable = Optional.ofNullable(zzfmoVar.zzd());
            Objects.requireNonNull(cls);
            return optionalOfNullable.map(new Function() { // from class: com.google.android.gms.internal.ads.zzfmf
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return cls.cast(obj);
                }
            });
        } catch (ClassCastException e3) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "PreloadAdManager.pollAd");
            com.google.android.gms.ads.internal.util.zze.zzb("Unable to cast ad to the requested type:".concat(cls.getName()), e3);
            return Optional.empty();
        }
    }

    private final synchronized void zzl(String str, zzfmo zzfmoVar) {
        zzfmoVar.zzc();
        this.zza.put(str, zzfmoVar);
    }

    private final synchronized boolean zzm(String str, AdFormat adFormat) {
        long jCurrentTimeMillis = this.zze.currentTimeMillis();
        ConcurrentMap concurrentMap = this.zza;
        String strZzd = zzd(str, adFormat);
        boolean z2 = false;
        if (!concurrentMap.containsKey(strZzd) && !this.zzb.containsKey(strZzd)) {
            return false;
        }
        zzfmo zzfmoVar = (zzfmo) this.zza.get(strZzd);
        if (zzfmoVar == null) {
            zzfmoVar = (zzfmo) this.zzb.get(strZzd);
        }
        if (zzfmoVar != null && zzfmoVar.zzl()) {
            z2 = true;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzs)).booleanValue()) {
            this.zzd.zza(adFormat, jCurrentTimeMillis, z2 ? Optional.of(Long.valueOf(this.zze.currentTimeMillis())) : Optional.empty());
        }
        return z2;
    }

    @Nullable
    public final synchronized zzbaf zza(String str) {
        return (zzbaf) zzk(zzbaf.class, str, AdFormat.APP_OPEN_AD).orElse(null);
    }

    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzby zzb(String str) {
        return (com.google.android.gms.ads.internal.client.zzby) zzk(com.google.android.gms.ads.internal.client.zzby.class, str, AdFormat.INTERSTITIAL).orElse(null);
    }

    @Nullable
    public final synchronized zzbxc zzc(String str) {
        return (zzbxc) zzk(zzbxc.class, str, AdFormat.REWARDED).orElse(null);
    }

    public final void zze(zzbpg zzbpgVar) {
        this.zzc.zzb(zzbpgVar);
    }

    public final synchronized void zzf(List list, com.google.android.gms.ads.internal.client.zzcf zzcfVar) {
        for (com.google.android.gms.ads.internal.client.zzft zzftVar : zzj(list)) {
            String str = zzftVar.zza;
            AdFormat adFormat = AdFormat.getAdFormat(zzftVar.zzb);
            zzfmo zzfmoVarZza = this.zzc.zza(zzftVar, zzcfVar);
            if (adFormat != null && zzfmoVarZza != null) {
                zzl(zzd(str, adFormat), zzfmoVarZza);
            }
        }
    }

    public final synchronized boolean zzg(String str) {
        return zzm(str, AdFormat.APP_OPEN_AD);
    }

    public final synchronized boolean zzh(String str) {
        return zzm(str, AdFormat.INTERSTITIAL);
    }

    public final synchronized boolean zzi(String str) {
        return zzm(str, AdFormat.REWARDED);
    }
}
