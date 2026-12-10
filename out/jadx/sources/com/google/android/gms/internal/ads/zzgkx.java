package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes13.dex */
final class zzgkx extends ThreadLocal {
    zzgkx() {
    }

    protected static final Cipher zza() {
        try {
            return (Cipher) zzgwc.zza.zza("AES/GCM/NoPadding");
        } catch (GeneralSecurityException e3) {
            throw new IllegalStateException(e3);
        }
    }

    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        return zza();
    }
}
