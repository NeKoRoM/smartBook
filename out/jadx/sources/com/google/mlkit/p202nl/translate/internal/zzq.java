package com.google.mlkit.p202nl.translate.internal;

import com.google.android.gms.internal.mlkit_translate.zzte;
import com.google.android.gms.internal.mlkit_translate.zzuy;
import com.google.android.gms.internal.mlkit_translate.zzva;
import com.google.android.gms.internal.mlkit_translate.zzvl;
import com.google.mlkit.common.sdkinternal.MlKitContext;

/* JADX INFO: loaded from: classes5.dex */
public final class zzq {

    /* JADX INFO: renamed from: a */
    private final zzuy f93621a;

    /* JADX INFO: renamed from: b */
    private final zzva f93622b;

    public zzq() {
        zzuy zzuyVarZzb = zzvl.zzb("translate");
        zzva zzvaVarZza = zzva.zza(MlKitContext.m87749c().m87754b());
        this.f93621a = zzuyVarZzb;
        this.f93622b = zzvaVarZza;
    }

    /* JADX INFO: renamed from: a */
    public final zzs m87946a(zzte zzteVar) {
        return new zzs(this.f93621a, this.f93622b, zzteVar, null);
    }
}
