package org.jose4j.keys;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes9.dex */
public class EcKeyUtil extends KeyPairUtil {
    public EcKeyUtil() {
        this(null, null);
    }

    public EcKeyUtil(String str, SecureRandom secureRandom) {
        super(str, secureRandom);
    }

    @Override // org.jose4j.keys.KeyPairUtil
    /* JADX INFO: renamed from: a */
    String mo164045a() {
        return "EC";
    }

    @Override // org.jose4j.keys.KeyPairUtil
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ boolean mo164046c() {
        return super.mo164046c();
    }

    /* JADX INFO: renamed from: d */
    public ECPrivateKey m164047d(BigInteger bigInteger, ECParameterSpec eCParameterSpec) throws JoseException {
        try {
            return (ECPrivateKey) m164052b().generatePrivate(new ECPrivateKeySpec(bigInteger, eCParameterSpec));
        } catch (InvalidKeySpecException e3) {
            throw new JoseException("Invalid key spec: " + e3, e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public ECPublicKey m164048e(BigInteger bigInteger, BigInteger bigInteger2, ECParameterSpec eCParameterSpec) throws JoseException {
        try {
            return (ECPublicKey) m164052b().generatePublic(new ECPublicKeySpec(new ECPoint(bigInteger, bigInteger2), eCParameterSpec));
        } catch (InvalidKeySpecException e3) {
            throw new JoseException("Invalid key spec: " + e3, e3);
        }
    }
}
