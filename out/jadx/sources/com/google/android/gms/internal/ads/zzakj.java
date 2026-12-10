package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
public final class zzakj implements zzacu {
    private final zzacu zzb;
    private final zzakg zzc;
    private final SparseArray zzd = new SparseArray();

    public zzakj(zzacu zzacuVar, zzakg zzakgVar) {
        this.zzb = zzacuVar;
        this.zzc = zzakgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final void zzD() {
        this.zzb.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final void zzO(zzadq zzadqVar) {
        this.zzb.zzO(zzadqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final zzadx zzw(int i3, int i4) {
        if (i4 != 3) {
            return this.zzb.zzw(i3, i4);
        }
        zzakl zzaklVar = (zzakl) this.zzd.get(i3);
        if (zzaklVar != null) {
            return zzaklVar;
        }
        zzakl zzaklVar2 = new zzakl(this.zzb.zzw(i3, 3), this.zzc);
        this.zzd.put(i3, zzaklVar2);
        return zzaklVar2;
    }
}
