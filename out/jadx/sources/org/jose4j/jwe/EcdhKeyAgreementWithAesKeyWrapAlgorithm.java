package org.jose4j.jwe;

import org.jose4j.jwa.AlgorithmInfo;
import org.jose4j.keys.KeyPersuasion;

/* JADX INFO: loaded from: classes4.dex */
public class EcdhKeyAgreementWithAesKeyWrapAlgorithm extends AlgorithmInfo implements KeyManagementAlgorithm {

    /* JADX INFO: renamed from: f */
    private AesKeyWrapManagementAlgorithm f186375f;

    /* JADX INFO: renamed from: g */
    private ContentEncryptionKeyDescriptor f186376g;

    /* JADX INFO: renamed from: h */
    private EcdhKeyAgreementAlgorithm f186377h;

    /* JADX INFO: loaded from: classes2.dex */
    public static class EcdhKeyAgreementWithAes128KeyWrapAlgorithm extends EcdhKeyAgreementWithAesKeyWrapAlgorithm implements KeyManagementAlgorithm {
        public EcdhKeyAgreementWithAes128KeyWrapAlgorithm() {
            super("ECDH-ES+A128KW", new AesKeyWrapManagementAlgorithm.Aes128().m163913q());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class EcdhKeyAgreementWithAes192KeyWrapAlgorithm extends EcdhKeyAgreementWithAesKeyWrapAlgorithm implements KeyManagementAlgorithm {
        public EcdhKeyAgreementWithAes192KeyWrapAlgorithm() {
            super("ECDH-ES+A192KW", new AesKeyWrapManagementAlgorithm.Aes192().m163913q());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class EcdhKeyAgreementWithAes256KeyWrapAlgorithm extends EcdhKeyAgreementWithAesKeyWrapAlgorithm implements KeyManagementAlgorithm {
        public EcdhKeyAgreementWithAes256KeyWrapAlgorithm() {
            super("ECDH-ES+A256KW", new AesKeyWrapManagementAlgorithm.Aes256().m163913q());
        }
    }

    public EcdhKeyAgreementWithAesKeyWrapAlgorithm(String str, AesKeyWrapManagementAlgorithm aesKeyWrapManagementAlgorithm) {
        m163904h(str);
        m163905i("N/A");
        m163907k("EC");
        m163906j(KeyPersuasion.ASYMMETRIC);
        this.f186375f = aesKeyWrapManagementAlgorithm;
        this.f186377h = new EcdhKeyAgreementAlgorithm("alg");
        this.f186376g = new ContentEncryptionKeyDescriptor(aesKeyWrapManagementAlgorithm.m163912p(), "AES");
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        return this.f186377h.isAvailable() && this.f186375f.isAvailable();
    }
}
