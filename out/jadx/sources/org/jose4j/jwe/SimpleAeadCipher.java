package org.jose4j.jwe;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.GCMParameterSpec;
import org.jose4j.keys.AesKey;
import org.jose4j.lang.ByteUtil;
import org.jose4j.lang.ExceptionHelp;
import org.jose4j.lang.JoseException;
import org.slf4j.Logger;

/* JADX INFO: loaded from: classes11.dex */
public class SimpleAeadCipher {

    /* JADX INFO: renamed from: a */
    private String f186388a;

    /* JADX INFO: renamed from: b */
    private int f186389b;

    /* JADX INFO: loaded from: classes10.dex */
    public static class CipherOutput {

        /* JADX INFO: renamed from: a */
        private byte[] f186390a;

        /* JADX INFO: renamed from: b */
        private byte[] f186391b;
    }

    public SimpleAeadCipher(String str, int i3) {
        this.f186388a = str;
        this.f186389b = i3;
    }

    /* JADX INFO: renamed from: d */
    private void m163921d(Cipher cipher, byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        cipher.updateAAD(bArr);
    }

    /* JADX INFO: renamed from: a */
    public CipherOutput m163922a(Key key, byte[] bArr, byte[] bArr2, byte[] bArr3, String str) throws JoseException {
        Cipher cipherM163923b = m163923b(key, bArr, 1, str);
        m163921d(cipherM163923b, bArr3);
        try {
            byte[] bArrDoFinal = cipherM163923b.doFinal(bArr2);
            CipherOutput cipherOutput = new CipherOutput();
            int length = bArrDoFinal.length - this.f186389b;
            cipherOutput.f186390a = ByteUtil.m164072m(bArrDoFinal, 0, length);
            cipherOutput.f186391b = ByteUtil.m164072m(bArrDoFinal, length, this.f186389b);
            return cipherOutput;
        } catch (BadPaddingException | IllegalBlockSizeException e3) {
            throw new JoseException(e3.toString(), e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public Cipher m163923b(Key key, byte[] bArr, int i3, String str) throws JoseException {
        Cipher cipherM163915a = CipherUtil.m163915a(this.f186388a, str);
        try {
            cipherM163915a.init(i3, key, new GCMParameterSpec(ByteUtil.m164060a(this.f186389b), bArr));
            return cipherM163915a;
        } catch (InvalidAlgorithmParameterException e3) {
            throw new JoseException(e3.toString(), e3);
        } catch (InvalidKeyException e4) {
            throw new JoseException("Invalid key for " + this.f186388a, e4);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m163924c(Logger logger, int i3, int i4, String str) {
        if (CipherStrengthSupport.m163914a(this.f186388a, i3)) {
            try {
                m163922a(new AesKey(new byte[i3]), new byte[i4], new byte[]{112, 108, 97, 105, 110, 116, 101, 120, 116}, new byte[]{97, 97, 100}, null);
                return true;
            } catch (Throwable th) {
                logger.mo165241c("{} is not available ({}).", str, ExceptionHelp.m164074a(th));
            }
        }
        return false;
    }
}
