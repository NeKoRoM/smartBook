package com.google.android.gms.internal.ads;

import android.media.Spatializer;

/* JADX INFO: loaded from: classes.dex */
final class zzxs implements Spatializer.OnSpatializerStateChangedListener {
    final /* synthetic */ zzyb zza;

    zzxs(zzxt zzxtVar, zzyb zzybVar) {
        this.zza = zzybVar;
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z2) {
        this.zza.zzu();
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z2) {
        this.zza.zzu();
    }
}
