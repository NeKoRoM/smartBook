package org.jose4j.jwa;

import java.security.Security;
import java.util.Arrays;
import org.jose4j.jwe.AesCbcHmacSha2ContentEncryptionAlgorithm;
import org.jose4j.jwe.AesGcmContentEncryptionAlgorithm;
import org.jose4j.jwe.AesGcmKeyEncryptionAlgorithm;
import org.jose4j.jwe.AesKeyWrapManagementAlgorithm;
import org.jose4j.jwe.ContentEncryptionAlgorithm;
import org.jose4j.jwe.DirectKeyManagementAlgorithm;
import org.jose4j.jwe.EcdhKeyAgreementAlgorithm;
import org.jose4j.jwe.EcdhKeyAgreementWithAesKeyWrapAlgorithm;
import org.jose4j.jwe.KeyManagementAlgorithm;
import org.jose4j.jwe.Pbes2HmacShaWithAesKeyWrapAlgorithm;
import org.jose4j.jwe.RsaKeyManagementAlgorithm;
import org.jose4j.jws.EcdsaUsingShaAlgorithm;
import org.jose4j.jws.HmacUsingShaAlgorithm;
import org.jose4j.jws.JsonWebSignatureAlgorithm;
import org.jose4j.jws.RsaUsingShaAlgorithm;
import org.jose4j.jws.UnsecuredNoneAlgorithm;
import org.jose4j.zip.CompressionAlgorithm;
import org.jose4j.zip.DeflateRFC1951CompressionAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes6.dex */
public class AlgorithmFactoryFactory {

    /* JADX INFO: renamed from: e */
    private static final Logger f186345e = LoggerFactory.m165259i(AlgorithmFactoryFactory.class);

    /* JADX INFO: renamed from: f */
    private static final AlgorithmFactoryFactory f186346f = new AlgorithmFactoryFactory();

    /* JADX INFO: renamed from: a */
    private AlgorithmFactory f186347a;

    /* JADX INFO: renamed from: b */
    private AlgorithmFactory f186348b;

    /* JADX INFO: renamed from: c */
    private AlgorithmFactory f186349c;

    /* JADX INFO: renamed from: d */
    private AlgorithmFactory f186350d;

    private AlgorithmFactoryFactory() {
        m163901c();
    }

    /* JADX INFO: renamed from: a */
    public static AlgorithmFactoryFactory m163900a() {
        return f186346f;
    }

    /* JADX INFO: renamed from: c */
    private void m163901c() {
        String property = System.getProperty("java.version");
        String property2 = System.getProperty("java.vendor");
        String property3 = System.getProperty("java.home");
        String string = Arrays.toString(Security.getProviders());
        Logger logger = f186345e;
        logger.mo165248k("Initializing jose4j (running with Java {} from {} at {} with {} security providers installed)...", property, property2, property3, string);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AlgorithmFactory algorithmFactory = new AlgorithmFactory("alg", JsonWebSignatureAlgorithm.class);
        this.f186347a = algorithmFactory;
        algorithmFactory.m163899d(new UnsecuredNoneAlgorithm());
        this.f186347a.m163899d(new HmacUsingShaAlgorithm.HmacSha256());
        this.f186347a.m163899d(new HmacUsingShaAlgorithm.HmacSha384());
        this.f186347a.m163899d(new HmacUsingShaAlgorithm.HmacSha512());
        this.f186347a.m163899d(new EcdsaUsingShaAlgorithm.EcdsaP256UsingSha256());
        this.f186347a.m163899d(new EcdsaUsingShaAlgorithm.EcdsaP384UsingSha384());
        this.f186347a.m163899d(new EcdsaUsingShaAlgorithm.EcdsaP521UsingSha512());
        this.f186347a.m163899d(new RsaUsingShaAlgorithm.RsaSha256());
        this.f186347a.m163899d(new RsaUsingShaAlgorithm.RsaSha384());
        this.f186347a.m163899d(new RsaUsingShaAlgorithm.RsaSha512());
        this.f186347a.m163899d(new RsaUsingShaAlgorithm.RsaPssSha256());
        this.f186347a.m163899d(new RsaUsingShaAlgorithm.RsaPssSha384());
        this.f186347a.m163899d(new RsaUsingShaAlgorithm.RsaPssSha512());
        logger.mo165244f("JWS signature algorithms: {}", this.f186347a.m163898b());
        AlgorithmFactory algorithmFactory2 = new AlgorithmFactory("alg", KeyManagementAlgorithm.class);
        this.f186348b = algorithmFactory2;
        algorithmFactory2.m163899d(new RsaKeyManagementAlgorithm.Rsa1_5());
        this.f186348b.m163899d(new RsaKeyManagementAlgorithm.RsaOaep());
        this.f186348b.m163899d(new RsaKeyManagementAlgorithm.RsaOaep256());
        this.f186348b.m163899d(new DirectKeyManagementAlgorithm());
        this.f186348b.m163899d(new AesKeyWrapManagementAlgorithm.Aes128());
        this.f186348b.m163899d(new AesKeyWrapManagementAlgorithm.Aes192());
        this.f186348b.m163899d(new AesKeyWrapManagementAlgorithm.Aes256());
        this.f186348b.m163899d(new EcdhKeyAgreementAlgorithm());
        this.f186348b.m163899d(new EcdhKeyAgreementWithAesKeyWrapAlgorithm.EcdhKeyAgreementWithAes128KeyWrapAlgorithm());
        this.f186348b.m163899d(new EcdhKeyAgreementWithAesKeyWrapAlgorithm.EcdhKeyAgreementWithAes192KeyWrapAlgorithm());
        this.f186348b.m163899d(new EcdhKeyAgreementWithAesKeyWrapAlgorithm.EcdhKeyAgreementWithAes256KeyWrapAlgorithm());
        this.f186348b.m163899d(new Pbes2HmacShaWithAesKeyWrapAlgorithm.HmacSha256Aes128());
        this.f186348b.m163899d(new Pbes2HmacShaWithAesKeyWrapAlgorithm.HmacSha384Aes192());
        this.f186348b.m163899d(new Pbes2HmacShaWithAesKeyWrapAlgorithm.HmacSha512Aes256());
        this.f186348b.m163899d(new AesGcmKeyEncryptionAlgorithm.Aes128Gcm());
        this.f186348b.m163899d(new AesGcmKeyEncryptionAlgorithm.Aes192Gcm());
        this.f186348b.m163899d(new AesGcmKeyEncryptionAlgorithm.Aes256Gcm());
        logger.mo165244f("JWE key management algorithms: {}", this.f186348b.m163898b());
        AlgorithmFactory algorithmFactory3 = new AlgorithmFactory("enc", ContentEncryptionAlgorithm.class);
        this.f186349c = algorithmFactory3;
        algorithmFactory3.m163899d(new AesCbcHmacSha2ContentEncryptionAlgorithm.Aes128CbcHmacSha256());
        this.f186349c.m163899d(new AesCbcHmacSha2ContentEncryptionAlgorithm.Aes192CbcHmacSha384());
        this.f186349c.m163899d(new AesCbcHmacSha2ContentEncryptionAlgorithm.Aes256CbcHmacSha512());
        this.f186349c.m163899d(new AesGcmContentEncryptionAlgorithm.Aes128Gcm());
        this.f186349c.m163899d(new AesGcmContentEncryptionAlgorithm.Aes192Gcm());
        this.f186349c.m163899d(new AesGcmContentEncryptionAlgorithm.Aes256Gcm());
        logger.mo165244f("JWE content encryption algorithms: {}", this.f186349c.m163898b());
        AlgorithmFactory algorithmFactory4 = new AlgorithmFactory("zip", CompressionAlgorithm.class);
        this.f186350d = algorithmFactory4;
        algorithmFactory4.m163899d(new DeflateRFC1951CompressionAlgorithm());
        logger.mo165244f("JWE compression algorithms: {}", this.f186350d.m163898b());
        logger.mo165244f("Initialized jose4j in {}ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX INFO: renamed from: b */
    public AlgorithmFactory m163902b() {
        return this.f186347a;
    }
}
