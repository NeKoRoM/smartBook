package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoController;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdom extends VideoController.VideoLifecycleCallbacks {
    private final zzdiy zza;

    public zzdom(zzdiy zzdiyVar) {
        this.zza = zzdiyVar;
    }

    @Nullable
    private static com.google.android.gms.ads.internal.client.zzee zza(zzdiy zzdiyVar) {
        com.google.android.gms.ads.internal.client.zzeb zzebVarZzj = zzdiyVar.zzj();
        if (zzebVarZzj == null) {
            return null;
        }
        try {
            return zzebVarZzj.zzi();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoEnd() {
        com.google.android.gms.ads.internal.client.zzee zzeeVarZza = zza(this.zza);
        if (zzeeVarZza == null) {
            return;
        }
        try {
            zzeeVarZza.zze();
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to call onVideoEnd()", e3);
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoPause() {
        com.google.android.gms.ads.internal.client.zzee zzeeVarZza = zza(this.zza);
        if (zzeeVarZza == null) {
            return;
        }
        try {
            zzeeVarZza.zzg();
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to call onVideoEnd()", e3);
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoStart() {
        com.google.android.gms.ads.internal.client.zzee zzeeVarZza = zza(this.zza);
        if (zzeeVarZza == null) {
            return;
        }
        try {
            zzeeVarZza.zzi();
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to call onVideoEnd()", e3);
        }
    }
}
