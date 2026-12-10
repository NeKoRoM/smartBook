package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
final class zzbck implements zzbfc {
    final /* synthetic */ SharedPreferences zza;

    zzbck(zzbcl zzbclVar, SharedPreferences sharedPreferences) {
        this.zza = sharedPreferences;
    }

    @Override // com.google.android.gms.internal.ads.zzbfc
    public final Boolean zza(String str, boolean z2) {
        try {
            return Boolean.valueOf(this.zza.getBoolean(str, z2));
        } catch (ClassCastException unused) {
            return Boolean.valueOf(this.zza.getString(str, String.valueOf(z2)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc
    public final Double zzb(String str, double d3) {
        try {
            return Double.valueOf(this.zza.getFloat(str, (float) d3));
        } catch (ClassCastException unused) {
            return Double.valueOf(this.zza.getString(str, String.valueOf(d3)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc
    public final Long zzc(String str, long j3) {
        try {
            return Long.valueOf(this.zza.getLong(str, j3));
        } catch (ClassCastException unused) {
            return Long.valueOf(this.zza.getInt(str, (int) j3));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc
    public final String zzd(String str, String str2) {
        return this.zza.getString(str, str2);
    }
}
