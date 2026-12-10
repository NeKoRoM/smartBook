package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@ParametersAreNonnullByDefault
public final class zzbyc implements zzbyh {
    public static final /* synthetic */ int zzb = 0;
    private static final List zzc = Collections.synchronizedList(new ArrayList());

    @VisibleForTesting
    boolean zza;
    private final zzhct zzd;
    private final LinkedHashMap zze;
    private final Context zzh;
    private final zzbye zzi;
    private final List zzf = new ArrayList();
    private final List zzg = new ArrayList();
    private final Object zzj = new Object();
    private HashSet zzk = new HashSet();
    private boolean zzl = false;
    private boolean zzm = false;

    public zzbyc(Context context, VersionInfoParcel versionInfoParcel, zzbye zzbyeVar, @Nullable String str, zzbyd zzbydVar) {
        Preconditions.checkNotNull(zzbyeVar, "SafeBrowsing config is not present.");
        this.zzh = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zze = new LinkedHashMap();
        this.zzi = zzbyeVar;
        Iterator it = zzbyeVar.zze.iterator();
        while (it.hasNext()) {
            this.zzk.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.zzk.remove("cookie".toLowerCase(Locale.ENGLISH));
        zzhct zzhctVarZzc = zzhes.zzc();
        zzhctVarZzc.zzn(9);
        zzhctVarZzc.zzj(str);
        zzhctVarZzc.zzh(str);
        zzhcu zzhcuVarZzc = zzhcv.zzc();
        String str2 = this.zzi.zza;
        if (str2 != null) {
            zzhcuVarZzc.zza(str2);
        }
        zzhctVarZzc.zzg((zzhcv) zzhcuVarZzc.zzbr());
        zzhej zzhejVarZzc = zzhek.zzc();
        zzhejVarZzc.zzc(Wrappers.packageManager(this.zzh).isCallerInstantApp());
        String str3 = versionInfoParcel.afmaVersion;
        if (str3 != null) {
            zzhejVarZzc.zza(str3);
        }
        long apkVersion = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzh);
        if (apkVersion > 0) {
            zzhejVarZzc.zzb(apkVersion);
        }
        zzhctVarZzc.zzf((zzhek) zzhejVarZzc.zzbr());
        this.zzd = zzhctVarZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbyh
    public final zzbye zza() {
        return this.zzi;
    }

    final /* synthetic */ ListenableFuture zzb(Map map) throws Exception {
        zzheh zzhehVar;
        ListenableFuture listenableFutureZzm;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                    if (jSONArrayOptJSONArray != null) {
                        synchronized (this.zzj) {
                            try {
                                int length = jSONArrayOptJSONArray.length();
                                synchronized (this.zzj) {
                                    try {
                                        zzhehVar = (zzheh) this.zze.get(str);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (zzhehVar == null) {
                                    zzbyg.zza("Cannot find the corresponding resource object for " + str);
                                } else {
                                    for (int i3 = 0; i3 < length; i3++) {
                                        zzhehVar.zza(jSONArrayOptJSONArray.getJSONObject(i3).getString("threat_type"));
                                    }
                                    this.zza = (length > 0) | this.zza;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
            } catch (JSONException e3) {
                if (((Boolean) zzbev.zza.zze()).booleanValue()) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzf("Failed to get SafeBrowsing metadata", e3);
                }
                return zzgei.zzg(new Exception("Safebrowsing report transmission failed."));
            }
        }
        if (this.zza) {
            synchronized (this.zzj) {
                this.zzd.zzn(10);
            }
        }
        boolean z2 = this.zza;
        if (!(z2 && this.zzi.zzg) && (!(this.zzm && this.zzi.zzf) && (z2 || !this.zzi.zzd))) {
            return zzgei.zzh(null);
        }
        synchronized (this.zzj) {
            try {
                Iterator it = this.zze.values().iterator();
                while (it.hasNext()) {
                    this.zzd.zzc((zzhei) ((zzheh) it.next()).zzbr());
                }
                this.zzd.zza(this.zzf);
                this.zzd.zzb(this.zzg);
                if (zzbyg.zzb()) {
                    StringBuilder sb = new StringBuilder("Sending SB report\n  url: " + this.zzd.zzl() + "\n  clickUrl: " + this.zzd.zzk() + "\n  resources: \n");
                    for (zzhei zzheiVar : this.zzd.zzm()) {
                        sb.append("    [");
                        sb.append(zzheiVar.zzc());
                        sb.append("] ");
                        sb.append(zzheiVar.zzg());
                    }
                    zzbyg.zza(sb.toString());
                }
                ListenableFuture listenableFutureZzb = new com.google.android.gms.ads.internal.util.zzbn(this.zzh).zzb(1, this.zzi.zzb, null, ((zzhes) this.zzd.zzbr()).zzaV());
                if (zzbyg.zzb()) {
                    listenableFutureZzb.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbxz
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzbyg.zza("Pinged SB successfully.");
                        }
                    }, zzcaj.zza);
                }
                listenableFutureZzm = zzgei.zzm(listenableFutureZzb, new zzfwh() { // from class: com.google.android.gms.internal.ads.zzbya
                    @Override // com.google.android.gms.internal.ads.zzfwh
                    public final Object apply(Object obj) {
                        int i4 = zzbyc.zzb;
                        return null;
                    }
                }, zzcaj.zzf);
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return listenableFutureZzm;
    }

    @Override // com.google.android.gms.internal.ads.zzbyh
    public final void zzd(String str, Map map, int i3) {
        synchronized (this.zzj) {
            if (i3 == 3) {
                try {
                    this.zzm = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.zze.containsKey(str)) {
                if (i3 == 3) {
                    ((zzheh) this.zze.get(str)).zze(4);
                }
                return;
            }
            zzheh zzhehVarZzd = zzhei.zzd();
            int iZza = zzheg.zza(i3);
            if (iZza != 0) {
                zzhehVarZzd.zze(iZza);
            }
            zzhehVarZzd.zzb(this.zze.size());
            zzhehVarZzd.zzd(str);
            zzhdg zzhdgVarZzc = zzhdj.zzc();
            if (!this.zzk.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = entry.getKey() != null ? (String) entry.getKey() : "";
                    String str3 = entry.getValue() != null ? (String) entry.getValue() : "";
                    if (this.zzk.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        zzhde zzhdeVarZzc = zzhdf.zzc();
                        zzhdeVarZzc.zza(zzgxp.zzw(str2));
                        zzhdeVarZzc.zzb(zzgxp.zzw(str3));
                        zzhdgVarZzc.zza((zzhdf) zzhdeVarZzc.zzbr());
                    }
                }
            }
            zzhehVarZzd.zzc((zzhdj) zzhdgVarZzc.zzbr());
            this.zze.put(str, zzhehVarZzd);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyh
    public final void zze() {
        synchronized (this.zzj) {
            this.zze.keySet();
            ListenableFuture listenableFutureZzh = zzgei.zzh(Collections.emptyMap());
            zzgdp zzgdpVar = new zzgdp() { // from class: com.google.android.gms.internal.ads.zzbxx
                @Override // com.google.android.gms.internal.ads.zzgdp
                public final ListenableFuture zza(Object obj) {
                    return this.zza.zzb((Map) obj);
                }
            };
            zzges zzgesVar = zzcaj.zzf;
            ListenableFuture listenableFutureZzn = zzgei.zzn(listenableFutureZzh, zzgdpVar, zzgesVar);
            ListenableFuture listenableFutureZzo = zzgei.zzo(listenableFutureZzn, 10L, TimeUnit.SECONDS, zzcaj.zzd);
            zzgei.zzr(listenableFutureZzn, new zzbyb(this, listenableFutureZzo), zzgesVar);
            zzc.add(listenableFutureZzo);
        }
    }

    final /* synthetic */ void zzf(Bitmap bitmap) {
        zzgxn zzgxnVarZzt = zzgxp.zzt();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, zzgxnVarZzt);
        synchronized (this.zzj) {
            zzhct zzhctVar = this.zzd;
            zzheb zzhebVarZzc = zzhed.zzc();
            zzhebVarZzc.zza(zzgxnVarZzt.zzb());
            zzhebVarZzc.zzb("image/png");
            zzhebVarZzc.zzc(2);
            zzhctVar.zzi((zzhed) zzhebVarZzc.zzbr());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyh
    public final void zzg(View view) {
        Bitmap bitmapCreateBitmap;
        if (this.zzi.zzc && !this.zzl) {
            com.google.android.gms.ads.internal.zzv.zzq();
            final Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e3) {
                        e = e3;
                        com.google.android.gms.ads.internal.util.client.zzm.zzh("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e4) {
                    e = e4;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            com.google.android.gms.ads.internal.util.client.zzm.zzj("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e5) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzh("Fail to capture the webview", e5);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                zzbyg.zza("Failed to capture the webview bitmap.");
                return;
            }
            this.zzl = true;
            Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzbxy
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzf(bitmap);
                }
            };
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                runnable.run();
            } else {
                zzcaj.zza.execute(runnable);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyh
    public final void zzh(String str) {
        synchronized (this.zzj) {
            try {
                if (str == null) {
                    this.zzd.zzd();
                } else {
                    this.zzd.zze(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyh
    public final boolean zzi() {
        return PlatformVersion.isAtLeastKitKat() && this.zzi.zzc && !this.zzl;
    }
}
