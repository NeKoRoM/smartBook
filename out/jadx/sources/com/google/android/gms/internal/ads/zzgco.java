package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes13.dex */
public final class zzgco {
    public static char zza(long j3) {
        char c3 = (char) j3;
        zzfwq.zzh(((long) c3) == j3, "Out of range: %s", j3);
        return c3;
    }

    public static char zzb(byte b3, byte b4) {
        return (char) ((b3 << 8) | (b4 & 255));
    }
}
