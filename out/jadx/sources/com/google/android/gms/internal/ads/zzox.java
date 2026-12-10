package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes8.dex */
public final class zzox {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;

    public final zzox zza(boolean z2) {
        this.zza = true;
        return this;
    }

    public final zzox zzb(boolean z2) {
        this.zzb = z2;
        return this;
    }

    public final zzox zzc(boolean z2) {
        this.zzc = z2;
        return this;
    }

    public final zzoz zzd() {
        if (this.zza || !(this.zzb || this.zzc)) {
            return new zzoz(this, null);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }
}
