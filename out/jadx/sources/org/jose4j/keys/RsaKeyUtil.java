package org.jose4j.keys;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.RSAPublicKeySpec;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes2.dex */
public class RsaKeyUtil extends KeyPairUtil {
    public RsaKeyUtil(String str, SecureRandom secureRandom) {
        super(str, secureRandom);
    }

    @Override // org.jose4j.keys.KeyPairUtil
    /* JADX INFO: renamed from: a */
    String mo164045a() {
        return "RSA";
    }

    /* JADX INFO: renamed from: d */
    public RSAPrivateKey m164053d(RSAPrivateKeySpec rSAPrivateKeySpec) throws JoseException {
        try {
            return (RSAPrivateKey) m164052b().generatePrivate(rSAPrivateKeySpec);
        } catch (InvalidKeySpecException e3) {
            throw new JoseException("Invalid key spec: " + e3, e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public RSAPrivateKey m164054e(BigInteger bigInteger, BigInteger bigInteger2) {
        return m164053d(new RSAPrivateKeySpec(bigInteger, bigInteger2));
    }

    /* JADX INFO: renamed from: f */
    public RSAPrivateKey m164055f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        return m164053d(new RSAPrivateCrtKeySpec(bigInteger, bigInteger2, bigInteger3, bigInteger4, bigInteger5, bigInteger6, bigInteger7, bigInteger8));
    }

    /* JADX INFO: renamed from: g */
    public RSAPublicKey m164056g(BigInteger bigInteger, BigInteger bigInteger2) throws JoseException {
        try {
            return (RSAPublicKey) m164052b().generatePublic(new RSAPublicKeySpec(bigInteger, bigInteger2));
        } catch (InvalidKeySpecException e3) {
            throw new JoseException("Invalid key spec: " + e3, e3);
        }
    }
}
