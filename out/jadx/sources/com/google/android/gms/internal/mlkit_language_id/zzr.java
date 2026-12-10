package com.google.android.gms.internal.mlkit_language_id;

import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzr extends zzs {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzs zzc;

    zzr(zzs zzsVar, int i3, int i4) {
        this.zzc = zzsVar;
        this.zza = i3;
        this.zzb = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zzi.zza(i3, this.zzb, "index");
        return this.zzc.get(i3 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzs, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i3, int i4) {
        return subList(i3, i4);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo
    final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo
    @CheckForNull
    final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzs
    /* JADX INFO: renamed from: zzf */
    public final zzs subList(int i3, int i4) {
        zzi.zzc(i3, i4, this.zzb);
        zzs zzsVar = this.zzc;
        int i5 = this.zza;
        return zzsVar.subList(i3 + i5, i4 + i5);
    }
}
