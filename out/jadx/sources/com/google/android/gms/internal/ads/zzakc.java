package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzakc {
    public static void zza(zzakd zzakdVar, zzakh zzakhVar, zzdg zzdgVar) {
        for (int i3 = 0; i3 < zzakdVar.zza(); i3++) {
            long jZzb = zzakdVar.zzb(i3);
            List listZzc = zzakdVar.zzc(jZzb);
            if (!listZzc.isEmpty()) {
                if (i3 == zzakdVar.zza() - 1) {
                    throw new IllegalStateException();
                }
                long jZzb2 = zzakdVar.zzb(i3 + 1) - zzakdVar.zzb(i3);
                if (jZzb2 > 0) {
                    zzdgVar.zza(new zzaka(listZzc, jZzb, jZzb2));
                }
            }
        }
    }
}
