package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7920EC implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ C7927EL A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-54, -20, -3, -14, -8, -9, -87, -17, -14, -11, -18, -87, -11, -8, -22, -19, -14, -9, -16, -87, -17, -22, -14, -11, -18, -19, -73, -53, -10, -2, -11, -13, -10, -24, -21, -44, -24, -11, -24, -18, -20, -7};
    }

    public RunnableC7920EC(C7927EL c7927el) {
        this.A00 = c7927el;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        DownloadAction[] actions;
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            try {
                actions = this.A00.A09.A03(this.A00.A0E);
            } catch (Throwable th) {
                Log.e(A00(27, 15, 45), A00(0, 27, 47), th);
                actions = new DownloadAction[0];
            }
            this.A00.A07.post(new RunnableC7919EB(this, actions));
        } catch (Throwable th2) {
            AbstractC8286KQ.A00(th2, this);
        }
    }
}
