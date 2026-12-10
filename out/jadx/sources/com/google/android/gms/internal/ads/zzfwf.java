package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzfwf implements zzfwr {
    protected zzfwf() {
    }

    public static zzfwf zzc(char c3) {
        return new zzfwc(c3);
    }

    @Override // com.google.android.gms.internal.ads.zzfwr
    @Deprecated
    public final /* synthetic */ boolean zza(Object obj) {
        return zzb(((Character) obj).charValue());
    }

    public abstract boolean zzb(char c3);
}
