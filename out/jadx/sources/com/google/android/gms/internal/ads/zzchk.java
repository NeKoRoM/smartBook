package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzchk implements zzclo {

    @Nullable
    private static zzchk zza;

    private static synchronized zzchk zzG(Context context, @Nullable zzbpg zzbpgVar, int i3, boolean z2, int i4, zzcio zzcioVar) {
        try {
            zzchk zzchkVar = zza;
            if (zzchkVar != null) {
                return zzchkVar;
            }
            long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
            zzbcn.zza(context);
            if (((Boolean) zzbef.zze.zze()).booleanValue()) {
                zzbbx.zzd(context);
            }
            zzfgk zzfgkVarZzd = zzfgk.zzd(context);
            VersionInfoParcel versionInfoParcelZzc = zzfgkVarZzd.zzc(243799000, false, i4);
            zzfgkVarZzd.zzf(zzbpgVar);
            zzcjj zzcjjVar = new zzcjj(null);
            zzchl zzchlVar = new zzchl();
            zzchlVar.zzf(versionInfoParcelZzc);
            zzchlVar.zze(context);
            zzchlVar.zzd(jCurrentTimeMillis);
            zzcjjVar.zzb(new zzchn(zzchlVar, null));
            zzcjjVar.zzc(new zzcke(zzcioVar));
            zzchk zzchkVarZza = zzcjjVar.zza();
            com.google.android.gms.ads.internal.zzv.zzp().zzu(context, versionInfoParcelZzc);
            com.google.android.gms.ads.internal.zzv.zzc().zzi(context);
            com.google.android.gms.ads.internal.zzv.zzq().zzl(context);
            com.google.android.gms.ads.internal.zzv.zzq().zzk(context);
            com.google.android.gms.ads.internal.util.zzd.zza(context);
            com.google.android.gms.ads.internal.zzv.zzb().zzd(context);
            com.google.android.gms.ads.internal.zzv.zzw().zzb(context);
            zzchkVarZza.zza().zzc();
            zzbyw.zzd(context);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgc)).booleanValue()) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaF)).booleanValue()) {
                    new zzedc(context, versionInfoParcelZzc, new zzbbl(new zzbbr(context)), new zzech(new zzecd(context), zzchkVarZza.zzB())).zzb(com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                }
            }
            zza = zzchkVarZza;
            return zzchkVarZza;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static zzchk zzb(Context context, @Nullable zzbpg zzbpgVar, int i3) {
        return zzG(context, zzbpgVar, 243799000, false, i3, new zzcio());
    }

    public abstract zzfma zzA();

    public abstract zzges zzB();

    public abstract Executor zzC();

    public abstract ScheduledExecutorService zzD();

    public abstract zzbzo zzE();

    @Override // com.google.android.gms.internal.ads.zzclo
    public final zzbzo zzF() {
        return zzE();
    }

    public abstract com.google.android.gms.ads.internal.util.zzca zza();

    public abstract zzckp zzc();

    public abstract zzcoq zzd();

    public abstract zzcqg zze();

    public abstract zzcze zzf();

    public abstract zzdgm zzg();

    public abstract zzdhi zzh();

    public abstract zzdov zzi();

    public abstract zzdsm zzj();

    public abstract zzdtv zzk();

    public abstract zzdvk zzl();

    public abstract zzdwh zzm();

    public abstract zzeea zzn();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzq zzo();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzw zzp();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzap zzq();

    @Override // com.google.android.gms.internal.ads.zzclo
    public final zzexc zzr(zzbvx zzbvxVar, int i3) {
        return zzs(new zzeyv(zzbvxVar, i3));
    }

    protected abstract zzexc zzs(zzeyv zzeyvVar);

    public abstract zzezt zzt();

    public abstract zzfbh zzu();

    public abstract zzfcy zzv();

    public abstract zzfem zzw();

    public abstract zzfgd zzx();

    public abstract zzfgn zzy();

    public abstract zzfko zzz();
}
