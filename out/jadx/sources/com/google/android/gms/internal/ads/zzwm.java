package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes13.dex */
final class zzwm {
    private int zza;
    private final SparseArray zzb;
    private final zzdg zzc;

    public zzwm() {
        this(new zzdg() { // from class: com.google.android.gms.internal.ads.zzwl
            @Override // com.google.android.gms.internal.ads.zzdg
            public final void zza(Object obj) {
            }
        });
    }

    public zzwm(zzdg zzdgVar) {
        this.zzb = new SparseArray();
        this.zzc = zzdgVar;
        this.zza = -1;
    }

    public final Object zza(int i3) {
        if (this.zza == -1) {
            this.zza = 0;
        }
        while (true) {
            int i4 = this.zza;
            if (i4 <= 0 || i3 >= this.zzb.keyAt(i4)) {
                break;
            }
            this.zza--;
        }
        while (this.zza < this.zzb.size() - 1 && i3 >= this.zzb.keyAt(this.zza + 1)) {
            this.zza++;
        }
        return this.zzb.valueAt(this.zza);
    }

    public final Object zzb() {
        return this.zzb.valueAt(this.zzb.size() - 1);
    }

    public final void zzc(int i3, Object obj) {
        if (this.zza == -1) {
            zzdb.zzf(this.zzb.size() == 0);
            this.zza = 0;
        }
        if (this.zzb.size() > 0) {
            SparseArray sparseArray = this.zzb;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            zzdb.zzd(i3 >= iKeyAt);
            if (iKeyAt == i3) {
                zzdg zzdgVar = this.zzc;
                SparseArray sparseArray2 = this.zzb;
                zzdgVar.zza(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.zzb.append(i3, obj);
    }

    public final void zzd() {
        for (int i3 = 0; i3 < this.zzb.size(); i3++) {
            this.zzc.zza(this.zzb.valueAt(i3));
        }
        this.zza = -1;
        this.zzb.clear();
    }

    public final void zze(int i3) {
        int i4 = 0;
        while (i4 < this.zzb.size() - 1) {
            int i5 = i4 + 1;
            if (i3 < this.zzb.keyAt(i5)) {
                return;
            }
            this.zzc.zza(this.zzb.valueAt(i4));
            this.zzb.removeAt(i4);
            int i6 = this.zza;
            if (i6 > 0) {
                this.zza = i6 - 1;
            }
            i4 = i5;
        }
    }

    public final boolean zzf() {
        return this.zzb.size() == 0;
    }
}
