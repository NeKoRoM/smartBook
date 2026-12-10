package org.jose4j.jwe;

import android.support.v4.media.session.PlaybackStateCompat;
import org.jose4j.jwa.AlgorithmInfo;
import org.jose4j.jwe.kdf.PasswordBasedKeyDerivationFunction2;
import org.jose4j.keys.KeyPersuasion;
import ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt;

/* JADX INFO: loaded from: classes12.dex */
public class Pbes2HmacShaWithAesKeyWrapAlgorithm extends AlgorithmInfo implements KeyManagementAlgorithm {

    /* JADX INFO: renamed from: k */
    private static final byte[] f186382k = {0};

    /* JADX INFO: renamed from: f */
    private AesKeyWrapManagementAlgorithm f186383f;

    /* JADX INFO: renamed from: g */
    private ContentEncryptionKeyDescriptor f186384g;

    /* JADX INFO: renamed from: h */
    private PasswordBasedKeyDerivationFunction2 f186385h;

    /* JADX INFO: renamed from: i */
    private long f186386i = PlaybackStateCompat.ACTION_PLAY_FROM_URI;

    /* JADX INFO: renamed from: j */
    private int f186387j = 12;

    /* JADX INFO: loaded from: classes2.dex */
    public static class HmacSha256Aes128 extends Pbes2HmacShaWithAesKeyWrapAlgorithm {
        public HmacSha256Aes128() {
            super("PBES2-HS256+A128KW", CipherChaCha20Poly1305Kt.HASHING_ALGORITHM_HMAC_SHA_256, new AesKeyWrapManagementAlgorithm.Aes128().m163913q());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class HmacSha384Aes192 extends Pbes2HmacShaWithAesKeyWrapAlgorithm {
        public HmacSha384Aes192() {
            super("PBES2-HS384+A192KW", "HmacSHA384", new AesKeyWrapManagementAlgorithm.Aes192().m163913q());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class HmacSha512Aes256 extends Pbes2HmacShaWithAesKeyWrapAlgorithm {
        public HmacSha512Aes256() {
            super("PBES2-HS512+A256KW", "HmacSHA512", new AesKeyWrapManagementAlgorithm.Aes256().m163913q());
        }
    }

    public Pbes2HmacShaWithAesKeyWrapAlgorithm(String str, String str2, AesKeyWrapManagementAlgorithm aesKeyWrapManagementAlgorithm) {
        m163904h(str);
        m163905i("n/a");
        this.f186385h = new PasswordBasedKeyDerivationFunction2(str2);
        m163906j(KeyPersuasion.SYMMETRIC);
        m163907k("PBKDF2");
        this.f186383f = aesKeyWrapManagementAlgorithm;
        this.f186384g = new ContentEncryptionKeyDescriptor(aesKeyWrapManagementAlgorithm.m163912p(), "AES");
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        return this.f186383f.isAvailable();
    }
}
