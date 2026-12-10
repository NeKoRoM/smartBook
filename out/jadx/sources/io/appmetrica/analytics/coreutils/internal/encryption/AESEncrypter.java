package io.appmetrica.analytics.coreutils.internal.encryption;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.crypto.Encrypter;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes11.dex */
public class AESEncrypter implements Encrypter {
    public static final String DEFAULT_ALGORITHM = "AES/CBC/PKCS5Padding";
    public static final int DEFAULT_KEY_LENGTH = 16;
    public static final String TAG = "[AESEncrypter]";

    /* JADX INFO: renamed from: a */
    private final String f162811a;

    /* JADX INFO: renamed from: b */
    private final byte[] f162812b;

    /* JADX INFO: renamed from: c */
    private final byte[] f162813c;

    public AESEncrypter(String str, byte[] bArr, byte[] bArr2) {
        this.f162811a = str;
        this.f162812b = bArr;
        this.f162813c = bArr2;
    }

    @Nullable
    @SuppressLint({"TrulyRandom"})
    public byte[] decrypt(@NonNull byte[] bArr) {
        return decrypt(bArr, 0, bArr.length);
    }

    @Nullable
    public byte[] decrypt(@NonNull byte[] bArr, int i3, int i4) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f162812b, "AES");
            Cipher cipher = Cipher.getInstance(this.f162811a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(this.f162813c));
            return cipher.doFinal(bArr, i3, i4);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.crypto.Encrypter
    @Nullable
    @SuppressLint({"TrulyRandom"})
    public byte[] encrypt(@NonNull byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f162812b, "AES");
            Cipher cipher = Cipher.getInstance(this.f162811a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(this.f162813c));
            return cipher.doFinal(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    @VisibleForTesting
    public String getAlgorithm() {
        return this.f162811a;
    }

    @VisibleForTesting
    public byte[] getIV() {
        return this.f162813c;
    }

    @VisibleForTesting
    public byte[] getPassword() {
        return this.f162812b;
    }
}
