package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes11.dex */
public final class zzeii extends zzeik {
    private final zzchk zza;
    private final zzdhe zzb;
    private final zzcvu zzc;
    private final zzdcf zzd;
    private final zzeiv zze;
    private final zzefg zzf;

    public zzeii(zzchk zzchkVar, zzdhe zzdheVar, zzcvu zzcvuVar, zzdcf zzdcfVar, zzeiv zzeivVar, zzefg zzefgVar) {
        this.zza = zzchkVar;
        this.zzb = zzdheVar;
        this.zzc = zzcvuVar;
        this.zzd = zzdcfVar;
        this.zze = zzeivVar;
        this.zzf = zzefgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeik
    protected final ListenableFuture zzc(zzffo zzffoVar, Bundle bundle, zzfet zzfetVar, zzfff zzfffVar) {
        zzcvu zzcvuVar = this.zzc;
        zzcvuVar.zzi(zzffoVar);
        zzcvuVar.zzf(bundle);
        zzcvuVar.zzg(new zzcvo(zzfffVar, zzfetVar, this.zze));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdG)).booleanValue()) {
            this.zzc.zzd(this.zzf);
        }
        zzchk zzchkVar = this.zza;
        zzcvu zzcvuVar2 = this.zzc;
        zzdhi zzdhiVarZzh = zzchkVar.zzh();
        zzdhiVarZzh.zzf(zzcvuVar2.zzj());
        zzdhiVarZzh.zze(this.zzd);
        zzdhiVarZzh.zzd(this.zzb);
        zzdhiVarZzh.zzc(new zzcpa(null));
        zzcsy zzcsyVarZza = zzdhiVarZzh.zzg().zza();
        return zzcsyVarZza.zzi(zzcsyVarZza.zzj());
    }
}
