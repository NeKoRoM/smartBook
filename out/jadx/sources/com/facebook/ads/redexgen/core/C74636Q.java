package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6Q */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74636Q {
    public static InterfaceC74646R A00;
    public static boolean A01;
    public static byte[] A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 18);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-91, -88, -79, -90, -85, -80, -92, -75, -82};
    }

    static {
        A02();
        A01 = false;
        A00 = null;
    }

    public static void A01() {
        synchronized (C74636Q.class) {
            if (A00 == null) {
                return;
            }
            C75638F c75638f = new C75638F(A00.AFi());
            c75638f.A05(1);
            C9236Zr c9236ZrA00 = AbstractC75307i.A00();
            if (c9236ZrA00 != null) {
                c9236ZrA00.A07().AA0(A00(0, 9, 49), 3401, c75638f);
            }
            A00.reset();
        }
    }

    public static void A03(final long j3) {
        if (j3 > 0) {
            A00 = new C9246a1();
            new Thread(j3) { // from class: com.facebook.ads.redexgen.X.6S
                public final long A00;

                {
                    this.A00 = j3;
                    start();
                }

                /* JADX WARN: Bottom block not found for handler: all -> 0x0011 */
                @Override // java.lang.Thread, java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() throws Throwable {
                    if (AbstractC8286KQ.A02(this)) {
                        return;
                    }
                    while (true) {
                        try {
                            Thread.sleep(this.A00);
                        } catch (InterruptedException unused) {
                        }
                        C74636Q.A01();
                    }
                }
            };
        }
    }
}
