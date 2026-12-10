package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes14.dex */
public class zzxa implements zzyd {
    protected final zzbw zza;
    protected final int zzb;
    protected final int[] zzc;
    private final zzad[] zzd;
    private int zze;

    public zzxa(zzbw zzbwVar, int[] iArr, int i3) {
        int length = iArr.length;
        zzdb.zzf(length > 0);
        zzbwVar.getClass();
        this.zza = zzbwVar;
        this.zzb = length;
        this.zzd = new zzad[length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            this.zzd[i4] = zzbwVar.zzb(iArr[i4]);
        }
        Arrays.sort(this.zzd, new Comparator() { // from class: com.google.android.gms.internal.ads.zzwz
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((zzad) obj2).zzj - ((zzad) obj).zzj;
            }
        });
        this.zzc = new int[this.zzb];
        for (int i5 = 0; i5 < this.zzb; i5++) {
            this.zzc[i5] = zzbwVar.zza(this.zzd[i5]);
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzxa zzxaVar = (zzxa) obj;
            if (this.zza.equals(zzxaVar.zza) && Arrays.equals(this.zzc, zzxaVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.zze;
        if (i3 != 0) {
            return i3;
        }
        int iIdentityHashCode = (System.identityHashCode(this.zza) * 31) + Arrays.hashCode(this.zzc);
        this.zze = iIdentityHashCode;
        return iIdentityHashCode;
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final int zza(int i3) {
        return this.zzc[i3];
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final int zzb(int i3) {
        for (int i4 = 0; i4 < this.zzb; i4++) {
            if (this.zzc[i4] == i3) {
                return i4;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final int zzc() {
        return this.zzc.length;
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final zzad zzd(int i3) {
        return this.zzd[i3];
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final zzbw zze() {
        return this.zza;
    }
}
