package com.google.android.gms.internal.games;

/* JADX INFO: loaded from: classes14.dex */
public final class zzfl {
    public static String zza(int i3) {
        if (i3 == 0) {
            return "DAILY";
        }
        if (i3 == 1) {
            return "WEEKLY";
        }
        if (i3 == 2) {
            return "ALL_TIME";
        }
        throw new IllegalArgumentException("Unknown time span " + i3);
    }
}
