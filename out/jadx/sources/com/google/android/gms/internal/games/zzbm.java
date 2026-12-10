package com.google.android.gms.internal.games;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class zzbm implements RemoteCall {
    public final /* synthetic */ String zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ int zzc;
    public final /* synthetic */ int zzd;
    public final /* synthetic */ boolean zze;

    public /* synthetic */ zzbm(String str, int i3, int i4, int i5, boolean z2) {
        this.zza = str;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = z2;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) throws RemoteException {
        ((com.google.android.gms.games.internal.zzbz) obj).zzaH((TaskCompletionSource) obj2, this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }
}
