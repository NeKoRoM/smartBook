package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes14.dex */
public final class zzzl {
    private static final Comparator zza = new Comparator() { // from class: com.google.android.gms.internal.ads.zzzh
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((zzzj) obj).zza - ((zzzj) obj2).zza;
        }
    };
    private static final Comparator zzb = new Comparator() { // from class: com.google.android.gms.internal.ads.zzzi
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((zzzj) obj).zzc, ((zzzj) obj2).zzc);
        }
    };
    private int zzf;
    private int zzg;
    private int zzh;
    private final zzzj[] zzd = new zzzj[5];
    private final ArrayList zzc = new ArrayList();
    private int zze = -1;

    public zzzl(int i3) {
    }

    public final float zza(float f3) {
        if (this.zze != 0) {
            Collections.sort(this.zzc, zzb);
            this.zze = 0;
        }
        float f4 = this.zzg;
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzc.size(); i4++) {
            float f5 = 0.5f * f4;
            zzzj zzzjVar = (zzzj) this.zzc.get(i4);
            i3 += zzzjVar.zzb;
            if (i3 >= f5) {
                return zzzjVar.zzc;
            }
        }
        if (this.zzc.isEmpty()) {
            return Float.NaN;
        }
        ArrayList arrayList = this.zzc;
        return ((zzzj) arrayList.get(arrayList.size() - 1)).zzc;
    }

    public final void zzb(int i3, float f3) {
        zzzj zzzjVar;
        if (this.zze != 1) {
            Collections.sort(this.zzc, zza);
            this.zze = 1;
        }
        int i4 = this.zzh;
        if (i4 > 0) {
            zzzj[] zzzjVarArr = this.zzd;
            int i5 = i4 - 1;
            this.zzh = i5;
            zzzjVar = zzzjVarArr[i5];
        } else {
            zzzjVar = new zzzj(null);
        }
        int i6 = this.zzf;
        this.zzf = i6 + 1;
        zzzjVar.zza = i6;
        zzzjVar.zzb = i3;
        zzzjVar.zzc = f3;
        this.zzc.add(zzzjVar);
        this.zzg += i3;
        while (true) {
            int i7 = this.zzg;
            if (i7 <= 2000) {
                return;
            }
            int i8 = i7 - 2000;
            zzzj zzzjVar2 = (zzzj) this.zzc.get(0);
            int i9 = zzzjVar2.zzb;
            if (i9 <= i8) {
                this.zzg -= i9;
                this.zzc.remove(0);
                int i10 = this.zzh;
                if (i10 < 5) {
                    zzzj[] zzzjVarArr2 = this.zzd;
                    this.zzh = i10 + 1;
                    zzzjVarArr2[i10] = zzzjVar2;
                }
            } else {
                zzzjVar2.zzb = i9 - i8;
                this.zzg -= i8;
            }
        }
    }

    public final void zzc() {
        this.zzc.clear();
        this.zze = -1;
        this.zzf = 0;
        this.zzg = 0;
    }
}
