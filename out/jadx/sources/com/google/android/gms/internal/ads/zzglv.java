package com.google.android.gms.internal.ads;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzglv extends zzgls {
    public zzglv(byte[] bArr, int i3) throws InvalidKeyException {
        super(bArr, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgls
    final int zza() {
        return 24;
    }

    @Override // com.google.android.gms.internal.ads.zzgls
    final int[] zzb(int[] iArr, int i3) {
        int length = iArr.length;
        if (length != 6) {
            throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(length * 32)));
        }
        int[] iArr2 = new int[16];
        zzglq.zzb(iArr2, zzglq.zzd(this.zza, iArr));
        iArr2[12] = i3;
        iArr2[13] = 0;
        iArr2[14] = iArr[4];
        iArr2[15] = iArr[5];
        return iArr2;
    }
}
