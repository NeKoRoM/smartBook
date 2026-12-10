package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class zzrk {
    public final int zza;

    @Nullable
    public final zzur zzb;
    private final CopyOnWriteArrayList zzc;

    public zzrk() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    private zzrk(CopyOnWriteArrayList copyOnWriteArrayList, int i3, @Nullable zzur zzurVar) {
        this.zzc = copyOnWriteArrayList;
        this.zza = 0;
        this.zzb = zzurVar;
    }

    @CheckResult
    public final zzrk zza(int i3, @Nullable zzur zzurVar) {
        return new zzrk(this.zzc, 0, zzurVar);
    }

    public final void zzb(Handler handler, zzrl zzrlVar) {
        this.zzc.add(new zzrj(handler, zzrlVar));
    }

    public final void zzc(zzrl zzrlVar) {
        for (zzrj zzrjVar : this.zzc) {
            if (zzrjVar.zza == zzrlVar) {
                this.zzc.remove(zzrjVar);
            }
        }
    }
}
