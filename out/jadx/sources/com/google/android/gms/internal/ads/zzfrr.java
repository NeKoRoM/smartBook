package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes14.dex */
public final class zzfrr {

    @VisibleForTesting
    final zzfru zza;

    @VisibleForTesting
    final boolean zzb;

    private zzfrr(zzfru zzfruVar) {
        this.zza = zzfruVar;
        this.zzb = zzfruVar != null;
    }

    public static zzfrr zzb(Context context, String str, String str2) {
        zzfru zzfrsVar;
        try {
            try {
                try {
                    IBinder iBinderInstantiate = DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, ModuleDescriptor.MODULE_ID).instantiate("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderInstantiate == null) {
                        zzfrsVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderInstantiate.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        zzfrsVar = iInterfaceQueryLocalInterface instanceof zzfru ? (zzfru) iInterfaceQueryLocalInterface : new zzfrs(iBinderInstantiate);
                    }
                    zzfrsVar.zze(ObjectWrapper.wrap(context), str, null);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new zzfrr(zzfrsVar);
                } catch (Exception e3) {
                    throw new zzfqt(e3);
                }
            } catch (Exception e4) {
                throw new zzfqt(e4);
            }
        } catch (RemoteException | zzfqt | NullPointerException | SecurityException unused) {
            Log.d("GASS", "Cannot dynamite load clearcut");
            return new zzfrr(new zzfrv());
        }
    }

    public static zzfrr zzc() {
        zzfrv zzfrvVar = new zzfrv();
        Log.d("GASS", "Clearcut logging disabled");
        return new zzfrr(zzfrvVar);
    }

    public final zzfrp zza(byte[] bArr) {
        return new zzfrp(this, bArr, null);
    }
}
