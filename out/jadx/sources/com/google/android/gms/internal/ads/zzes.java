package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final class zzes extends zzev {
    public final long zza;
    public final List zzb;
    public final List zzc;

    public zzes(int i3, long j3) {
        super(i3, null);
        this.zza = j3;
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzev
    public final String toString() {
        List list = this.zzb;
        return zzev.zze(this.zzd) + " leaves: " + Arrays.toString(list.toArray()) + " containers: " + Arrays.toString(this.zzc.toArray());
    }

    @Nullable
    public final zzes zza(int i3) {
        int size = this.zzc.size();
        for (int i4 = 0; i4 < size; i4++) {
            zzes zzesVar = (zzes) this.zzc.get(i4);
            if (zzesVar.zzd == i3) {
                return zzesVar;
            }
        }
        return null;
    }

    @Nullable
    public final zzet zzb(int i3) {
        int size = this.zzb.size();
        for (int i4 = 0; i4 < size; i4++) {
            zzet zzetVar = (zzet) this.zzb.get(i4);
            if (zzetVar.zzd == i3) {
                return zzetVar;
            }
        }
        return null;
    }

    public final void zzc(zzes zzesVar) {
        this.zzc.add(zzesVar);
    }

    public final void zzd(zzet zzetVar) {
        this.zzb.add(zzetVar);
    }
}
