package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes13.dex */
public final class zznf implements Supplier<zzne> {
    private static zznf zza = new zznf();
    private final Supplier<zzne> zzb = Suppliers.m79370b(new zznh());

    @SideEffectFree
    public static boolean zza() {
        return ((zzne) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzne) this.zzb.get();
    }
}
