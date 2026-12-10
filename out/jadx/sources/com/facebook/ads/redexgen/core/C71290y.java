package com.facebook.ads.redexgen.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0y */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C71290y extends BroadcastReceiver {
    public static byte[] A04;
    public InterfaceC9407cf A00;
    public InterfaceC71280x A01;
    public C9237Zs A02;
    public String A03;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{120, 66, 78, 76, Ascii.f52489SI, 71, 64, 66, 68, 67, 78, 78, 74, Ascii.f52489SI, 64, 69, 82, Ascii.f52489SI, 67, 64, 79, 79, 68, 83, Ascii.f52489SI, 66, 77, 72, 66, 74, 68, 69};
    }

    public C71290y(C9237Zs c9237Zs, String str, InterfaceC9407cf interfaceC9407cf, InterfaceC71280x interfaceC71280x) {
        this.A02 = c9237Zs;
        this.A03 = str;
        this.A01 = interfaceC71280x;
        this.A00 = interfaceC9407cf;
    }

    public final void A02() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(A00(1, 31, 48) + A00(0, 1, 83) + this.A03);
        C72432o.A00(this.A02).A06(this, intentFilter);
    }

    public final void A03() {
        C72432o.A00(this.A02).A05(this);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        String intentAction = A00(0, 1, 83);
        String[] parts = action.split(intentAction);
        String str = parts[0];
        if (str == null) {
            return;
        }
        String intentAction2 = A00(1, 31, 48);
        if (intentAction2.equals(str)) {
            this.A01.ABN(this.A00);
        }
    }
}
