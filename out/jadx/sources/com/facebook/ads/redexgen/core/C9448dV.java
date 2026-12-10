package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9448dV {
    public static C9448dV A03 = null;
    public final ViewpointQeConfig A00;
    public final ViewpointRegistry A01;
    public final C9458df A02;

    public C9448dV(ViewpointQeConfig viewpointQeConfig, AbstractC9465dm abstractC9465dm, C9458df c9458df, ViewpointRegistry viewpointRegistry) {
        this.A00 = viewpointQeConfig;
        this.A01 = viewpointRegistry;
        this.A02 = c9458df;
        abstractC9465dm.A02(new C8143I2(c9458df));
    }

    public static C9448dV A00(ViewpointQeConfig viewpointQeConfig, AbstractC9465dm abstractC9465dm, InterfaceC9469dq interfaceC9469dq, InterfaceC8151IA interfaceC8151IA) {
        C9448dV localsTestInstance = A03;
        if (localsTestInstance != null) {
            return localsTestInstance;
        }
        ViewpointRegistry viewpointRegistry = new ViewpointRegistry(viewpointQeConfig);
        return new C9448dV(viewpointQeConfig, abstractC9465dm, new C9458df(viewpointQeConfig, interfaceC9469dq, new C8247Jm(), interfaceC8151IA, viewpointRegistry, new Handler(Looper.getMainLooper())), viewpointRegistry);
    }

    public final void A01(InterfaceC9464dl interfaceC9464dl) {
        this.A02.A0B(interfaceC9464dl);
    }

    public final void A02(InterfaceC9462dj interfaceC9462dj) {
        this.A02.A0C(interfaceC9462dj);
    }

    public final void A03(DspViewableNode dspViewableNode) {
        A04(dspViewableNode, null);
    }

    public final void A04(DspViewableNode dspViewableNode, C9472dt c9472dt) {
        if (this.A00.A00 && c9472dt != null) {
            this.A01.A04(dspViewableNode, c9472dt);
        } else {
            this.A01.A03(dspViewableNode);
        }
    }

    public final void A05(DspViewableNode dspViewableNode, C9472dt c9472dt, C9467do c9467do) {
        if (this.A00.A00 && c9472dt != null) {
            this.A01.A05(dspViewableNode, c9472dt, c9467do);
        } else {
            this.A01.A06(dspViewableNode, c9467do);
        }
    }

    public final void A06(DspViewableNode dspViewableNode, C9467do c9467do) {
        A05(dspViewableNode, null, c9467do);
    }
}
