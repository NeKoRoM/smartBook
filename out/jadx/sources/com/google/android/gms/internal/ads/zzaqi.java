package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@VisibleForTesting
final class zzaqi {
    long zza;
    final String zzb;
    final String zzc;
    final long zzd;
    final long zze;
    final long zzf;
    final long zzg;
    final List zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    zzaqi(String str, zzaoy zzaoyVar) {
        String str2 = zzaoyVar.zzb;
        long j3 = zzaoyVar.zzc;
        long j4 = zzaoyVar.zzd;
        long j5 = zzaoyVar.zze;
        long j6 = zzaoyVar.zzf;
        List arrayList = zzaoyVar.zzh;
        if (arrayList == null) {
            Map map = zzaoyVar.zzg;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new zzaph((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(str, str2, j3, j4, j5, j6, arrayList);
    }

    private zzaqi(String str, String str2, long j3, long j4, long j5, long j6, List list) {
        this.zzb = str;
        this.zzc = true == "".equals(str2) ? null : str2;
        this.zzd = j3;
        this.zze = j4;
        this.zzf = j5;
        this.zzg = j6;
        this.zzh = list;
    }

    static zzaqi zza(zzaqj zzaqjVar) throws IOException {
        if (zzaql.zze(zzaqjVar) != 538247942) {
            throw new IOException();
        }
        String strZzh = zzaql.zzh(zzaqjVar);
        String strZzh2 = zzaql.zzh(zzaqjVar);
        long jZzf = zzaql.zzf(zzaqjVar);
        long jZzf2 = zzaql.zzf(zzaqjVar);
        long jZzf3 = zzaql.zzf(zzaqjVar);
        long jZzf4 = zzaql.zzf(zzaqjVar);
        int iZze = zzaql.zze(zzaqjVar);
        if (iZze < 0) {
            throw new IOException("readHeaderList size=" + iZze);
        }
        List listEmptyList = iZze == 0 ? Collections.emptyList() : new ArrayList();
        for (int i3 = 0; i3 < iZze; i3++) {
            listEmptyList.add(new zzaph(zzaql.zzh(zzaqjVar).intern(), zzaql.zzh(zzaqjVar).intern()));
        }
        return new zzaqi(strZzh, strZzh2, jZzf, jZzf2, jZzf3, jZzf4, listEmptyList);
    }
}
