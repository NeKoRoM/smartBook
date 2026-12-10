package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class zzae {
    private final zzm zza;
    private final int zzb;
    private final int zzc;
    private float zzd = 1.0f;

    public zzae(zzm zzmVar, int i3, int i4) {
        this.zza = zzmVar;
        this.zzb = i3;
        this.zzc = i4;
    }

    public final zzae zza(float f3) {
        this.zzd = f3;
        return this;
    }

    public final zzag zzb() {
        return new zzag(this.zza, this.zzb, this.zzc, this.zzd, 0L, null);
    }
}
