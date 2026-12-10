package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: loaded from: classes5.dex */
final class zzag {
    private Application zza;

    private zzag() {
        throw null;
    }

    /* synthetic */ zzag(zzaj zzajVar) {
    }

    public final zza zza() {
        zzdm.zzb(this.zza, Application.class);
        return new zzaf(this.zza, null);
    }

    public final zzag zzb(Application application) {
        application.getClass();
        this.zza = application;
        return this;
    }
}
