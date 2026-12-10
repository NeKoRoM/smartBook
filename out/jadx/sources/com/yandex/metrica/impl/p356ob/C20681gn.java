package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import com.json.C13327bj;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gn */
/* JADX INFO: loaded from: classes8.dex */
public class C20681gn {
    public C20681gn() {
        this(AESEncrypter.DEFAULT_ALGORITHM, C13327bj.f99408b);
    }

    @VisibleForTesting
    C20681gn(String str, String str2) {
    }

    @SuppressLint({"TrulyRandom"})
    /* JADX INFO: renamed from: a */
    public byte[] m132199a(byte[] bArr) {
        try {
            SecureRandom secureRandom = new SecureRandom();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[16];
            secureRandom.nextBytes(bArr3);
            secureRandom.nextBytes(bArr2);
            return m132200a(bArr, bArr3, bArr2, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDhmH/m2qrRjxDHP794CeaZpENQNYydf8pqyXJilo6XxK+n+pvo27VxWfB3Z1yHrtKow+eZXKLQzrQ8wZMfRgADrYCQJ20y2hGZEUCN1tGSM+xqVKMeCtVi3NvQa54Cx7mT5ECVsH5DKEs/aeScDHP56FzcgEbtOSwyRZ8dsEM0wwIDAQAB", 0))));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
            return null;
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    byte[] m132200a(byte[] bArr, byte[] bArr2, byte[] bArr3, PublicKey publicKey) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(bArr2.length + bArr3.length);
            byteArrayOutputStream2.write(bArr2);
            byteArrayOutputStream2.write(bArr3);
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            byteArrayOutputStream2.close();
            Cipher cipher = Cipher.getInstance(C13327bj.f99408b);
            cipher.init(1, publicKey);
            byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
            try {
                byteArrayOutputStream.write(cipher.doFinal(byteArray));
                byteArrayOutputStream.write(new C20627en(AESEncrypter.DEFAULT_ALGORITHM, bArr2, bArr3).m132043a(bArr));
                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                C20345U2.m131415a((Closeable) byteArrayOutputStream);
                return byteArray2;
            } catch (Throwable unused) {
                C20345U2.m131415a((Closeable) byteArrayOutputStream);
                return null;
            }
        } catch (Throwable unused2) {
            byteArrayOutputStream = null;
        }
    }
}
