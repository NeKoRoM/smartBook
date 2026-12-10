package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes13.dex */
public final class zzgbq {
    static int zza(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    public static zzgbo zzb(Set set, Set set2) {
        zzfwq.zzc(set, "set1");
        zzfwq.zzc(set2, "set2");
        return new zzgbk(set, set2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Set zzc(Set set, zzfwr zzfwrVar) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof zzgbl)) {
                set.getClass();
                return new zzgbl(set, zzfwrVar);
            }
            zzgbl zzgblVar = (zzgbl) set;
            return new zzgbl((Set) zzgblVar.zza, zzfwu.zza(zzgblVar.zzb, zzfwrVar));
        }
        SortedSet sortedSet = (SortedSet) set;
        if (!(sortedSet instanceof zzgbl)) {
            sortedSet.getClass();
            return new zzgbm(sortedSet, zzfwrVar);
        }
        zzgbl zzgblVar2 = (zzgbl) sortedSet;
        return new zzgbm((SortedSet) zzgblVar2.zza, zzfwu.zza(zzgblVar2.zzb, zzfwrVar));
    }

    static boolean zzd(Set set, @CheckForNull Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    static boolean zze(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof zzgaw) {
            collection = ((zzgaw) collection).zza();
        }
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            return zzf(set, collection.iterator());
        }
        Iterator it = set.iterator();
        collection.getClass();
        boolean z2 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    static boolean zzf(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }
}
