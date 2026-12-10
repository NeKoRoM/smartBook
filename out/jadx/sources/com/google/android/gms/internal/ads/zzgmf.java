package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes13.dex */
final class zzgmf extends ThreadLocal {
    zzgmf() {
    }

    protected static final Cipher zza() {
        try {
            Cipher cipher = (Cipher) zzgwc.zza.zza("AES/GCM-SIV/NoPadding");
            if (zzgmg.zzd(cipher)) {
                return cipher;
            }
            return null;
        } catch (GeneralSecurityException e3) {
            throw new IllegalStateException(e3);
        }
    }

    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        return zza();
    }
}
