package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mh */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8425Mh implements Runnable {
    public static byte[] A01;
    public static String[] A02 = {"JeM6kmZAAg", "yJwYoPJztMSqfbMPjoq6sPzsNl0d2Qkw", "1vq6MwLSZBl2WPzhpozbGLZi9rrad1f9", "vjzuY9RuACrmk67MWB8bQQLqhnnjvlnw", "kHeV6GAm5S3szdTA016nUt4W7GUOLctP", "rR76lLTsWYWDKlm4eMbeJOmHt8WwoEDS", "9YmMINBhFsFgZ71fMaPUEV5EHdzCcqYn", "A0SJ2dkt1ZSdfCokN2Yc1r5dcbPSTFSd"};
    public final /* synthetic */ C7784Bs A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            int i7 = (bArrCopyOfRange[i6] ^ i5) ^ 31;
            if (A02[5].charAt(14) != 'm') {
                throw new RuntimeException();
            }
            A02[1] = "mB4Y7S7yqXGV2GUhso5SlG9iabxazBAS";
            bArrCopyOfRange[i6] = (byte) i7;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{58, 5, 8, 9, 3, 60, 0, Ascii.f52480CR, Ascii.NAK, Ascii.f52490SO, Ascii.f52480CR, Ascii.f52489SI, 7, 41, Ascii.f52488RS, Ascii.f52488RS, 3, Ascii.f52488RS};
    }

    static {
        A01();
    }

    public RunnableC8425Mh(C7784Bs c7784Bs) {
        this.A00 = c7784Bs;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A00.A06.A0Z(10);
            ((AbstractC8424Mg) this.A00.A00).A01.A0E().A3L(A00(0, 18, BuildConfig.API_LEVEL));
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
