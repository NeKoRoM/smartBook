package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes13.dex */
public final class zzoe implements Supplier<zzoh> {
    private static zzoe zza = new zzoe();
    private final Supplier<zzoh> zzb = Suppliers.m79370b(new zzog());

    @SideEffectFree
    public static boolean zza() {
        return ((zzoh) zza.get()).zza();
    }

    @SideEffectFree
    public static boolean zzb() {
        return ((zzoh) zza.get()).zzb();
    }

    @SideEffectFree
    public static boolean zzc() {
        return ((zzoh) zza.get()).zzc();
    }

    @SideEffectFree
    public static boolean zzd() {
        return ((zzoh) zza.get()).zzd();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzoh) this.zzb.get();
    }
}
