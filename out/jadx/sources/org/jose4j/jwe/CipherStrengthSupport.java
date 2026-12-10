package org.jose4j.jwe;

import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import org.jose4j.lang.ByteUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes3.dex */
public class CipherStrengthSupport {

    /* JADX INFO: renamed from: a */
    private static final Logger f186369a = LoggerFactory.m165259i(CipherStrengthSupport.class);

    /* JADX INFO: renamed from: a */
    public static boolean m163914a(String str, int i3) {
        int iM164060a = ByteUtil.m164060a(i3);
        try {
            int maxAllowedKeyLength = Cipher.getMaxAllowedKeyLength(str);
            boolean z2 = iM164060a <= maxAllowedKeyLength;
            if (!z2) {
                f186369a.mo165241c("max allowed key length for {} is {}", str, Integer.valueOf(maxAllowedKeyLength));
            }
            return z2;
        } catch (NoSuchAlgorithmException e3) {
            f186369a.mo165241c("Unknown/unsupported algorithm, {} {}", str, e3);
            return false;
        }
    }
}
