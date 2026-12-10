package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes12.dex */
final class zzfwv extends zzfwo {
    private final Object zza;

    zzfwv(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof zzfwv) {
            return this.zza.equals(((zzfwv) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.zza.toString() + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final zzfwo zza(zzfwh zzfwhVar) {
        Object objApply = zzfwhVar.apply(this.zza);
        zzfwq.zzc(objApply, "the Function passed to Optional.transform() must not return null.");
        return new zzfwv(objApply);
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final Object zzb(Object obj) {
        return this.zza;
    }
}
