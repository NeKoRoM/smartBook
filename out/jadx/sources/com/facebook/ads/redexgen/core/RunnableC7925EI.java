package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RunnableC7925EI implements Runnable {
    public static byte[] A08;
    public static String[] A09 = {"SBHD4zyCYYuTUtdzO3ruR5mHrnxwLuRg", "0EP9Msc9I8tfBL5U", "frMW", "PP35trxuF6uAvu7ZSNEnPeX", "VFIryW0SGhW14tSFNmX0iOPyizAkcqk5", "WaXRugEVfO2gUoq5HkQlmshQZztZ0bV7", "8EMSMi8y13usURdU6tUq33FsQcblZb5N", "G58b"};
    public Thread A00;
    public Throwable A01;
    public final int A02;
    public final int A03;
    public final DownloadAction A04;
    public final C7927EL A05;
    public volatile int A06;
    public volatile InterfaceC7928EP A07;

    public static String A07(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A08 = new byte[]{17, 58, 34, 59, 57, 58, 52, 49, 117, 48, 39, 39, 58, 39, 123, 117, 7, 48, 33, 39, 44, 117, Ascii.f52488RS, 41, Utf8.REPLACEMENT_BYTE, 41, 56, 108, 41, 62, 62, 35, 62, 108, 47, 35, 57, 34, 56, 98, 108, 40, 35, 59, 34, 32, 35, 45, 40, 41, 40, Ascii.f52490SO, 53, 56, 41, Utf8.REPLACEMENT_BYTE, 108, 113, 108, 17, 54, 45, 50, 50, 43, 44, 37, 51, 6, Ascii.DC4, Ascii.f52482FF, 71, Ascii.f52490SO, Ascii.DC4, 71, Ascii.DC4, 19, 6, Ascii.NAK, 19, 2, 3};
    }

    static {
        A0C();
    }

    public RunnableC7925EI(int i3, C7927EL c7927el, DownloadAction downloadAction, int i4) {
        this.A02 = i3;
        this.A05 = c7927el;
        this.A04 = downloadAction;
        this.A06 = 0;
        this.A03 = i4;
    }

    public /* synthetic */ RunnableC7925EI(int i3, C7927EL c7927el, DownloadAction downloadAction, int i4, RunnableC7918EA runnableC7918EA) {
        this(i3, c7927el, downloadAction, i4);
    }

    private final float A00() {
        if (this.A07 != null) {
            return this.A07.A7C();
        }
        return -1.0f;
    }

    private int A01() {
        switch (this.A06) {
            case 5:
                return 0;
            case 6:
            case 7:
                return 1;
            default:
                return this.A06;
        }
    }

    private int A02(int i3) {
        return Math.min((i3 - 1) * 1000, 5000);
    }

    private final long A05() {
        if (this.A07 != null) {
            return this.A07.A7D();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08() {
        if (!A0H(0, 5)) {
            if (!A0H(1, 6)) {
                return;
            }
            A09();
            return;
        }
        this.A05.A07.post(new RunnableC7923EF(this));
    }

    private void A09() {
        if (this.A07 != null) {
            this.A07.cancel();
        }
        Thread thread = this.A00;
        String[] strArr = A09;
        if (strArr[5].charAt(29) != strArr[6].charAt(29)) {
            throw new RuntimeException();
        }
        A09[0] = "31KUupLpNWlzA2pg81mOKO8sRWUw8DLv";
        thread.interrupt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A() {
        if (A0H(0, 1)) {
            this.A00 = new Thread(this);
            this.A00.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B() {
        if (A0H(1, 7)) {
            if (A09[0].charAt(16) == '7') {
                throw new RuntimeException();
            }
            A09[1] = "XoPzbYQ3";
            C7927EL.A0K(A07(59, 8, 104), this);
            this.A00.interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0G() {
        return this.A06 == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0H(int i3, int i4) {
        return A0I(i3, i4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0I(int i3, int i4, Throwable th) {
        if (this.A06 != i3) {
            return false;
        }
        this.A06 = i4;
        this.A01 = th;
        if (!(this.A06 != A01())) {
            this.A05.A0F(this);
        }
        return true;
    }

    public final C7926EK A0M() {
        return new C7926EK(this.A02, this.A04, A01(), A00(), A05(), this.A01, null);
    }

    public final boolean A0N() {
        if (this.A06 == 5 || this.A06 == 1 || this.A06 == 7) {
            return true;
        }
        int i3 = this.A06;
        if (A09[4].charAt(18) == '0') {
            throw new RuntimeException();
        }
        String[] strArr = A09;
        strArr[5] = "60RqioC1jfEvrRIwJ1QlUWR9MPqv8biv";
        strArr[6] = "zPUM17gHICdR7z9f43U91xptyEezmbbR";
        return i3 == 6;
    }

    public final boolean A0O() {
        return this.A06 == 4 || this.A06 == 2 || this.A06 == 3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            C7927EL.A0K(A07(67, 15, 77), this);
            Throwable finalError = null;
            try {
                this.A07 = this.A04.A07(this.A05.A0A);
                if (this.A04.A03) {
                    this.A07.remove();
                } else {
                    int i3 = 0;
                    long j3 = -1;
                    while (!Thread.interrupted()) {
                        try {
                            this.A07.A5Z();
                            break;
                        } catch (IOException e3) {
                            long jA7D = this.A07.A7D();
                            if (jA7D != j3) {
                                C7927EL.A0K(A07(22, 37, 102) + jA7D, this);
                                j3 = jA7D;
                                i3 = 0;
                            }
                            if (this.A06 != 1 || (i3 = i3 + 1) > this.A03) {
                                throw e3;
                            }
                            C7927EL.A0K(A07(0, 22, 127) + i3, this);
                            Thread.sleep(A02(i3));
                        }
                    }
                }
            } catch (Throwable th) {
                finalError = th;
            }
            this.A05.A07.post(new RunnableC7924EG(this, finalError));
        } catch (Throwable th2) {
            AbstractC8286KQ.A00(th2, this);
            if (A09[1].length() == 11) {
                throw new RuntimeException();
            }
            A09[3] = "IZEYUhzwAcWwMrWBxMbEfz8";
        }
    }

    public final String toString() {
        return super.toString();
    }
}
