package com.google.android.gms.internal.games;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes7.dex */
final class zzdd extends zzdh {
    final /* synthetic */ int zza;
    final /* synthetic */ boolean zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdd(zzdi zzdiVar, GoogleApiClient googleApiClient, int i3, boolean z2) {
        super(googleApiClient);
        this.zza = i3;
        this.zzb = z2;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        ((com.google.android.gms.games.internal.zzbz) anyClient).zzaC(this, "played_with", this.zza, false, this.zzb);
    }
}
