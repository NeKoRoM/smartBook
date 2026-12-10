package com.google.android.exoplayer2.upstream.crypto;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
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

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class AesFlushingCipher {

    /* JADX INFO: renamed from: a */
    private final Cipher f80354a;

    /* JADX INFO: renamed from: b */
    private final int f80355b;

    /* JADX INFO: renamed from: c */
    private final byte[] f80356c;

    /* JADX INFO: renamed from: d */
    private final byte[] f80357d;

    /* JADX INFO: renamed from: e */
    private int f80358e;

    public AesFlushingCipher(int i3, byte[] bArr, long j3, long j4) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            this.f80354a = cipher;
            int blockSize = cipher.getBlockSize();
            this.f80355b = blockSize;
            this.f80356c = new byte[blockSize];
            this.f80357d = new byte[blockSize];
            int i4 = (int) (j4 % ((long) blockSize));
            cipher.init(i3, new SecretKeySpec(bArr, Util.m74000V0(cipher.getAlgorithm(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)[0]), new IvParameterSpec(m73561b(j3, j4 / ((long) blockSize))));
            if (i4 != 0) {
                m73564e(new byte[i4], 0, i4);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e3) {
            throw new RuntimeException(e3);
        }
    }

    public AesFlushingCipher(int i3, byte[] bArr, String str, long j3) {
        this(i3, bArr, m73560a(str), j3);
    }

    /* JADX INFO: renamed from: a */
    private static long m73560a(String str) {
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
    private byte[] m73561b(long j3, long j4) {
        return ByteBuffer.allocate(16).putLong(j3).putLong(j4).array();
    }

    /* JADX INFO: renamed from: c */
    private int m73562c(byte[] bArr, int i3, int i4, byte[] bArr2, int i5) {
        try {
            return this.f80354a.update(bArr, i3, i4, bArr2, i5);
        } catch (ShortBufferException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m73563d(byte[] bArr, int i3, int i4, byte[] bArr2, int i5) {
        int i6 = i3;
        do {
            int i7 = this.f80358e;
            if (i7 <= 0) {
                int iM73562c = m73562c(bArr, i6, i4, bArr2, i5);
                if (i4 == iM73562c) {
                    return;
                }
                int i8 = i4 - iM73562c;
                int i9 = 0;
                Assertions.m73588g(i8 < this.f80355b);
                int i10 = i5 + iM73562c;
                int i11 = this.f80355b - i8;
                this.f80358e = i11;
                Assertions.m73588g(m73562c(this.f80356c, 0, i11, this.f80357d, 0) == this.f80355b);
                while (i9 < i8) {
                    bArr2[i10] = this.f80357d[i9];
                    i9++;
                    i10++;
                }
                return;
            }
            bArr2[i5] = (byte) (bArr[i6] ^ this.f80357d[this.f80355b - i7]);
            i5++;
            i6++;
            this.f80358e = i7 - 1;
            i4--;
        } while (i4 != 0);
    }

    /* JADX INFO: renamed from: e */
    public void m73564e(byte[] bArr, int i3, int i4) {
        m73563d(bArr, i3, i4, bArr, i3);
    }
}
