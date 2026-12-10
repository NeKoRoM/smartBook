package com.google.android.gms.ads.internal.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final class zzbg {
    private final String[] zza;
    private final double[] zzb;
    private final double[] zzc;
    private final int[] zzd;
    private int zze;

    /* synthetic */ zzbg(zzbe zzbeVar, zzbf zzbfVar) {
        int size = zzbeVar.zzb.size();
        this.zza = (String[]) zzbeVar.zza.toArray(new String[size]);
        this.zzb = zzc(zzbeVar.zzb);
        this.zzc = zzc(zzbeVar.zzc);
        this.zzd = new int[size];
        this.zze = 0;
    }

    private static final double[] zzc(List list) {
        int size = list.size();
        double[] dArr = new double[size];
        for (int i3 = 0; i3 < size; i3++) {
            dArr[i3] = ((Double) list.get(i3)).doubleValue();
        }
        return dArr;
    }

    public final List zza() {
        zzbg zzbgVar = this;
        ArrayList arrayList = new ArrayList(zzbgVar.zza.length);
        int i3 = 0;
        while (true) {
            String[] strArr = zzbgVar.zza;
            if (i3 >= strArr.length) {
                return arrayList;
            }
            String str = strArr[i3];
            double[] dArr = zzbgVar.zzc;
            double[] dArr2 = zzbgVar.zzb;
            int[] iArr = zzbgVar.zzd;
            double d3 = dArr[i3];
            double d4 = dArr2[i3];
            int i4 = iArr[i3];
            arrayList.add(new zzbd(str, d3, d4, ((double) i4) / ((double) zzbgVar.zze), i4));
            i3++;
            zzbgVar = this;
        }
    }

    public final void zzb(double d3) {
        this.zze++;
        int i3 = 0;
        while (true) {
            double[] dArr = this.zzc;
            if (i3 >= dArr.length) {
                return;
            }
            double d4 = dArr[i3];
            if (d4 <= d3 && d3 < this.zzb[i3]) {
                int[] iArr = this.zzd;
                iArr[i3] = iArr[i3] + 1;
            }
            if (d3 < d4) {
                return;
            } else {
                i3++;
            }
        }
    }
}
