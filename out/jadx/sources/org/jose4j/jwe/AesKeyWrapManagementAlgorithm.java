package org.jose4j.jwe;

import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.ExceptionHelp;

/* JADX INFO: loaded from: classes9.dex */
public class AesKeyWrapManagementAlgorithm extends WrappingKeyManagementAlgorithm {

    /* JADX INFO: renamed from: i */
    int f186368i;

    /* JADX INFO: loaded from: classes2.dex */
    public static class Aes128 extends AesKeyWrapManagementAlgorithm {
        public Aes128() {
            super("A128KW", 16);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class Aes192 extends AesKeyWrapManagementAlgorithm {
        public Aes192() {
            super("A192KW", 24);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Aes256 extends AesKeyWrapManagementAlgorithm {
        public Aes256() {
            super("A256KW", 32);
        }
    }

    public AesKeyWrapManagementAlgorithm(String str, int i3) {
        super("AESWrap", str);
        m163907k("oct");
        m163906j(KeyPersuasion.SYMMETRIC);
        this.f186368i = i3;
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        int iM163912p = m163912p();
        String strM163903g = m163903g();
        try {
            Cipher.getInstance(strM163903g);
            return CipherStrengthSupport.m163914a(strM163903g, iM163912p);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e3) {
            this.f186392f.mo165248k("{} for {} is not available ({}).", strM163903g, mo163893c(), ExceptionHelp.m164074a(e3));
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    int m163912p() {
        return this.f186368i;
    }

    /* JADX INFO: renamed from: q */
    AesKeyWrapManagementAlgorithm m163913q() {
        this.f186394h = false;
        return this;
    }
}
