package org.jose4j.jws;

import java.security.Key;
import org.jose4j.jca.ProviderContext;
import org.jose4j.jwa.Algorithm;
import org.jose4j.jwa.CryptoPrimitive;

/* JADX INFO: loaded from: classes8.dex */
public interface JsonWebSignatureAlgorithm extends Algorithm {
    /* JADX INFO: renamed from: a */
    void mo163970a(Key key);

    /* JADX INFO: renamed from: b */
    CryptoPrimitive mo163971b(Key key, ProviderContext providerContext);

    /* JADX INFO: renamed from: d */
    void mo163972d(Key key);

    /* JADX INFO: renamed from: e */
    byte[] mo163973e(CryptoPrimitive cryptoPrimitive, byte[] bArr);

    /* JADX INFO: renamed from: f */
    boolean mo163974f(byte[] bArr, Key key, byte[] bArr2, ProviderContext providerContext);
}
