package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class zzdjj {
    public static final zzdjj zza = new zzdjj(new zzdjh());

    @Nullable
    private final zzbgz zzb;

    @Nullable
    private final zzbgw zzc;

    @Nullable
    private final zzbhm zzd;

    @Nullable
    private final zzbhj zze;

    @Nullable
    private final zzbmk zzf;
    private final SimpleArrayMap zzg;
    private final SimpleArrayMap zzh;

    private zzdjj(zzdjh zzdjhVar) {
        this.zzb = zzdjhVar.zza;
        this.zzc = zzdjhVar.zzb;
        this.zzd = zzdjhVar.zzc;
        this.zzg = new SimpleArrayMap(zzdjhVar.zzf);
        this.zzh = new SimpleArrayMap(zzdjhVar.zzg);
        this.zze = zzdjhVar.zzd;
        this.zzf = zzdjhVar.zze;
    }

    @Nullable
    public final zzbgw zza() {
        return this.zzc;
    }

    @Nullable
    public final zzbgz zzb() {
        return this.zzb;
    }

    @Nullable
    public final zzbhc zzc(String str) {
        return (zzbhc) this.zzh.get(str);
    }

    @Nullable
    public final zzbhf zzd(String str) {
        return (zzbhf) this.zzg.get(str);
    }

    @Nullable
    public final zzbhj zze() {
        return this.zze;
    }

    @Nullable
    public final zzbhm zzf() {
        return this.zzd;
    }

    @Nullable
    public final zzbmk zzg() {
        return this.zzf;
    }

    public final ArrayList zzh() {
        ArrayList arrayList = new ArrayList(this.zzg.getSize());
        for (int i3 = 0; i3 < this.zzg.getSize(); i3++) {
            arrayList.add((String) this.zzg.m2629g(i3));
        }
        return arrayList;
    }

    public final ArrayList zzi() {
        ArrayList arrayList = new ArrayList();
        if (this.zzd != null) {
            arrayList.add(Integer.toString(6));
        }
        if (this.zzb != null) {
            arrayList.add(Integer.toString(1));
        }
        if (this.zzc != null) {
            arrayList.add(Integer.toString(2));
        }
        if (!this.zzg.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (this.zzf != null) {
            arrayList.add(Integer.toString(7));
        }
        return arrayList;
    }
}
