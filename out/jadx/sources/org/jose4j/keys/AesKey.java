package org.jose4j.keys;

import javax.crypto.spec.SecretKeySpec;
import org.jose4j.lang.ByteUtil;

/* JADX INFO: loaded from: classes11.dex */
public class AesKey extends SecretKeySpec {
    public AesKey(byte[] bArr) {
        super(bArr, "AES");
    }

    public String toString() {
        return ByteUtil.m164060a(getEncoded().length) + " bit AES key";
    }
}
