package com.json;

import android.text.TextUtils;
import android.util.Base64;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: renamed from: com.ironsource.bj */
/* JADX INFO: loaded from: classes.dex */
public class C13327bj {

    /* JADX INFO: renamed from: a */
    public static final int f99407a = 1024;

    /* JADX INFO: renamed from: b */
    public static final String f99408b = "RSA/ECB/PKCS1Padding";

    /* JADX INFO: renamed from: a */
    public static String m93716a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Base64.encodeToString(m93720a(str.getBytes(C16907C.UTF8_NAME), m93718a(str2)), 0).replaceAll(System.getProperty("line.separator"), "");
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("exception on string encryption error: " + e3.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static KeyPair m93717a() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(f99408b);
            keyPairGenerator.initialize(1024);
            return keyPairGenerator.genKeyPair();
        } catch (NoSuchAlgorithmException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("exception on key generation error: " + e3.getMessage());
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static RSAPublicKey m93718a(String str) throws InvalidKeySpecException, NoSuchAlgorithmException, UnsupportedEncodingException {
        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m93719a(byte[] bArr, PrivateKey privateKey) {
        try {
            Cipher cipher = Cipher.getInstance(f99408b);
            cipher.init(2, privateKey);
            return cipher.doFinal(bArr);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("exception on decryption error: " + e3.getMessage());
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m93720a(byte[] bArr, PublicKey publicKey) {
        try {
            Cipher cipher = Cipher.getInstance(f99408b);
            cipher.init(1, publicKey);
            return cipher.doFinal(bArr);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("exception on encryption error: " + e3.getMessage());
            throw new RuntimeException(e3);
        }
    }
}
