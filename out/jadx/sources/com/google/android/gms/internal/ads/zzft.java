package com.google.android.gms.internal.ads;

import androidx.annotation.RestrictTo;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public final class zzft {
    private final zzfr zza;
    private final AtomicLong zzb = new AtomicLong();
    private final ArrayDeque zzc = new ArrayDeque();
    private final PriorityQueue zzd = new PriorityQueue();
    private int zze = -1;

    public zzft(zzfr zzfrVar) {
        this.zza = zzfrVar;
    }

    private final void zze(int i3) {
        while (this.zzd.size() > i3) {
            zzfs zzfsVar = (zzfs) this.zzd.poll();
            int i4 = zzen.zza;
            this.zza.zza(zzfsVar.zzb, zzfsVar.zza);
            this.zzc.push(zzfsVar);
        }
    }

    public final int zza() {
        return this.zze;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (r9 < r0.zzb) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzb(long j3, zzed zzedVar) {
        int i3 = this.zze;
        if (i3 != 0) {
            if (i3 != -1 && this.zzd.size() >= this.zze) {
                zzfs zzfsVar = (zzfs) this.zzd.peek();
                int i4 = zzen.zza;
            }
            zzfs zzfsVar2 = this.zzc.isEmpty() ? new zzfs() : (zzfs) this.zzc.poll();
            zzfsVar2.zzc(j3, this.zzb.getAndIncrement(), zzedVar);
            this.zzd.add(zzfsVar2);
            int i5 = this.zze;
            if (i5 != -1) {
                zze(i5);
                return;
            }
            return;
        }
        this.zza.zza(j3, zzedVar);
    }

    public final void zzc() {
        zze(0);
    }

    public final void zzd(int i3) {
        zzdb.zzf(i3 >= 0);
        this.zze = i3;
        zze(i3);
    }
}
