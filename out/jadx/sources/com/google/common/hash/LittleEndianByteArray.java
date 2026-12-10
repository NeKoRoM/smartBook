package com.google.common.hash;

import com.google.common.primitives.Longs;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes6.dex */
@ElementTypesAreNonnullByDefault
final class LittleEndianByteArray {

    /* JADX INFO: renamed from: a */
    private static final LittleEndianBytes f87695a;

    /* JADX INFO: loaded from: classes14.dex */
    private enum JavaLittleEndianBytes implements LittleEndianBytes {
        INSTANCE { // from class: com.google.common.hash.LittleEndianByteArray.JavaLittleEndianBytes.1
            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            /* JADX INFO: renamed from: a */
            public long mo81473a(byte[] bArr, int i3) {
                return Longs.m81731d(bArr[i3 + 7], bArr[i3 + 6], bArr[i3 + 5], bArr[i3 + 4], bArr[i3 + 3], bArr[i3 + 2], bArr[i3 + 1], bArr[i3]);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private interface LittleEndianBytes {
        /* JADX INFO: renamed from: a */
        long mo81473a(byte[] bArr, int i3);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private enum UnsafeByteArray implements LittleEndianBytes {
        UNSAFE_LITTLE_ENDIAN { // from class: com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.1
            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            /* JADX INFO: renamed from: a */
            public long mo81473a(byte[] bArr, int i3) {
                return UnsafeByteArray.f87700d.getLong(bArr, ((long) i3) + ((long) UnsafeByteArray.f87701f));
            }
        },
        UNSAFE_BIG_ENDIAN { // from class: com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.2
            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            /* JADX INFO: renamed from: a */
            public long mo81473a(byte[] bArr, int i3) {
                return Long.reverseBytes(UnsafeByteArray.f87700d.getLong(bArr, ((long) i3) + ((long) UnsafeByteArray.f87701f)));
            }
        };


        /* JADX INFO: renamed from: d */
        private static final Unsafe f87700d;

        /* JADX INFO: renamed from: f */
        private static final int f87701f;

        static {
            Unsafe unsafeM81477e = m81477e();
            f87700d = unsafeM81477e;
            f87701f = unsafeM81477e.arrayBaseOffset(byte[].class);
            if (unsafeM81477e.arrayIndexScale(byte[].class) != 1) {
                throw new AssertionError();
            }
        }

        /* JADX INFO: renamed from: e */
        private static Unsafe m81477e() {
            try {
                try {
                    return Unsafe.getUnsafe();
                } catch (PrivilegedActionException e3) {
                    throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
                }
            } catch (SecurityException unused) {
                return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.3
                    @Override // java.security.PrivilegedExceptionAction
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Unsafe run() throws IllegalAccessException {
                        for (Field field : Unsafe.class.getDeclaredFields()) {
                            field.setAccessible(true);
                            Object obj = field.get(null);
                            if (Unsafe.class.isInstance(obj)) {
                                return (Unsafe) Unsafe.class.cast(obj);
                            }
                        }
                        throw new NoSuchFieldError("the Unsafe");
                    }
                });
            }
        }
    }

    static {
        LittleEndianBytes littleEndianBytes = JavaLittleEndianBytes.INSTANCE;
        try {
            if ("amd64".equals(System.getProperty("os.arch"))) {
                littleEndianBytes = ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) ? UnsafeByteArray.UNSAFE_LITTLE_ENDIAN : UnsafeByteArray.UNSAFE_BIG_ENDIAN;
            }
        } catch (Throwable unused) {
        }
        f87695a = littleEndianBytes;
    }

    /* JADX INFO: renamed from: a */
    static int m81469a(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: b */
    static long m81470b(byte[] bArr, int i3) {
        return f87695a.mo81473a(bArr, i3);
    }

    /* JADX INFO: renamed from: c */
    static long m81471c(byte[] bArr, int i3, int i4) {
        int iMin = Math.min(i4, 8);
        long j3 = 0;
        for (int i5 = 0; i5 < iMin; i5++) {
            j3 |= (((long) bArr[i3 + i5]) & 255) << (i5 * 8);
        }
        return j3;
    }
}
