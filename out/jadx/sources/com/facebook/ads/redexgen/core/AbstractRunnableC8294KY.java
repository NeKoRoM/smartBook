package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractRunnableC8294KY implements Runnable {
    public static byte[] A01;
    public static final AtomicBoolean A02;
    public static final AtomicBoolean A03;
    public static final AtomicReference<InterfaceC8284KO> A04;
    public final C8282KM A00;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{44, Ascii.f52493VT, Ascii.DLE, Ascii.DLE, Ascii.f52492US, Ascii.f52483FS, Ascii.DC2, Ascii.ESC, 94, Ascii.f52484GS, Ascii.f52482FF, Ascii.ESC, Ascii.f52492US, 10, Ascii.ESC, Ascii.SUB, 80, 94, 42, Ascii.SYN, Ascii.f52482FF, Ascii.ESC, Ascii.f52492US, Ascii.SUB, 68, 94};
    }

    public abstract void A06();

    static {
        A02();
        A02 = new AtomicBoolean();
        A03 = new AtomicBoolean(false);
        A04 = new AtomicReference<>();
    }

    public AbstractRunnableC8294KY() {
        if (A03.get()) {
            this.A00 = C8299Kd.A01(new C8298Kc(A01(0, 26, 94) + Thread.currentThread().getName()));
        } else {
            this.A00 = null;
        }
    }

    public static void A03(boolean z2) {
        A03.set(z2);
    }

    public static void A04(boolean z2, InterfaceC8284KO interfaceC8284KO) {
        A02.set(z2);
        A04.set(interfaceC8284KO);
    }

    public final C8282KM A05() {
        return this.A00;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (A03.get()) {
                C8299Kd.A03(this);
            }
            try {
                A06();
            } catch (Throwable th) {
                if (A02.get()) {
                    AbstractC8301Kf.A00().A9s(IronSourceConstants.BN_INSTANCE_RELOAD_ERROR, th);
                    InterfaceC8284KO interfaceC8284KO = A04.get();
                    if (interfaceC8284KO != null) {
                        interfaceC8284KO.AFg(th, this);
                    }
                } else {
                    throw th;
                }
            }
            if (A03.get()) {
                C8299Kd.A04(this);
            }
        } catch (Throwable th2) {
            AbstractC8286KQ.A00(th2, this);
        }
    }
}
