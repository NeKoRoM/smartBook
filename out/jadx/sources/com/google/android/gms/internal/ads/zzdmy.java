package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class zzdmy {
    private final zzffo zza;
    private final Executor zzb;
    private final zzdpn zzc;
    private final zzdoi zzd;
    private final Context zze;
    private final zzdsm zzf;
    private final zzflr zzg;
    private final zzedp zzh;

    public zzdmy(zzffo zzffoVar, Executor executor, zzdpn zzdpnVar, Context context, zzdsm zzdsmVar, zzflr zzflrVar, zzedp zzedpVar, zzdoi zzdoiVar) {
        this.zza = zzffoVar;
        this.zzb = executor;
        this.zzc = zzdpnVar;
        this.zze = context;
        this.zzf = zzdsmVar;
        this.zzg = zzflrVar;
        this.zzh = zzedpVar;
        this.zzd = zzdoiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzh(zzcfk zzcfkVar) {
        zzj(zzcfkVar);
        zzcfkVar.zzag("/video", zzbjq.zzl);
        zzcfkVar.zzag("/videoMeta", zzbjq.zzm);
        zzcfkVar.zzag("/precache", new zzcds());
        zzcfkVar.zzag("/delayPageLoaded", zzbjq.zzp);
        zzcfkVar.zzag("/instrument", zzbjq.zzn);
        zzcfkVar.zzag("/log", zzbjq.zzg);
        zzcfkVar.zzag("/click", new zzbip(null, 0 == true ? 1 : 0));
        if (this.zza.zzb != null) {
            zzcfkVar.zzN().zzF(true);
            zzcfkVar.zzag("/open", new zzbkd(null, null, null, null, null));
        } else {
            zzcfkVar.zzN().zzF(false);
        }
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(zzcfkVar.getContext())) {
            Map map = new HashMap();
            if (zzcfkVar.zzD() != null) {
                map = zzcfkVar.zzD().zzaw;
            }
            zzcfkVar.zzag("/logScionEvent", new zzbjx(zzcfkVar.getContext(), map));
        }
    }

    private final void zzi(zzcfk zzcfkVar, zzcan zzcanVar) {
        if (this.zza.zza != null && zzcfkVar.zzq() != null) {
            zzcfkVar.zzq().zzs(this.zza.zza);
        }
        zzcanVar.zzb();
    }

    private static final void zzj(zzcfk zzcfkVar) {
        zzcfkVar.zzag("/videoClicked", zzbjq.zzh);
        zzcfkVar.zzN().zzH(true);
        zzcfkVar.zzag("/getNativeAdViewSignals", zzbjq.zzs);
        zzcfkVar.zzag("/getNativeClickMeta", zzbjq.zzt);
    }

    public final ListenableFuture zza(final JSONObject jSONObject) {
        return zzgei.zzn(zzgei.zzn(zzgei.zzh(null), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdmp
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zze(obj);
            }
        }, this.zzb), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdmo
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzc(jSONObject, (zzcfk) obj);
            }
        }, this.zzb);
    }

    public final ListenableFuture zzb(final String str, final String str2, final zzfet zzfetVar, final zzfew zzfewVar, final com.google.android.gms.ads.internal.client.zzs zzsVar) {
        return zzgei.zzn(zzgei.zzh(null), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdmn
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzd(zzsVar, zzfetVar, zzfewVar, str, str2, obj);
            }
        }, this.zzb);
    }

    final /* synthetic */ ListenableFuture zzc(JSONObject jSONObject, final zzcfk zzcfkVar) throws Exception {
        zzbmb zzbmbVar = this.zza.zzb;
        final zzcan zzcanVarZza = zzcan.zza(zzcfkVar);
        if (zzbmbVar != null) {
            zzcfkVar.zzaj(zzche.zzd());
        } else {
            zzcfkVar.zzaj(zzche.zze());
        }
        zzcfkVar.zzN().zzB(new zzcha() { // from class: com.google.android.gms.internal.ads.zzdmq
            @Override // com.google.android.gms.internal.ads.zzcha
            public final void zza(boolean z2, int i3, String str, String str2) {
                this.zza.zzf(zzcfkVar, zzcanVarZza, z2, i3, str, str2);
            }
        });
        zzcfkVar.zzl("google.afma.nativeAds.renderVideo", jSONObject);
        return zzcanVarZza;
    }

    final /* synthetic */ ListenableFuture zzd(com.google.android.gms.ads.internal.client.zzs zzsVar, zzfet zzfetVar, zzfew zzfewVar, String str, String str2, Object obj) throws Exception {
        final zzcfk zzcfkVarZza = this.zzc.zza(zzsVar, zzfetVar, zzfewVar);
        final zzcan zzcanVarZza = zzcan.zza(zzcfkVarZza);
        if (this.zza.zzb != null) {
            zzh(zzcfkVarZza);
            zzcfkVarZza.zzaj(zzche.zzd());
        } else {
            zzdof zzdofVarZzb = this.zzd.zzb();
            zzcfkVarZza.zzN().zzU(zzdofVarZzb, zzdofVarZzb, zzdofVarZzb, zzdofVarZzb, zzdofVarZzb, false, null, new com.google.android.gms.ads.internal.zzb(this.zze, null, null), null, null, this.zzh, this.zzg, this.zzf, null, zzdofVarZzb, null, null, null, null);
            zzj(zzcfkVarZza);
        }
        zzcfkVarZza.zzN().zzB(new zzcha() { // from class: com.google.android.gms.internal.ads.zzdmr
            @Override // com.google.android.gms.internal.ads.zzcha
            public final void zza(boolean z2, int i3, String str3, String str4) {
                this.zza.zzg(zzcfkVarZza, zzcanVarZza, z2, i3, str3, str4);
            }
        });
        zzcfkVarZza.zzae(str, str2, null);
        return zzcanVarZza;
    }

    final /* synthetic */ ListenableFuture zze(Object obj) throws Exception {
        zzcfk zzcfkVarZza = this.zzc.zza(com.google.android.gms.ads.internal.client.zzs.zzc(), null, null);
        final zzcan zzcanVarZza = zzcan.zza(zzcfkVarZza);
        zzh(zzcfkVarZza);
        zzcfkVarZza.zzN().zzI(new zzchb() { // from class: com.google.android.gms.internal.ads.zzdms
            @Override // com.google.android.gms.internal.ads.zzchb
            public final void zza() {
                zzcanVarZza.zzb();
            }
        });
        zzcfkVarZza.loadUrl((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdQ));
        return zzcanVarZza;
    }

    final /* synthetic */ void zzf(zzcfk zzcfkVar, zzcan zzcanVar, boolean z2, int i3, String str, String str2) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdY)).booleanValue()) {
            zzi(zzcfkVar, zzcanVar);
            return;
        }
        if (z2) {
            zzi(zzcfkVar, zzcanVar);
            return;
        }
        zzcanVar.zzd(new zzeiz(1, "Native Video WebView failed to load. Error code: " + i3 + ", Description: " + str + ", Failing URL: " + str2));
    }

    final /* synthetic */ void zzg(zzcfk zzcfkVar, zzcan zzcanVar, boolean z2, int i3, String str, String str2) {
        if (z2) {
            if (this.zza.zza != null && zzcfkVar.zzq() != null) {
                zzcfkVar.zzq().zzs(this.zza.zza);
            }
            zzcanVar.zzb();
            return;
        }
        zzcanVar.zzd(new zzeiz(1, "Html video Web View failed to load. Error code: " + i3 + ", Description: " + str + ", Failing URL: " + str2));
    }
}
