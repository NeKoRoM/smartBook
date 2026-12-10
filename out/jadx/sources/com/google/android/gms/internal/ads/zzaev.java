package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
final class zzaev extends zzacc {
    public zzaev(final zzadc zzadcVar, int i3, long j3, long j4) {
        long j5;
        Objects.requireNonNull(zzadcVar);
        zzabz zzabzVar = new zzabz() { // from class: com.google.android.gms.internal.ads.zzaes
            @Override // com.google.android.gms.internal.ads.zzabz
            public final long zza(long j6) {
                return zzadcVar.zzb(j6);
            }
        };
        zzaet zzaetVar = new zzaet(zzadcVar, i3, null);
        long jZza = zzadcVar.zza();
        long j6 = zzadcVar.zzj;
        int i4 = zzadcVar.zzd;
        if (i4 > 0) {
            j5 = ((((long) i4) + ((long) zzadcVar.zzc)) / 2) + 1;
        } else {
            int i5 = zzadcVar.zza;
            int i6 = zzadcVar.zzb;
            long j7 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            if (i5 == i6 && i5 > 0) {
                j7 = i5;
            }
            j5 = (((j7 * ((long) zzadcVar.zzg)) * ((long) zzadcVar.zzh)) / 8) + 64;
        }
        super(zzabzVar, zzaetVar, jZza, 0L, j6, j3, j4, j5, Math.max(6, zzadcVar.zzc));
    }
}
