package com.google.android.gms.internal.mlkit_language_id_common;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: loaded from: classes12.dex */
final class zzls extends LazyInstanceMap {
    private zzls() {
    }

    /* synthetic */ zzls(zzlr zzlrVar) {
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        zzlc zzlcVar = (zzlc) obj;
        MlKitContext mlKitContextM87749c = MlKitContext.m87749c();
        return new zzli(mlKitContextM87749c.m87754b(), (SharedPrefManager) mlKitContextM87749c.m87753a(SharedPrefManager.class), new zzld(MlKitContext.m87749c().m87754b(), zzlcVar), zzlcVar.zzb());
    }
}
