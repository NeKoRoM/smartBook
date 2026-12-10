package com.facebook.ads.redexgen.core;

import android.view.View;
import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.PM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8590PM implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ AbstractC7757BP A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{36, Ascii.ETB, Ascii.DC2, 19, Ascii.f52484GS};
    }

    public ViewOnClickListenerC8590PM(AbstractC7757BP abstractC7757BP) {
        this.A00 = abstractC7757BP;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.getCtaButton().A09(A00(0, 5, BuildConfig.API_LEVEL));
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
