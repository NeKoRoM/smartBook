package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class AesFlushingCipher {

    /* JADX INFO: renamed from: a */
    private final Cipher f40036a;

    /* JADX INFO: renamed from: b */
    private final int f40037b;

    /* JADX INFO: renamed from: c */
    private final byte[] f40038c;

    /* JADX INFO: renamed from: d */
    private final byte[] f40039d;

    /* JADX INFO: renamed from: e */
    private int f40040e;

    public AesFlushingCipher(int i3, byte[] bArr, long j3, long j4) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            this.f40036a = cipher;
            int blockSize = cipher.getBlockSize();
            this.f40037b = blockSize;
            this.f40038c = new byte[blockSize];
            this.f40039d = new byte[blockSize];
            int i4 = (int) (j4 % ((long) blockSize));
            cipher.init(i3, new SecretKeySpec(bArr, Util.m32980b1(cipher.getAlgorithm(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)[0]), new IvParameterSpec(m33109b(j3, j4 / ((long) blockSize))));
            if (i4 != 0) {
                m33112e(new byte[i4], 0, i4);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e3) {
            throw new RuntimeException(e3);
        }
    }

    public AesFlushingCipher(int i3, byte[] bArr, String str, long j3) {
        this(i3, bArr, m33108a(str), j3);
    }

    /* JADX INFO: renamed from: a */
    private static long m33108a(String str) {
        long j3 = 0;
        if (str == null) {
            return 0L;
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            long jCharAt = j3 ^ ((long) str.charAt(i3));
            j3 = jCharAt + (jCharAt << 1) + (jCharAt << 4) + (jCharAt << 5) + (jCharAt << 7) + (jCharAt << 8) + (jCharAt << 40);
        }
        return j3;
    }

    /* JADX INFO: renamed from: b */
    private byte[] m33109b(long j3, long j4) {
        return ByteBuffer.allocate(16).putLong(j3).putLong(j4).array();
    }

    /* JADX INFO: renamed from: c */
    private int m33110c(byte[] bArr, int i3, int i4, byte[] bArr2, int i5) {
        try {
            return this.f40036a.update(bArr, i3, i4, bArr2, i5);
        } catch (ShortBufferException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m33111d(byte[] bArr, int i3, int i4, byte[] bArr2, int i5) {
        int i6 = i3;
        do {
            int i7 = this.f40040e;
            if (i7 <= 0) {
                int iM33110c = m33110c(bArr, i6, i4, bArr2, i5);
                if (i4 == iM33110c) {
                    return;
                }
                int i8 = i4 - iM33110c;
                int i9 = 0;
                Assertions.m32646g(i8 < this.f40037b);
                int i10 = i5 + iM33110c;
                int i11 = this.f40037b - i8;
                this.f40040e = i11;
                Assertions.m32646g(m33110c(this.f40038c, 0, i11, this.f40039d, 0) == this.f40037b);
                while (i9 < i8) {
                    bArr2[i10] = this.f40039d[i9];
                    i9++;
                    i10++;
                }
                return;
            }
            bArr2[i5] = (byte) (bArr[i6] ^ this.f40039d[this.f40037b - i7]);
            i5++;
            i6++;
            this.f40040e = i7 - 1;
            i4--;
        } while (i4 != 0);
    }

    /* JADX INFO: renamed from: e */
    public void m33112e(byte[] bArr, int i3, int i4) {
        m33111d(bArr, i3, i4, bArr, i3);
    }
}
