package com.google.common.primitives;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Comparator;
import java.util.Objects;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class UnsignedBytes {

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static class LexicographicalComparatorHolder {

        /* JADX INFO: renamed from: a */
        static final String f88128a = LexicographicalComparatorHolder.class.getName().concat("$UnsafeComparator");

        /* JADX INFO: renamed from: b */
        static final Comparator f88129b = m81764a();

        /* JADX INFO: loaded from: classes11.dex */
        enum PureJavaComparator implements Comparator<byte[]> {
            INSTANCE;

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public int compare(byte[] bArr, byte[] bArr2) {
                int iMin = Math.min(bArr.length, bArr2.length);
                for (int i3 = 0; i3 < iMin; i3++) {
                    int iM81761b = UnsignedBytes.m81761b(bArr[i3], bArr2[i3]);
                    if (iM81761b != 0) {
                        return iM81761b;
                    }
                }
                return bArr.length - bArr2.length;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @VisibleForTesting
        enum UnsafeComparator implements Comparator<byte[]> {
            INSTANCE;


            /* JADX INFO: renamed from: c */
            static final boolean f88133c = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);

            /* JADX INFO: renamed from: d */
            static final Unsafe f88134d;

            /* JADX INFO: renamed from: f */
            static final int f88135f;

            static {
                Unsafe unsafeM81768c = m81768c();
                f88134d = unsafeM81768c;
                int iArrayBaseOffset = unsafeM81768c.arrayBaseOffset(byte[].class);
                f88135f = iArrayBaseOffset;
                if (!"64".equals(System.getProperty("sun.arch.data.model")) || iArrayBaseOffset % 8 != 0 || unsafeM81768c.arrayIndexScale(byte[].class) != 1) {
                    throw new Error();
                }
            }

            /* JADX INFO: renamed from: c */
            private static Unsafe m81768c() {
                try {
                    try {
                        return Unsafe.getUnsafe();
                    } catch (PrivilegedActionException e3) {
                        throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
                    }
                } catch (SecurityException unused) {
                    return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.primitives.UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.1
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

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public int compare(byte[] bArr, byte[] bArr2) {
                int iMin = Math.min(bArr.length, bArr2.length);
                int i3 = iMin & (-8);
                int i4 = 0;
                while (i4 < i3) {
                    Unsafe unsafe = f88134d;
                    int i5 = f88135f;
                    long j3 = i4;
                    long j4 = unsafe.getLong(bArr, ((long) i5) + j3);
                    long j5 = unsafe.getLong(bArr2, ((long) i5) + j3);
                    if (j4 != j5) {
                        if (f88133c) {
                            return UnsignedLongs.m81781a(j4, j5);
                        }
                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4 ^ j5) & (-8);
                        return ((int) ((j4 >>> iNumberOfTrailingZeros) & 255)) - ((int) ((j5 >>> iNumberOfTrailingZeros) & 255));
                    }
                    i4 += 8;
                }
                while (i4 < iMin) {
                    int iM81761b = UnsignedBytes.m81761b(bArr[i4], bArr2[i4]);
                    if (iM81761b != 0) {
                        return iM81761b;
                    }
                    i4++;
                }
                return bArr.length - bArr2.length;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
            }
        }

        /* JADX INFO: renamed from: a */
        static Comparator m81764a() {
            try {
                Object[] enumConstants = Class.forName(f88128a).getEnumConstants();
                Objects.requireNonNull(enumConstants);
                return (Comparator) enumConstants[0];
            } catch (Throwable unused) {
                return UnsignedBytes.m81762c();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte m81760a(long j3) {
        Preconditions.m79295i((j3 >> 8) == 0, "out of range: %s", j3);
        return (byte) j3;
    }

    /* JADX INFO: renamed from: b */
    public static int m81761b(byte b3, byte b4) {
        return m81763d(b3) - m81763d(b4);
    }

    /* JADX INFO: renamed from: c */
    static Comparator m81762c() {
        return LexicographicalComparatorHolder.PureJavaComparator.INSTANCE;
    }

    /* JADX INFO: renamed from: d */
    public static int m81763d(byte b3) {
        return b3 & 255;
    }
}
