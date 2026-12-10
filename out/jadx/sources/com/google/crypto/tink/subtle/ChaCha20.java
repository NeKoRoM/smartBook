package com.google.crypto.tink.subtle;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes10.dex */
class ChaCha20 extends ChaCha20Base {
    ChaCha20(byte[] bArr, int i3) throws InvalidKeyException {
        super(bArr, i3);
    }

    @Override // com.google.crypto.tink.subtle.ChaCha20Base
    int[] createInitialState(int[] iArr, int i3) {
        if (iArr.length != nonceSizeInBytes() / 4) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        ChaCha20Base.setSigmaAndKey(iArr2, this.key);
        iArr2[12] = i3;
        System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
        return iArr2;
    }

    @Override // com.google.crypto.tink.subtle.ChaCha20Base
    int nonceSizeInBytes() {
        return 12;
    }
}
