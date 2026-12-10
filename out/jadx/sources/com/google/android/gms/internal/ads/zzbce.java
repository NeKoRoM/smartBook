package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public abstract class zzbce {
    private final int zza;
    private final String zzb;
    private final Object zzc;
    private final Object zzd;

    /* synthetic */ zzbce(int i3, String str, Object obj, Object obj2, zzbcd zzbcdVar) {
        this.zza = i3;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        com.google.android.gms.ads.internal.client.zzbe.zza().zzd(this);
    }

    public static zzbce zzf(int i3, String str, float f3, float f4) {
        return new zzbcb(1, str, Float.valueOf(f3), Float.valueOf(f4));
    }

    public static zzbce zzg(int i3, String str, int i4, int i5) {
        return new zzbbz(1, str, Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static zzbce zzh(int i3, String str, long j3, long j4) {
        return new zzbca(1, str, Long.valueOf(j3), Long.valueOf(j4));
    }

    public static zzbce zzi(int i3, String str) {
        zzbcc zzbccVar = new zzbcc(1, "gads:sdk_core_constants:experiment_id", null, null);
        com.google.android.gms.ads.internal.client.zzbe.zza().zzc(zzbccVar);
        return zzbccVar;
    }

    protected abstract Object zza(JSONObject jSONObject);

    public abstract Object zzb(Bundle bundle);

    protected abstract Object zzc(SharedPreferences sharedPreferences);

    public abstract void zzd(SharedPreferences.Editor editor, Object obj);

    public final int zze() {
        return this.zza;
    }

    public final Object zzj() {
        return com.google.android.gms.ads.internal.client.zzbe.zzc().zza(this);
    }

    public final Object zzk() {
        return com.google.android.gms.ads.internal.client.zzbe.zzc().zzf() ? this.zzd : this.zzc;
    }

    public final String zzl() {
        return this.zzb;
    }
}
