package org.jose4j.jwe;

import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import org.jose4j.jwa.AlgorithmInfo;
import org.jose4j.keys.KeyPersuasion;
import ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt;

/* JADX INFO: loaded from: classes13.dex */
public class AesCbcHmacSha2ContentEncryptionAlgorithm extends AlgorithmInfo implements ContentEncryptionAlgorithm {

    /* JADX INFO: renamed from: f */
    private final String f186361f;

    /* JADX INFO: renamed from: g */
    private final int f186362g;

    /* JADX INFO: renamed from: h */
    private final ContentEncryptionKeyDescriptor f186363h;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Aes128CbcHmacSha256 extends AesCbcHmacSha2ContentEncryptionAlgorithm implements ContentEncryptionAlgorithm {
        public Aes128CbcHmacSha256() {
            super("A128CBC-HS256", 32, CipherChaCha20Poly1305Kt.HASHING_ALGORITHM_HMAC_SHA_256, 16);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class Aes192CbcHmacSha384 extends AesCbcHmacSha2ContentEncryptionAlgorithm implements ContentEncryptionAlgorithm {
        public Aes192CbcHmacSha384() {
            super("A192CBC-HS384", 48, "HmacSHA384", 24);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class Aes256CbcHmacSha512 extends AesCbcHmacSha2ContentEncryptionAlgorithm implements ContentEncryptionAlgorithm {
        public Aes256CbcHmacSha512() {
            super("A256CBC-HS512", 64, "HmacSHA512", 32);
        }
    }

    public AesCbcHmacSha2ContentEncryptionAlgorithm(String str, int i3, String str2, int i4) {
        m163904h(str);
        this.f186363h = new ContentEncryptionKeyDescriptor(i3, "AES");
        this.f186361f = str2;
        this.f186362g = i4;
        m163905i(AESEncrypter.DEFAULT_ALGORITHM);
        m163906j(KeyPersuasion.SYMMETRIC);
        m163907k("AES");
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        return CipherStrengthSupport.m163914a(m163903g(), m163910l().m163917b() / 2);
    }

    /* JADX INFO: renamed from: l */
    public ContentEncryptionKeyDescriptor m163910l() {
        return this.f186363h;
    }
}
