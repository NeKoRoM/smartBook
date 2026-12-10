package com.google.common.hash;

import com.google.common.annotations.GwtIncompatible;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes13.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
abstract class Striped64 extends Number {

    /* JADX INFO: renamed from: f */
    static final ThreadLocal f87747f = new ThreadLocal();

    /* JADX INFO: renamed from: g */
    static final Random f87748g = new Random();

    /* JADX INFO: renamed from: h */
    static final int f87749h = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: i */
    private static final Unsafe f87750i;

    /* JADX INFO: renamed from: j */
    private static final long f87751j;

    /* JADX INFO: renamed from: k */
    private static final long f87752k;

    /* JADX INFO: renamed from: b */
    volatile transient Cell[] f87753b;

    /* JADX INFO: renamed from: c */
    volatile transient long f87754c;

    /* JADX INFO: renamed from: d */
    volatile transient int f87755d;

    static final class Cell {

        /* JADX INFO: renamed from: b */
        private static final Unsafe f87756b;

        /* JADX INFO: renamed from: c */
        private static final long f87757c;

        /* JADX INFO: renamed from: a */
        volatile long f87758a;

        static {
            try {
                Unsafe unsafeM81509b = Striped64.m81509b();
                f87756b = unsafeM81509b;
                f87757c = unsafeM81509b.objectFieldOffset(Cell.class.getDeclaredField("a"));
            } catch (Exception e3) {
                throw new Error(e3);
            }
        }
    }

    static {
        try {
            Unsafe unsafeM81509b = m81509b();
            f87750i = unsafeM81509b;
            f87751j = unsafeM81509b.objectFieldOffset(Striped64.class.getDeclaredField("c"));
            f87752k = unsafeM81509b.objectFieldOffset(Striped64.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
        } catch (Exception e3) {
            throw new Error(e3);
        }
    }

    Striped64() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static Unsafe m81509b() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e3) {
                throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.hash.Striped64.1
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
