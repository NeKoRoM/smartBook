package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes10.dex */
public final class zzaow {
    public static long zza(ByteBuffer byteBuffer) {
        zzg(byteBuffer);
        return zze(byteBuffer, byteBuffer.position() + 16);
    }

    public static long zzb(ByteBuffer byteBuffer) {
        zzg(byteBuffer);
        return zze(byteBuffer, byteBuffer.position() + 12);
    }

    static Pair zzc(RandomAccessFile randomAccessFile) throws IOException {
        if (randomAccessFile.length() < 22) {
            return null;
        }
        Pair pairZzf = zzf(randomAccessFile, 0);
        return pairZzf != null ? pairZzf : zzf(randomAccessFile, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
    }

    public static void zzd(ByteBuffer byteBuffer, long j3) {
        zzg(byteBuffer);
        int iPosition = byteBuffer.position() + 16;
        if (j3 >= 0 && j3 <= 4294967295L) {
            byteBuffer.putInt(byteBuffer.position() + iPosition, (int) j3);
            return;
        }
        throw new IllegalArgumentException("uint32 value of out range: " + j3);
    }

    private static long zze(ByteBuffer byteBuffer, int i3) {
        return ((long) byteBuffer.getInt(i3)) & 4294967295L;
    }

    private static Pair zzf(RandomAccessFile randomAccessFile, int i3) throws IOException {
        int i4;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i3, (-22) + length)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        zzg(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity >= 22) {
            int i5 = iCapacity - 22;
            int iMin = Math.min(i5, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            int i6 = 0;
            while (true) {
                if (i6 >= iMin) {
                    i4 = -1;
                    break;
                }
                i4 = i5 - i6;
                if (byteBufferAllocate.getInt(i4) == 101010256 && ((char) byteBufferAllocate.getShort(i4 + 20)) == i6) {
                    break;
                }
                i6++;
            }
        } else {
            i4 = -1;
            break;
        }
        if (i4 == -1) {
            return null;
        }
        byteBufferAllocate.position(i4);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) i4)));
    }

    private static void zzg(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }
}
