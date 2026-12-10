package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.formats.MediaView;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbgt {
    private final zzbgs zza;

    @VisibleForTesting
    public zzbgt(zzbgs zzbgsVar) {
        Context context;
        this.zza = zzbgsVar;
        try {
            context = (Context) ObjectWrapper.unwrap(zzbgsVar.zzh());
        } catch (RemoteException | NullPointerException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
            context = null;
        }
        if (context != null) {
            try {
                this.zza.zzs(ObjectWrapper.wrap(new MediaView(context)));
            } catch (RemoteException e4) {
                com.google.android.gms.ads.internal.util.client.zzm.zzh("", e4);
            }
        }
    }

    public final zzbgs zza() {
        return this.zza;
    }

    @Nullable
    public final String zzb() {
        try {
            return this.zza.zzi();
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
            return null;
        }
    }
}
