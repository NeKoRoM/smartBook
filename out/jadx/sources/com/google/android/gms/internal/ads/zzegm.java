package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes5.dex */
public final class zzegm implements zzefh {
    private final Context zza;
    private final zzcqh zzb;
    private View zzc;
    private zzbpp zzd;

    public zzegm(Context context, zzcqh zzcqhVar) {
        this.zza = context;
        this.zzb = zzcqhVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzefh
    public final /* bridge */ /* synthetic */ Object zza(zzfff zzfffVar, final zzfet zzfetVar, final zzefe zzefeVar) throws zzffv, zzeiz {
        final View view;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhy)).booleanValue() && zzfetVar.zzag) {
            try {
                view = (View) ObjectWrapper.unwrap(this.zzd.zze());
                boolean zZzf = this.zzd.zzf();
                if (view == null) {
                    throw new zzffv(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                }
                if (zZzf) {
                    try {
                        view = (View) zzgei.zzn(zzgei.zzh(null), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzegj
                            @Override // com.google.android.gms.internal.ads.zzgdp
                            public final ListenableFuture zza(Object obj) {
                                return this.zza.zzc(view, zzfetVar, obj);
                            }
                        }, zzcaj.zze).get();
                    } catch (InterruptedException | ExecutionException e3) {
                        throw new zzffv(e3);
                    }
                }
            } catch (RemoteException e4) {
                throw new zzffv(e4);
            }
        } else {
            view = this.zzc;
        }
        zzcpe zzcpeVarZza = this.zzb.zza(new zzcsg(zzfffVar, zzfetVar, zzefeVar.zza), new zzcpk(view, null, new zzcro() { // from class: com.google.android.gms.internal.ads.zzegi
            @Override // com.google.android.gms.internal.ads.zzcro
            public final com.google.android.gms.ads.internal.client.zzeb zza() throws zzffv {
                try {
                    return ((zzbrf) zzefeVar.zzb).zze();
                } catch (RemoteException e5) {
                    throw new zzffv(e5);
                }
            }
        }, (zzfeu) zzfetVar.zzu.get(0)));
        zzcpeVarZza.zzg().zza(view);
        ((zzegx) zzefeVar.zzc).zzc(zzcpeVarZza.zzj());
        return zzcpeVarZza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzefh
    public final void zzb(zzfff zzfffVar, zzfet zzfetVar, zzefe zzefeVar) throws zzffv {
        try {
            ((zzbrf) zzefeVar.zzb).zzq(zzfetVar.zzZ);
            zzegl zzeglVar = null;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhy)).booleanValue() && zzfetVar.zzag) {
                ((zzbrf) zzefeVar.zzb).zzk(zzfetVar.zzU, zzfetVar.zzv.toString(), zzfffVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzegk(this, zzefeVar, zzeglVar), (zzbpm) zzefeVar.zzc, zzfffVar.zza.zza.zze);
            } else {
                ((zzbrf) zzefeVar.zzb).zzj(zzfetVar.zzU, zzfetVar.zzv.toString(), zzfffVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzegk(this, zzefeVar, zzeglVar), (zzbpm) zzefeVar.zzc, zzfffVar.zza.zza.zze);
            }
        } catch (RemoteException e3) {
            throw new zzffv(e3);
        }
    }

    final /* synthetic */ ListenableFuture zzc(View view, zzfet zzfetVar, Object obj) throws Exception {
        return zzgei.zzh(zzcrc.zza(this.zza, view, zzfetVar));
    }
}
