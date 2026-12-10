package com.facebook.ads.redexgen.core;

import android.view.View;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8556Oo implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C7766BY A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Utf8.REPLACEMENT_BYTE, 59, 55, 49, 51};
    }

    public ViewOnClickListenerC8556Oo(C7766BY c7766by) {
        this.A00 = c7766by;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.getCtaButton().A09(A00(0, 5, 54));
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
