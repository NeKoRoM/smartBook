package com.facebook.ads.redexgen.core;

import android.view.View;
import com.json.InterfaceC13347c3;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qb */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8667Qb implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C8834TJ A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{56, 51, 57, 62, 60, 47, 57, 46};
    }

    public ViewOnClickListenerC8667Qb(C8834TJ c8834tj) {
        this.A00 = c8834tj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (this.A00.A02 == null) {
                return;
            }
            this.A00.A02.A09(A00(0, 8, InterfaceC13347c3.d.b.f99513d));
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
