package org.jose4j.jwe.kdf;

import com.applovin.exoplayer2.common.base.Ascii;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes8.dex */
class ConcatKeyDerivationFunctionFactory {

    /* JADX INFO: renamed from: a */
    private static final Logger f186398a;

    /* JADX INFO: renamed from: b */
    private static Class f186399b;

    static {
        Logger loggerM165259i = LoggerFactory.m165259i(ConcatKeyDerivationFunctionFactory.class);
        f186398a = loggerM165259i;
        String property = System.getProperty("org.jose4j.jwe.kdf.ConcatenationKeyDerivationFunctionWithSha256");
        if (property != null) {
            try {
                Class<?> cls = Class.forName(property);
                f186399b = cls;
                ConcatenationKeyDerivationFunctionWithSha256 concatenationKeyDerivationFunctionWithSha256 = (ConcatenationKeyDerivationFunctionWithSha256) cls.newInstance();
                concatenationKeyDerivationFunctionWithSha256.mo163932a(new byte[]{124, -81, 43, Ascii.f52490SO, -71, -72, -84, 75, 115, 73, -52, -39, 74, -58, 77, -83}, 512, new byte[8]);
                loggerM165259i.mo165240b("Using custom ConcatenationKeyDerivationFunctionWithSha256 implementation: " + concatenationKeyDerivationFunctionWithSha256.getClass());
            } catch (Throwable th) {
                f186399b = null;
                f186398a.mo165245g("Using jose4j's concatenation key derivation function implementation because of problems with " + property, th);
            }
        }
    }
}
