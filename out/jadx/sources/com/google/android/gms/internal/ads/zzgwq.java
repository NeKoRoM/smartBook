package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgwq implements zzgrn {
    private final ThreadLocal zza;
    private final String zzb;
    private final Key zzc;
    private final int zzd;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public zzgwq(String str, Key key) throws GeneralSecurityException {
        byte b3;
        int i3;
        zzgwp zzgwpVar = new zzgwp(this);
        this.zza = zzgwpVar;
        if (!zzgmh.zza(2)) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.zzb = str;
        this.zzc = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str) {
            case "HMACSHA1":
                b3 = 0;
                break;
            case "HMACSHA224":
                b3 = 1;
                break;
            case "HMACSHA256":
                b3 = 2;
                break;
            case "HMACSHA384":
                b3 = 3;
                break;
            case "HMACSHA512":
                b3 = 4;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            i3 = 20;
        } else if (b3 == 1) {
            i3 = 28;
        } else if (b3 == 2) {
            i3 = 32;
        } else if (b3 == 3) {
            i3 = 48;
        } else {
            if (b3 != 4) {
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
            }
            i3 = 64;
        }
        this.zzd = i3;
        zzgwpVar.get();
    }

    @Override // com.google.android.gms.internal.ads.zzgrn
    public final byte[] zza(byte[] bArr, int i3) throws GeneralSecurityException {
        if (i3 > this.zzd) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ((Mac) this.zza.get()).update(bArr);
        return Arrays.copyOf(((Mac) this.zza.get()).doFinal(), i3);
    }
}
