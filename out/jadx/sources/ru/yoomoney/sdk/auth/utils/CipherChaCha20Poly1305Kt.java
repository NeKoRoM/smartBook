package ru.yoomoney.sdk.auth.utils;

import android.os.Build;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.crypto.tink.config.TinkConfig;
import com.google.crypto.tink.subtle.Base64;
import com.google.crypto.tink.subtle.ChaCha20Poly1305;
import com.json.C14170v8;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.YooMoneyAuth;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\u001a!\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH\u0002¢\u0006\u0002\u0010\u000b\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0000\u001a \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0000\u001a\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0005H\u0000\u001a \u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0000\u001a \u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0000\u001a \u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000\u001a\b\u0010\u001d\u001a\u00020\u0005H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m150671d2 = {"DEFAULT_BUFFER_SIZE", "", "FORMAT_INDICATOR", "", "HASHING_ALGORITHM_HMAC_SHA_256", "", "INITIAL_VECTOR_SIZE", "catchExceptionAndThrowNewOne", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "decodeCryptogram", "Lru/yoomoney/sdk/auth/utils/DecodedCryptogram;", YooMoneyAuth.KEY_CRYPTOGRAM, "decryptByChaCha20Poly1305", "", "json", "initVector", "cipherKey", "decryptCryptogram", "serverKey", "encodeHMac", "algorithm", C14170v8.h.f104159W, PglCryptUtils.KEY_MESSAGE, "encryptByChaCha20Poly1305", "encryptCryptogram", "sessionTicket", "getDeviceInfo", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CipherChaCha20Poly1305Kt {
    private static final int DEFAULT_BUFFER_SIZE = 2;
    private static final short FORMAT_INDICATOR = 1;

    @NotNull
    public static final String HASHING_ALGORITHM_HMAC_SHA_256 = "HmacSHA256";
    private static final int INITIAL_VECTOR_SIZE = 32;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26858a extends Lambda implements Function0<DecodedCryptogram> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f189576a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26858a(String str) {
            super(0);
            this.f189576a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DecodedCryptogram invoke() {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(Base64.urlSafeDecode(this.f189576a)).order(ByteOrder.LITTLE_ENDIAN);
            short s2 = byteBufferOrder.getShort();
            if (s2 != 1) {
                throw new IllegalStateException("Corrupted formatIndicator=" + ((int) s2));
            }
            int i3 = byteBufferOrder.getShort();
            Character[] chArr = new Character[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                chArr[i4] = Character.valueOf(byteBufferOrder.getChar());
            }
            String strM0 = ArraysKt.m150946M0(chArr, "", null, null, 0, null, null, 62, null);
            byte[] initialVectorByteArray = ByteBuffer.allocate(32).array();
            byteBufferOrder.get(initialVectorByteArray);
            ArrayList arrayList = new ArrayList();
            while (byteBufferOrder.hasRemaining()) {
                arrayList.add(Character.valueOf(byteBufferOrder.getChar()));
            }
            byte[] encryptedMessageByteArray = Base64.decode(CollectionsKt.m151091E0(arrayList, "", null, null, 0, null, null, 62, null));
            Intrinsics.m151743i(initialVectorByteArray, "initialVectorByteArray");
            Intrinsics.m151743i(encryptedMessageByteArray, "encryptedMessageByteArray");
            return new DecodedCryptogram(strM0, initialVectorByteArray, encryptedMessageByteArray);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt$b */
    public static final class C26859b extends Lambda implements Function0<byte[]> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ byte[] f189577a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ byte[] f189578b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ byte[] f189579c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26859b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            super(0);
            this.f189577a = bArr;
            this.f189578b = bArr2;
            this.f189579c = bArr3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new ChaCha20Poly1305(this.f189577a).decrypt(this.f189578b, this.f189579c);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt$c */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26860c extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f189580a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ DecodedCryptogram f189581b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26860c(DecodedCryptogram decodedCryptogram, String str) {
            super(0);
            this.f189580a = str;
            this.f189581b = decodedCryptogram;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws GeneralSecurityException {
            TinkConfig.register();
            String deviceInfo = CipherChaCha20Poly1305Kt.getDeviceInfo();
            String str = this.f189580a;
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str.getBytes(charset);
            Intrinsics.m151743i(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = deviceInfo.getBytes(charset);
            Intrinsics.m151743i(bytes2, "this as java.lang.String).getBytes(charset)");
            return new String(CipherChaCha20Poly1305Kt.decryptByChaCha20Poly1305(this.f189581b.getEncryptedJson(), this.f189581b.getInitialVector(), CipherChaCha20Poly1305Kt.encodeHMac(CipherChaCha20Poly1305Kt.HASHING_ALGORITHM_HMAC_SHA_256, bytes, bytes2)), charset);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt$d */
    public static final class C26861d extends Lambda implements Function0<byte[]> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f189582a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ byte[] f189583b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ byte[] f189584c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26861d(String str, byte[] bArr, byte[] bArr2) {
            super(0);
            this.f189582a = str;
            this.f189583b = bArr;
            this.f189584c = bArr2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws NoSuchAlgorithmException, InvalidKeyException {
            Mac mac = Mac.getInstance(this.f189582a);
            mac.init(new SecretKeySpec(this.f189583b, this.f189582a));
            return mac.doFinal(this.f189584c);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt$e */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26862e extends Lambda implements Function0<byte[]> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ byte[] f189585a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ byte[] f189586b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ byte[] f189587c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26862e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            super(0);
            this.f189585a = bArr;
            this.f189586b = bArr2;
            this.f189587c = bArr3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new ChaCha20Poly1305(this.f189585a).encrypt(this.f189586b, this.f189587c);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt$f */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26863f extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f189588a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f189589b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f189590c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26863f(String str, String str2, String str3) {
            super(0);
            this.f189588a = str;
            this.f189589b = str2;
            this.f189590c = str3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws GeneralSecurityException {
            TinkConfig.register();
            byte[] initVector = new SecureRandom().generateSeed(32);
            String deviceInfo = CipherChaCha20Poly1305Kt.getDeviceInfo();
            String str = this.f189588a;
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str.getBytes(charset);
            Intrinsics.m151743i(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = deviceInfo.getBytes(charset);
            Intrinsics.m151743i(bytes2, "this as java.lang.String).getBytes(charset)");
            byte[] bArrEncodeHMac = CipherChaCha20Poly1305Kt.encodeHMac(CipherChaCha20Poly1305Kt.HASHING_ALGORITHM_HMAC_SHA_256, bytes, bytes2);
            byte[] bytes3 = this.f189589b.getBytes(charset);
            Intrinsics.m151743i(bytes3, "this as java.lang.String).getBytes(charset)");
            Intrinsics.m151743i(initVector, "initVector");
            String cipheredString = Base64.encode(CipherChaCha20Poly1305Kt.encryptByChaCha20Poly1305(bytes3, initVector, bArrEncodeHMac));
            ByteBuffer byteBufferOrder = ByteBuffer.allocate((cipheredString.length() * 2) + (this.f189590c.length() * 2) + 36).order(ByteOrder.LITTLE_ENDIAN);
            String str2 = this.f189590c;
            byteBufferOrder.putShort((short) 1);
            byteBufferOrder.putShort((short) str2.length());
            for (int i3 = 0; i3 < str2.length(); i3++) {
                byteBufferOrder.putChar(str2.charAt(i3));
            }
            byteBufferOrder.put(initVector);
            Intrinsics.m151743i(cipheredString, "cipheredString");
            for (int i4 = 0; i4 < cipheredString.length(); i4++) {
                byteBufferOrder.putChar(cipheredString.charAt(i4));
            }
            return Base64.urlSafeEncode(byteBufferOrder.array());
        }
    }

    private static final <T> T catchExceptionAndThrowNewOne(Function0<? extends T> function0) {
        try {
            return (T) function0.invoke();
        } catch (Exception e3) {
            throw new IllegalStateException(e3.getMessage(), e3);
        }
    }

    @NotNull
    public static final DecodedCryptogram decodeCryptogram(@NotNull String cryptogram) {
        Intrinsics.m151744j(cryptogram, "cryptogram");
        return (DecodedCryptogram) catchExceptionAndThrowNewOne(new C26858a(cryptogram));
    }

    @NotNull
    public static final byte[] decryptByChaCha20Poly1305(@NotNull byte[] json, @NotNull byte[] initVector, @NotNull byte[] cipherKey) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(initVector, "initVector");
        Intrinsics.m151744j(cipherKey, "cipherKey");
        Object objCatchExceptionAndThrowNewOne = catchExceptionAndThrowNewOne(new C26859b(initVector, json, cipherKey));
        Intrinsics.m151743i(objCatchExceptionAndThrowNewOne, "json: ByteArray,\n    ini…pt(json, cipherKey)\n    }");
        return (byte[]) objCatchExceptionAndThrowNewOne;
    }

    @NotNull
    public static final String decryptCryptogram(@NotNull DecodedCryptogram cryptogram, @NotNull String serverKey) {
        Intrinsics.m151744j(cryptogram, "cryptogram");
        Intrinsics.m151744j(serverKey, "serverKey");
        return (String) catchExceptionAndThrowNewOne(new C26860c(cryptogram, serverKey));
    }

    @NotNull
    public static final byte[] encodeHMac(@NotNull String algorithm, @NotNull byte[] key, @NotNull byte[] message) {
        Intrinsics.m151744j(algorithm, "algorithm");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(message, "message");
        Object objCatchExceptionAndThrowNewOne = catchExceptionAndThrowNewOne(new C26861d(algorithm, key, message));
        Intrinsics.m151743i(objCatchExceptionAndThrowNewOne, "algorithm: String, key: …ac.doFinal(message)\n    }");
        return (byte[]) objCatchExceptionAndThrowNewOne;
    }

    @NotNull
    public static final byte[] encryptByChaCha20Poly1305(@NotNull byte[] json, @NotNull byte[] initVector, @NotNull byte[] cipherKey) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(initVector, "initVector");
        Intrinsics.m151744j(cipherKey, "cipherKey");
        Object objCatchExceptionAndThrowNewOne = catchExceptionAndThrowNewOne(new C26862e(initVector, json, cipherKey));
        Intrinsics.m151743i(objCatchExceptionAndThrowNewOne, "json: ByteArray,\n    ini…pt(json, cipherKey)\n    }");
        return (byte[]) objCatchExceptionAndThrowNewOne;
    }

    @NotNull
    public static final String encryptCryptogram(@NotNull String message, @NotNull String sessionTicket, @NotNull String serverKey) {
        Intrinsics.m151744j(message, "message");
        Intrinsics.m151744j(sessionTicket, "sessionTicket");
        Intrinsics.m151744j(serverKey, "serverKey");
        Object objCatchExceptionAndThrowNewOne = catchExceptionAndThrowNewOne(new C26863f(serverKey, message, sessionTicket));
        Intrinsics.m151743i(objCatchExceptionAndThrowNewOne, "message: String, session…dianBuffer.array())\n    }");
        return (String) objCatchExceptionAndThrowNewOne;
    }

    @NotNull
    public static final String getDeviceInfo() {
        return Build.BOARD + Build.BRAND + Build.DEVICE + Build.DISPLAY + Build.MANUFACTURER + Build.MODEL + Build.PRODUCT;
    }
}
