package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcd {
    public static final zzcd zza = new zzcd(zzfzo.zzn());
    private final zzfzo zzb;

    static {
        Integer.toString(0, 36);
    }

    public zzcd(List list) {
        this.zzb = zzfzo.zzl(list);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzcd.class != obj.getClass()) {
            return false;
        }
        return this.zzb.equals(((zzcd) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final zzfzo zza() {
        return this.zzb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean zzb(int i3) {
        for (int i4 = 0; i4 < this.zzb.size(); i4++) {
            zzcc zzccVar = (zzcc) this.zzb.get(i4);
            if (zzccVar.zzc() && zzccVar.zza() == i3) {
                return true;
            }
        }
        return false;
    }
}
