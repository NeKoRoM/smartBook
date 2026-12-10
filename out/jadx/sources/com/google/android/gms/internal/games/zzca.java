package com.google.android.gms.internal.games;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes14.dex */
final class zzca extends zzcl {
    final /* synthetic */ String zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzca(zzcm zzcmVar, GoogleApiClient googleApiClient, String str, long j3, String str2) {
        super(googleApiClient);
        this.zza = str;
        this.zzb = j3;
        this.zzc = str2;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        ((com.google.android.gms.games.internal.zzbz) anyClient).zzaX(this, this.zza, this.zzb, this.zzc);
    }
}
