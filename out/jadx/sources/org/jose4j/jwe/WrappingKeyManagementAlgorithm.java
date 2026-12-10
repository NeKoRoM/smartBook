package org.jose4j.jwe;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.jca.ProviderContext;
import org.jose4j.jwa.AlgorithmInfo;
import org.jose4j.jwx.Headers;
import org.jose4j.lang.ByteUtil;
import org.jose4j.lang.JoseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes.dex */
public abstract class WrappingKeyManagementAlgorithm extends AlgorithmInfo implements KeyManagementAlgorithm {

    /* JADX INFO: renamed from: g */
    private AlgorithmParameterSpec f186393g;

    /* JADX INFO: renamed from: f */
    protected final Logger f186392f = LoggerFactory.m165259i(getClass());

    /* JADX INFO: renamed from: h */
    protected boolean f186394h = true;

    public WrappingKeyManagementAlgorithm(String str, String str2) {
        m163905i(str);
        m163904h(str2);
    }

    /* JADX INFO: renamed from: l */
    void m163927l(Cipher cipher, int i3, Key key) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpec = this.f186393g;
        if (algorithmParameterSpec == null) {
            cipher.init(i3, key);
        } else {
            cipher.init(i3, key, algorithmParameterSpec);
        }
    }

    /* JADX INFO: renamed from: m */
    protected ContentEncryptionKeys m163928m(Key key, ContentEncryptionKeyDescriptor contentEncryptionKeyDescriptor, byte[] bArr, ProviderContext providerContext) throws JoseException {
        Cipher cipherM163915a = CipherUtil.m163915a(m163903g(), (this.f186394h ? providerContext.m163835c() : providerContext.m163833a()).m163837a());
        try {
            m163927l(cipherM163915a, 3, key);
            return new ContentEncryptionKeys(bArr, cipherM163915a.wrap(new SecretKeySpec(bArr, contentEncryptionKeyDescriptor.m163916a())));
        } catch (InvalidAlgorithmParameterException e3) {
            e = e3;
            throw new JoseException("Unable to encrypt (" + cipherM163915a.getAlgorithm() + ") the Content Encryption Key: " + e, e);
        } catch (InvalidKeyException e4) {
            throw new org.jose4j.lang.InvalidKeyException("Unable to encrypt (" + cipherM163915a.getAlgorithm() + ") the Content Encryption Key: " + e4, e4);
        } catch (IllegalBlockSizeException e5) {
            e = e5;
            throw new JoseException("Unable to encrypt (" + cipherM163915a.getAlgorithm() + ") the Content Encryption Key: " + e, e);
        }
    }

    /* JADX INFO: renamed from: n */
    public ContentEncryptionKeys m163929n(Key key, ContentEncryptionKeyDescriptor contentEncryptionKeyDescriptor, Headers headers, byte[] bArr, ProviderContext providerContext) {
        if (bArr == null) {
            bArr = ByteUtil.m164068i(contentEncryptionKeyDescriptor.m163917b());
        }
        return m163928m(key, contentEncryptionKeyDescriptor, bArr, providerContext);
    }

    /* JADX INFO: renamed from: o */
    public void m163930o(AlgorithmParameterSpec algorithmParameterSpec) {
        this.f186393g = algorithmParameterSpec;
    }
}
