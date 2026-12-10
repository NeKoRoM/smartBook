package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zzefq implements zzefh {
    private final Context zza;
    private final zzcor zzb;
    private final Executor zzc;

    zzefq(Context context, zzcor zzcorVar, Executor executor) {
        this.zza = context;
        this.zzb = zzcorVar;
        this.zzc = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzefh
    public final /* bridge */ /* synthetic */ Object zza(zzfff zzfffVar, zzfet zzfetVar, final zzefe zzefeVar) throws zzffv, zzeiz {
        zzcoo zzcooVarZza = this.zzb.zza(new zzcsg(zzfffVar, zzfetVar, zzefeVar.zza), new zzdfn(new zzdgv() { // from class: com.google.android.gms.internal.ads.zzefp
            @Override // com.google.android.gms.internal.ads.zzdgv
            public final void zza(boolean z2, Context context, zzcwz zzcwzVar) throws zzdgu {
                zzefe zzefeVar2 = zzefeVar;
                try {
                    ((zzfgm) zzefeVar2.zzb).zzv(z2);
                    ((zzfgm) zzefeVar2.zzb).zzw(context);
                } catch (zzffv e3) {
                    throw new zzdgu(e3.getCause());
                }
            }
        }, null), new zzcop(zzfetVar.zzaa));
        zzcooVarZza.zzd().zzo(new zzcmr((zzfgm) zzefeVar.zzb), this.zzc);
        ((zzegx) zzefeVar.zzc).zzc(zzcooVarZza.zzk());
        return zzcooVarZza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzefh
    public final void zzb(zzfff zzfffVar, zzfet zzfetVar, zzefe zzefeVar) throws zzffv {
        zzfgm zzfgmVar = (zzfgm) zzefeVar.zzb;
        zzffo zzffoVar = zzfffVar.zza.zza;
        String string = zzfetVar.zzv.toString();
        zzfgmVar.zzl(this.zza, zzffoVar.zzd, string, (zzbpm) zzefeVar.zzc);
    }
}
