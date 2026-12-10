package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public final class zzgkf extends zzggt {
    private final zzgke zza;

    private zzgkf(zzgke zzgkeVar, int i3) {
        this.zza = zzgkeVar;
    }

    public static zzgkf zzb(zzgke zzgkeVar, int i3) throws GeneralSecurityException {
        return new zzgkf(zzgkeVar, 8);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzgkf) && ((zzgkf) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzgkf.class, this.zza, 8);
    }

    public final String toString() {
        return "X-AES-GCM Parameters (variant: " + this.zza.toString() + "salt_size_bytes: 8)";
    }

    @Override // com.google.android.gms.internal.ads.zzggj
    public final boolean zza() {
        return this.zza != zzgke.zza;
    }
}
