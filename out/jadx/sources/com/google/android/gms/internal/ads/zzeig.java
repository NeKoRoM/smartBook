package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes13.dex */
final class zzeig {

    @GuardedBy
    private final zzgfa zzc;

    @GuardedBy
    private zzeiw zzf;
    private final String zzh;
    private final int zzi;
    private final zzeiv zzj;
    private zzfet zzk;

    @GuardedBy
    private final Map zza = new HashMap();

    @GuardedBy
    private final List zzb = new ArrayList();

    @GuardedBy
    private final List zzd = new ArrayList();

    @GuardedBy
    private final Set zze = new HashSet();

    @GuardedBy
    private int zzg = Integer.MAX_VALUE;

    @GuardedBy
    private boolean zzl = false;

    zzeig(zzfff zzfffVar, zzeiv zzeivVar, zzgfa zzgfaVar) {
        this.zzi = zzfffVar.zzb.zzb.zzr;
        this.zzj = zzeivVar;
        this.zzc = zzgfaVar;
        this.zzh = zzejc.zzc(zzfffVar);
        List list = zzfffVar.zzb.zza;
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.zza.put((zzfet) list.get(i3), Integer.valueOf(i3));
        }
        this.zzb.addAll(list);
    }

    private final synchronized void zze() {
        this.zzj.zzi(this.zzk);
        zzeiw zzeiwVar = this.zzf;
        if (zzeiwVar != null) {
            this.zzc.zzc(zzeiwVar);
        } else {
            this.zzc.zzd(new zzeiz(3, this.zzh));
        }
    }

    private final synchronized boolean zzf(boolean z2) {
        try {
            for (zzfet zzfetVar : this.zzb) {
                Integer num = (Integer) this.zza.get(zzfetVar);
                int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                if (z2 || !this.zze.contains(zzfetVar.zzat)) {
                    int i3 = this.zzg;
                    if (iIntValue < i3) {
                        return true;
                    }
                    if (iIntValue > i3) {
                        break;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized boolean zzg() {
        try {
            Iterator it = this.zzd.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) this.zza.get((zzfet) it.next());
                if ((num != null ? num.intValue() : Integer.MAX_VALUE) < this.zzg) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized boolean zzh() {
        return zzf(true) || zzg();
    }

    private final synchronized boolean zzi() {
        if (this.zzl) {
            return false;
        }
        if (!this.zzb.isEmpty() && ((zzfet) this.zzb.get(0)).zzav && !this.zzd.isEmpty()) {
            return false;
        }
        if (!zzd()) {
            List list = this.zzd;
            if (list.size() < this.zzi && zzf(false)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    final synchronized zzfet zza() {
        try {
            if (zzi()) {
                for (int i3 = 0; i3 < this.zzb.size(); i3++) {
                    zzfet zzfetVar = (zzfet) this.zzb.get(i3);
                    String str = zzfetVar.zzat;
                    if (!this.zze.contains(str)) {
                        if (zzfetVar.zzav) {
                            this.zzl = true;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            this.zze.add(str);
                        }
                        this.zzd.add(zzfetVar);
                        return (zzfet) this.zzb.remove(i3);
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void zzb(Throwable th, zzfet zzfetVar) {
        this.zzl = false;
        this.zzd.remove(zzfetVar);
        this.zze.remove(zzfetVar.zzat);
        if (zzd() || zzh()) {
            return;
        }
        zze();
    }

    final synchronized void zzc(zzeiw zzeiwVar, zzfet zzfetVar) {
        this.zzl = false;
        this.zzd.remove(zzfetVar);
        if (zzd()) {
            zzeiwVar.zzr();
            return;
        }
        Integer num = (Integer) this.zza.get(zzfetVar);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        if (iIntValue > this.zzg) {
            this.zzj.zzm(zzfetVar);
            return;
        }
        if (this.zzf != null) {
            this.zzj.zzm(this.zzk);
        }
        this.zzg = iIntValue;
        this.zzf = zzeiwVar;
        this.zzk = zzfetVar;
        if (zzh()) {
            return;
        }
        zze();
    }

    final synchronized boolean zzd() {
        return this.zzc.isDone();
    }
}
