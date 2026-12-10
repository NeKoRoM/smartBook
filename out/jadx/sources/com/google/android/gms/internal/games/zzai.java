package com.google.android.gms.internal.games;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes13.dex */
final class zzai extends zzan {
    final /* synthetic */ boolean zza;
    final /* synthetic */ String[] zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzai(zzar zzarVar, GoogleApiClient googleApiClient, boolean z2, String[] strArr) {
        super(googleApiClient, null);
        this.zza = z2;
        this.zzb = strArr;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        ((com.google.android.gms.games.internal.zzbz) anyClient).zzak(this, this.zza, this.zzb);
    }
}
