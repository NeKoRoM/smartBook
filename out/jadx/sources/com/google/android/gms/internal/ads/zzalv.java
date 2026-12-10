package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
final class zzalv implements Comparable {
    public final int zza;
    public final zzalq zzb;

    public zzalv(int i3, zzalq zzalqVar) {
        this.zza = i3;
        this.zzb = zzalqVar;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Integer.compare(this.zza, ((zzalv) obj).zza);
    }
}
