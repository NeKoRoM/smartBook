package com.google.android.gms.internal.mlkit_translate;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: loaded from: classes5.dex */
final class zzvk extends LazyInstanceMap {
    private zzvk() {
        throw null;
    }

    /* synthetic */ zzvk(zzvj zzvjVar) {
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        zzus zzusVar = (zzus) obj;
        MlKitContext mlKitContextM87749c = MlKitContext.m87749c();
        return new zzuy(mlKitContextM87749c.m87754b(), (SharedPrefManager) mlKitContextM87749c.m87753a(SharedPrefManager.class), new zzut(MlKitContext.m87749c().m87754b(), zzusVar), zzusVar.zzb());
    }
}
