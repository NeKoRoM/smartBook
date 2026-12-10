package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: loaded from: classes12.dex */
final class zzsr extends LazyInstanceMap {
    private zzsr() {
        throw null;
    }

    /* synthetic */ zzsr(zzsq zzsqVar) {
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        zzsb zzsbVar = (zzsb) obj;
        MlKitContext mlKitContextM87749c = MlKitContext.m87749c();
        return new zzsh(mlKitContextM87749c.m87754b(), (SharedPrefManager) mlKitContextM87749c.m87753a(SharedPrefManager.class), new zzsc(MlKitContext.m87749c().m87754b(), zzsbVar), zzsbVar.zzb());
    }
}
