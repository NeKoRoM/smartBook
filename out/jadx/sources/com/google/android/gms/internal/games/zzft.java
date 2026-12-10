package com.google.android.gms.internal.games;

import com.google.android.gms.common.internal.GmsLogger;

/* JADX INFO: loaded from: classes7.dex */
public final class zzft {
    private static final GmsLogger zza = new GmsLogger("Games");

    public static void zza(String str, String str2) {
        zza.m74618e(zzf(str), str2);
    }

    public static void zzb(String str, String str2, Throwable th) {
        zza.m74619e(zzf("GamesGmsClientImpl"), "Is player signed out?", th);
    }

    public static void zzc(String str, String str2, Throwable th) {
        zza.m74621i(zzf("SnapshotContentsEntity"), "Failed to write snapshot data", th);
    }

    public static void zzd(String str, String str2) {
        zza.m74624w(zzf(str), str2);
    }

    public static void zze(String str, String str2, Throwable th) {
        zza.m74625w(zzf(str), str2, th);
    }

    private static String zzf(String str) {
        return String.format("%s[%s]", "PlayGamesServices", str);
    }
}
