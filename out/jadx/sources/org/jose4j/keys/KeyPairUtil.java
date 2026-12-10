package org.jose4j.keys;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.Security;
import java.util.Set;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes10.dex */
abstract class KeyPairUtil {

    /* JADX INFO: renamed from: a */
    protected String f186474a;

    /* JADX INFO: renamed from: b */
    protected SecureRandom f186475b;

    protected KeyPairUtil(String str, SecureRandom secureRandom) {
        this.f186474a = str;
        this.f186475b = secureRandom;
    }

    /* JADX INFO: renamed from: a */
    abstract String mo164045a();

    /* JADX INFO: renamed from: b */
    protected KeyFactory m164052b() throws JoseException {
        String strMo164045a = mo164045a();
        try {
            String str = this.f186474a;
            return str == null ? KeyFactory.getInstance(strMo164045a) : KeyFactory.getInstance(strMo164045a, str);
        } catch (NoSuchAlgorithmException e3) {
            throw new JoseException("Couldn't find " + strMo164045a + " KeyFactory! " + e3, e3);
        } catch (NoSuchProviderException e4) {
            throw new JoseException("Cannot get KeyFactory instance with provider " + this.f186474a, e4);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean mo164046c() {
        Set<String> algorithms = Security.getAlgorithms("KeyFactory");
        Set<String> algorithms2 = Security.getAlgorithms("KeyPairGenerator");
        String strMo164045a = mo164045a();
        return algorithms2.contains(strMo164045a) && algorithms.contains(strMo164045a);
    }
}
