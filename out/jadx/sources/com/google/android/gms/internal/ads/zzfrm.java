package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfrm extends Exception {
    private final int zza;

    public zzfrm(int i3, String str) {
        super(str);
        this.zza = i3;
    }

    public zzfrm(int i3, Throwable th) {
        super(th);
        this.zza = i3;
    }

    public final int zza() {
        return this.zza;
    }
}
