package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzaqa {
    public static final boolean zza = zzaqb.zzb;
    private final List zzb = new ArrayList();
    private boolean zzc = false;

    zzaqa() {
    }

    protected final void finalize() throws Throwable {
        if (this.zzc) {
            return;
        }
        zzb("Request on the loose");
        zzaqb.zzb("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
    }

    public final synchronized void zza(String str, long j3) {
        if (this.zzc) {
            throw new IllegalStateException("Marker added to finished log");
        }
        this.zzb.add(new zzapz(str, j3, SystemClock.elapsedRealtime()));
    }

    public final synchronized void zzb(String str) {
        long j3;
        this.zzc = true;
        if (this.zzb.size() == 0) {
            j3 = 0;
        } else {
            long j4 = ((zzapz) this.zzb.get(0)).zzc;
            List list = this.zzb;
            j3 = ((zzapz) list.get(list.size() - 1)).zzc - j4;
        }
        if (j3 > 0) {
            long j5 = ((zzapz) this.zzb.get(0)).zzc;
            zzaqb.zza("(%-4d ms) %s", Long.valueOf(j3), str);
            for (zzapz zzapzVar : this.zzb) {
                long j6 = zzapzVar.zzc;
                zzaqb.zza("(+%-4d) [%2d] %s", Long.valueOf(j6 - j5), Long.valueOf(zzapzVar.zzb), zzapzVar.zza);
                j5 = j6;
            }
        }
    }
}
