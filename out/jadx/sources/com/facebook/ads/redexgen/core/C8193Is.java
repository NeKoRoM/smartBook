package com.facebook.ads.redexgen.core;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Is */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8193Is implements SharedViewpointManager {
    public static byte[] A07;
    public static String[] A08 = {"BoSaZzMMCoBoab6kFzr2tWGVTni5", "Vk9jbaVPkS6rtGXBWv67wEIKcLe3GnXQ", "GJsVZyBqNYZRU43kGmqANe", "Uv9MZIJr", "GbPwVrzkFOEMxWNTB1P9oG5CUgrItJXy", "gWutc4DO", "1FOrRj10jdO8", "rnakDij4LZYpzXru71B"};
    public InterfaceC9462dj A00;
    public C9448dV A01;
    public final InterfaceC9474dv A03;
    public final InterfaceC9463dk A04;
    public final ViewpointQeConfig A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final InterfaceC9462dj A02 = new C8212JB(this);

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A07 = new byte[]{-28};
    }

    static {
        A04();
    }

    public C8193Is(ViewpointQeConfig viewpointQeConfig, InterfaceC9474dv interfaceC9474dv, InterfaceC9463dk interfaceC9463dk) {
        this.A05 = viewpointQeConfig;
        this.A03 = interfaceC9474dv;
        this.A04 = interfaceC9463dk;
    }

    public static C8193Is A01() {
        return new C8193Is(new ViewpointQeConfig(), new C8229JS(), null);
    }

    private void A05(AbstractC9465dm abstractC9465dm, InterfaceC9469dq interfaceC9469dq, InterfaceC8151IA interfaceC8151IA) {
        this.A01 = C9448dV.A00(this.A05, abstractC9465dm, interfaceC9469dq, interfaceC8151IA);
        if (0 != 0) {
            this.A01.A01(null);
        }
        this.A01.A02(this.A02);
        String[] strArr = A08;
        if (strArr[4].charAt(11) == strArr[1].charAt(11)) {
            throw new RuntimeException();
        }
        A08[7] = "2MhPhimmgHBptxasGUILH2";
    }

    private void A06(DspViewableNode dspViewableNode, C9472dt c9472dt) {
        C9448dV c9448dV = this.A01;
        if (c9448dV != null && dspViewableNode != null) {
            if (this.A05.A00 && c9472dt != null) {
                c9448dV.A04(dspViewableNode, c9472dt);
            } else {
                c9448dV.A03(dspViewableNode);
            }
        }
    }

    private void A07(DspViewableNode dspViewableNode, C9472dt c9472dt, C9467do c9467do) {
        C9448dV c9448dV = this.A01;
        if (c9448dV != null && dspViewableNode != null && c9467do != null) {
            if (this.A05.A00 && c9472dt != null) {
                c9467do.A00 = dspViewableNode.hashCode() + A02(0, 1, 27) + c9467do.A05 + c9472dt;
                c9448dV.A05(dspViewableNode, c9472dt, c9467do);
            } else {
                c9448dV.A06(dspViewableNode, c9467do);
            }
        }
    }

    public final void A08(View view) {
        A06(view != null ? ViewpointViewNode.A00(view) : null, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.do != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    public final void A09(View view, C9467do<?, ?> c9467do) {
        A07(view != null ? ViewpointViewNode.A00(view) : null, null, c9467do);
    }

    public final void A0A(AbstractC9465dm abstractC9465dm, View view) {
        if (abstractC9465dm != null && view != null) {
            A05(abstractC9465dm, new C8214JD(view, this.A03), new C74946z(null));
        }
    }
}
