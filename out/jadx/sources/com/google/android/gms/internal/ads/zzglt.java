package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzglt extends zzglu {
    public zzglt(byte[] bArr) throws GeneralSecurityException {
        super(bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzglu
    final zzgls zza(byte[] bArr, int i3) throws InvalidKeyException {
        return new zzglr(bArr, i3);
    }
}
