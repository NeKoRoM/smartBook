package com.google.android.gms.internal.mlkit_language_id_common;

import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes11.dex */
final class zzt extends zzu {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzu zzc;

    zzt(zzu zzuVar, int i3, int i4) {
        this.zzc = zzuVar;
        this.zza = i3;
        this.zzb = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zzk.zza(i3, this.zzb, "index");
        return this.zzc.get(i3 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzu, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i3, int i4) {
        return subList(i3, i4);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzq
    final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzq
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzq
    @CheckForNull
    final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzu
    /* JADX INFO: renamed from: zzf */
    public final zzu subList(int i3, int i4) {
        zzk.zzc(i3, i4, this.zzb);
        zzu zzuVar = this.zzc;
        int i5 = this.zza;
        return zzuVar.subList(i3 + i5, i4 + i5);
    }
}
