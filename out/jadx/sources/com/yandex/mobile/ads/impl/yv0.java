package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.util.Base64;
import com.json.C13327bj;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class yv0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f161578a;

    /* JADX INFO: renamed from: b */
    private final int f161579b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yv0(int i3, @NotNull String publicKey) {
        this(i3, publicKey, 0);
        Intrinsics.m151744j(publicKey, "publicKey");
    }

    private yv0(int i3, String str, int i4) {
        this.f161578a = str;
        this.f161579b = i3;
    }

    /* JADX INFO: renamed from: a */
    private final byte[] m143351a(byte[] bArr, byte[] bArr2, byte[] bArr3, PublicKey publicKey) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr2.length + bArr3.length);
            try {
                byteArrayOutputStream.write(bArr2);
                byteArrayOutputStream.write(bArr3);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.m151743i(byteArray, "toByteArray(...)");
                CloseableKt.m151481a(byteArrayOutputStream, null);
                Cipher cipher = Cipher.getInstance(C13327bj.f99408b);
                C21983lb c21983lb = new C21983lb(AESEncrypter.DEFAULT_ALGORITHM, bArr2, bArr3);
                cipher.init(1, publicKey);
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(bArr.length);
                try {
                    byteArrayOutputStream2.write(ByteBuffer.allocate(4).putInt(this.f161579b).array());
                    byteArrayOutputStream2.write(cipher.doFinal(byteArray));
                    byteArrayOutputStream2.write(c21983lb.m138506a(bArr));
                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                    CloseableKt.m151481a(byteArrayOutputStream2, null);
                    return byteArray2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(byteArrayOutputStream2, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.m151481a(byteArrayOutputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            dl0.m135497b(th5);
            return null;
        }
    }

    @SuppressLint({"TrulyRandom"})
    @Nullable
    /* JADX INFO: renamed from: a */
    public final byte[] m143352a(@NotNull byte[] input) {
        Intrinsics.m151744j(input, "input");
        try {
            byte[] bArrDecode = Base64.decode(this.f161578a, 0);
            if (bArrDecode == null) {
                return null;
            }
            SecureRandom secureRandom = new SecureRandom();
            byte[] bArr = new byte[16];
            byte[] bArr2 = new byte[16];
            secureRandom.nextBytes(bArr2);
            secureRandom.nextBytes(bArr);
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArrDecode));
            Intrinsics.m151741g(publicKeyGeneratePublic);
            return m143351a(input, bArr2, bArr, publicKeyGeneratePublic);
        } catch (Throwable th) {
            dl0.m135497b(th);
            return null;
        }
    }
}
