package org.jose4j.jws;

import com.unity3d.services.UnityAdsConstants;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.jose4j.jca.ProviderContext;
import org.jose4j.jwa.AlgorithmInfo;
import org.jose4j.jwa.CryptoPrimitive;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.ExceptionHelp;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseSignatureAlgorithm extends AlgorithmInfo implements JsonWebSignatureAlgorithm {

    /* JADX INFO: renamed from: f */
    private final Logger f186430f = LoggerFactory.m165259i(getClass());

    /* JADX INFO: renamed from: g */
    private AlgorithmParameterSpec f186431g;

    public BaseSignatureAlgorithm(String str, String str2, String str3) {
        m163904h(str);
        m163905i(str2);
        m163906j(KeyPersuasion.ASYMMETRIC);
        m163907k(str3);
    }

    /* JADX INFO: renamed from: l */
    private void m163965l(Key key) throws InvalidKeyException {
        if (key == null) {
            throw new InvalidKeyException("Key cannot be null");
        }
    }

    /* JADX INFO: renamed from: m */
    private String m163966m(Key key) {
        String str;
        if (key == null) {
            str = "key is null";
        } else {
            str = "algorithm=" + key.getAlgorithm();
        }
        return "The given key (" + str + ") is not valid ";
    }

    /* JADX INFO: renamed from: n */
    private Signature m163967n(ProviderContext providerContext) throws JoseException {
        ProviderContext.Context contextM163835c = providerContext.m163835c();
        String strM163840d = contextM163835c.m163840d();
        String strM163903g = m163903g();
        ProviderContext.SignatureAlgorithmOverride signatureAlgorithmOverrideM163839c = contextM163835c.m163839c();
        if (signatureAlgorithmOverrideM163839c != null && signatureAlgorithmOverrideM163839c.m163841a() != null) {
            strM163903g = signatureAlgorithmOverrideM163839c.m163841a();
        }
        try {
            Signature signature = strM163840d == null ? Signature.getInstance(strM163903g) : Signature.getInstance(strM163903g, strM163840d);
            AlgorithmParameterSpec algorithmParameterSpecM163842b = this.f186431g;
            if (signatureAlgorithmOverrideM163839c != null) {
                algorithmParameterSpecM163842b = signatureAlgorithmOverrideM163839c.m163842b();
            }
            if (algorithmParameterSpecM163842b != null) {
                try {
                    signature.setParameter(algorithmParameterSpecM163842b);
                } catch (UnsupportedOperationException e3) {
                    if (this.f186430f.mo165247j()) {
                        this.f186430f.mo165245g("Unable to set algorithm parameter spec on Signature (java algorithm name: " + strM163903g + ") so ignoring the UnsupportedOperationException and relying on the default parameters.", e3);
                    }
                }
            }
            return signature;
        } catch (InvalidAlgorithmParameterException e4) {
            throw new JoseException("Invalid algorithm parameter (" + this.f186431g + ") for: " + strM163903g, e4);
        } catch (NoSuchAlgorithmException e5) {
            throw new JoseException("Unable to get an implementation of algorithm name: " + strM163903g, e5);
        } catch (NoSuchProviderException e6) {
            throw new JoseException("Unable to get an implementation of " + strM163903g + " for provider " + strM163840d, e6);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m163968o(Signature signature, Key key, ProviderContext providerContext) throws InvalidKeyException {
        try {
            PrivateKey privateKey = (PrivateKey) key;
            SecureRandom secureRandomM163834b = providerContext.m163834b();
            if (secureRandomM163834b == null) {
                signature.initSign(privateKey);
            } else {
                signature.initSign(privateKey, secureRandomM163834b);
            }
        } catch (java.security.InvalidKeyException e3) {
            throw new InvalidKeyException(m163966m(key) + "for " + m163903g(), e3);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m163969p(Signature signature, Key key) throws InvalidKeyException {
        try {
            signature.initVerify((PublicKey) key);
        } catch (java.security.InvalidKeyException e3) {
            throw new InvalidKeyException(m163966m(key) + "for " + m163903g(), e3);
        }
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: a */
    public void mo163970a(Key key) throws InvalidKeyException {
        m163965l(key);
        try {
            mo163977s((PublicKey) key);
        } catch (ClassCastException e3) {
            throw new InvalidKeyException(m163966m(key) + "(not a public key or is the wrong type of key) for " + m163903g() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + mo163893c() + " " + e3);
        }
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: b */
    public CryptoPrimitive mo163971b(Key key, ProviderContext providerContext) throws JoseException {
        Signature signatureM163967n = m163967n(providerContext);
        m163968o(signatureM163967n, key, providerContext);
        return new CryptoPrimitive(signatureM163967n);
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: d */
    public void mo163972d(Key key) throws InvalidKeyException {
        m163965l(key);
        try {
            mo163976r((PrivateKey) key);
        } catch (ClassCastException e3) {
            throw new InvalidKeyException(m163966m(key) + "(not a private key or is the wrong type of key) for " + m163903g() + " / " + mo163893c() + " " + e3);
        }
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: e */
    public byte[] mo163973e(CryptoPrimitive cryptoPrimitive, byte[] bArr) throws JoseException {
        Signature signatureM163909b = cryptoPrimitive.m163909b();
        try {
            signatureM163909b.update(bArr);
            return signatureM163909b.sign();
        } catch (SignatureException e3) {
            throw new JoseException("Problem creating signature.", e3);
        }
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: f */
    public boolean mo163974f(byte[] bArr, Key key, byte[] bArr2, ProviderContext providerContext) throws JoseException {
        Signature signatureM163967n = m163967n(providerContext);
        m163969p(signatureM163967n, key);
        try {
            signatureM163967n.update(bArr2);
            return signatureM163967n.verify(bArr);
        } catch (SignatureException e3) {
            if (!this.f186430f.mo165247j()) {
                return false;
            }
            this.f186430f.mo165240b("Problem verifying signature: " + e3);
            return false;
        }
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        try {
            return m163967n(new ProviderContext()) != null;
        } catch (Exception e3) {
            this.f186430f.mo165240b(mo163893c() + " vai " + m163903g() + " is NOT available from the underlying JCE (" + ExceptionHelp.m164074a(e3) + ").");
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    protected void m163975q(AlgorithmParameterSpec algorithmParameterSpec) {
        this.f186431g = algorithmParameterSpec;
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo163976r(PrivateKey privateKey);

    /* JADX INFO: renamed from: s */
    public abstract void mo163977s(PublicKey publicKey);
}
