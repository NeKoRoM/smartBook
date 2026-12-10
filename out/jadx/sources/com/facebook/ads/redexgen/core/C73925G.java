package com.facebook.ads.redexgen.core;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5G */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C73925G extends Thread {
    public static byte[] A07;
    public static final String A08;
    public final int A00;
    public final Handler A01;
    public final C73945I A02;
    public final C9237Zs A03;
    public final Runnable A04;
    public volatile long A05;
    public volatile boolean A06;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A07 = new byte[]{103, 99, Ascii.f52482FF, 96, 111, 115, Ascii.f52482FF, 101, 68, 85, 68, 66, 85, 78, 83, 10, 8, 3, 8, Ascii.f52492US, 4, Ascii.f52490SO};
    }

    static {
        A02();
        A08 = C73925G.class.getName();
    }

    public C73925G(C9237Zs c9237Zs, C73945I c73945i) {
        this(c9237Zs, c73945i, C8187Im.A08(c9237Zs));
    }

    public C73925G(C9237Zs c9237Zs, C73945I c73945i, int i3) {
        this.A01 = new Handler(Looper.getMainLooper());
        this.A04 = new Runnable() { // from class: com.facebook.ads.redexgen.X.5F
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (AbstractC8286KQ.A02(this)) {
                    return;
                }
                try {
                    this.A00.A05 = 0L;
                    this.A00.A06 = false;
                } catch (Throwable th) {
                    AbstractC8286KQ.A00(th, this);
                }
            }
        };
        this.A05 = 0L;
        this.A06 = false;
        setName(A01(0, 15, 68));
        this.A00 = i3;
        this.A03 = c9237Zs;
        this.A02 = c73945i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            long j3 = this.A00;
            while (!isInterrupted()) {
                long interval = this.A05;
                boolean z2 = interval == 0;
                this.A05 = j3;
                if (z2) {
                    this.A01.post(this.A04);
                }
                try {
                    Thread.sleep(j3);
                    long interval2 = this.A05;
                    if (interval2 != 0 && !this.A06 && !Debug.isDebuggerConnected()) {
                        if (this.A02.A05()) {
                            this.A03.A07().AA0(A01(15, 7, 8), AbstractC75628E.A1D, new C75638F(this.A02.A04()));
                        }
                        this.A06 = true;
                    }
                } catch (InterruptedException unused) {
                    BuildConfigApi.isDebug();
                    return;
                }
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
