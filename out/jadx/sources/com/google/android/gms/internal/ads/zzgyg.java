package com.google.android.gms.internal.ads;

import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes6.dex */
final class zzgyg {
    private final Object zza;
    private final int zzb;

    zzgyg(Object obj, int i3) {
        this.zza = obj;
        this.zzb = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgyg)) {
            return false;
        }
        zzgyg zzgygVar = (zzgyg) obj;
        return this.zza == zzgygVar.zza && this.zzb == zzgygVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.zzb;
    }
}
