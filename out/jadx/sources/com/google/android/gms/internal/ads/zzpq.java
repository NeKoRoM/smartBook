package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class zzpq extends Exception {
    public final int zza;
    public final boolean zzb;

    public zzpq(int i3, int i4, int i5, int i6, zzad zzadVar, boolean z2, @Nullable Exception exc) {
        String strValueOf = String.valueOf(zzadVar);
        StringBuilder sb = new StringBuilder();
        sb.append("AudioTrack init failed ");
        sb.append(i3);
        sb.append(" Config(");
        sb.append(i4);
        sb.append(", ");
        sb.append(i5);
        sb.append(", ");
        sb.append(i6);
        sb.append(") ");
        sb.append(strValueOf);
        sb.append(true != z2 ? "" : " (recoverable)");
        super(sb.toString(), exc);
        this.zza = i3;
        this.zzb = z2;
    }
}
