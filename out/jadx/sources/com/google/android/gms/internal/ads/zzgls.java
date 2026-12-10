package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes5.dex */
abstract class zzgls {
    int[] zza;
    private final int zzb;

    public zzgls(byte[] bArr, int i3) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.zza = zzglq.zze(bArr);
        this.zzb = i3;
    }

    abstract int zza();

    abstract int[] zzb(int[] iArr, int i3);

    final ByteBuffer zzc(byte[] bArr, int i3) {
        int[] iArrZzb = zzb(zzglq.zze(bArr), i3);
        int[] iArr = (int[]) iArrZzb.clone();
        zzglq.zzc(iArr);
        for (int i4 = 0; i4 < 16; i4++) {
            iArrZzb[i4] = iArrZzb[i4] + iArr[i4];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrZzb, 0, 16);
        return byteBufferOrder;
    }

    public final byte[] zzd(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        if (bArr.length != zza()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + zza());
        }
        int iRemaining = byteBuffer.remaining();
        int i3 = iRemaining / 64;
        for (int i4 = 0; i4 < i3 + 1; i4++) {
            ByteBuffer byteBufferZzc = zzc(bArr, this.zzb + i4);
            if (i4 == i3) {
                zzgvu.zza(byteBufferAllocate, byteBuffer, byteBufferZzc, iRemaining % 64);
            } else {
                zzgvu.zza(byteBufferAllocate, byteBuffer, byteBufferZzc, 64);
            }
        }
        return byteBufferAllocate.array();
    }
}
