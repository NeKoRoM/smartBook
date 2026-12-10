package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeiv {
    private final Clock zza;
    private final zzeix zzb;
    private final zzflr zzc;

    @GuardedBy
    private final LinkedHashMap zzd = new LinkedHashMap();
    private final boolean zze = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgI)).booleanValue();
    private final zzefg zzf;
    private boolean zzg;
    private long zzh;
    private long zzi;

    public zzeiv(Clock clock, zzeix zzeixVar, zzefg zzefgVar, zzflr zzflrVar) {
        this.zza = clock;
        this.zzb = zzeixVar;
        this.zzf = zzefgVar;
        this.zzc = zzflrVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized boolean zzq(zzfet zzfetVar) {
        zzeiu zzeiuVar = (zzeiu) this.zzd.get(zzfetVar);
        if (zzeiuVar == null) {
            return false;
        }
        return zzeiuVar.zzc == 8;
    }

    public final synchronized long zza() {
        return this.zzh;
    }

    final synchronized ListenableFuture zzf(zzfff zzfffVar, zzfet zzfetVar, ListenableFuture listenableFuture, zzfln zzflnVar) {
        zzfew zzfewVar = zzfffVar.zzb.zzb;
        long jElapsedRealtime = this.zza.elapsedRealtime();
        String str = zzfetVar.zzw;
        if (str != null) {
            this.zzd.put(zzfetVar, new zzeiu(str, zzfetVar.zzaf, 9, 0L, null));
            zzgei.zzr(listenableFuture, new zzeit(this, jElapsedRealtime, zzfewVar, zzfetVar, str, zzflnVar, zzfffVar), zzcaj.zzf);
        }
        return listenableFuture;
    }

    public final synchronized String zzg() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.zzd.entrySet().iterator();
            while (it.hasNext()) {
                zzeiu zzeiuVar = (zzeiu) ((Map.Entry) it.next()).getValue();
                if (zzeiuVar.zzc != Integer.MAX_VALUE) {
                    arrayList.add(zzeiuVar.toString());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return TextUtils.join("_", arrayList);
    }

    public final synchronized void zzi(@Nullable zzfet zzfetVar) {
        try {
            this.zzh = this.zza.elapsedRealtime() - this.zzi;
            if (zzfetVar != null) {
                this.zzf.zze(zzfetVar);
            }
            this.zzg = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzj() {
        this.zzh = this.zza.elapsedRealtime() - this.zzi;
    }

    public final synchronized void zzk(List list) {
        this.zzi = this.zza.elapsedRealtime();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfet zzfetVar = (zzfet) it.next();
            if (!TextUtils.isEmpty(zzfetVar.zzw)) {
                this.zzd.put(zzfetVar, new zzeiu(zzfetVar.zzw, zzfetVar.zzaf, Integer.MAX_VALUE, 0L, null));
            }
        }
    }

    public final synchronized void zzl() {
        this.zzi = this.zza.elapsedRealtime();
    }

    public final synchronized void zzm(zzfet zzfetVar) {
        zzeiu zzeiuVar = (zzeiu) this.zzd.get(zzfetVar);
        if (zzeiuVar == null || this.zzg) {
            return;
        }
        zzeiuVar.zzc = 8;
    }
}
