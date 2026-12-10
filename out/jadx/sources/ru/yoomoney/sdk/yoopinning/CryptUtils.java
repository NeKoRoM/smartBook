package ru.yoomoney.sdk.yoopinning;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlin.p400io.TextStreamsKt;
import kotlin.text.Charsets;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jose4j.base64url.Base64Url;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0004*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/CryptUtils;", "", "<init>", "()V", "", "", "e", "(Ljava/lang/String;)[B", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([B)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "", C14170v8.a.f104004s, "Ljavax/crypto/SecretKey;", "secretKey", "Ljavax/crypto/Cipher;", "c", "(ILjavax/crypto/SecretKey;)Ljavax/crypto/Cipher;", "value", "encrypt$yoopinning_release", "(Ljava/lang/String;Ljavax/crypto/SecretKey;)Ljava/lang/String;", "encrypt", "decrypt$yoopinning_release", "decrypt", "encodedSecretKey", "decodeAppSecretKey$yoopinning_release", "(Ljava/lang/String;)Ljavax/crypto/SecretKey;", "decodeAppSecretKey", "decryptCertSecretKey$yoopinning_release", "(Ljavax/crypto/SecretKey;Ljava/lang/String;)Ljava/lang/String;", "decryptCertSecretKey", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class CryptUtils {

    @NotNull
    public static final CryptUtils INSTANCE = new CryptUtils();

    private CryptUtils() {
    }

    /* JADX INFO: renamed from: a */
    private final byte[] m167287a(String str) {
        byte[] bArrM163811g = Base64Url.m163811g(str);
        Intrinsics.m151743i(bArrM163811g, "decode(this)");
        return bArrM163811g;
    }

    /* JADX INFO: renamed from: b */
    private final String m167288b(byte[] bArr) {
        String strM163812h = Base64Url.m163812h(bArr);
        Intrinsics.m151743i(strM163812h, "encode(this)");
        return strM163812h;
    }

    /* JADX INFO: renamed from: c */
    private final Cipher m167289c(int mode, SecretKey secretKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(AESEncrypter.DEFAULT_ALGORITHM);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[16]);
        byte[] encoded = secretKey.getEncoded();
        Intrinsics.m151743i(encoded, "secretKey.encoded");
        new IvParameterSpec(ArraysKt.m150883t(encoded, 0, 16));
        cipher.init(mode, secretKey, ivParameterSpec);
        Intrinsics.m151743i(cipher, "getInstance(\"AES/CBC/PKCS5Padding\").apply {\n            val ivParameterSpec = IvParameterSpec(ByteArray(IV_LENGTH))\n            IvParameterSpec(secretKey.encoded.copyOfRange(0, IV_LENGTH))\n            init(mode, secretKey, ivParameterSpec)\n        }");
        return cipher;
    }

    /* JADX INFO: renamed from: d */
    private final String m167290d(byte[] bArr) {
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

    /* JADX INFO: renamed from: e */
    private final byte[] m167291e(String str) {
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
    public final SecretKey decodeAppSecretKey$yoopinning_release(@NotNull String encodedSecretKey) {
        Intrinsics.m151744j(encodedSecretKey, "encodedSecretKey");
        byte[] bArrM167287a = m167287a(m167290d(m167287a(encodedSecretKey)));
        return new SecretKeySpec(bArrM167287a, 0, bArrM167287a.length, "AES");
    }

    @NotNull
    public final String decrypt$yoopinning_release(@NotNull String value, @NotNull SecretKey secretKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.m151744j(value, "value");
        Intrinsics.m151744j(secretKey, "secretKey");
        byte[] result = m167289c(2, secretKey).doFinal(m167287a(m167290d(m167287a(value))));
        Intrinsics.m151743i(result, "result");
        return new String(result, Charsets.UTF_8);
    }

    @NotNull
    public final String decryptCertSecretKey$yoopinning_release(@NotNull SecretKey secretKey, @NotNull String value) throws BadPaddingException, IllegalBlockSizeException {
        Intrinsics.m151744j(secretKey, "secretKey");
        Intrinsics.m151744j(value, "value");
        byte[] result = m167289c(2, secretKey).doFinal(m167287a(m167290d(m167287a(value))));
        Intrinsics.m151743i(result, "result");
        return new String(result, Charsets.UTF_8);
    }

    @NotNull
    public final String encrypt$yoopinning_release(@NotNull String value, @NotNull SecretKey secretKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.m151744j(value, "value");
        Intrinsics.m151744j(secretKey, "secretKey");
        Cipher cipherM167289c = m167289c(1, secretKey);
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.m151743i(bytes, "(this as java.lang.String).getBytes(charset)");
        byte[] bArrDoFinal = cipherM167289c.doFinal(bytes);
        Intrinsics.m151743i(bArrDoFinal, "initCipher(Cipher.ENCRYPT_MODE, secretKey)\n            .doFinal(value.toByteArray())");
        return m167288b(m167291e(m167288b(bArrDoFinal)));
    }
}
