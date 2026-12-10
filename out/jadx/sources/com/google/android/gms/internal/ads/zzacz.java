package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzacz {
    @Nullable
    public static zzbd zza(zzacs zzacsVar, boolean z2) throws IOException {
        zzbd zzbdVarZza = new zzadh().zza(zzacsVar, z2 ? null : zzagk.zza);
        if (zzbdVarZza == null || zzbdVarZza.zza() == 0) {
            return null;
        }
        return zzbdVarZza;
    }

    public static zzadb zzb(zzed zzedVar) {
        zzedVar.zzM(1);
        int iZzo = zzedVar.zzo();
        long jZzd = zzedVar.zzd();
        long j3 = iZzo;
        int i3 = iZzo / 18;
        long[] jArrCopyOf = new long[i3];
        long[] jArrCopyOf2 = new long[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            long jZzt = zzedVar.zzt();
            if (jZzt == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i4);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i4);
                break;
            }
            jArrCopyOf[i4] = jZzt;
            jArrCopyOf2[i4] = zzedVar.zzt();
            zzedVar.zzM(2);
        }
        zzedVar.zzM((int) ((jZzd + j3) - ((long) zzedVar.zzd())));
        return new zzadb(jArrCopyOf, jArrCopyOf2);
    }
}
