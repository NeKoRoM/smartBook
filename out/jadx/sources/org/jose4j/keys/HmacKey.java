package org.jose4j.keys;

import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public class HmacKey extends SecretKeySpec {
    public HmacKey(byte[] bArr) {
        super(bArr, "HMAC");
    }
}
