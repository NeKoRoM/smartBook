package org.jose4j.jws;

import java.security.Key;
import org.jose4j.jca.ProviderContext;
import org.jose4j.jwa.AlgorithmInfo;
import org.jose4j.jwa.CryptoPrimitive;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.ByteUtil;
import org.jose4j.lang.InvalidKeyException;

/* JADX INFO: loaded from: classes7.dex */
public class UnsecuredNoneAlgorithm extends AlgorithmInfo implements JsonWebSignatureAlgorithm {
    public UnsecuredNoneAlgorithm() {
        m163904h("none");
        m163906j(KeyPersuasion.NONE);
    }

    /* JADX INFO: renamed from: l */
    private void m164003l(Key key) throws InvalidKeyException {
        if (key != null) {
            throw new InvalidKeyException("JWS Plaintext (alg=none) must not use a key.");
        }
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: a */
    public void mo163970a(Key key) throws InvalidKeyException {
        m164003l(key);
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: b */
    public CryptoPrimitive mo163971b(Key key, ProviderContext providerContext) throws InvalidKeyException {
        m164003l(key);
        return null;
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: d */
    public void mo163972d(Key key) throws InvalidKeyException {
        m164003l(key);
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: e */
    public byte[] mo163973e(CryptoPrimitive cryptoPrimitive, byte[] bArr) {
        return ByteUtil.f186483a;
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: f */
    public boolean mo163974f(byte[] bArr, Key key, byte[] bArr2, ProviderContext providerContext) throws InvalidKeyException {
        m164003l(key);
        return bArr.length == 0;
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        return true;
    }
}
