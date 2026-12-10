package com.google.android.gms.internal.ads;

import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgky {
    public static final /* synthetic */ int zza = 0;
    private static final ThreadLocal zzb = new zzgkx();

    public static Cipher zza() {
        return (Cipher) zzb.get();
    }
}
