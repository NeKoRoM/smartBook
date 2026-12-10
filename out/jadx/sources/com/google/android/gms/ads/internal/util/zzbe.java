package com.google.android.gms.ads.internal.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class zzbe {
    private final List zza = new ArrayList();
    private final List zzb = new ArrayList();
    private final List zzc = new ArrayList();

    public final zzbe zza(String str, double d3, double d4) {
        int i3 = 0;
        while (i3 < this.zza.size()) {
            double dDoubleValue = ((Double) this.zzc.get(i3)).doubleValue();
            double dDoubleValue2 = ((Double) this.zzb.get(i3)).doubleValue();
            if (d3 < dDoubleValue || (dDoubleValue == d3 && d4 < dDoubleValue2)) {
                break;
            }
            i3++;
        }
        this.zza.add(i3, str);
        this.zzc.add(i3, Double.valueOf(d3));
        this.zzb.add(i3, Double.valueOf(d4));
        return this;
    }

    public final zzbg zzb() {
        return new zzbg(this, null);
    }
}
