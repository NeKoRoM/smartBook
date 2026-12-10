package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.internal.ads.zzblv;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
final class zzev extends zzblv {
    final /* synthetic */ zzex zza;

    /* synthetic */ zzev(zzex zzexVar, zzew zzewVar) {
        this.zza = zzexVar;
    }

    @Override // com.google.android.gms.internal.ads.zzblw
    public final void zzb(List list) throws RemoteException {
        int i3;
        ArrayList arrayList;
        synchronized (this.zza.zzc) {
            this.zza.zzg = false;
            this.zza.zzh = true;
            arrayList = new ArrayList(this.zza.zzf);
            this.zza.zzf.clear();
        }
        InitializationStatus initializationStatusZzA = zzex.zzA(list);
        int size = arrayList.size();
        for (i3 = 0; i3 < size; i3++) {
            ((OnInitializationCompleteListener) arrayList.get(i3)).onInitializationComplete(initializationStatusZzA);
        }
    }
}
