package org.jose4j.jws;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.jose4j.jca.ProviderContext;
import org.jose4j.jwa.AlgorithmInfo;
import org.jose4j.jwa.CryptoPrimitive;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.ByteUtil;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.mac.MacUtil;
import ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt;

/* JADX INFO: loaded from: classes4.dex */
public class HmacUsingShaAlgorithm extends AlgorithmInfo implements JsonWebSignatureAlgorithm {

    /* JADX INFO: renamed from: f */
    private int f186434f;

    /* JADX INFO: loaded from: classes2.dex */
    public static class HmacSha256 extends HmacUsingShaAlgorithm {
        public HmacSha256() {
            super("HS256", CipherChaCha20Poly1305Kt.HASHING_ALGORITHM_HMAC_SHA_256, 256);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class HmacSha384 extends HmacUsingShaAlgorithm {
        public HmacSha384() {
            super("HS384", "HmacSHA384", 384);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class HmacSha512 extends HmacUsingShaAlgorithm {
        public HmacSha512() {
            super("HS512", "HmacSHA512", 512);
        }
    }

    public HmacUsingShaAlgorithm(String str, String str2, int i3) {
        m163904h(str);
        m163905i(str2);
        m163906j(KeyPersuasion.SYMMETRIC);
        m163907k("oct");
        this.f186434f = i3;
    }

    /* JADX INFO: renamed from: l */
    private Mac m163982l(Key key, ProviderContext providerContext) {
        return MacUtil.m164085a(m163903g(), key, providerContext.m163835c().m163838b());
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: a */
    public void mo163970a(Key key) throws InvalidKeyException {
        m163983m(key);
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: b */
    public CryptoPrimitive mo163971b(Key key, ProviderContext providerContext) {
        return new CryptoPrimitive(m163982l(key, providerContext));
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: d */
    public void mo163972d(Key key) throws InvalidKeyException {
        m163983m(key);
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: e */
    public byte[] mo163973e(CryptoPrimitive cryptoPrimitive, byte[] bArr) {
        return cryptoPrimitive.m163908a().doFinal(bArr);
    }

    @Override // org.jose4j.jws.JsonWebSignatureAlgorithm
    /* JADX INFO: renamed from: f */
    public boolean mo163974f(byte[] bArr, Key key, byte[] bArr2, ProviderContext providerContext) throws InvalidKeyException {
        if (key instanceof SecretKey) {
            return ByteUtil.m164071l(bArr, m163982l(key, providerContext).doFinal(bArr2));
        }
        throw new InvalidKeyException(key.getClass() + " cannot be used for HMAC verification.");
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        try {
            Mac.getInstance(m163903g());
            return true;
        } catch (NoSuchAlgorithmException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    void m163983m(Key key) throws InvalidKeyException {
        int iM164061b;
        if (key == null) {
            throw new InvalidKeyException("key is null");
        }
        if (key.getEncoded() == null || (iM164061b = ByteUtil.m164061b(key.getEncoded())) >= this.f186434f) {
            return;
        }
        throw new InvalidKeyException("A key of the same size as the hash output (i.e. " + this.f186434f + " bits for " + mo163893c() + ") or larger MUST be used with the HMAC SHA algorithms but this key is only " + iM164061b + " bits");
    }
}
