package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfw implements zzgd {
    private final boolean zza;
    private final ArrayList zzb = new ArrayList(1);
    private int zzc;

    @Nullable
    private zzgi zzd;

    protected zzfw(boolean z2) {
        this.zza = z2;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public /* synthetic */ Map zze() {
        return Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zzf(zzhd zzhdVar) {
        zzhdVar.getClass();
        if (this.zzb.contains(zzhdVar)) {
            return;
        }
        this.zzb.add(zzhdVar);
        this.zzc++;
    }

    protected final void zzg(int i3) {
        zzgi zzgiVar = this.zzd;
        int i4 = zzen.zza;
        for (int i5 = 0; i5 < this.zzc; i5++) {
            ((zzhd) this.zzb.get(i5)).zza(this, zzgiVar, this.zza, i3);
        }
    }

    protected final void zzh() {
        zzgi zzgiVar = this.zzd;
        int i3 = zzen.zza;
        for (int i4 = 0; i4 < this.zzc; i4++) {
            ((zzhd) this.zzb.get(i4)).zzb(this, zzgiVar, this.zza);
        }
        this.zzd = null;
    }

    protected final void zzi(zzgi zzgiVar) {
        for (int i3 = 0; i3 < this.zzc; i3++) {
            ((zzhd) this.zzb.get(i3)).zzc(this, zzgiVar, this.zza);
        }
    }

    protected final void zzj(zzgi zzgiVar) {
        this.zzd = zzgiVar;
        for (int i3 = 0; i3 < this.zzc; i3++) {
            ((zzhd) this.zzb.get(i3)).zzd(this, zzgiVar, this.zza);
        }
    }
}
