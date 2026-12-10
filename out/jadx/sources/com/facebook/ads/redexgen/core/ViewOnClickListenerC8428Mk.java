package com.facebook.ads.redexgen.core;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mk */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8428Mk implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C8430Mm A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 108);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{124, 120, 116, 114, 112};
    }

    public ViewOnClickListenerC8428Mk(C8430Mm c8430Mm) {
        this.A00 = c8430Mm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A06.getCTAButton().A09(A00(0, 5, 121));
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
