package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public class zzev {
    public final int zzd;

    public static String zze(int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) ((i3 >> 24) & 255));
        sb.append((char) ((i3 >> 16) & 255));
        sb.append((char) ((i3 >> 8) & 255));
        sb.append((char) (i3 & 255));
        return sb.toString();
    }

    public String toString() {
        return zze(this.zzd);
    }
}
