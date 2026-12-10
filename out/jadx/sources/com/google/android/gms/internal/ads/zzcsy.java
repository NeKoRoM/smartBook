package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class zzcsy {
    private final zzdya zza;
    private final zzffo zzb;
    private final zzfjr zzc;
    private final zzclp zzd;
    private final zzejc zze;
    private final zzdbt zzf;

    @Nullable
    private zzfff zzg;
    private final zzdzj zzh;
    private final zzcvq zzi;
    private final Executor zzj;
    private final zzdyt zzk;
    private final zzefg zzl;
    private final zzdzz zzm;
    private final zzeag zzn;

    zzcsy(zzdya zzdyaVar, zzffo zzffoVar, zzfjr zzfjrVar, zzclp zzclpVar, zzejc zzejcVar, zzdbt zzdbtVar, @Nullable zzfff zzfffVar, zzdzj zzdzjVar, zzcvq zzcvqVar, Executor executor, zzdyt zzdytVar, zzefg zzefgVar, zzdzz zzdzzVar, zzeag zzeagVar) {
        this.zza = zzdyaVar;
        this.zzb = zzffoVar;
        this.zzc = zzfjrVar;
        this.zzd = zzclpVar;
        this.zze = zzejcVar;
        this.zzf = zzdbtVar;
        this.zzg = zzfffVar;
        this.zzh = zzdzjVar;
        this.zzi = zzcvqVar;
        this.zzj = executor;
        this.zzk = zzdytVar;
        this.zzl = zzefgVar;
        this.zzm = zzdzzVar;
        this.zzn = zzeagVar;
    }

    public final com.google.android.gms.ads.internal.client.zze zza(Throwable th) {
        return zzfgq.zzb(th, this.zzl);
    }

    public final zzdbt zzc() {
        return this.zzf;
    }

    final /* synthetic */ zzfff zzd(zzfff zzfffVar) throws Exception {
        this.zzd.zza(zzfffVar);
        return zzfffVar;
    }

    public final ListenableFuture zze(final zzfhj zzfhjVar) {
        zzfix zzfixVarZza = this.zzc.zzb(zzfjl.GET_CACHE_KEY, this.zzi.zzc()).zzf(new zzgdp() { // from class: com.google.android.gms.internal.ads.zzcsu
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzf(zzfhjVar, (zzbvx) obj);
            }
        }).zza();
        zzgei.zzr(zzfixVarZza, new zzcsw(this), this.zzj);
        return zzfixVarZza;
    }

    final /* synthetic */ ListenableFuture zzf(zzfhj zzfhjVar, zzbvx zzbvxVar) throws Exception {
        zzbvxVar.zzi = zzfhjVar;
        return this.zzh.zza(zzbvxVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ ListenableFuture zzg(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, ListenableFuture listenableFuture3) throws Exception {
        return this.zzn.zzc((zzbvx) listenableFuture.get(), (JSONObject) listenableFuture2.get(), (zzbvz) listenableFuture3.get());
    }

    public final ListenableFuture zzh(zzbvx zzbvxVar) {
        zzfix zzfixVarZza = this.zzc.zzb(zzfjl.NOTIFY_CACHE_HIT, this.zzh.zzg(zzbvxVar)).zza();
        zzgei.zzr(zzfixVarZza, new zzcsx(this), this.zzj);
        return zzfixVarZza;
    }

    public final ListenableFuture zzi(ListenableFuture listenableFuture) {
        zzfjh zzfjhVarZzf = this.zzc.zzb(zzfjl.RENDERER, listenableFuture).zze(new zzfiv() { // from class: com.google.android.gms.internal.ads.zzcsp
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final Object zza(Object obj) throws Exception {
                zzfff zzfffVar = (zzfff) obj;
                this.zza.zzd(zzfffVar);
                return zzfffVar;
            }
        }).zzf(this.zze);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfw)).booleanValue()) {
            zzfjhVarZzf = zzfjhVarZzf.zzi(((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfx)).intValue(), TimeUnit.SECONDS);
        }
        return zzfjhVarZzf.zza();
    }

    public final ListenableFuture zzj() {
        com.google.android.gms.ads.internal.client.zzm zzmVar = this.zzb.zzd;
        if (zzmVar.zzx == null && zzmVar.zzs == null) {
            return zzk(this.zzi.zzc());
        }
        zzfjr zzfjrVar = this.zzc;
        zzdya zzdyaVar = this.zza;
        return zzfjb.zzc(zzdyaVar.zza(), zzfjl.PRELOADED_LOADER, zzfjrVar).zza();
    }

    public final ListenableFuture zzk(final ListenableFuture listenableFuture) {
        zzfff zzfffVar = this.zzg;
        if (zzfffVar != null) {
            return zzfjb.zzc(zzgei.zzh(zzfffVar), zzfjl.SERVER_TRANSACTION, this.zzc).zza();
        }
        com.google.android.gms.ads.internal.zzv.zzc().zzj();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzli)).booleanValue() || ((Boolean) zzbet.zzc.zze()).booleanValue()) {
            zzfjh zzfjhVarZzb = this.zzc.zzb(zzfjl.SERVER_TRANSACTION, listenableFuture);
            final zzdyt zzdytVar = this.zzk;
            Objects.requireNonNull(zzdytVar);
            return zzfjhVarZzb.zzf(new zzgdp() { // from class: com.google.android.gms.internal.ads.zzcsv
                @Override // com.google.android.gms.internal.ads.zzgdp
                public final ListenableFuture zza(Object obj) {
                    return zzdytVar.zzb((zzbvx) obj);
                }
            }).zza();
        }
        final zzdzz zzdzzVar = this.zzm;
        Objects.requireNonNull(zzdzzVar);
        final ListenableFuture listenableFutureZzn = zzgei.zzn(listenableFuture, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzcsq
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzdzzVar.zza((zzbvx) obj);
            }
        }, this.zzj);
        zzfjh zzfjhVarZzb2 = this.zzc.zzb(zzfjl.BUILD_URL, listenableFutureZzn);
        final zzdzj zzdzjVar = this.zzh;
        Objects.requireNonNull(zzdzjVar);
        final zzfix zzfixVarZza = zzfjhVarZzb2.zzf(new zzgdp() { // from class: com.google.android.gms.internal.ads.zzcsr
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzdzjVar.zzb((JSONObject) obj);
            }
        }).zza();
        return this.zzc.zza(zzfjl.SERVER_TRANSACTION, listenableFuture, listenableFutureZzn, zzfixVarZza).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzcss
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzg(listenableFuture, listenableFutureZzn, zzfixVarZza);
            }
        }).zzf(new zzgdp() { // from class: com.google.android.gms.internal.ads.zzcst
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return (ListenableFuture) obj;
            }
        }).zza();
    }

    public final void zzl(zzfff zzfffVar) {
        this.zzg = zzfffVar;
    }
}
