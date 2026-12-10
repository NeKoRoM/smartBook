package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes13.dex */
public final class zzapl {
    public final int zza;
    public final byte[] zzb;

    @Nullable
    public final Map zzc;

    @Nullable
    public final List zzd;
    public final boolean zze;

    private zzapl(int i3, byte[] bArr, @Nullable Map map, @Nullable List list, boolean z2, long j3) {
        this.zza = i3;
        this.zzb = bArr;
        this.zzc = map;
        this.zzd = list == null ? null : Collections.unmodifiableList(list);
        this.zze = z2;
    }

    @Deprecated
    public zzapl(int i3, byte[] bArr, @Nullable Map map, boolean z2, long j3) {
        this(i3, bArr, map, zza(map), z2, j3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzapl(int i3, byte[] bArr, boolean z2, long j3, @Nullable List list) {
        Map treeMap;
        if (list == null) {
            treeMap = null;
        } else if (list.isEmpty()) {
            treeMap = Collections.emptyMap();
        } else {
            treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzaph zzaphVar = (zzaph) it.next();
                treeMap.put(zzaphVar.zza(), zzaphVar.zzb());
            }
        }
        this(i3, bArr, treeMap, list, z2, j3);
    }

    @Deprecated
    public zzapl(byte[] bArr, @Nullable Map map) {
        this(200, bArr, map, zza(map), false, 0L);
    }

    @Nullable
    private static List zza(@Nullable Map map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new zzaph((String) entry.getKey(), (String) entry.getValue()));
        }
        return arrayList;
    }
}
