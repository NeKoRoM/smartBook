package com.scottyab.aescrypt;

import android.util.Base64;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes8.dex */
public final class AESCrypt {

    /* JADX INFO: renamed from: a */
    private static final byte[] f130907a = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: b */
    public static boolean f130908b = false;

    /* JADX INFO: renamed from: a */
    private static String m119490a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b3 = bArr[i3];
            int i4 = i3 * 2;
            cArr2[i4] = cArr[(b3 & 255) >>> 4];
            cArr2[i4 + 1] = cArr[b3 & Ascii.f52489SI];
        }
        return new String(cArr2);
    }

    /* JADX INFO: renamed from: b */
    public static String m119491b(String str, String str2) throws GeneralSecurityException {
        try {
            SecretKeySpec secretKeySpecM119495f = m119495f(str);
            m119496g("base64EncodedCipherText", str2);
            byte[] bArrDecode = Base64.decode(str2, 2);
            m119497h("decodedCipherText", bArrDecode);
            byte[] bArrM119492c = m119492c(secretKeySpecM119495f, f130907a, bArrDecode);
            m119497h("decryptedBytes", bArrM119492c);
            String str3 = new String(bArrM119492c, C16907C.UTF8_NAME);
            m119496g(PglCryptUtils.KEY_MESSAGE, str3);
            return str3;
        } catch (UnsupportedEncodingException e3) {
            if (f130908b) {
                Log.e("AESCrypt", "UnsupportedEncodingException ", e3);
            }
            throw new GeneralSecurityException(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m119492c(SecretKeySpec secretKeySpec, byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArr));
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        m119497h("decryptedBytes", bArrDoFinal);
        return bArrDoFinal;
    }

    /* JADX INFO: renamed from: d */
    public static String m119493d(String str, String str2) throws GeneralSecurityException {
        try {
            SecretKeySpec secretKeySpecM119495f = m119495f(str);
            m119496g(PglCryptUtils.KEY_MESSAGE, str2);
            String strEncodeToString = Base64.encodeToString(m119494e(secretKeySpecM119495f, f130907a, str2.getBytes(C16907C.UTF8_NAME)), 2);
            m119496g("Base64.NO_WRAP", strEncodeToString);
            return strEncodeToString;
        } catch (UnsupportedEncodingException e3) {
            if (f130908b) {
                Log.e("AESCrypt", "UnsupportedEncodingException ", e3);
            }
            throw new GeneralSecurityException(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m119494e(SecretKeySpec secretKeySpec, byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(bArr));
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        m119497h("cipherText", bArrDoFinal);
        return bArrDoFinal;
    }

    /* JADX INFO: renamed from: f */
    private static SecretKeySpec m119495f(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(C16907C.UTF8_NAME);
        messageDigest.update(bytes, 0, bytes.length);
        byte[] bArrDigest = messageDigest.digest();
        m119497h("SHA-256 key ", bArrDigest);
        return new SecretKeySpec(bArrDigest, "AES");
    }

    /* JADX INFO: renamed from: g */
    private static void m119496g(String str, String str2) {
        if (f130908b) {
            Log.d("AESCrypt", str + C14170v8.i.f104246d + str2.length() + "] [" + str2 + C14170v8.i.f104248e);
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m119497h(String str, byte[] bArr) {
        if (f130908b) {
            Log.d("AESCrypt", str + C14170v8.i.f104246d + bArr.length + "] [" + m119490a(bArr) + C14170v8.i.f104248e);
        }
    }
}
