package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzehe implements zzefb {
    private final Context zza;
    private final zzdpn zzb;
    private final zzdgn zzc;
    private final zzffo zzd;
    private final Executor zze;
    private final VersionInfoParcel zzf;
    private final zzbju zzg;
    private final boolean zzh = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziy)).booleanValue();
    private final zzeea zzi;
    private final zzdsh zzj;

    public zzehe(Context context, VersionInfoParcel versionInfoParcel, zzffo zzffoVar, Executor executor, zzdgn zzdgnVar, zzdpn zzdpnVar, zzbju zzbjuVar, zzeea zzeeaVar, zzdsh zzdshVar) {
        this.zza = context;
        this.zzd = zzffoVar;
        this.zzc = zzdgnVar;
        this.zze = executor;
        this.zzf = versionInfoParcel;
        this.zzb = zzdpnVar;
        this.zzg = zzbjuVar;
        this.zzi = zzeeaVar;
        this.zzj = zzdshVar;
    }

    @Override // com.google.android.gms.internal.ads.zzefb
    public final ListenableFuture zza(final zzfff zzfffVar, final zzfet zzfetVar) {
        final zzdpr zzdprVar = new zzdpr();
        ListenableFuture listenableFutureZzn = zzgei.zzn(zzgei.zzh(null), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzehb
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzc(zzfetVar, zzfffVar, zzdprVar, obj);
            }
        }, this.zze);
        listenableFutureZzn.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzehc
            @Override // java.lang.Runnable
            public final void run() {
                zzdprVar.zzb();
            }
        }, this.zze);
        return listenableFutureZzn;
    }

    @Override // com.google.android.gms.internal.ads.zzefb
    public final boolean zzb(zzfff zzfffVar, zzfet zzfetVar) {
        zzfey zzfeyVar = zzfetVar.zzs;
        return (zzfeyVar == null || zzfeyVar.zza == null) ? false : true;
    }

    final /* synthetic */ ListenableFuture zzc(final zzfet zzfetVar, zzfff zzfffVar, zzdpr zzdprVar, Object obj) throws Exception {
        final zzehe zzeheVar;
        zzbce zzbceVar = zzbcn.zzck;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
            this.zzj.zza().putLong(zzdrv.RENDERING_WEBVIEW_CREATION_START.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        final zzcfk zzcfkVarZza = this.zzb.zza(this.zzd.zze, zzfetVar, zzfffVar.zzb.zzb);
        zzcfkVarZza.zzac(zzfetVar.zzW);
        zzdprVar.zza(this.zza, zzcfkVarZza.zzF());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
            this.zzj.zza().putLong(zzdrv.RENDERING_WEBVIEW_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzcao zzcaoVar = new zzcao();
        final zzdfk zzdfkVarZze = this.zzc.zze(new zzcsg(zzfffVar, zzfetVar, null), new zzdfn(new zzehd(this.zza, this.zzf, zzcaoVar, zzfetVar, zzcfkVarZza, this.zzd, this.zzh, this.zzg, this.zzi), zzcfkVarZza));
        zzcaoVar.zzc(zzdfkVarZze);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
            zzeheVar = this;
            zzeheVar.zzj.zza().putLong(zzdrv.RENDERING_AD_COMPONENT_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        } else {
            zzeheVar = this;
        }
        zzdfkVarZze.zzc().zzo(new zzcxg() { // from class: com.google.android.gms.internal.ads.zzegz
            @Override // com.google.android.gms.internal.ads.zzcxg
            public final void zzr() {
                zzcfk zzcfkVar = zzcfkVarZza;
                if (zzcfkVar.zzN() != null) {
                    zzcfkVar.zzN().zzr();
                }
            }
        }, zzcaj.zzf);
        String strZzb = zzfetVar.zzs.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfe)).booleanValue() && zzdfkVarZze.zzl().zze(true)) {
            strZzb = zzcgv.zzb(strZzb, zzcgv.zza(zzfetVar));
        }
        zzdfkVarZze.zzi().zzi(zzcfkVarZza, true, zzeheVar.zzh ? zzeheVar.zzg : null, zzeheVar.zzj.zza());
        zzdfkVarZze.zzi();
        return zzgei.zzm(zzdpm.zzj(zzcfkVarZza, zzfetVar.zzs.zzb, strZzb, zzeheVar.zzj.zza()), new zzfwh(zzeheVar) { // from class: com.google.android.gms.internal.ads.zzeha
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj2) {
                zzcfk zzcfkVar = zzcfkVarZza;
                if (zzfetVar.zzM) {
                    zzcfkVar.zzah();
                }
                zzdfk zzdfkVar = zzdfkVarZze;
                zzcfkVar.zzab();
                zzcfkVar.onPause();
                return zzdfkVar.zzg();
            }
        }, zzeheVar.zze);
    }
}
