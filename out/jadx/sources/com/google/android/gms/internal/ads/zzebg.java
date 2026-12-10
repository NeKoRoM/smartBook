package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class zzebg extends zzbve {
    private final Context zza;
    private final zzges zzb;
    private final zzeby zzc;
    private final zzclo zzd;
    private final ArrayDeque zze;
    private final zzfko zzf;
    private final zzbwf zzg;

    public zzebg(Context context, zzges zzgesVar, zzbwf zzbwfVar, zzclo zzcloVar, zzeby zzebyVar, ArrayDeque arrayDeque, zzebv zzebvVar, zzfko zzfkoVar) {
        zzbcn.zza(context);
        this.zza = context;
        this.zzb = zzgesVar;
        this.zzg = zzbwfVar;
        this.zzc = zzebyVar;
        this.zzd = zzcloVar;
        this.zze = arrayDeque;
        this.zzf = zzfkoVar;
    }

    @Nullable
    private final synchronized zzebd zzl(String str) {
        Iterator it = this.zze.iterator();
        while (it.hasNext()) {
            zzebd zzebdVar = (zzebd) it.next();
            if (zzebdVar.zzc.equals(str)) {
                it.remove();
                return zzebdVar;
            }
        }
        return null;
    }

    private static ListenableFuture zzm(ListenableFuture listenableFuture, zzfjr zzfjrVar, zzboi zzboiVar, zzfkl zzfklVar, zzfka zzfkaVar) {
        zzbny zzbnyVarZza = zzboiVar.zza("AFMA_getAdDictionary", zzbof.zza, new zzboa() { // from class: com.google.android.gms.internal.ads.zzeax
            @Override // com.google.android.gms.internal.ads.zzboa
            public final Object zza(JSONObject jSONObject) {
                return new zzbvz(jSONObject);
            }
        });
        zzfkk.zzd(listenableFuture, zzfkaVar);
        zzfix zzfixVarZza = zzfjrVar.zzb(zzfjl.BUILD_URL, listenableFuture).zzf(zzbnyVarZza).zza();
        zzfkk.zzc(zzfixVarZza, zzfklVar, zzfkaVar);
        return zzfixVarZza;
    }

    private static ListenableFuture zzn(final zzbvx zzbvxVar, zzfjr zzfjrVar, final zzexc zzexcVar) {
        zzgdp zzgdpVar = new zzgdp() { // from class: com.google.android.gms.internal.ads.zzear
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzexcVar.zzb().zza(com.google.android.gms.ads.internal.client.zzbc.zzb().zzi((Bundle) obj), zzbvxVar.zzm);
            }
        };
        return zzfjrVar.zzb(zzfjl.GMS_SIGNALS, zzgei.zzh(zzbvxVar.zza)).zzf(zzgdpVar).zze(new zzfiv() { // from class: com.google.android.gms.internal.ads.zzeas
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final Object zza(Object obj) {
                JSONObject jSONObject = (JSONObject) obj;
                com.google.android.gms.ads.internal.util.zze.zza("Ad request signals:");
                com.google.android.gms.ads.internal.util.zze.zza(jSONObject.toString(2));
                return jSONObject;
            }
        }).zza();
    }

    private final synchronized void zzo(zzebd zzebdVar) {
        zzp();
        this.zze.addLast(zzebdVar);
    }

    private final synchronized void zzp() {
        int iIntValue = ((Long) zzbeu.zzc.zze()).intValue();
        while (this.zze.size() >= iIntValue) {
            this.zze.removeFirst();
        }
    }

    private final void zzq(ListenableFuture listenableFuture, zzbvp zzbvpVar, zzbvx zzbvxVar) {
        zzgei.zzr(zzgei.zzn(listenableFuture, new zzgdp(this) { // from class: com.google.android.gms.internal.ads.zzeay
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzgei.zzh(zzfgp.zza((InputStream) obj));
            }
        }, zzcaj.zza), new zzebc(this, zzbvxVar, zzbvpVar), zzcaj.zzf);
    }

    public final ListenableFuture zzb(final zzbvx zzbvxVar, int i3) {
        if (!((Boolean) zzbeu.zza.zze()).booleanValue()) {
            return zzgei.zzg(new Exception("Split request is disabled."));
        }
        zzfhj zzfhjVar = zzbvxVar.zzi;
        if (zzfhjVar == null) {
            return zzgei.zzg(new Exception("Pool configuration missing from request."));
        }
        if (zzfhjVar.zzc == 0 || zzfhjVar.zzd == 0) {
            return zzgei.zzg(new Exception("Caching is disabled."));
        }
        zzboi zzboiVarZzb = com.google.android.gms.ads.internal.zzv.zzg().zzb(this.zza, VersionInfoParcel.forPackage(), this.zzf);
        zzexc zzexcVarZzr = this.zzd.zzr(zzbvxVar, i3);
        zzfjr zzfjrVarZzc = zzexcVarZzr.zzc();
        final ListenableFuture listenableFutureZzn = zzn(zzbvxVar, zzfjrVarZzc, zzexcVarZzr);
        zzfkl zzfklVarZzd = zzexcVarZzr.zzd();
        final zzfka zzfkaVarZza = zzfjz.zza(this.zza, 9);
        final ListenableFuture listenableFutureZzm = zzm(listenableFutureZzn, zzfjrVarZzc, zzboiVarZzb, zzfklVarZzd, zzfkaVarZza);
        return zzfjrVarZzc.zza(zzfjl.GET_URL_AND_CACHE_KEY, listenableFutureZzn, listenableFutureZzm).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeav
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzk(listenableFutureZzm, listenableFutureZzn, zzbvxVar, zzfkaVarZza);
            }
        }).zza();
    }

    public final ListenableFuture zzc(final zzbvx zzbvxVar, int i3) {
        zzebd zzebdVarZzl;
        zzfix zzfixVarZza;
        zzboi zzboiVarZzb = com.google.android.gms.ads.internal.zzv.zzg().zzb(this.zza, VersionInfoParcel.forPackage(), this.zzf);
        zzexc zzexcVarZzr = this.zzd.zzr(zzbvxVar, i3);
        zzbny zzbnyVarZza = zzboiVarZzb.zza("google.afma.response.normalize", zzebf.zza, zzbof.zzb);
        if (((Boolean) zzbeu.zza.zze()).booleanValue()) {
            zzebdVarZzl = zzl(zzbvxVar.zzh);
            if (zzebdVarZzl == null) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but no matching parameters were found.");
            }
        } else {
            String str = zzbvxVar.zzj;
            zzebdVarZzl = null;
            if (str != null && !str.isEmpty()) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but split request is disabled.");
            }
        }
        zzfka zzfkaVarZza = zzebdVarZzl == null ? zzfjz.zza(this.zza, 9) : zzebdVarZzl.zzd;
        zzfkl zzfklVarZzd = zzexcVarZzr.zzd();
        zzfklVarZzd.zzd(zzbvxVar.zza.getStringArrayList("ad_types"));
        zzebx zzebxVar = new zzebx(zzbvxVar.zzg, zzfklVarZzd, zzfkaVarZza);
        zzebu zzebuVar = new zzebu(this.zza, zzbvxVar.zzb.afmaVersion, this.zzg, i3);
        zzfjr zzfjrVarZzc = zzexcVarZzr.zzc();
        zzfka zzfkaVarZza2 = zzfjz.zza(this.zza, 11);
        if (zzebdVarZzl == null) {
            final ListenableFuture listenableFutureZzn = zzn(zzbvxVar, zzfjrVarZzc, zzexcVarZzr);
            final ListenableFuture listenableFutureZzm = zzm(listenableFutureZzn, zzfjrVarZzc, zzboiVarZzb, zzfklVarZzd, zzfkaVarZza);
            zzfka zzfkaVarZza3 = zzfjz.zza(this.zza, 10);
            final zzfix zzfixVarZza2 = zzfjrVarZzc.zza(zzfjl.HTTP, listenableFutureZzm, listenableFutureZzn).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeat
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    zzbvx zzbvxVar2;
                    Bundle bundle;
                    zzbvz zzbvzVar = (zzbvz) listenableFutureZzm.get();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzci)).booleanValue() && (bundle = (zzbvxVar2 = zzbvxVar).zzm) != null) {
                        bundle.putLong(zzdrv.GET_AD_DICTIONARY_SDKCORE_START.zza(), zzbvzVar.zzc());
                        zzbvxVar2.zzm.putLong(zzdrv.GET_AD_DICTIONARY_SDKCORE_END.zza(), zzbvzVar.zzb());
                    }
                    return new zzebw((JSONObject) listenableFutureZzn.get(), zzbvzVar);
                }
            }).zze(zzebxVar).zze(new zzfkg(zzfkaVarZza3)).zze(zzebuVar).zza();
            zzfkk.zza(zzfixVarZza2, zzfklVarZzd, zzfkaVarZza3);
            zzfkk.zzd(zzfixVarZza2, zzfkaVarZza2);
            zzfixVarZza = zzfjrVarZzc.zza(zzfjl.PRE_PROCESS, listenableFutureZzn, listenableFutureZzm, zzfixVarZza2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeau
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundle;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzci)).booleanValue() && (bundle = zzbvxVar.zzm) != null) {
                        bundle.putLong(zzdrv.HTTP_RESPONSE_READY.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
                    }
                    return new zzebf((zzebt) zzfixVarZza2.get(), (JSONObject) listenableFutureZzn.get(), (zzbvz) listenableFutureZzm.get());
                }
            }).zzf(zzbnyVarZza).zza();
        } else {
            zzebw zzebwVar = new zzebw(zzebdVarZzl.zzb, zzebdVarZzl.zza);
            zzfka zzfkaVarZza4 = zzfjz.zza(this.zza, 10);
            final zzfix zzfixVarZza3 = zzfjrVarZzc.zzb(zzfjl.HTTP, zzgei.zzh(zzebwVar)).zze(zzebxVar).zze(new zzfkg(zzfkaVarZza4)).zze(zzebuVar).zza();
            zzfkk.zza(zzfixVarZza3, zzfklVarZzd, zzfkaVarZza4);
            final ListenableFuture listenableFutureZzh = zzgei.zzh(zzebdVarZzl);
            zzfkk.zzd(zzfixVarZza3, zzfkaVarZza2);
            zzfixVarZza = zzfjrVarZzc.zza(zzfjl.PRE_PROCESS, zzfixVarZza3, listenableFutureZzh).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeaq
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    zzebt zzebtVar = (zzebt) zzfixVarZza3.get();
                    ListenableFuture listenableFuture = listenableFutureZzh;
                    return new zzebf(zzebtVar, ((zzebd) listenableFuture.get()).zzb, ((zzebd) listenableFuture.get()).zza);
                }
            }).zzf(zzbnyVarZza).zza();
        }
        zzfkk.zza(zzfixVarZza, zzfklVarZzd, zzfkaVarZza2);
        return zzfixVarZza;
    }

    public final ListenableFuture zzd(final zzbvx zzbvxVar, int i3) {
        zzboi zzboiVarZzb = com.google.android.gms.ads.internal.zzv.zzg().zzb(this.zza, VersionInfoParcel.forPackage(), this.zzf);
        if (!((Boolean) zzbez.zza.zze()).booleanValue()) {
            return zzgei.zzg(new Exception("Signal collection disabled."));
        }
        zzexc zzexcVarZzr = this.zzd.zzr(zzbvxVar, i3);
        final zzewc zzewcVarZza = zzexcVarZzr.zza();
        zzbny zzbnyVarZza = zzboiVarZzb.zza("google.afma.request.getSignals", zzbof.zza, zzbof.zzb);
        zzfka zzfkaVarZza = zzfjz.zza(this.zza, 22);
        zzfix zzfixVarZza = zzexcVarZzr.zzc().zzb(zzfjl.GET_SIGNALS, zzgei.zzh(zzbvxVar.zza)).zze(new zzfkg(zzfkaVarZza)).zzf(new zzgdp() { // from class: com.google.android.gms.internal.ads.zzeaz
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) throws JSONException {
                return zzewcVarZza.zza(com.google.android.gms.ads.internal.client.zzbc.zzb().zzi((Bundle) obj), zzbvxVar.zzm);
            }
        }).zzb(zzfjl.JS_SIGNALS).zzf(zzbnyVarZza).zza();
        zzfkl zzfklVarZzd = zzexcVarZzr.zzd();
        zzfklVarZzd.zzd(zzbvxVar.zza.getStringArrayList("ad_types"));
        zzfklVarZzd.zzf(zzbvxVar.zza.getBundle("extras"));
        zzfkk.zzb(zzfixVarZza, zzfklVarZzd, zzfkaVarZza);
        if (((Boolean) zzben.zzg.zze()).booleanValue()) {
            zzeby zzebyVar = this.zzc;
            Objects.requireNonNull(zzebyVar);
            zzfixVarZza.addListener(new zzeaw(zzebyVar), this.zzb);
        }
        return zzfixVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    public final void zze(zzbvx zzbvxVar, zzbvp zzbvpVar) {
        zzq(zzb(zzbvxVar, Binder.getCallingUid()), zzbvpVar, zzbvxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    public final void zzf(zzbvx zzbvxVar, zzbvp zzbvpVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzci)).booleanValue() && (bundle = zzbvxVar.zzm) != null) {
            bundle.putLong(zzdrv.SERVICE_CONNECTED.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzq(zzd(zzbvxVar, Binder.getCallingUid()), zzbvpVar, zzbvxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    public final void zzg(zzbvx zzbvxVar, zzbvp zzbvpVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzci)).booleanValue() && (bundle = zzbvxVar.zzm) != null) {
            bundle.putLong(zzdrv.SERVICE_CONNECTED.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        ListenableFuture listenableFutureZzc = zzc(zzbvxVar, Binder.getCallingUid());
        zzq(listenableFutureZzc, zzbvpVar, zzbvxVar);
        if (((Boolean) zzben.zze.zze()).booleanValue()) {
            zzeby zzebyVar = this.zzc;
            Objects.requireNonNull(zzebyVar);
            listenableFutureZzc.addListener(new zzeaw(zzebyVar), this.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    public final void zzh(String str, zzbvp zzbvpVar) {
        zzq(zzj(str), zzbvpVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    public final void zzi(zzbuz zzbuzVar, zzbvq zzbvqVar) {
        if (((Boolean) zzbfb.zza.zze()).booleanValue()) {
            this.zzd.zzF();
            String str = zzbuzVar.zza;
            zzgei.zzr(zzgei.zzh(null), new zzeba(this, zzbvqVar, zzbuzVar), zzcaj.zzf);
        } else {
            try {
                zzbvqVar.zzf("", zzbuzVar);
            } catch (RemoteException e3) {
                com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e3);
            }
        }
    }

    public final ListenableFuture zzj(String str) {
        if (((Boolean) zzbeu.zza.zze()).booleanValue()) {
            return zzl(str) == null ? zzgei.zzg(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : zzgei.zzh(new zzebb(this));
        }
        return zzgei.zzg(new Exception("Split request is disabled."));
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ InputStream zzk(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, zzbvx zzbvxVar, zzfka zzfkaVar) throws Exception {
        String strZze = ((zzbvz) listenableFuture.get()).zze();
        zzo(new zzebd((zzbvz) listenableFuture.get(), (JSONObject) listenableFuture2.get(), zzbvxVar.zzh, strZze, zzfkaVar));
        return new ByteArrayInputStream(strZze.getBytes(StandardCharsets.UTF_8));
    }
}
