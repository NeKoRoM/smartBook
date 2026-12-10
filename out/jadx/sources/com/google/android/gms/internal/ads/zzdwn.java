package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public class zzdwn extends Exception {
    private final int zza;

    public zzdwn(int i3) {
        this.zza = i3;
    }

    public zzdwn(int i3, String str) {
        super(str);
        this.zza = i3;
    }

    public zzdwn(int i3, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }

    public final int zza() {
        return this.zza;
    }
}
