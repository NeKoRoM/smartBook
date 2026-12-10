package org.jose4j.mac;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.Mac;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes11.dex */
public class MacUtil {
    /* JADX INFO: renamed from: a */
    public static Mac m164085a(String str, Key key, String str2) throws JoseException {
        Mac macM164086b = m164086b(str, str2);
        m164087c(macM164086b, key);
        return macM164086b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v7, types: [javax.crypto.Mac] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX INFO: renamed from: b */
    public static Mac m164086b(String str, String str2) throws JoseException {
        try {
            str = str2 == null ? Mac.getInstance(str) : Mac.getInstance(str, str2);
            return str;
        } catch (NoSuchAlgorithmException e3) {
            throw new JoseException("Unable to get a MAC implementation of algorithm name: " + str, e3);
        } catch (NoSuchProviderException e4) {
            throw new JoseException("Unable to get a MAC implementation of algorithm name: " + str + " using provider " + str2, e4);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m164087c(Mac mac, Key key) throws InvalidKeyException {
        try {
            mac.init(key);
        } catch (java.security.InvalidKeyException e3) {
            throw new InvalidKeyException("Key is not valid for " + mac.getAlgorithm() + " - " + e3, e3);
        }
    }
}
