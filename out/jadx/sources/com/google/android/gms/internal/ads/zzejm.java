package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class zzejm implements zzefh {
    private final Context zza;
    private final zzdow zzb;

    public zzejm(Context context, zzdow zzdowVar) {
        this.zza = context;
        this.zzb = zzdowVar;
    }

    @Override // com.google.android.gms.internal.ads.zzefh
    public final /* bridge */ /* synthetic */ Object zza(zzfff zzfffVar, zzfet zzfetVar, zzefe zzefeVar) throws zzffv, zzeiz {
        zzehg zzehgVar = new zzehg(zzfetVar, (zzbrf) zzefeVar.zzb, AdFormat.REWARDED);
        zzdos zzdosVarZze = this.zzb.zze(new zzcsg(zzfffVar, zzfetVar, zzefeVar.zza), new zzdot(zzehgVar));
        zzehgVar.zzb(zzdosVarZze.zzc());
        ((zzegx) zzefeVar.zzc).zzc(zzdosVarZze.zzo());
        return zzdosVarZze.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzefh
    public final void zzb(zzfff zzfffVar, zzfet zzfetVar, zzefe zzefeVar) throws zzffv {
        try {
            ((zzbrf) zzefeVar.zzb).zzq(zzfetVar.zzZ);
            if (zzfffVar.zza.zza.zzo.zza == 3) {
                ((zzbrf) zzefeVar.zzb).zzo(zzfetVar.zzU, zzfetVar.zzv.toString(), zzfffVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzejk(this, zzefeVar, null), (zzbpm) zzefeVar.zzc);
            } else {
                ((zzbrf) zzefeVar.zzb).zzp(zzfetVar.zzU, zzfetVar.zzv.toString(), zzfffVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzejk(this, zzefeVar, null), (zzbpm) zzefeVar.zzc);
            }
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading a rewarded RTB ad", e3);
        }
    }
}
