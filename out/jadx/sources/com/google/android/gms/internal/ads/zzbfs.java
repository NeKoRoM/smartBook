package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class zzbfs extends NativeAd.AdChoicesInfo {
    private final zzbfr zza;
    private final List zzb = new ArrayList();
    private String zzc;

    public zzbfs(zzbfr zzbfrVar) {
        IBinder iBinder;
        this.zza = zzbfrVar;
        try {
            this.zzc = zzbfrVar.zzg();
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
            this.zzc = "";
        }
        try {
            for (Object obj : zzbfrVar.zzh()) {
                zzbfy zzbfwVar = null;
                if ((obj instanceof IBinder) && (iBinder = (IBinder) obj) != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                    zzbfwVar = iInterfaceQueryLocalInterface instanceof zzbfy ? (zzbfy) iInterfaceQueryLocalInterface : new zzbfw(iBinder);
                }
                if (zzbfwVar != null) {
                    this.zzb.add(new zzbfz(zzbfwVar));
                }
            }
        } catch (RemoteException e4) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("", e4);
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.AdChoicesInfo
    public final List<NativeAd.Image> getImages() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.AdChoicesInfo
    public final CharSequence getText() {
        return this.zzc;
    }
}
