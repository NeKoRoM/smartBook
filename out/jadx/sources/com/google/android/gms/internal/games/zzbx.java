package com.google.android.gms.internal.games;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes13.dex */
final class zzbx extends zzcj {
    final /* synthetic */ String zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ boolean zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbx(zzcm zzcmVar, GoogleApiClient googleApiClient, String str, int i3, int i4, int i5, boolean z2) {
        super(googleApiClient, null);
        this.zza = str;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = z2;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        ((com.google.android.gms.games.internal.zzbz) anyClient).zzaG(this, this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }
}
