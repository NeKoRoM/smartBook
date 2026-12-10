package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class zzdsp implements zzfjs {
    private final zzdsh zzb;
    private final Clock zzc;
    private final Map zza = new HashMap();
    private final Map zzd = new HashMap();

    public zzdsp(zzdsh zzdshVar, Set set, Clock clock) {
        this.zzb = zzdshVar;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzdso zzdsoVar = (zzdso) it.next();
            this.zzd.put(zzdsoVar.zzc, zzdsoVar);
        }
        this.zzc = clock;
    }

    private final void zze(zzfjl zzfjlVar, boolean z2) {
        zzfjl zzfjlVar2 = ((zzdso) this.zzd.get(zzfjlVar)).zzb;
        if (this.zza.containsKey(zzfjlVar2)) {
            String str = true != z2 ? "f." : "s.";
            long jElapsedRealtime = this.zzc.elapsedRealtime() - ((Long) this.zza.get(zzfjlVar2)).longValue();
            this.zzb.zzb().put("label.".concat(((zzdso) this.zzd.get(zzfjlVar)).zza), str.concat(String.valueOf(Long.toString(jElapsedRealtime))));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfjs
    public final void zzd(zzfjl zzfjlVar, String str) {
        if (this.zza.containsKey(zzfjlVar)) {
            long jElapsedRealtime = this.zzc.elapsedRealtime() - ((Long) this.zza.get(zzfjlVar)).longValue();
            zzdsh zzdshVar = this.zzb;
            String strValueOf = String.valueOf(str);
            zzdshVar.zzb().put("task.".concat(strValueOf), "s.".concat(String.valueOf(Long.toString(jElapsedRealtime))));
        }
        if (this.zzd.containsKey(zzfjlVar)) {
            zze(zzfjlVar, true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfjs
    public final void zzdC(zzfjl zzfjlVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzfjs
    public final void zzdD(zzfjl zzfjlVar, String str, Throwable th) {
        if (this.zza.containsKey(zzfjlVar)) {
            long jElapsedRealtime = this.zzc.elapsedRealtime() - ((Long) this.zza.get(zzfjlVar)).longValue();
            zzdsh zzdshVar = this.zzb;
            String strValueOf = String.valueOf(str);
            zzdshVar.zzb().put("task.".concat(strValueOf), "f.".concat(String.valueOf(Long.toString(jElapsedRealtime))));
        }
        if (this.zzd.containsKey(zzfjlVar)) {
            zze(zzfjlVar, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfjs
    public final void zzdE(zzfjl zzfjlVar, String str) {
        this.zza.put(zzfjlVar, Long.valueOf(this.zzc.elapsedRealtime()));
    }
}
