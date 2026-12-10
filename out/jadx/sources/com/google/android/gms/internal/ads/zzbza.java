package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
final class zzbza {

    @GuardedBy
    private final Map zza = new HashMap();

    @GuardedBy
    private final List zzb = new ArrayList();
    private final Context zzc;
    private final zzbym zzd;

    zzbza(Context context, zzbym zzbymVar) {
        this.zzc = context;
        this.zzd = zzbymVar;
    }

    final /* synthetic */ void zzb(Map map, SharedPreferences sharedPreferences, String str, String str2) {
        if (map.containsKey(str) && ((Set) map.get(str)).contains(str2)) {
            this.zzd.zzd();
        }
    }

    final synchronized void zzc(String str) {
        try {
            if (this.zza.containsKey(str)) {
                return;
            }
            SharedPreferences defaultSharedPreferences = Objects.equals(str, "__default__") ? PreferenceManager.getDefaultSharedPreferences(this.zzc) : this.zzc.getSharedPreferences(str, 0);
            zzbyz zzbyzVar = new zzbyz(this, str);
            this.zza.put(str, zzbyzVar);
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(zzbyzVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void zzd(zzbyy zzbyyVar) {
        this.zzb.add(zzbyyVar);
    }
}
