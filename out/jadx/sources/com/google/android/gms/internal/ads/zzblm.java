package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzblm implements BaseGmsClient.BaseConnectionCallbacks {
    final /* synthetic */ zzcao zza;
    final /* synthetic */ zzblo zzb;

    zzblm(zzblo zzbloVar, zzcao zzcaoVar) {
        this.zza = zzcaoVar;
        this.zzb = zzbloVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(@Nullable Bundle bundle) {
        try {
            this.zza.zzc(this.zzb.zza.zzp());
        } catch (DeadObjectException e3) {
            this.zza.zzd(e3);
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i3) {
        this.zza.zzd(new RuntimeException("onConnectionSuspended: " + i3));
    }
}
