package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import okio.Segment;

/* JADX INFO: loaded from: classes14.dex */
public final class zzgce {
    static {
        new zzgcc();
    }

    public static InputStream zza(InputStream inputStream, long j3) {
        return new zzgcd(inputStream, j3);
    }

    public static byte[] zzb(InputStream inputStream) throws IOException {
        inputStream.getClass();
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int iHighestOneBit = Integer.highestOneBit(0);
        int iMin = Math.min(Segment.SIZE, Math.max(128, iHighestOneBit + iHighestOneBit));
        int i3 = 0;
        while (i3 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i3);
            byte[] bArr = new byte[iMin2];
            arrayDeque.add(bArr);
            int i4 = 0;
            while (i4 < iMin2) {
                int i5 = inputStream.read(bArr, i4, iMin2 - i4);
                if (i5 == -1) {
                    return zzc(arrayDeque, i3);
                }
                i4 += i5;
                i3 += i5;
            }
            iMin = zzgcr.zze(((long) iMin) * ((long) (iMin < 4096 ? 4 : 2)));
        }
        if (inputStream.read() == -1) {
            return zzc(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    private static byte[] zzc(Queue queue, int i3) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) queue.remove();
        int length = bArr.length;
        if (length == i3) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
        int i4 = i3 - length;
        while (i4 > 0) {
            byte[] bArr2 = (byte[]) queue.remove();
            int iMin = Math.min(i4, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i3 - i4, iMin);
            i4 -= iMin;
        }
        return bArrCopyOf;
    }
}
