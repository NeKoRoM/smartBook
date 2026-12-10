package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class zzevg implements zzevz {
    final String zza;
    private final zzges zzb;
    private final ScheduledExecutorService zzc;
    private final zzelo zzd;
    private final Context zze;
    private final zzffo zzf;
    private final zzelk zzg;
    private final zzdqd zzh;
    private final zzdur zzi;

    zzevg(zzges zzgesVar, ScheduledExecutorService scheduledExecutorService, String str, zzelo zzeloVar, Context context, zzffo zzffoVar, zzelk zzelkVar, zzdqd zzdqdVar, zzdur zzdurVar) {
        this.zzb = zzgesVar;
        this.zzc = scheduledExecutorService;
        this.zza = str;
        this.zzd = zzeloVar;
        this.zze = context;
        this.zzf = zzffoVar;
        this.zzg = zzelkVar;
        this.zzh = zzdqdVar;
        this.zzi = zzdurVar;
    }

    public static /* synthetic */ ListenableFuture zzc(zzevg zzevgVar) {
        String lowerCase = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkB)).booleanValue() ? zzevgVar.zzf.zzf.toLowerCase(Locale.ROOT) : zzevgVar.zzf.zzf;
        final Bundle bundleZzg = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbJ)).booleanValue() ? zzevgVar.zzi.zzg() : new Bundle();
        final ArrayList arrayList = new ArrayList();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbS)).booleanValue()) {
            zzevgVar.zzi(arrayList, zzevgVar.zzd.zza(zzevgVar.zza, lowerCase));
        } else {
            for (Map.Entry entry : ((zzfzr) zzevgVar.zzd.zzb(zzevgVar.zza, lowerCase)).entrySet()) {
                String str = (String) entry.getKey();
                arrayList.add(zzevgVar.zzg(str, (List) entry.getValue(), zzevgVar.zzf(str), true, true));
            }
            zzevgVar.zzi(arrayList, zzevgVar.zzd.zzc());
        }
        return zzgei.zzb(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzevb
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                JSONArray jSONArray = new JSONArray();
                for (ListenableFuture listenableFuture : arrayList) {
                    if (((JSONObject) listenableFuture.get()) != null) {
                        jSONArray.put(listenableFuture.get());
                    }
                }
                if (jSONArray.length() == 0) {
                    return null;
                }
                return new zzevh(jSONArray.toString(), bundleZzg);
            }
        }, zzevgVar.zzb);
    }

    @Nullable
    private final Bundle zzf(String str) {
        Bundle bundle = this.zzf.zzd.zzm;
        if (bundle != null) {
            return bundle.getBundle(str);
        }
        return null;
    }

    private final zzgdz zzg(final String str, final List list, final Bundle bundle, final boolean z2, final boolean z3) {
        zzgdz zzgdzVarZzu = zzgdz.zzu(zzgei.zzk(new zzgdo() { // from class: com.google.android.gms.internal.ads.zzevd
            @Override // com.google.android.gms.internal.ads.zzgdo
            public final ListenableFuture zza() {
                return this.zza.zzd(str, list, bundle, z2, z3);
            }
        }, this.zzb));
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbF)).booleanValue()) {
            zzgdzVarZzu = (zzgdz) zzgei.zzo(zzgdzVarZzu, ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzby)).longValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return (zzgdz) zzgei.zze(zzgdzVarZzu, Throwable.class, new zzfwh() { // from class: com.google.android.gms.internal.ads.zzeve
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                String str2 = str;
                Throwable th = (Throwable) obj;
                com.google.android.gms.ads.internal.util.client.zzm.zzg("Error calling adapter: ".concat(String.valueOf(str2)));
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzmI)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzv(th, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                    return null;
                }
                com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                return null;
            }
        }, this.zzb);
    }

    private final void zzh(zzbrf zzbrfVar, Bundle bundle, @NonNull List list, zzelr zzelrVar) throws RemoteException {
        zzbrfVar.zzh(ObjectWrapper.wrap(this.zze), this.zza, bundle, (Bundle) list.get(0), this.zzf.zze, zzelrVar);
    }

    private final void zzi(List list, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            zzels zzelsVar = (zzels) ((Map.Entry) it.next()).getValue();
            String str = zzelsVar.zza;
            list.add(zzg(str, Collections.singletonList(zzelsVar.zze), zzf(str), zzelsVar.zzb, zzelsVar.zzc));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 32;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        zzffo zzffoVar = this.zzf;
        if (zzffoVar.zzr) {
            if (!Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbL)).split(StringUtils.COMMA)).contains(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzc(zzffoVar.zzd)))) {
                return zzgei.zzh(new zzevh(new JSONArray().toString(), new Bundle()));
            }
        }
        return zzgei.zzk(new zzgdo() { // from class: com.google.android.gms.internal.ads.zzeva
            @Override // com.google.android.gms.internal.ads.zzgdo
            public final ListenableFuture zza() {
                return zzevg.zzc(this.zza);
            }
        }, this.zzb);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    final /* synthetic */ ListenableFuture zzd(String str, final List list, final Bundle bundle, boolean z2, boolean z3) throws Exception {
        zzbrf zzbrfVarZzb;
        final zzcao zzcaoVar = new zzcao();
        if (z3) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbK)).booleanValue()) {
                try {
                    zzbrfVarZzb = this.zzh.zzb(str);
                } catch (RemoteException e3) {
                    com.google.android.gms.ads.internal.util.zze.zzb("Couldn't create RTB adapter : ", e3);
                    zzbrfVarZzb = null;
                }
            } else {
                this.zzg.zzb(str);
                zzbrfVarZzb = this.zzg.zza(str);
            }
        } else {
            zzbrfVarZzb = this.zzh.zzb(str);
        }
        if (zzbrfVarZzb == null) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbA)).booleanValue()) {
                throw null;
            }
            zzelr.zzb(str, zzcaoVar);
        } else {
            final zzelr zzelrVar = new zzelr(str, zzbrfVarZzb, zzcaoVar, com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime());
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbF)).booleanValue()) {
                this.zzc.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzevf
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzelrVar.zzc();
                    }
                }, ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzby)).longValue(), TimeUnit.MILLISECONDS);
            }
            if (z2) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbM)).booleanValue()) {
                    final zzbrf zzbrfVar = zzbrfVarZzb;
                    this.zzb.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzevc
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zze(zzbrfVar, bundle, list, zzelrVar, zzcaoVar);
                        }
                    });
                } else {
                    zzh(zzbrfVarZzb, bundle, list, zzelrVar);
                }
            } else {
                zzelrVar.zzd();
            }
        }
        return zzcaoVar;
    }

    final /* synthetic */ void zze(zzbrf zzbrfVar, Bundle bundle, List list, zzelr zzelrVar, zzcao zzcaoVar) {
        try {
            zzh(zzbrfVar, bundle, list, zzelrVar);
        } catch (RemoteException e3) {
            zzcaoVar.zzd(e3);
        }
    }
}
