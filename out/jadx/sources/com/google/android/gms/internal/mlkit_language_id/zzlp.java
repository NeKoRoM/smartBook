package com.google.android.gms.internal.mlkit_language_id;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: loaded from: classes7.dex */
final class zzlp extends LazyInstanceMap {
    private zzlp() {
    }

    /* synthetic */ zzlp(zzlo zzloVar) {
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        zzlb zzlbVar = (zzlb) obj;
        MlKitContext mlKitContextM87749c = MlKitContext.m87749c();
        return new zzlh(mlKitContextM87749c.m87754b(), (SharedPrefManager) mlKitContextM87749c.m87753a(SharedPrefManager.class), new zzlc(MlKitContext.m87749c().m87754b(), zzlbVar), zzlbVar.zzb());
    }
}
