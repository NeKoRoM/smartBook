package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes13.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class Striped64 extends Number {

    /* JADX INFO: renamed from: f */
    static final ThreadLocal f86341f = new ThreadLocal();

    /* JADX INFO: renamed from: g */
    static final Random f86342g = new Random();

    /* JADX INFO: renamed from: h */
    static final int f86343h = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: i */
    private static final Unsafe f86344i;

    /* JADX INFO: renamed from: j */
    private static final long f86345j;

    /* JADX INFO: renamed from: k */
    private static final long f86346k;

    /* JADX INFO: renamed from: b */
    volatile transient Cell[] f86347b;

    /* JADX INFO: renamed from: c */
    volatile transient long f86348c;

    /* JADX INFO: renamed from: d */
    volatile transient int f86349d;

    /* JADX INFO: loaded from: classes10.dex */
    static final class Cell {

        /* JADX INFO: renamed from: b */
        private static final Unsafe f86350b;

        /* JADX INFO: renamed from: c */
        private static final long f86351c;

        /* JADX INFO: renamed from: a */
        volatile long f86352a;

        static {
            try {
                Unsafe unsafeM79587g = Striped64.m79587g();
                f86350b = unsafeM79587g;
                f86351c = unsafeM79587g.objectFieldOffset(Cell.class.getDeclaredField("a"));
            } catch (Exception e3) {
                throw new Error(e3);
            }
        }

        Cell(long j3) {
            this.f86352a = j3;
        }

        /* JADX INFO: renamed from: a */
        final boolean m79592a(long j3, long j4) {
            return f86350b.compareAndSwapLong(this, f86351c, j3, j4);
        }
    }

    static {
        try {
            Unsafe unsafeM79587g = m79587g();
            f86344i = unsafeM79587g;
            f86345j = unsafeM79587g.objectFieldOffset(Striped64.class.getDeclaredField("c"));
            f86346k = unsafeM79587g.objectFieldOffset(Striped64.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
        } catch (Exception e3) {
            throw new Error(e3);
        }
    }

    Striped64() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static Unsafe m79587g() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e3) {
                throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.cache.Striped64.1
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

    /* JADX INFO: renamed from: d */
    final boolean m79588d(long j3, long j4) {
        return f86344i.compareAndSwapLong(this, f86345j, j3, j4);
    }

    /* JADX INFO: renamed from: e */
    final boolean m79589e() {
        return f86344i.compareAndSwapInt(this, f86346k, 0, 1);
    }

    /* JADX INFO: renamed from: f */
    abstract long mo79581f(long j3, long j4);

    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX INFO: renamed from: i */
    final void m79590i(long j3, int[] iArr, boolean z2) {
        int iNextInt;
        int[] iArr2;
        boolean z3;
        int length;
        boolean z4;
        int length2;
        if (iArr == null) {
            iArr2 = new int[1];
            f86341f.set(iArr2);
            iNextInt = f86342g.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr2[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
            iArr2 = iArr;
        }
        int i3 = iNextInt;
        boolean z5 = false;
        boolean z6 = z2;
        while (true) {
            Cell[] cellArr = this.f86347b;
            if (cellArr != null && (length = cellArr.length) > 0) {
                Cell cell = cellArr[(length - 1) & i3];
                if (cell == null) {
                    if (this.f86349d == 0) {
                        Cell cell2 = new Cell(j3);
                        if (this.f86349d == 0 && m79589e()) {
                            try {
                                Cell[] cellArr2 = this.f86347b;
                                if (cellArr2 == null || (length2 = cellArr2.length) <= 0) {
                                    z4 = false;
                                } else {
                                    int i4 = (length2 - 1) & i3;
                                    if (cellArr2[i4] == null) {
                                        cellArr2[i4] = cell2;
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                                this.f86349d = 0;
                                if (z4) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.f86349d = 0;
                                throw th;
                            }
                        }
                    }
                    z5 = false;
                    int i5 = i3 ^ (i3 << 13);
                    int i6 = i5 ^ (i5 >>> 17);
                    i3 = i6 ^ (i6 << 5);
                    iArr2[0] = i3;
                } else {
                    if (z6) {
                        long j4 = cell.f86352a;
                        if (cell.m79592a(j4, mo79581f(j4, j3))) {
                            return;
                        }
                        if (length >= f86343h || this.f86347b != cellArr) {
                            z5 = false;
                        } else if (!z5) {
                            z5 = true;
                        } else if (this.f86349d == 0 && m79589e()) {
                            try {
                                if (this.f86347b == cellArr) {
                                    Cell[] cellArr3 = new Cell[length << 1];
                                    for (int i7 = 0; i7 < length; i7++) {
                                        cellArr3[i7] = cellArr[i7];
                                    }
                                    this.f86347b = cellArr3;
                                }
                                this.f86349d = 0;
                                z5 = false;
                            } catch (Throwable th2) {
                                this.f86349d = 0;
                                throw th2;
                            }
                        }
                    } else {
                        z6 = true;
                    }
                    int i8 = i3 ^ (i3 << 13);
                    int i9 = i8 ^ (i8 >>> 17);
                    i3 = i9 ^ (i9 << 5);
                    iArr2[0] = i3;
                }
            } else if (this.f86349d == 0 && this.f86347b == cellArr && m79589e()) {
                try {
                    if (this.f86347b == cellArr) {
                        Cell[] cellArr4 = new Cell[2];
                        cellArr4[i3 & 1] = new Cell(j3);
                        this.f86347b = cellArr4;
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.f86349d = 0;
                    if (z3) {
                        return;
                    }
                } catch (Throwable th3) {
                    this.f86349d = 0;
                    throw th3;
                }
            } else {
                long j5 = this.f86348c;
                if (m79588d(j5, mo79581f(j5, j3))) {
                    return;
                }
            }
        }
    }
}
