package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C16483a {

    /* JADX INFO: renamed from: b */
    private static byte[] f123477b = new byte[32];

    /* JADX INFO: renamed from: a */
    private static byte[] f123476a = new byte[16];

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.a$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static class a extends Provider {
        public a() {
            super("Crypto", 1.0d, "HARMONY (SHA1 digest; SecureRandom; SHA1withDSA signature)");
            put("SecureRandom.SHA1PRNG", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl");
            put("SecureRandom.SHA1PRNG ImplementedIn", "Software");
        }
    }

    static {
        String strM113184a = C16528z.m113184a("HkzwDFeD4QuyLdx5igfZYcu9xTM9NN==");
        if (TextUtils.isEmpty(strM113184a)) {
            return;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("sha-384").digest(strM113184a.getBytes());
            System.arraycopy(bArrDigest, 0, f123477b, 0, 32);
            System.arraycopy(bArrDigest, 32, f123476a, 0, 16);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m112882a(String str) {
        return m112883a(str, f123477b, f123476a);
    }

    /* JADX INFO: renamed from: a */
    private static String m112883a(String str, byte[] bArr, byte[] bArr2) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Security.addProvider(new a());
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return new String(Base64.encode(cipher.doFinal(str.getBytes()), 0));
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }
}
