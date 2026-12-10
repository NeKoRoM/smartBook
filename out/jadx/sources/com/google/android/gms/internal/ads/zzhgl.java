package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhgl implements zzhfx {
    private final List zza;
    private final List zzb;

    static {
        zzhfy.zza(Collections.emptySet());
    }

    /* synthetic */ zzhgl(List list, List list2, zzhgj zzhgjVar) {
        this.zza = list;
        this.zzb = list2;
    }

    public static zzhgk zza(int i3, int i4) {
        return new zzhgk(i3, i4, null);
    }

    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final Set zzb() {
        int size = this.zza.size();
        ArrayList arrayList = new ArrayList(this.zzb.size());
        int size2 = this.zzb.size();
        for (int i3 = 0; i3 < size2; i3++) {
            Collection collection = (Collection) ((zzhgg) this.zzb.get(i3)).zzb();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetZza = zzhfu.zza(size);
        int size3 = this.zza.size();
        for (int i4 = 0; i4 < size3; i4++) {
            Object objZzb = ((zzhgg) this.zza.get(i4)).zzb();
            objZzb.getClass();
            hashSetZza.add(objZzb);
        }
        int size4 = arrayList.size();
        for (int i5 = 0; i5 < size4; i5++) {
            for (Object obj : (Collection) arrayList.get(i5)) {
                obj.getClass();
                hashSetZza.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSetZza);
    }
}
