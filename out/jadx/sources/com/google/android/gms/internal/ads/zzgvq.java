package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes8.dex */
final class zzgvq extends ThreadLocal {
    zzgvq() {
    }

    protected static final Cipher zza() {
        try {
            return (Cipher) zzgwc.zza.zza("AES/ECB/NOPADDING");
        } catch (GeneralSecurityException e3) {
            throw new IllegalStateException(e3);
        }
    }

    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        return zza();
    }
}
