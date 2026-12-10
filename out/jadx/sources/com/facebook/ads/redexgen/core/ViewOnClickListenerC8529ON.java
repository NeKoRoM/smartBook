package com.facebook.ads.redexgen.core;

import android.view.View;
import com.json.InterfaceC13347c3;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ON */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8529ON implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C7767BZ A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{61, 48, 43, 44, 54};
    }

    public ViewOnClickListenerC8529ON(C7767BZ c7767bz) {
        this.A00 = c7767bz;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.getCtaButton().A09(A00(0, 5, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL));
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
