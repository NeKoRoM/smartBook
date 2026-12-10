package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzamc implements zzakd {
    private final List zza;
    private final long[] zzb;
    private final long[] zzc;

    public zzamc(List list) {
        this.zza = Collections.unmodifiableList(new ArrayList(list));
        int size = list.size();
        this.zzb = new long[size + size];
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzalr zzalrVar = (zzalr) list.get(i3);
            long[] jArr = this.zzb;
            int i4 = i3 + i3;
            jArr[i4] = zzalrVar.zzb;
            jArr[i4 + 1] = zzalrVar.zzc;
        }
        long[] jArr2 = this.zzb;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.zzc = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // com.google.android.gms.internal.ads.zzakd
    public final int zza() {
        return this.zzc.length;
    }

    @Override // com.google.android.gms.internal.ads.zzakd
    public final long zzb(int i3) {
        zzdb.zzd(i3 >= 0);
        zzdb.zzd(i3 < this.zzc.length);
        return this.zzc[i3];
    }

    @Override // com.google.android.gms.internal.ads.zzakd
    public final List zzc(long j3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            long[] jArr = this.zzb;
            int i4 = i3 + i3;
            if (jArr[i4] <= j3 && j3 < jArr[i4 + 1]) {
                zzalr zzalrVar = (zzalr) this.zza.get(i3);
                zzct zzctVar = zzalrVar.zza;
                if (zzctVar.zze == -3.4028235E38f) {
                    arrayList2.add(zzalrVar);
                } else {
                    arrayList.add(zzctVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: com.google.android.gms.internal.ads.zzamb
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((zzalr) obj).zzb, ((zzalr) obj2).zzb);
            }
        });
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            zzcr zzcrVarZzb = ((zzalr) arrayList2.get(i5)).zza.zzb();
            zzcrVarZzb.zze((-1) - i5, 1);
            arrayList.add(zzcrVarZzb.zzp());
        }
        return arrayList;
    }
}
