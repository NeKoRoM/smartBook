package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.M6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ThreadFactoryC8388M6 implements ThreadFactory {
    public static byte[] A02;
    public final AtomicLong A01 = new AtomicLong();
    public int A00 = Thread.currentThread().getPriority();

    static {
        A02();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 92);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Ascii.f52481EM, Ascii.NAK, Ascii.ETB, 84, Ascii.f52483FS, Ascii.ESC, Ascii.f52481EM, Ascii.f52492US, Ascii.CAN, Ascii.NAK, Ascii.NAK, 17, 84, Ascii.ESC, Ascii.f52488RS, 9, 90, Ascii.f52490SO, Ascii.DC2, 8, Ascii.f52492US, Ascii.ESC, Ascii.f52488RS, 87, 95, Ascii.f52488RS, 90, 95, Ascii.f52490SO, 60, 90, 95, 70, Ascii.f52490SO, 46};
    }

    private final String A00() {
        return String.format(Locale.US, A01(0, 35, 38), Long.valueOf(this.A01.incrementAndGet()), Long.valueOf(System.currentTimeMillis()));
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(null, runnable, A00(), 0L);
        thread.setPriority(this.A00);
        return thread;
    }
}
