package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes7.dex */
public final class zzadr {
    public static final zzadr zza = new zzadr(0, 0);
    public final long zzb;
    public final long zzc;

    public zzadr(long j3, long j4) {
        this.zzb = j3;
        this.zzc = j4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzadr.class == obj.getClass()) {
            zzadr zzadrVar = (zzadr) obj;
            if (this.zzb == zzadrVar.zzb && this.zzc == zzadrVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.zzb) * 31) + ((int) this.zzc);
    }

    public final String toString() {
        return "[timeUs=" + this.zzb + ", position=" + this.zzc + C14170v8.i.f104248e;
    }
}
