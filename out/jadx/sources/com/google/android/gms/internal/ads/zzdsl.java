package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public final class zzdsl {
    final /* synthetic */ zzdsm zza;
    private final Map zzb = new ConcurrentHashMap();

    @VisibleForTesting
    zzdsl(zzdsm zzdsmVar) {
        this.zza = zzdsmVar;
    }

    static /* bridge */ /* synthetic */ zzdsl zza(zzdsl zzdslVar) {
        zzdslVar.zzb.putAll(zzdslVar.zza.zzc);
        return zzdslVar;
    }

    public final zzdsl zzb(String str, @Nullable String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.zzb.put(str, str2);
        }
        return this;
    }

    public final zzdsl zzc(zzfet zzfetVar) {
        zzb("aai", zzfetVar.zzw);
        zzb(CommonUrlParts.REQUEST_ID, zzfetVar.zzan);
        zzb("ad_format", zzfet.zza(zzfetVar.zzb));
        return this;
    }

    public final zzdsl zzd(zzfew zzfewVar) {
        zzb("gqi", zzfewVar.zzb);
        return this;
    }

    public final String zze() {
        return this.zza.zza.zzb(this.zzb);
    }

    public final void zzf() {
        this.zza.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdsj
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzh();
            }
        });
    }

    public final void zzg() {
        this.zza.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdsk
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzi();
            }
        });
    }

    final /* synthetic */ void zzh() {
        this.zza.zza.zzf(this.zzb);
    }

    final /* synthetic */ void zzi() {
        this.zza.zza.zze(this.zzb);
    }
}
