package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes11.dex */
public final class zzbym {
    private final Clock zza;
    private final zzbyk zzb;

    zzbym(Clock clock, zzbyk zzbykVar) {
        this.zza = clock;
        this.zzb = zzbykVar;
    }

    public static zzbym zza(Context context) {
        return zzbyw.zzd(context).zzb();
    }

    public final void zzb(int i3, long j3) {
        this.zzb.zza(i3, j3);
    }

    public final void zzc(com.google.android.gms.ads.internal.client.zzfv zzfvVar) {
        this.zzb.zza(-1, this.zza.currentTimeMillis());
    }

    public final void zzd() {
        this.zzb.zza(-1, this.zza.currentTimeMillis());
    }
}
