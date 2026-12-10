package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbcn;
import com.google.android.gms.internal.ads.zzbtv;
import com.google.android.gms.internal.ads.zzgee;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes4.dex */
final class zzan implements zzgee {
    final /* synthetic */ zzbtv zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzap zzc;

    zzan(zzap zzapVar, zzbtv zzbtvVar, boolean z2) {
        this.zza = zzbtvVar;
        this.zzb = z2;
        this.zzc = zzapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        try {
            this.zza.zze("Internal error: " + th.getMessage());
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(@Nonnull Object obj) {
        List<Uri> list = (List) obj;
        try {
            zzap.zzH(this.zzc, list);
            this.zza.zzf(list);
            if (!this.zzc.zzs && !this.zzb) {
                return;
            }
            for (Uri uri : list) {
                if (this.zzc.zzO(uri)) {
                    this.zzc.zzq.zzc(zzap.zzZ(uri, this.zzc.zzA, "1").toString(), null);
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhh)).booleanValue()) {
                        this.zzc.zzq.zzc(uri.toString(), null);
                    }
                }
            }
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
        }
    }
}
