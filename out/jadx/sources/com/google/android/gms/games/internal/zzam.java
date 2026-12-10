package com.google.android.gms.games.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.games.zzfn;
import com.google.android.gms.internal.games.zzft;

/* JADX INFO: loaded from: classes7.dex */
final class zzam extends zzfn {
    final /* synthetic */ zzbz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzam(zzbz zzbzVar) {
        super(zzbzVar.getContext().getMainLooper(), 1000);
        this.zza = zzbzVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.games.zzfn
    protected final void zza(String str, int i3) {
        try {
            if (this.zza.isConnected()) {
                ((zzce) this.zza.getService()).zzD(str, i3);
                return;
            }
            zzft.zza("GamesGmsClientImpl", "Unable to increment event " + str + " by " + i3 + " because the games client is no longer connected");
        } catch (RemoteException e3) {
            zzbz.zzbf(e3);
        } catch (SecurityException e4) {
            int i4 = zzbz.zze;
            zzft.zzb("GamesGmsClientImpl", "Is player signed out?", e4);
        }
    }
}
