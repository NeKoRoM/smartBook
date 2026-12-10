package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class zzz {
    private final SparseBooleanArray zza;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzz)) {
            return false;
        }
        zzz zzzVar = (zzz) obj;
        if (zzen.zza >= 24) {
            return this.zza.equals(zzzVar.zza);
        }
        if (this.zza.size() != zzzVar.zza.size()) {
            return false;
        }
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            if (zza(i3) != zzzVar.zza(i3)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        if (zzen.zza >= 24) {
            return this.zza.hashCode();
        }
        int size = this.zza.size();
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            size = (size * 31) + zza(i3);
        }
        return size;
    }

    public final int zza(int i3) {
        zzdb.zza(i3, 0, this.zza.size());
        return this.zza.keyAt(i3);
    }

    public final int zzb() {
        return this.zza.size();
    }

    public final boolean zzc(int i3) {
        return this.zza.get(i3);
    }
}
