package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzbe;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbce;
import com.google.android.gms.internal.ads.zzbcn;
import com.google.android.gms.internal.ads.zzbny;
import com.google.android.gms.internal.ads.zzboc;
import com.google.android.gms.internal.ads.zzbof;
import com.google.android.gms.internal.ads.zzboi;
import com.google.android.gms.internal.ads.zzbzt;
import com.google.android.gms.internal.ads.zzcaj;
import com.google.android.gms.internal.ads.zzcam;
import com.google.android.gms.internal.ads.zzdsl;
import com.google.android.gms.internal.ads.zzdsm;
import com.google.android.gms.internal.ads.zzfjz;
import com.google.android.gms.internal.ads.zzfka;
import com.google.android.gms.internal.ads.zzfko;
import com.google.android.gms.internal.ads.zzgdp;
import com.google.android.gms.internal.ads.zzgei;
import com.google.android.gms.internal.ads.zzges;
import com.google.common.util.concurrent.ListenableFuture;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@ParametersAreNonnullByDefault
public final class zzf {
    private Context zza;
    private long zzb = 0;

    static final /* synthetic */ ListenableFuture zzd(Long l2, zzdsm zzdsmVar, zzfko zzfkoVar, zzfka zzfkaVar, JSONObject jSONObject) throws Exception {
        boolean zOptBoolean = jSONObject.optBoolean("isSuccessful", false);
        if (zOptBoolean) {
            zzv.zzp().zzi().zzs(jSONObject.getString("appSettingsJson"));
            if (l2 != null) {
                zzf(zzdsmVar, "cld_s", zzv.zzC().elapsedRealtime() - l2.longValue());
            }
        }
        zzfkaVar.zzg(zOptBoolean);
        zzfkoVar.zzb(zzfkaVar.zzm());
        return zzgei.zzh(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzf(zzdsm zzdsmVar, String str, long j3) {
        if (zzdsmVar != null) {
            if (((Boolean) zzbe.zzc().zza(zzbcn.zzmp)).booleanValue()) {
                zzdsl zzdslVarZza = zzdsmVar.zza();
                zzdslVarZza.zzb("action", "lat_init");
                zzdslVarZza.zzb(str, Long.toString(j3));
                zzdslVarZza.zzf();
            }
        }
    }

    public final void zza(Context context, VersionInfoParcel versionInfoParcel, String str, @Nullable Runnable runnable, zzfko zzfkoVar, @Nullable zzdsm zzdsmVar, @Nullable Long l2) {
        zzb(context, versionInfoParcel, true, null, str, null, runnable, zzfkoVar, zzdsmVar, l2);
    }

    @VisibleForTesting
    final void zzb(Context context, VersionInfoParcel versionInfoParcel, boolean z2, @Nullable zzbzt zzbztVar, String str, @Nullable String str2, @Nullable Runnable runnable, final zzfko zzfkoVar, @Nullable final zzdsm zzdsmVar, @Nullable final Long l2) {
        PackageInfo packageInfo;
        if (zzv.zzC().elapsedRealtime() - this.zzb < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Not retrying to fetch app settings");
            return;
        }
        this.zzb = zzv.zzC().elapsedRealtime();
        if (zzbztVar != null && !TextUtils.isEmpty(zzbztVar.zzc())) {
            if (zzv.zzC().currentTimeMillis() - zzbztVar.zza() <= ((Long) zzbe.zzc().zza(zzbcn.zzei)).longValue() && zzbztVar.zzi()) {
                return;
            }
        }
        if (context == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.zza = applicationContext;
        final zzfka zzfkaVarZza = zzfjz.zza(context, 4);
        zzfkaVarZza.zzi();
        zzboi zzboiVarZza = zzv.zzg().zza(this.zza, versionInfoParcel, zzfkoVar);
        zzboc zzbocVar = zzbof.zza;
        zzbny zzbnyVarZza = zzboiVarZza.zza("google.afma.config.fetchAppSettings", zzbocVar, zzbocVar);
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("app_id", str);
            } else if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("ad_unit_id", str2);
            }
            jSONObject.put("is_init", z2);
            jSONObject.put("pn", context.getPackageName());
            zzbce zzbceVar = zzbcn.zza;
            jSONObject.put("experiment_ids", TextUtils.join(StringUtils.COMMA, zzbe.zza().zza()));
            jSONObject.put("js", versionInfoParcel.afmaVersion);
            try {
                ApplicationInfo applicationInfo = this.zza.getApplicationInfo();
                if (applicationInfo != null && (packageInfo = Wrappers.packageManager(context).getPackageInfo(applicationInfo.packageName, 0)) != null) {
                    jSONObject.put("version", packageInfo.versionCode);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                com.google.android.gms.ads.internal.util.zze.zza("Error fetching PackageInfo.");
            }
            ListenableFuture listenableFutureZzb = zzbnyVarZza.zzb(jSONObject);
            zzgdp zzgdpVar = new zzgdp(this) { // from class: com.google.android.gms.ads.internal.zzd
                @Override // com.google.android.gms.internal.ads.zzgdp
                public final ListenableFuture zza(Object obj) {
                    return zzf.zzd(l2, zzdsmVar, zzfkoVar, zzfkaVarZza, (JSONObject) obj);
                }
            };
            zzges zzgesVar = zzcaj.zzf;
            ListenableFuture listenableFutureZzn = zzgei.zzn(listenableFutureZzb, zzgdpVar, zzgesVar);
            if (runnable != null) {
                listenableFutureZzb.addListener(runnable, zzgesVar);
            }
            if (l2 != null) {
                listenableFutureZzb.addListener(new Runnable(this) { // from class: com.google.android.gms.ads.internal.zze
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzf.zzf(zzdsmVar, "cld_r", zzv.zzC().elapsedRealtime() - l2.longValue());
                    }
                }, zzgesVar);
            }
            if (((Boolean) zzbe.zzc().zza(zzbcn.zzhr)).booleanValue()) {
                zzcam.zzb(listenableFutureZzn, "ConfigLoader.maybeFetchNewAppSettings");
            } else {
                zzcam.zza(listenableFutureZzn, "ConfigLoader.maybeFetchNewAppSettings");
            }
        } catch (Exception e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Error requesting application settings", e3);
            zzfkaVarZza.zzh(e3);
            zzfkaVarZza.zzg(false);
            zzfkoVar.zzb(zzfkaVarZza.zzm());
        }
    }

    public final void zzc(Context context, VersionInfoParcel versionInfoParcel, String str, zzbzt zzbztVar, zzfko zzfkoVar) {
        zzb(context, versionInfoParcel, false, zzbztVar, zzbztVar != null ? zzbztVar.zzb() : null, str, null, zzfkoVar, null, null);
    }
}
