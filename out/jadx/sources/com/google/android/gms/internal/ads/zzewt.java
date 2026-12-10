package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.privacysandbox.ads.adservices.topics.GetTopicsResponse;
import androidx.privacysandbox.ads.adservices.topics.Topic;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class zzewt implements zzevz {
    private final com.google.android.gms.ads.internal.util.zzg zza;
    private final Context zzb;
    private final zzges zzc;
    private final ScheduledExecutorService zzd;
    private final zzeez zze;
    private final zzffo zzf;
    private final VersionInfoParcel zzg;

    zzewt(com.google.android.gms.ads.internal.util.zzg zzgVar, Context context, zzges zzgesVar, ScheduledExecutorService scheduledExecutorService, zzeez zzeezVar, zzffo zzffoVar, VersionInfoParcel versionInfoParcel) {
        this.zza = zzgVar;
        this.zzb = context;
        this.zzc = zzgesVar;
        this.zzd = scheduledExecutorService;
        this.zze = zzeezVar;
        this.zzf = zzffoVar;
        this.zzg = versionInfoParcel;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 56;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    /* JADX WARN: Code duplicated, block: B:20:0x008a  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009e, code lost:
    
        if (java.util.Arrays.asList(r0.split(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA)).contains(r5.zzb.getPackageName()) != false) goto L30;
     */
    @Override // com.google.android.gms.internal.ads.zzevz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture zzb() {
        ListenableFuture listenableFutureZzg;
        String str;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkb)).booleanValue() && this.zza.zzO()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkf)).booleanValue()) {
                if (this.zzf.zzd.zzy != RequestConfiguration.PublisherPrivacyPersonalizationState.DISABLED.getValue()) {
                    if (this.zzg.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjZ)).intValue()) {
                        if (Build.VERSION.SDK_INT >= ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzka)).intValue()) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjX)).booleanValue()) {
                                str = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjY);
                                if (!TextUtils.isEmpty(str)) {
                                }
                            }
                            try {
                                listenableFutureZzg = zzgei.zzo(this.zze.zza(false), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkd)).intValue(), TimeUnit.MILLISECONDS, this.zzd);
                            } catch (Exception e3) {
                                listenableFutureZzg = zzgei.zzg(e3);
                            }
                            return zzgei.zzo((zzgdz) zzgei.zzf((zzgdz) zzgei.zzn(zzgdz.zzu(listenableFutureZzg), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzewr
                                @Override // com.google.android.gms.internal.ads.zzgdp
                                public final ListenableFuture zza(Object obj) {
                                    GetTopicsResponse getTopicsResponse = (GetTopicsResponse) obj;
                                    if (getTopicsResponse == null) {
                                        return zzgei.zzh(new zzewv("", 1, null));
                                    }
                                    zzhch zzhchVarZzc = zzhci.zzc();
                                    for (Topic topic : getTopicsResponse.getTopics()) {
                                        zzhcf zzhcfVarZzc = zzhcg.zzc();
                                        zzhcfVarZzc.zzc(topic.getTopicCode());
                                        zzhcfVarZzc.zza(topic.getModelVersion());
                                        zzhcfVarZzc.zzb(topic.getTaxonomyVersion());
                                        zzhchVarZzc.zza((zzhcg) zzhcfVarZzc.zzbr());
                                    }
                                    return zzgei.zzh(new zzewv(Base64.encodeToString(((zzhci) zzhchVarZzc.zzbr()).zzaV(), 1), 1, null));
                                }
                            }, this.zzc), Throwable.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzews
                                @Override // com.google.android.gms.internal.ads.zzgdp
                                public final ListenableFuture zza(Object obj) {
                                    return this.zza.zzc((Throwable) obj);
                                }
                            }, this.zzc), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkd)).intValue(), TimeUnit.MILLISECONDS, this.zzd);
                        }
                    }
                }
            } else {
                if (this.zzg.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjZ)).intValue()) {
                    if (Build.VERSION.SDK_INT >= ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzka)).intValue()) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjX)).booleanValue()) {
                            str = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjY);
                            if (!TextUtils.isEmpty(str)) {
                            }
                        }
                        listenableFutureZzg = zzgei.zzo(this.zze.zza(false), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkd)).intValue(), TimeUnit.MILLISECONDS, this.zzd);
                        return zzgei.zzo((zzgdz) zzgei.zzf((zzgdz) zzgei.zzn(zzgdz.zzu(listenableFutureZzg), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzewr
                            @Override // com.google.android.gms.internal.ads.zzgdp
                            public final ListenableFuture zza(Object obj) {
                                GetTopicsResponse getTopicsResponse = (GetTopicsResponse) obj;
                                if (getTopicsResponse == null) {
                                    return zzgei.zzh(new zzewv("", 1, null));
                                }
                                zzhch zzhchVarZzc = zzhci.zzc();
                                for (Topic topic : getTopicsResponse.getTopics()) {
                                    zzhcf zzhcfVarZzc = zzhcg.zzc();
                                    zzhcfVarZzc.zzc(topic.getTopicCode());
                                    zzhcfVarZzc.zza(topic.getModelVersion());
                                    zzhcfVarZzc.zzb(topic.getTaxonomyVersion());
                                    zzhchVarZzc.zza((zzhcg) zzhcfVarZzc.zzbr());
                                }
                                return zzgei.zzh(new zzewv(Base64.encodeToString(((zzhci) zzhchVarZzc.zzbr()).zzaV(), 1), 1, null));
                            }
                        }, this.zzc), Throwable.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzews
                            @Override // com.google.android.gms.internal.ads.zzgdp
                            public final ListenableFuture zza(Object obj) {
                                return this.zza.zzc((Throwable) obj);
                            }
                        }, this.zzc), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkd)).intValue(), TimeUnit.MILLISECONDS, this.zzd);
                    }
                }
            }
        }
        return zzgei.zzh(new zzewv("", -1, null));
    }

    final /* synthetic */ ListenableFuture zzc(final Throwable th) throws Exception {
        zzewv zzewvVar;
        this.zzc.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzewq
            @Override // java.lang.Runnable
            public final void run() {
                boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkc)).booleanValue();
                Throwable th2 = th;
                if (zBooleanValue) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzx(th2, "TopicsSignalUnsampled.fetchTopicsSignal");
                } else {
                    com.google.android.gms.ads.internal.zzv.zzp().zzv(th2, "TopicsSignal.fetchTopicsSignal");
                }
            }
        });
        if (th instanceof SecurityException) {
            zzewvVar = new zzewv("", 2, null);
        } else if (th instanceof IllegalStateException) {
            zzewvVar = new zzewv("", 3, null);
        } else if (th instanceof IllegalArgumentException) {
            zzewvVar = new zzewv("", 4, null);
        } else {
            zzewvVar = th instanceof TimeoutException ? new zzewv("", 5, null) : new zzewv("", 0, null);
        }
        return zzgei.zzh(zzewvVar);
    }
}
