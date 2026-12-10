package com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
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
public final class AesFlushingCipher {
    private final int blockSize;
    private final Cipher cipher;
    private final byte[] flushedBlock;
    private int pendingXorBytes;
    private final byte[] zerosBlock;

    public AesFlushingCipher(int i3, byte[] bArr, long j3, long j4) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            this.cipher = cipher;
            int blockSize = cipher.getBlockSize();
            this.blockSize = blockSize;
            this.zerosBlock = new byte[blockSize];
            this.flushedBlock = new byte[blockSize];
            int i4 = (int) (j4 % ((long) blockSize));
            cipher.init(i3, new SecretKeySpec(bArr, Util.splitAtFirst(cipher.getAlgorithm(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)[0]), new IvParameterSpec(getInitializationVector(j3, j4 / ((long) blockSize))));
            if (i4 != 0) {
                updateInPlace(new byte[i4], 0, i4);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e3) {
            throw new RuntimeException(e3);
        }
    }

    private byte[] getInitializationVector(long j3, long j4) {
        return ByteBuffer.allocate(16).putLong(j3).putLong(j4).array();
    }

    private int nonFlushingUpdate(byte[] bArr, int i3, int i4, byte[] bArr2, int i5) {
        try {
            return this.cipher.update(bArr, i3, i4, bArr2, i5);
        } catch (ShortBufferException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final void update(byte[] bArr, int i3, int i4, byte[] bArr2, int i5) {
        int i6 = i3;
        do {
            int i7 = this.pendingXorBytes;
            if (i7 <= 0) {
                int iNonFlushingUpdate = nonFlushingUpdate(bArr, i6, i4, bArr2, i5);
                if (i4 == iNonFlushingUpdate) {
                    return;
                }
                int i8 = i4 - iNonFlushingUpdate;
                int i9 = 0;
                Assertions.checkState(i8 < this.blockSize);
                int i10 = i5 + iNonFlushingUpdate;
                int i11 = this.blockSize - i8;
                this.pendingXorBytes = i11;
                Assertions.checkState(nonFlushingUpdate(this.zerosBlock, 0, i11, this.flushedBlock, 0) == this.blockSize);
                while (i9 < i8) {
                    bArr2[i10] = this.flushedBlock[i9];
                    i9++;
                    i10++;
                }
                return;
            }
            bArr2[i5] = (byte) (bArr[i6] ^ this.flushedBlock[this.blockSize - i7]);
            i5++;
            i6++;
            this.pendingXorBytes = i7 - 1;
            i4--;
        } while (i4 != 0);
    }

    public final void updateInPlace(byte[] bArr, int i3, int i4) {
        update(bArr, i3, i4, bArr, i3);
    }
}
