package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class zzdoc {
    private final com.google.android.gms.ads.internal.zza zzb;
    private final Context zzc;
    private final zzdsm zzd;
    private final Executor zze;
    private final zzavc zzf;
    private final VersionInfoParcel zzg;
    private final zzedp zzi;
    private final zzflr zzj;
    private final zzeea zzk;
    private final zzffs zzl;
    private ListenableFuture zzm;
    private final zzdnp zza = new zzdnp();
    private final zzbkh zzh = new zzbkh();

    zzdoc(zzdnz zzdnzVar) {
        this.zzc = zzdnzVar.zzb;
        this.zze = zzdnzVar.zze;
        this.zzf = zzdnzVar.zzf;
        this.zzg = zzdnzVar.zzg;
        this.zzb = zzdnzVar.zza;
        this.zzi = zzdnzVar.zzd;
        this.zzj = zzdnzVar.zzh;
        this.zzd = zzdnzVar.zzc;
        this.zzk = zzdnzVar.zzi;
        this.zzl = zzdnzVar.zzj;
    }

    final /* synthetic */ zzcfk zza(zzcfk zzcfkVar) {
        zzcfkVar.zzag("/result", this.zzh);
        zzchc zzchcVarZzN = zzcfkVar.zzN();
        com.google.android.gms.ads.internal.zzb zzbVar = new com.google.android.gms.ads.internal.zzb(this.zzc, null, null);
        zzedp zzedpVar = this.zzi;
        zzflr zzflrVar = this.zzj;
        zzdsm zzdsmVar = this.zzd;
        zzdnp zzdnpVar = this.zza;
        zzchcVarZzN.zzU(null, zzdnpVar, zzdnpVar, zzdnpVar, zzdnpVar, false, null, zzbVar, null, null, zzedpVar, zzflrVar, zzdsmVar, null, null, null, null, null, null);
        return zzcfkVar;
    }

    final /* synthetic */ ListenableFuture zzf(String str, JSONObject jSONObject, zzcfk zzcfkVar) throws Exception {
        return this.zzh.zzb(zzcfkVar, str, jSONObject);
    }

    public final synchronized ListenableFuture zzg(final String str, final JSONObject jSONObject) {
        ListenableFuture listenableFuture = this.zzm;
        if (listenableFuture == null) {
            return zzgei.zzh(null);
        }
        return zzgei.zzn(listenableFuture, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdnq
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzf(str, jSONObject, (zzcfk) obj);
            }
        }, this.zze);
    }

    public final synchronized void zzh(zzfet zzfetVar, zzfew zzfewVar, zzcnb zzcnbVar) {
        ListenableFuture listenableFuture = this.zzm;
        if (listenableFuture == null) {
            return;
        }
        zzgei.zzr(listenableFuture, new zzdnw(this, zzfetVar, zzfewVar, zzcnbVar), this.zze);
    }

    public final synchronized void zzi() {
        ListenableFuture listenableFuture = this.zzm;
        if (listenableFuture == null) {
            return;
        }
        zzgei.zzr(listenableFuture, new zzdns(this), this.zze);
        this.zzm = null;
    }

    public final synchronized void zzj(String str, Map map) {
        ListenableFuture listenableFuture = this.zzm;
        if (listenableFuture == null) {
            return;
        }
        zzgei.zzr(listenableFuture, new zzdnv(this, "sendMessageToNativeJs", map), this.zze);
    }

    public final synchronized void zzk() {
        final String str = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdP);
        final Context context = this.zzc;
        final zzavc zzavcVar = this.zzf;
        final VersionInfoParcel versionInfoParcel = this.zzg;
        final com.google.android.gms.ads.internal.zza zzaVar = this.zzb;
        final zzeea zzeeaVar = this.zzk;
        final zzffs zzffsVar = this.zzl;
        ListenableFuture listenableFutureZzm = zzgei.zzm(zzgei.zzk(new zzgdo() { // from class: com.google.android.gms.internal.ads.zzcfv
            @Override // com.google.android.gms.internal.ads.zzgdo
            public final ListenableFuture zza() throws zzcfw {
                com.google.android.gms.ads.internal.zzv.zzA();
                Context context2 = context;
                zzche zzcheVarZza = zzche.zza();
                zzavc zzavcVar2 = zzavcVar;
                zzeea zzeeaVar2 = zzeeaVar;
                com.google.android.gms.ads.internal.zza zzaVar2 = zzaVar;
                zzcfk zzcfkVarZza = zzcfx.zza(context2, zzcheVarZza, "", false, false, zzavcVar2, null, versionInfoParcel, null, null, zzaVar2, zzbbl.zza(), null, null, zzeeaVar2, zzffsVar);
                final zzcan zzcanVarZza = zzcan.zza(zzcfkVarZza);
                zzcfkVarZza.zzN().zzB(new zzcha() { // from class: com.google.android.gms.internal.ads.zzcfu
                    @Override // com.google.android.gms.internal.ads.zzcha
                    public final void zza(boolean z2, int i3, String str2, String str3) {
                        zzcanVarZza.zzb();
                    }
                });
                zzcfkVarZza.loadUrl(str);
                return zzcanVarZza;
            }
        }, zzcaj.zze), new zzfwh() { // from class: com.google.android.gms.internal.ads.zzdnr
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                zzcfk zzcfkVar = (zzcfk) obj;
                this.zza.zza(zzcfkVar);
                return zzcfkVar;
            }
        }, this.zze);
        this.zzm = listenableFutureZzm;
        zzcam.zza(listenableFutureZzm, "NativeJavascriptExecutor.initializeEngine");
    }

    public final synchronized void zzl(String str, zzbjr zzbjrVar) {
        ListenableFuture listenableFuture = this.zzm;
        if (listenableFuture == null) {
            return;
        }
        zzgei.zzr(listenableFuture, new zzdnt(this, str, zzbjrVar), this.zze);
    }

    public final void zzm(WeakReference weakReference, String str, zzbjr zzbjrVar) {
        zzl(str, new zzdoa(this, weakReference, str, zzbjrVar, null));
    }

    public final synchronized void zzn(String str, zzbjr zzbjrVar) {
        ListenableFuture listenableFuture = this.zzm;
        if (listenableFuture == null) {
            return;
        }
        zzgei.zzr(listenableFuture, new zzdnu(this, str, zzbjrVar), this.zze);
    }
}
