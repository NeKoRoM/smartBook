package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class zzazu {
    final long zza;
    final String zzb;
    final int zzc;

    zzazu(long j3, String str, int i3) {
        this.zza = j3;
        this.zzb = str;
        this.zzc = i3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj != null && (obj instanceof zzazu)) {
            zzazu zzazuVar = (zzazu) obj;
            if (zzazuVar.zza == this.zza && zzazuVar.zzc == this.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (int) this.zza;
    }
}
