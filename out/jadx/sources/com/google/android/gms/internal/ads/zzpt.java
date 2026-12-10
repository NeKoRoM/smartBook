package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzpt extends Exception {
    public final int zza;
    public final boolean zzb;
    public final zzad zzc;

    public zzpt(int i3, zzad zzadVar, boolean z2) {
        super("AudioTrack write failed: " + i3);
        this.zzb = z2;
        this.zza = i3;
        this.zzc = zzadVar;
    }
}
