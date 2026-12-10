package ru.yoomoney.sdk.auth.api.crypt;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlin.p400io.TextStreamsKt;
import kotlin.text.Charsets;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jose4j.base64url.Base64Url;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tJ\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\tJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH\u0002J\u001b\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017H\u0007¢\u0006\u0002\u0010\u0018J\f\u0010\u0019\u001a\u00020\u001a*\u00020\u0004H\u0002J\f\u0010\u001b\u001a\u00020\u0004*\u00020\u001aH\u0002J\f\u0010\u001c\u001a\u00020\u0004*\u00020\u001aH\u0002J\f\u0010\u001d\u001a\u00020\u001a*\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/crypt/CryptUtils;", "", "()V", "APP_SECRET_KEY_ALG", "", "APP_SECRET_KEY_SIZE", "", "IV_LENGTH", "decodeAppSecretKey", "Ljavax/crypto/SecretKey;", "encodedSecretKey", "decryptApiSecretKey", "secretKey", "value", "encodeAppSecretKey", "encryptApiSecretKey", "generateAppSecretKey", "initCipher", "Ljavax/crypto/Cipher;", C14170v8.a.f104004s, C14170v8.h.f104162Z, "", "args", "", "([Ljava/lang/String;)V", "decodeBase64Url", "", "encodeBase64Url", "unzip", "zip", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CryptUtils {

    @NotNull
    private static final String APP_SECRET_KEY_ALG = "AES";
    private static final int APP_SECRET_KEY_SIZE = 256;

    @NotNull
    public static final CryptUtils INSTANCE = new CryptUtils();
    private static final int IV_LENGTH = 16;

    private CryptUtils() {
    }

    private final byte[] decodeBase64Url(String str) {
        byte[] bArrM163811g = Base64Url.m163811g(str);
        Intrinsics.m151743i(bArrM163811g, "decode(this)");
        return bArrM163811g;
    }

    private final String encodeBase64Url(byte[] bArr) {
        String strM163812h = Base64Url.m163812h(bArr);
        Intrinsics.m151743i(strM163812h, "encode(this)");
        return strM163812h;
    }

    private final Cipher initCipher(int mode, SecretKey secretKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(AESEncrypter.DEFAULT_ALGORITHM);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[16]);
        byte[] encoded = secretKey.getEncoded();
        Intrinsics.m151743i(encoded, "secretKey.encoded");
        new IvParameterSpec(ArraysKt.m150883t(encoded, 0, 16));
        cipher.init(mode, secretKey, ivParameterSpec);
        Intrinsics.m151743i(cipher, "getInstance(\"AES/CBC/PKC…vParameterSpec)\n        }");
        return cipher;
    }

    @JvmStatic
    public static final void main(@NotNull String[] args) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.m151744j(args, "args");
        CryptUtils cryptUtils = INSTANCE;
        SecretKey secretKeyGenerateAppSecretKey = cryptUtils.generateAppSecretKey();
        String str = "encodedAppSecretKey = " + cryptUtils.encodeAppSecretKey(secretKeyGenerateAppSecretKey);
        PrintStream printStream = System.out;
        printStream.println((Object) str);
        printStream.println((Object) ("encryptedApiSecretKey = " + cryptUtils.encryptApiSecretKey(secretKeyGenerateAppSecretKey, "MTIzNDU2Nzg5MDEyMzQ1Njc4OTAxMjM0NTY3ODkwMTI")));
    }

    private final String unzip(byte[] bArr) {
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.m151743i(UTF_8, "UTF_8");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, UTF_8), Segment.SIZE);
        try {
            String strM151523e = TextStreamsKt.m151523e(bufferedReader);
            CloseableKt.m151481a(bufferedReader, null);
            return strM151523e;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(bufferedReader, th);
                throw th2;
            }
        }
    }

    private final byte[] zip(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.m151743i(UTF_8, "UTF_8");
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream, UTF_8), Segment.SIZE);
        try {
            bufferedWriter.write(str);
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(bufferedWriter, null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.m151743i(byteArray, "outputStream.toByteArray()");
            return byteArray;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(bufferedWriter, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final SecretKey decodeAppSecretKey(@NotNull String encodedSecretKey) {
        Intrinsics.m151744j(encodedSecretKey, "encodedSecretKey");
        byte[] bArrDecodeBase64Url = decodeBase64Url(unzip(decodeBase64Url(encodedSecretKey)));
        return new SecretKeySpec(bArrDecodeBase64Url, 0, bArrDecodeBase64Url.length, APP_SECRET_KEY_ALG);
    }

    @NotNull
    public final String decryptApiSecretKey(@NotNull SecretKey secretKey, @NotNull String value) throws BadPaddingException, IllegalBlockSizeException {
        Intrinsics.m151744j(secretKey, "secretKey");
        Intrinsics.m151744j(value, "value");
        byte[] result = initCipher(2, secretKey).doFinal(decodeBase64Url(unzip(decodeBase64Url(value))));
        Intrinsics.m151743i(result, "result");
        return new String(result, Charsets.UTF_8);
    }

    @NotNull
    public final String encodeAppSecretKey(@NotNull SecretKey secretKey) {
        Intrinsics.m151744j(secretKey, "secretKey");
        byte[] encoded = secretKey.getEncoded();
        Intrinsics.m151743i(encoded, "secretKey.encoded");
        return encodeBase64Url(zip(encodeBase64Url(encoded)));
    }

    @NotNull
    public final String encryptApiSecretKey(@NotNull SecretKey secretKey, @NotNull String value) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.m151744j(secretKey, "secretKey");
        Intrinsics.m151744j(value, "value");
        Cipher cipherInitCipher = initCipher(1, secretKey);
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.m151743i(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDoFinal = cipherInitCipher.doFinal(bytes);
        Intrinsics.m151743i(bArrDoFinal, "initCipher(Cipher.ENCRYP…inal(value.toByteArray())");
        return encodeBase64Url(zip(encodeBase64Url(bArrDoFinal)));
    }

    @NotNull
    public final SecretKey generateAppSecretKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(APP_SECRET_KEY_ALG);
        keyGenerator.init(256, new SecureRandom());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.m151743i(secretKeyGenerateKey, "getInstance(APP_SECRET_K…)\n        }.generateKey()");
        return secretKeyGenerateKey;
    }
}
