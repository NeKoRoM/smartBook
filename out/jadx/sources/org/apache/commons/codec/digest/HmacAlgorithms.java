package org.apache.commons.codec.digest;

import ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt;

/* JADX INFO: loaded from: classes5.dex */
public enum HmacAlgorithms {
    HMAC_MD5("HmacMD5"),
    HMAC_SHA_1("HmacSHA1"),
    HMAC_SHA_224("HmacSHA224"),
    HMAC_SHA_256(CipherChaCha20Poly1305Kt.HASHING_ALGORITHM_HMAC_SHA_256),
    HMAC_SHA_384("HmacSHA384"),
    HMAC_SHA_512("HmacSHA512");


    /* JADX INFO: renamed from: b */
    private final String f184400b;

    HmacAlgorithms(String str) {
        this.f184400b = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f184400b;
    }
}
