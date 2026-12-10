package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes14.dex */
abstract class zzfyh extends zzfyk implements Serializable {
    private final transient Map zza;
    private transient int zzb;

    protected zzfyh(Map map) {
        zzfwq.zze(map.isEmpty());
        this.zza = map;
    }

    static /* bridge */ /* synthetic */ void zzo(zzfyh zzfyhVar, Object obj) {
        Object objRemove;
        try {
            objRemove = zzfyhVar.zza.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            zzfyhVar.zzb -= size;
        }
    }

    abstract Collection zza();

    Collection zzb(Collection collection) {
        throw null;
    }

    Collection zzc(Object obj, Collection collection) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgam
    public final int zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfyk
    final Collection zzf() {
        return new zzfyj(this);
    }

    @Override // com.google.android.gms.internal.ads.zzfyk
    final Iterator zzg() {
        return new zzfxr(this);
    }

    final List zzh(Object obj, List list, @CheckForNull zzfye zzfyeVar) {
        return list instanceof RandomAccess ? new zzfya(this, obj, list, zzfyeVar) : new zzfyg(this, obj, list, zzfyeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfyk
    Map zzj() {
        throw null;
    }

    final Map zzk() {
        Map map = this.zza;
        if (map instanceof NavigableMap) {
            return new zzfxy(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new zzfyb(this, (SortedMap) map) : new zzfxu(this, map);
    }

    @Override // com.google.android.gms.internal.ads.zzfyk
    Set zzl() {
        throw null;
    }

    final Set zzm() {
        Map map = this.zza;
        if (map instanceof NavigableMap) {
            return new zzfxz(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new zzfyc(this, (SortedMap) map) : new zzfxx(this, map);
    }

    @Override // com.google.android.gms.internal.ads.zzgam
    public final void zzp() {
        Iterator it = this.zza.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfyk, com.google.android.gms.internal.ads.zzgam
    public final boolean zzq(Object obj, Object obj2) {
        Collection collection = (Collection) this.zza.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.zzb++;
            return true;
        }
        Collection collectionZza = zza();
        if (!collectionZza.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.zzb++;
        this.zza.put(obj, collectionZza);
        return true;
    }
}
