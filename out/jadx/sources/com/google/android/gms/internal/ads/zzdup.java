package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class zzdup {
    private final Context zzf;
    private final WeakReference zzg;
    private final zzdqd zzh;
    private final Executor zzi;
    private final Executor zzj;
    private final ScheduledExecutorService zzk;
    private final zzdsw zzl;
    private final VersionInfoParcel zzm;
    private final zzddk zzo;
    private final zzfko zzp;
    private boolean zza = false;
    private boolean zzb = false;

    @GuardedBy
    private boolean zzc = false;
    private final zzcao zze = new zzcao();
    private final Map zzn = new ConcurrentHashMap();
    private boolean zzq = true;
    private final long zzd = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();

    public zzdup(Executor executor, Context context, WeakReference weakReference, Executor executor2, zzdqd zzdqdVar, ScheduledExecutorService scheduledExecutorService, zzdsw zzdswVar, VersionInfoParcel versionInfoParcel, zzddk zzddkVar, zzfko zzfkoVar) {
        this.zzh = zzdqdVar;
        this.zzf = context;
        this.zzg = weakReference;
        this.zzi = executor2;
        this.zzk = scheduledExecutorService;
        this.zzj = executor;
        this.zzl = zzdswVar;
        this.zzm = versionInfoParcel;
        this.zzo = zzddkVar;
        this.zzp = zzfkoVar;
        zzv("com.google.android.gms.ads.MobileAds", false, "", 0);
    }

    static /* bridge */ /* synthetic */ void zzj(final zzdup zzdupVar, String str) {
        int i3 = 5;
        final zzfka zzfkaVarZza = zzfjz.zza(zzdupVar.zzf, 5);
        zzfkaVarZza.zzi();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str).getJSONObject("initializer_settings").getJSONObject("config");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                final String next = itKeys.next();
                final zzfka zzfkaVarZza2 = zzfjz.zza(zzdupVar.zzf, i3);
                zzfkaVarZza2.zzi();
                zzfkaVarZza2.zzd(next);
                final Object obj = new Object();
                final zzcao zzcaoVar = new zzcao();
                ListenableFuture listenableFutureZzo = zzgei.zzo(zzcaoVar, ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbU)).longValue(), TimeUnit.SECONDS, zzdupVar.zzk);
                zzdupVar.zzl.zzc(next);
                zzdupVar.zzo.zzc(next);
                final long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();
                listenableFutureZzo.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdug
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzq(obj, zzcaoVar, next, jElapsedRealtime, zzfkaVarZza2);
                    }
                }, zzdupVar.zzi);
                arrayList.add(listenableFutureZzo);
                final zzduo zzduoVar = new zzduo(zzdupVar, obj, next, jElapsedRealtime, zzfkaVarZza2, zzcaoVar);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                final ArrayList arrayList2 = new ArrayList();
                if (jSONObjectOptJSONObject != null) {
                    try {
                        JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("data");
                        int i4 = 0;
                        while (i4 < jSONArray.length()) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                            String strOptString = jSONObject2.optString("format", "");
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
                            Bundle bundle = new Bundle();
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    bundle.putString(next2, jSONObjectOptJSONObject2.optString(next2, ""));
                                    jSONArray = jSONArray;
                                }
                            }
                            JSONArray jSONArray2 = jSONArray;
                            arrayList2.add(new zzblz(strOptString, bundle));
                            i4++;
                            jSONArray = jSONArray2;
                        }
                    } catch (JSONException unused) {
                    }
                }
                zzdupVar.zzv(next, false, "", 0);
                try {
                    final zzfgm zzfgmVarZzc = zzdupVar.zzh.zzc(next, new JSONObject());
                    zzdupVar.zzj.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzduk
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zzn(next, zzduoVar, zzfgmVarZzc, arrayList2);
                        }
                    });
                } catch (zzffv e3) {
                    try {
                        String str2 = "Failed to create Adapter.";
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzmG)).booleanValue()) {
                            str2 = "Failed to create Adapter. " + e3.getMessage();
                        }
                        zzduoVar.zze(str2);
                    } catch (RemoteException e4) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e4);
                    }
                }
                i3 = 5;
            }
            zzgei.zza(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzduh
                @Override // java.util.concurrent.Callable
                public final Object call() throws Exception {
                    this.zza.zzf(zzfkaVarZza);
                    return null;
                }
            }, zzdupVar.zzi);
        } catch (JSONException e5) {
            com.google.android.gms.ads.internal.util.zze.zzb("Malformed CLD response", e5);
            zzdupVar.zzo.zza("MalformedJson");
            zzdupVar.zzl.zza("MalformedJson");
            zzdupVar.zze.zzd(e5);
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e5, "AdapterInitializer.updateAdapterStatus");
            zzfko zzfkoVar = zzdupVar.zzp;
            zzfkaVarZza.zzh(e5);
            zzfkaVarZza.zzg(false);
            zzfkoVar.zzb(zzfkaVarZza.zzm());
        }
    }

    private final synchronized ListenableFuture zzu() {
        String strZzc = com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zzc();
        if (!TextUtils.isEmpty(strZzc)) {
            return zzgei.zzh(strZzc);
        }
        final zzcao zzcaoVar = new zzcao();
        com.google.android.gms.ads.internal.zzv.zzp().zzi().zzo(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdui
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzo(zzcaoVar);
            }
        });
        return zzcaoVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzv(String str, boolean z2, String str2, int i3) {
        this.zzn.put(str, new zzblp(str, z2, i3, str2));
    }

    final /* synthetic */ Object zzf(zzfka zzfkaVar) throws Exception {
        this.zze.zzc(Boolean.TRUE);
        zzfkaVar.zzg(true);
        this.zzp.zzb(zzfkaVar.zzm());
        return null;
    }

    public final List zzg() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.zzn.keySet()) {
            zzblp zzblpVar = (zzblp) this.zzn.get(str);
            arrayList.add(new zzblp(str, zzblpVar.zzb, zzblpVar.zzc, zzblpVar.zzd));
        }
        return arrayList;
    }

    public final void zzl() {
        this.zzq = false;
    }

    final /* synthetic */ void zzm() {
        synchronized (this) {
            try {
                if (this.zzc) {
                    return;
                }
                zzv("com.google.android.gms.ads.MobileAds", false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - this.zzd));
                this.zzl.zzb("com.google.android.gms.ads.MobileAds", "timeout");
                this.zzo.zzb("com.google.android.gms.ads.MobileAds", "timeout");
                this.zze.zzd(new Exception());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ void zzn(String str, zzblt zzbltVar, zzfgm zzfgmVar, List list) {
        try {
            try {
                if (Objects.equals(str, "com.google.ads.mediation.admob.AdMobAdapter")) {
                    zzbltVar.zzf();
                    return;
                }
                Context context = (Context) this.zzg.get();
                if (context == null) {
                    context = this.zzf;
                }
                zzfgmVar.zzi(context, zzbltVar, list);
            } catch (RemoteException e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
            }
        } catch (RemoteException e4) {
            throw new zzfxm(e4);
        } catch (zzffv unused) {
            zzbltVar.zze("Failed to initialize adapter. " + str + " does not implement the initialize() method.");
        }
    }

    final /* synthetic */ void zzo(final zzcao zzcaoVar) {
        this.zzi.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzduf
            @Override // java.lang.Runnable
            public final void run() {
                String strZzc = com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zzc();
                boolean zIsEmpty = TextUtils.isEmpty(strZzc);
                zzcao zzcaoVar2 = zzcaoVar;
                if (zIsEmpty) {
                    zzcaoVar2.zzd(new Exception());
                } else {
                    zzcaoVar2.zzc(strZzc);
                }
            }
        });
    }

    final /* synthetic */ void zzp() {
        this.zzl.zze();
        this.zzo.zze();
        this.zzb = true;
    }

    final /* synthetic */ void zzq(Object obj, zzcao zzcaoVar, String str, long j3, zzfka zzfkaVar) {
        synchronized (obj) {
            try {
                if (!zzcaoVar.isDone()) {
                    zzv(str, false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - j3));
                    this.zzl.zzb(str, "timeout");
                    this.zzo.zzb(str, "timeout");
                    zzfko zzfkoVar = this.zzp;
                    zzfkaVar.zzc(AndroidInitializeBoldSDK.MSG_TIMEOUT);
                    zzfkaVar.zzg(false);
                    zzfkoVar.zzb(zzfkaVar.zzm());
                    zzcaoVar.zzc(Boolean.FALSE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzr() {
        if (!((Boolean) zzbet.zza.zze()).booleanValue()) {
            if (this.zzm.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbT)).intValue() && this.zzq) {
                if (this.zza) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.zza) {
                            return;
                        }
                        this.zzl.zzf();
                        this.zzo.zzf();
                        this.zze.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdul
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.zza.zzp();
                            }
                        }, this.zzi);
                        this.zza = true;
                        ListenableFuture listenableFutureZzu = zzu();
                        this.zzk.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdue
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.zza.zzm();
                            }
                        }, ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbV)).longValue(), TimeUnit.SECONDS);
                        zzgei.zzr(listenableFutureZzu, new zzdun(this), this.zzi);
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (this.zza) {
            return;
        }
        zzv("com.google.android.gms.ads.MobileAds", true, "", 0);
        this.zze.zzc(Boolean.FALSE);
        this.zza = true;
        this.zzb = true;
    }

    public final void zzs(final zzblw zzblwVar) {
        this.zze.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzduj
            @Override // java.lang.Runnable
            public final void run() {
                zzdup zzdupVar = this.zza;
                try {
                    zzblwVar.zzb(zzdupVar.zzg());
                } catch (RemoteException e3) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
                }
            }
        }, this.zzj);
    }

    public final boolean zzt() {
        return this.zzb;
    }
}
