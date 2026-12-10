package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcc {
    public final int zza;
    private final zzbw zzb;
    private final boolean zzc;
    private final int[] zzd;
    private final boolean[] zze;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public zzcc(zzbw zzbwVar, boolean z2, int[] iArr, boolean[] zArr) {
        int i3 = zzbwVar.zza;
        this.zza = i3;
        zzdb.zzd(i3 == iArr.length && i3 == zArr.length);
        this.zzb = zzbwVar;
        this.zzc = z2 && i3 > 1;
        this.zzd = (int[]) iArr.clone();
        this.zze = (boolean[]) zArr.clone();
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzcc.class == obj.getClass()) {
            zzcc zzccVar = (zzcc) obj;
            if (this.zzc == zzccVar.zzc && this.zzb.equals(zzccVar.zzb) && Arrays.equals(this.zzd, zzccVar.zzd) && Arrays.equals(this.zze, zzccVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.zzb.hashCode() * 31) + (this.zzc ? 1 : 0)) * 31) + Arrays.hashCode(this.zzd)) * 31) + Arrays.hashCode(this.zze);
    }

    public final int zza() {
        return this.zzb.zzc;
    }

    public final zzad zzb(int i3) {
        return this.zzb.zzb(i3);
    }

    public final boolean zzc() {
        for (boolean z2 : this.zze) {
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzd(int i3) {
        return this.zze[i3];
    }
}
