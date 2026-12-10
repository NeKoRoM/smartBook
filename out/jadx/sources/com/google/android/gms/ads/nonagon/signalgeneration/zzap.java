package com.google.android.gms.ads.nonagon.signalgeneration;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzbu;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzavc;
import com.google.android.gms.internal.ads.zzavd;
import com.google.android.gms.internal.ads.zzbce;
import com.google.android.gms.internal.ads.zzbcn;
import com.google.android.gms.internal.ads.zzbds;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbes;
import com.google.android.gms.internal.ads.zzbtv;
import com.google.android.gms.internal.ads.zzbue;
import com.google.android.gms.internal.ads.zzbze;
import com.google.android.gms.internal.ads.zzbzg;
import com.google.android.gms.internal.ads.zzbzl;
import com.google.android.gms.internal.ads.zzcaj;
import com.google.android.gms.internal.ads.zzchk;
import com.google.android.gms.internal.ads.zzcvu;
import com.google.android.gms.internal.ads.zzdcd;
import com.google.android.gms.internal.ads.zzdoc;
import com.google.android.gms.internal.ads.zzdrv;
import com.google.android.gms.internal.ads.zzdsr;
import com.google.android.gms.internal.ads.zzffm;
import com.google.android.gms.internal.ads.zzffs;
import com.google.android.gms.internal.ads.zzfgn;
import com.google.android.gms.internal.ads.zzfjz;
import com.google.android.gms.internal.ads.zzfka;
import com.google.android.gms.internal.ads.zzfkl;
import com.google.android.gms.internal.ads.zzfko;
import com.google.android.gms.internal.ads.zzflr;
import com.google.android.gms.internal.ads.zzfwh;
import com.google.android.gms.internal.ads.zzfxf;
import com.google.android.gms.internal.ads.zzgdo;
import com.google.android.gms.internal.ads.zzgdp;
import com.google.android.gms.internal.ads.zzgdz;
import com.google.android.gms.internal.ads.zzgei;
import com.google.android.gms.internal.ads.zzges;
import com.google.common.util.concurrent.ListenableFuture;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class zzap extends zzbzg {
    protected static final List zza = new ArrayList(Arrays.asList("/aclk", "/pcs/click", "/dbm/clk"));
    protected static final List zzb = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com"));
    protected static final List zzc = new ArrayList(Arrays.asList("/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"));
    protected static final List zzd = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"));
    public static final /* synthetic */ int zze = 0;
    private final List zzB;
    private final List zzC;
    private final List zzD;
    private final List zzE;
    private final zzbds zzI;
    private final zzj zzJ;
    private final zza zzK;
    private final zzchk zzf;
    private Context zzg;
    private final zzavc zzh;
    private final zzffs zzi;
    private final zzfgn zzj;
    private final zzges zzk;
    private final ScheduledExecutorService zzl;

    @Nullable
    private zzbue zzm;
    private final zzdsr zzp;
    private final zzflr zzq;
    private final VersionInfoParcel zzy;
    private String zzz;
    private Point zzn = new Point();
    private Point zzo = new Point();
    private final AtomicInteger zzx = new AtomicInteger(0);
    private final AtomicBoolean zzF = new AtomicBoolean(false);
    private final AtomicBoolean zzG = new AtomicBoolean(false);
    private final AtomicInteger zzH = new AtomicInteger(0);
    private final boolean zzr = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgV)).booleanValue();
    private final boolean zzs = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgU)).booleanValue();
    private final boolean zzt = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgX)).booleanValue();
    private final boolean zzu = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgZ)).booleanValue();
    private final String zzv = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgY);
    private final String zzw = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzha);
    private final String zzA = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhb);

    public zzap(zzchk zzchkVar, Context context, zzavc zzavcVar, zzfgn zzfgnVar, zzges zzgesVar, ScheduledExecutorService scheduledExecutorService, zzdsr zzdsrVar, zzflr zzflrVar, VersionInfoParcel versionInfoParcel, zzbds zzbdsVar, zzffs zzffsVar, zzj zzjVar, zza zzaVar) {
        List listZzaa;
        this.zzf = zzchkVar;
        this.zzg = context;
        this.zzh = zzavcVar;
        this.zzi = zzffsVar;
        this.zzj = zzfgnVar;
        this.zzk = zzgesVar;
        this.zzl = scheduledExecutorService;
        this.zzp = zzdsrVar;
        this.zzq = zzflrVar;
        this.zzy = versionInfoParcel;
        this.zzI = zzbdsVar;
        this.zzJ = zzjVar;
        this.zzK = zzaVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhc)).booleanValue()) {
            this.zzB = zzaa((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhd));
            this.zzC = zzaa((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhe));
            this.zzD = zzaa((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhf));
            listZzaa = zzaa((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhg));
        } else {
            this.zzB = zza;
            this.zzC = zzb;
            this.zzD = zzc;
            listZzaa = zzd;
        }
        this.zzE = listZzaa;
    }

    static /* bridge */ /* synthetic */ void zzH(zzap zzapVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (zzapVar.zzO((Uri) it.next())) {
                zzapVar.zzx.getAndIncrement();
                return;
            }
        }
    }

    static final /* synthetic */ Uri zzQ(Uri uri, String str) {
        return !TextUtils.isEmpty(str) ? zzZ(uri, "nas", str) : uri;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    private final zzx zzR(Context context, String str, String str2, com.google.android.gms.ads.internal.client.zzs zzsVar, com.google.android.gms.ads.internal.client.zzm zzmVar, Bundle bundle) {
        byte b3;
        zzffm zzffmVar = new zzffm();
        if ("REWARDED".equals(str2)) {
            zzffmVar.zzp().zza(2);
        } else if ("REWARDED_INTERSTITIAL".equals(str2)) {
            zzffmVar.zzp().zza(3);
        }
        zzw zzwVarZzp = this.zzf.zzp();
        zzcvu zzcvuVar = new zzcvu();
        zzcvuVar.zze(context);
        if (str == null) {
            str = "adUnitId";
        }
        zzffmVar.zzt(str);
        if (zzmVar == null) {
            zzmVar = new com.google.android.gms.ads.internal.client.zzn().zza();
        }
        zzffmVar.zzH(zzmVar);
        if (zzsVar == null) {
            switch (str2) {
                case "NATIVE":
                    b3 = 3;
                    break;
                case "APP_OPEN_AD":
                    b3 = 4;
                    break;
                case "REWARDED":
                    b3 = 1;
                    break;
                case "REWARDED_INTERSTITIAL":
                    b3 = 2;
                    break;
                case "BANNER":
                    b3 = 0;
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                zzsVar = new com.google.android.gms.ads.internal.client.zzs(context, AdSize.BANNER);
            } else if (b3 == 1 || b3 == 2) {
                zzsVar = com.google.android.gms.ads.internal.client.zzs.zzd();
            } else if (b3 != 3) {
                zzsVar = b3 != 4 ? new com.google.android.gms.ads.internal.client.zzs() : com.google.android.gms.ads.internal.client.zzs.zzb();
            } else {
                zzsVar = com.google.android.gms.ads.internal.client.zzs.zzc();
            }
        }
        zzffmVar.zzs(zzsVar);
        zzffmVar.zzz(true);
        zzffmVar.zzA(bundle);
        zzcvuVar.zzi(zzffmVar.zzJ());
        zzwVarZzp.zza(zzcvuVar.zzj());
        zzas zzasVar = new zzas();
        zzasVar.zza(str2);
        zzwVarZzp.zzb(new zzau(zzasVar, null));
        new zzdcd();
        return zzwVarZzp.zzc();
    }

    private final ListenableFuture zzS(final String str) {
        final zzdoc[] zzdocVarArr = new zzdoc[1];
        ListenableFuture listenableFutureZzn = zzgei.zzn(this.zzj.zza(), new zzgdp() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaa
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzv(zzdocVarArr, str, (zzdoc) obj);
            }
        }, this.zzk);
        listenableFutureZzn.addListener(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzab
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzJ(zzdocVarArr);
            }
        }, this.zzk);
        return (zzgdz) zzgei.zze((zzgdz) zzgei.zzm((zzgdz) zzgei.zzo(zzgdz.zzu(listenableFutureZzn), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhn)).intValue(), TimeUnit.MILLISECONDS, this.zzl), new zzfwh() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzah
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                int i3 = zzap.zze;
                return ((JSONObject) obj).optString("nas");
            }
        }, this.zzk), Exception.class, new zzfwh() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzai
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                int i3 = zzap.zze;
                com.google.android.gms.ads.internal.util.client.zzm.zzh("", (Exception) obj);
                return null;
            }
        }, this.zzk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzT() {
        if (((Boolean) zzbes.zzb.zze()).booleanValue()) {
            this.zzJ.zzb();
        } else {
            zzgei.zzr(((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkK)).booleanValue() ? zzgei.zzk(new zzgdo() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzy
                @Override // com.google.android.gms.internal.ads.zzgdo
                public final ListenableFuture zza() {
                    return this.zza.zzu();
                }
            }, zzcaj.zza) : zzR(this.zzg, null, AdFormat.BANNER.name(), null, null, new Bundle()).zzb(), new zzao(this), this.zzf.zzC());
        }
    }

    private final void zzU() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjg)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjj)).booleanValue()) {
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjn)).booleanValue() && this.zzF.getAndSet(true)) {
                return;
            }
            zzT();
        }
    }

    private final void zzV(List list, final IObjectWrapper iObjectWrapper, zzbtv zzbtvVar, boolean z2) {
        ListenableFuture listenableFutureZzb;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhm)).booleanValue()) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("The updating URL feature is not enabled.");
            try {
                zzbtvVar.zze("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
                return;
            }
        }
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (zzO((Uri) it.next())) {
                i3++;
            }
        }
        if (i3 > 1) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Multiple google urls found: ".concat(String.valueOf(list)));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final Uri uri = (Uri) it2.next();
            if (zzO(uri)) {
                listenableFutureZzb = this.zzk.zzb(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzac
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.zza.zzn(uri, iObjectWrapper);
                    }
                });
                if (zzY()) {
                    listenableFutureZzb = zzgei.zzn(listenableFutureZzb, new zzgdp() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzad
                        @Override // com.google.android.gms.internal.ads.zzgdp
                        public final ListenableFuture zza(Object obj) {
                            zzap zzapVar = this.zza;
                            return zzgei.zzm(zzapVar.zzS("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new zzfwh(zzapVar, (Uri) obj) { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzae
                                public final /* synthetic */ Uri zza;

                                {
                                    this.zza = uri;
                                }

                                @Override // com.google.android.gms.internal.ads.zzfwh
                                public final Object apply(Object obj2) {
                                    return zzap.zzQ(this.zza, (String) obj2);
                                }
                            }, zzapVar.zzk);
                        }
                    }, this.zzk);
                } else {
                    com.google.android.gms.ads.internal.util.client.zzm.zzi("Asset view map is empty.");
                }
            } else {
                com.google.android.gms.ads.internal.util.client.zzm.zzj("Not a Google URL: ".concat(String.valueOf(uri)));
                listenableFutureZzb = zzgei.zzh(uri);
            }
            arrayList.add(listenableFutureZzb);
        }
        zzgei.zzr(zzgei.zzd(arrayList), new zzan(this, zzbtvVar, z2), this.zzf.zzC());
    }

    private final void zzW(final List list, final IObjectWrapper iObjectWrapper, zzbtv zzbtvVar, boolean z2) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhm)).booleanValue()) {
            try {
                zzbtvVar.zze("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
                return;
            }
        }
        ListenableFuture listenableFutureZzb = this.zzk.zzb(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzC(list, iObjectWrapper);
            }
        });
        if (zzY()) {
            listenableFutureZzb = zzgei.zzn(listenableFutureZzb, new zzgdp() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzak
                @Override // com.google.android.gms.internal.ads.zzgdp
                public final ListenableFuture zza(Object obj) {
                    return this.zza.zzw((ArrayList) obj);
                }
            }, this.zzk);
        } else {
            com.google.android.gms.ads.internal.util.client.zzm.zzi("Asset view map is empty.");
        }
        zzgei.zzr(listenableFutureZzb, new zzam(this, zzbtvVar, z2), this.zzf.zzC());
    }

    private static boolean zzX(@NonNull Uri uri, List list, List list2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null && path != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.contains((String) it.next())) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (host.endsWith((String) it2.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private final boolean zzY() {
        Map map;
        zzbue zzbueVar = this.zzm;
        return (zzbueVar == null || (map = zzbueVar.zzb) == null || map.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri zzZ(Uri uri, String str, String str2) {
        String string = uri.toString();
        int iIndexOf = string.indexOf("&adurl=");
        if (iIndexOf == -1) {
            iIndexOf = string.indexOf("?adurl=");
        }
        if (iIndexOf == -1) {
            return uri.buildUpon().appendQueryParameter(str, str2).build();
        }
        int i3 = iIndexOf + 1;
        return Uri.parse(string.substring(0, i3) + str + C14170v8.i.f104242b + str2 + C14170v8.i.f104244c + string.substring(i3));
    }

    private static final List zzaa(String str) {
        String[] strArrSplit = TextUtils.split(str, StringUtils.COMMA);
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (!zzfxf.zzd(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    static /* bridge */ /* synthetic */ zzfkl zzr(ListenableFuture listenableFuture, zzbzl zzbzlVar) {
        if (!zzfko.zza() || !((Boolean) zzbeg.zze.zze()).booleanValue()) {
            return null;
        }
        try {
            zzfkl zzfklVarZza = ((zzx) zzgei.zzp(listenableFuture)).zza();
            zzfklVarZza.zzd(new ArrayList(Collections.singletonList(zzbzlVar.zzb)));
            com.google.android.gms.ads.internal.client.zzm zzmVar = zzbzlVar.zzd;
            zzfklVarZza.zzb(zzmVar == null ? "" : zzmVar.zzp);
            zzfklVarZza.zzf(zzbzlVar.zzd.zzm);
            return zzfklVarZza;
        } catch (ExecutionException e3) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "SignalGeneratorImpl.getConfiguredCriticalUserJourney");
            return null;
        }
    }

    final /* synthetic */ ArrayList zzB(List list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (!zzP(uri) || TextUtils.isEmpty(str)) {
                arrayList.add(uri);
            } else {
                arrayList.add(zzZ(uri, "nas", str));
            }
        }
        return arrayList;
    }

    final /* synthetic */ ArrayList zzC(List list, IObjectWrapper iObjectWrapper) throws Exception {
        String strZzh = this.zzh.zzc() != null ? this.zzh.zzc().zzh(this.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), null) : "";
        if (TextUtils.isEmpty(strZzh)) {
            throw new Exception("Failed to get view signals.");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (zzP(uri)) {
                arrayList.add(zzZ(uri, "ms", strZzh));
            } else {
                com.google.android.gms.ads.internal.util.client.zzm.zzj("Not a Google URL: ".concat(String.valueOf(uri)));
                arrayList.add(uri);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Exception("Empty impression URLs result.");
        }
        return arrayList;
    }

    final /* synthetic */ void zzJ(zzdoc[] zzdocVarArr) {
        zzdoc zzdocVar = zzdocVarArr[0];
        if (zzdocVar != null) {
            this.zzj.zzb(zzgei.zzh(zzdocVar));
        }
    }

    @VisibleForTesting
    final boolean zzO(@NonNull Uri uri) {
        return zzX(uri, this.zzB, this.zzC);
    }

    @VisibleForTesting
    final boolean zzP(@NonNull Uri uri) {
        return zzX(uri, this.zzD, this.zzE);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final IObjectWrapper zze(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, String str, IObjectWrapper iObjectWrapper3) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjt)).booleanValue()) {
            return ObjectWrapper.wrap(null);
        }
        this.zzI.zzg((Context) ObjectWrapper.unwrap(iObjectWrapper), (CustomTabsClient) ObjectWrapper.unwrap(iObjectWrapper2), str, (CustomTabsCallback) ObjectWrapper.unwrap(iObjectWrapper3));
        if (((Boolean) zzbes.zzb.zze()).booleanValue()) {
            this.zzJ.zzb();
        }
        if (((Boolean) zzbes.zza.zze()).booleanValue()) {
            this.zzK.zzb();
        }
        return ObjectWrapper.wrap(this.zzI.zzb());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x009e  */
    /* JADX WARN: Code duplicated, block: B:15:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:17:0x00c7  */
    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzf(IObjectWrapper iObjectWrapper, final zzbzl zzbzlVar, zzbze zzbzeVar) {
        ListenableFuture listenableFutureZzh;
        ListenableFuture listenableFutureZzb;
        ListenableFuture listenableFutureZzg;
        ListenableFuture listenableFuture;
        final Bundle bundle = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzci)).booleanValue()) {
            bundle.putLong(zzdrv.PUBLIC_API_CALL.zza(), zzbzlVar.zzd.zzz);
            bundle.putLong(zzdrv.DYNAMITE_ENTER.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        this.zzg = context;
        zzfka zzfkaVarZza = zzfjz.zza(context, 22);
        zzfkaVarZza.zzi();
        if ("UNKNOWN".equals(zzbzlVar.zzb)) {
            List arrayList = new ArrayList();
            zzbce zzbceVar = zzbcn.zzhl;
            if (!((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).isEmpty()) {
                arrayList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).split(StringUtils.COMMA));
            }
            if (arrayList.contains(zzv.zzc(zzbzlVar.zzd))) {
                ListenableFuture listenableFutureZzg2 = zzgei.zzg(new IllegalArgumentException("Unknown format is no longer supported."));
                listenableFuture = listenableFutureZzg2;
                listenableFutureZzg = zzgei.zzg(new IllegalArgumentException("Unknown format is no longer supported."));
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkK)).booleanValue()) {
                    zzges zzgesVar = zzcaj.zza;
                    listenableFutureZzh = zzgesVar.zzb(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaf
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return this.zza.zzq(zzbzlVar, bundle);
                        }
                    });
                    listenableFutureZzb = zzgei.zzn(listenableFutureZzh, new zzgdp() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzag
                        @Override // com.google.android.gms.internal.ads.zzgdp
                        public final ListenableFuture zza(Object obj) {
                            return ((zzx) obj).zzb();
                        }
                    }, zzgesVar);
                } else {
                    zzx zzxVarZzR = zzR(this.zzg, zzbzlVar.zza, zzbzlVar.zzb, zzbzlVar.zzc, zzbzlVar.zzd, bundle);
                    listenableFutureZzh = zzgei.zzh(zzxVarZzR);
                    listenableFutureZzb = zzxVarZzR.zzb();
                }
                listenableFutureZzg = listenableFutureZzb;
                listenableFuture = listenableFutureZzh;
            }
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkK)).booleanValue()) {
                zzges zzgesVar2 = zzcaj.zza;
                listenableFutureZzh = zzgesVar2.zzb(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaf
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.zza.zzq(zzbzlVar, bundle);
                    }
                });
                listenableFutureZzb = zzgei.zzn(listenableFutureZzh, new zzgdp() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzag
                    @Override // com.google.android.gms.internal.ads.zzgdp
                    public final ListenableFuture zza(Object obj) {
                        return ((zzx) obj).zzb();
                    }
                }, zzgesVar2);
            } else {
                zzx zzxVarZzR2 = zzR(this.zzg, zzbzlVar.zza, zzbzlVar.zzb, zzbzlVar.zzc, zzbzlVar.zzd, bundle);
                listenableFutureZzh = zzgei.zzh(zzxVarZzR2);
                listenableFutureZzb = zzxVarZzR2.zzb();
            }
            listenableFutureZzg = listenableFutureZzb;
            listenableFuture = listenableFutureZzh;
        }
        zzgei.zzr(listenableFutureZzg, new zzal(this, listenableFuture, zzbzlVar, zzbzeVar, zzfkaVarZza), this.zzf.zzC());
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzg(zzbue zzbueVar) {
        this.zzm = zzbueVar;
        this.zzj.zzc(1);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzh(List list, IObjectWrapper iObjectWrapper, zzbtv zzbtvVar) {
        zzV(list, iObjectWrapper, zzbtvVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzi(List list, IObjectWrapper iObjectWrapper, zzbtv zzbtvVar) {
        zzW(list, iObjectWrapper, zzbtvVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    @SuppressLint({"AddJavascriptInterface"})
    public final void zzj(IObjectWrapper iObjectWrapper) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjf)).booleanValue()) {
            zzbce zzbceVar = zzbcn.zzhk;
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
                zzU();
            }
            WebView webView = (WebView) ObjectWrapper.unwrap(iObjectWrapper);
            if (webView == null) {
                com.google.android.gms.ads.internal.util.client.zzm.zzg("The webView cannot be null.");
                return;
            }
            final zze zzeVar = new zze(webView, this.zzK, zzcaj.zze);
            webView.addJavascriptInterface(new TaggingLibraryJsInterface(webView, this.zzh, this.zzp, this.zzq, this.zzi, this.zzJ, this.zzK, zzeVar), "gmaSdk");
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjp)).booleanValue()) {
                com.google.android.gms.ads.internal.zzv.zzp().zzs();
            }
            if (((Boolean) zzbes.zza.zze()).booleanValue()) {
                this.zzK.zzb();
                zzcaj.zzd.scheduleWithFixedDelay(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzd
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzeVar.zzb();
                    }
                }, 0L, ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjq)).intValue(), TimeUnit.MILLISECONDS);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
                zzU();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzk(IObjectWrapper iObjectWrapper) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhm)).booleanValue()) {
            MotionEvent motionEvent = (MotionEvent) ObjectWrapper.unwrap(iObjectWrapper);
            zzbue zzbueVar = this.zzm;
            this.zzn = zzbu.zza(motionEvent, zzbueVar == null ? null : zzbueVar.zza);
            if (motionEvent.getAction() == 0) {
                this.zzo = this.zzn;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            Point point = this.zzn;
            motionEventObtain.setLocation(point.x, point.y);
            this.zzh.zzd(motionEventObtain);
            motionEventObtain.recycle();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzl(List list, IObjectWrapper iObjectWrapper, zzbtv zzbtvVar) {
        zzV(list, iObjectWrapper, zzbtvVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzm(List list, IObjectWrapper iObjectWrapper, zzbtv zzbtvVar) {
        zzW(list, iObjectWrapper, zzbtvVar, false);
    }

    final /* synthetic */ Uri zzn(Uri uri, IObjectWrapper iObjectWrapper) throws Exception {
        zzffs zzffsVar;
        try {
            uri = (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlI)).booleanValue() || (zzffsVar = this.zzi) == null) ? this.zzh.zza(uri, this.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), null) : zzffsVar.zza(uri, this.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), null);
        } catch (zzavd e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzk("", e3);
        }
        if (uri.getQueryParameter("ms") != null) {
            return uri;
        }
        throw new Exception("Failed to append spam signals to click url.");
    }

    final /* synthetic */ zzx zzq(zzbzl zzbzlVar, Bundle bundle) throws Exception {
        return zzR(this.zzg, zzbzlVar.zza, zzbzlVar.zzb, zzbzlVar.zzc, zzbzlVar.zzd, bundle);
    }

    final /* synthetic */ ListenableFuture zzu() throws Exception {
        return zzR(this.zzg, null, AdFormat.BANNER.name(), null, null, new Bundle()).zzb();
    }

    final /* synthetic */ ListenableFuture zzv(zzdoc[] zzdocVarArr, String str, zzdoc zzdocVar) throws Exception {
        zzdocVarArr[0] = zzdocVar;
        Context context = this.zzg;
        zzbue zzbueVar = this.zzm;
        Map map = zzbueVar.zzb;
        JSONObject jSONObjectZzd = zzbu.zzd(context, map, map, zzbueVar.zza, null);
        JSONObject jSONObjectZzg = zzbu.zzg(this.zzg, this.zzm.zza);
        JSONObject jSONObjectZzf = zzbu.zzf(this.zzm.zza);
        JSONObject jSONObjectZze = zzbu.zze(this.zzg, this.zzm.zza);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("asset_view_signal", jSONObjectZzd);
        jSONObject.put("ad_view_signal", jSONObjectZzg);
        jSONObject.put("scroll_view_signal", jSONObjectZzf);
        jSONObject.put("lock_screen_signal", jSONObjectZze);
        if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str)) {
            jSONObject.put("click_signal", zzbu.zzc(null, this.zzg, this.zzo, this.zzn));
        }
        return zzdocVar.zzg(str, jSONObject);
    }

    final /* synthetic */ ListenableFuture zzw(final ArrayList arrayList) throws Exception {
        return zzgei.zzm(zzS("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new zzfwh() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzz
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                return this.zza.zzB(arrayList, (String) obj);
            }
        }, this.zzk);
    }
}
