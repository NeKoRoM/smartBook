package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public final class zzehi implements zzefh {
    private final Context zza;
    private final zzdgn zzb;
    private final VersionInfoParcel zzc;
    private final Executor zzd;

    public zzehi(Context context, VersionInfoParcel versionInfoParcel, zzdgn zzdgnVar, Executor executor) {
        this.zza = context;
        this.zzc = versionInfoParcel;
        this.zzb = zzdgnVar;
        this.zzd = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzefh
    public final /* bridge */ /* synthetic */ Object zza(zzfff zzfffVar, zzfet zzfetVar, final zzefe zzefeVar) throws zzffv, zzeiz {
        zzdfk zzdfkVarZze = this.zzb.zze(new zzcsg(zzfffVar, zzfetVar, zzefeVar.zza), new zzdfn(new zzdgv() { // from class: com.google.android.gms.internal.ads.zzehh
            @Override // com.google.android.gms.internal.ads.zzdgv
            public final void zza(boolean z2, Context context, zzcwz zzcwzVar) throws zzdgu {
                this.zza.zzc(zzefeVar, z2, context, zzcwzVar);
            }
        }, null));
        zzdfkVarZze.zzd().zzo(new zzcmr((zzfgm) zzefeVar.zzb), this.zzd);
        ((zzegx) zzefeVar.zzc).zzc(zzdfkVarZze.zzk());
        return zzdfkVarZze.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzefh
    public final void zzb(zzfff zzfffVar, zzfet zzfetVar, zzefe zzefeVar) throws zzffv {
        zzfgm zzfgmVar = (zzfgm) zzefeVar.zzb;
        zzffo zzffoVar = zzfffVar.zza.zza;
        String string = zzfetVar.zzv.toString();
        String strZzm = com.google.android.gms.ads.internal.util.zzbr.zzm(zzfetVar.zzs);
        zzfgmVar.zzo(this.zza, zzffoVar.zzd, string, strZzm, (zzbpm) zzefeVar.zzc);
    }

    final /* synthetic */ void zzc(zzefe zzefeVar, boolean z2, Context context, zzcwz zzcwzVar) throws zzdgu {
        try {
            ((zzfgm) zzefeVar.zzb).zzv(z2);
            if (this.zzc.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaP)).intValue()) {
                ((zzfgm) zzefeVar.zzb).zzx();
            } else {
                ((zzfgm) zzefeVar.zzb).zzy(context);
            }
        } catch (zzffv e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzi("Cannot show interstitial.");
            throw new zzdgu(e3.getCause());
        }
    }
}
