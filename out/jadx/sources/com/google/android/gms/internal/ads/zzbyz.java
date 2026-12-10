package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
final class zzbyz implements SharedPreferences.OnSharedPreferenceChangeListener {
    final /* synthetic */ zzbza zza;
    private final String zzb;

    public zzbyz(zzbza zzbzaVar, String str) {
        this.zza = zzbzaVar;
        this.zzb = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        synchronized (this.zza) {
            try {
                for (zzbyy zzbyyVar : this.zza.zzb) {
                    zzbyyVar.zza.zzb(zzbyyVar.zzb, sharedPreferences, this.zzb, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
