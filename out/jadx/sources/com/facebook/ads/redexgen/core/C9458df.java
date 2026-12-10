package com.facebook.ads.redexgen.core;

import android.graphics.Rect;
import android.os.Handler;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.df */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9458df {
    public static String[] A0D = {"hvB6Y5lFyDpOUo5WE2d6RBuRXgbY5ZUm", "NE", "ywY8EvofFV55395JkJDayoeTErGWKbkG", "zJ8LsRBLLSys8CPHp", "gH0zTalybZGhm0qBmcsXdCP28l4r1an9", "kduBCn7ltQGfodptcqURcnO6EcdnH0I2", "cBbzau3JoVbeDspRwe3LG6GIj8yddyUH", "tX"};
    public InterfaceC9462dj A00;
    public boolean A01;
    public final Rect A02;
    public final Rect A03;
    public final Handler A04;
    public final InterfaceC8816T0 A05;
    public final InterfaceC9469dq A06;
    public final ViewpointQeConfig A07;
    public final ViewpointRegistry A08;
    public final InterfaceC8151IA A09;
    public final Runnable A0A;
    public final List<Rect> A0B;
    public final List<DspViewableNode> A0C;

    public C9458df(ViewpointQeConfig viewpointQeConfig, InterfaceC9469dq interfaceC9469dq, InterfaceC8816T0 interfaceC8816T0, InterfaceC8151IA interfaceC8151IA, ViewpointRegistry viewpointRegistry, Handler handler) {
        this(viewpointQeConfig, interfaceC9469dq, interfaceC8816T0, interfaceC8151IA, viewpointRegistry, handler, 100);
    }

    public C9458df(ViewpointQeConfig viewpointQeConfig, InterfaceC9469dq interfaceC9469dq, InterfaceC8816T0 interfaceC8816T0, InterfaceC8151IA interfaceC8151IA, ViewpointRegistry viewpointRegistry, Handler handler, int i3) {
        this.A03 = new Rect();
        this.A02 = new Rect();
        this.A0C = new ArrayList();
        this.A0B = new ArrayList();
        this.A01 = false;
        this.A07 = viewpointQeConfig;
        this.A06 = interfaceC9469dq;
        this.A05 = interfaceC8816T0;
        this.A09 = interfaceC8151IA;
        this.A08 = viewpointRegistry;
        this.A04 = handler;
        this.A0A = new RunnableC9459dg(this, i3, new Exception());
    }

    private void A03(long j3) {
        if (this.A0C.isEmpty()) {
            this.A06.A8m(this.A0B);
            this.A09.A4N(j3, this.A0B);
            this.A09.A5v();
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(long j3) {
        this.A06.A8m(this.A0B);
        this.A09.A4N(j3, this.A0B);
        if (this.A0C.isEmpty()) {
            this.A08.A08(this.A0C);
            for (final DspViewableNode dspViewableNode : this.A0C) {
                if (this.A07.A00) {
                    this.A08.A07(dspViewableNode, new InterfaceC8118Hd() { // from class: com.facebook.ads.redexgen.X.70
                        @Override // com.facebook.ads.redexgen.core.InterfaceC8118Hd
                        public final Object A9K(Object obj) {
                            return this.A00.A08(dspViewableNode, (C9467do) obj);
                        }
                    });
                } else {
                    A06(dspViewableNode, this.A08.A02(dspViewableNode));
                }
            }
            this.A09.A5v();
            if (this.A00 != null) {
                InterfaceC9462dj interfaceC9462dj = this.A00;
                String[] strArr = A0D;
                if (strArr[2].charAt(24) != strArr[5].charAt(24)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0D;
                strArr2[6] = "0nrzH38GFR0AnNATGilmIDxGL8fq4UsQ";
                strArr2[4] = "c6vzpxWZV3AO1VWKwqmDQLGTjAEAJtLq";
                interfaceC9462dj.ADV();
            }
            this.A0C.clear();
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.do != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    private void A06(DspViewableNode dspViewableNode, C9467do<?, ?> c9467do) {
        for (Rect rect : this.A0B) {
            Rect containerRect = this.A03;
            if (dspViewableNode.A8l(containerRect, this.A02, rect) && c9467do != C9467do.A08) {
                InterfaceC8151IA interfaceC8151IA = this.A09;
                Rect rect2 = this.A03;
                String[] strArr = A0D;
                if (strArr[1].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0D;
                strArr2[6] = "GkBz7jFj6BmSvOwlnDuwIQ8kdYWcjX9Q";
                strArr2[4] = "0Qzzj3tYyfuWL6OVNzyvBOA9tkBax5QR";
                interfaceC8151IA.A3r(c9467do, rect2, this.A02);
            }
        }
    }

    public final /* synthetic */ C9444dK A08(DspViewableNode dspViewableNode, C9467do c9467do) {
        A06(dspViewableNode, c9467do);
        return null;
    }

    public final void A09() {
        if (this.A00 != null) {
            this.A00.ADV();
        }
        if (this.A01) {
            this.A04.removeCallbacks(this.A0A);
            A03(this.A05.AAy());
        }
        this.A01 = false;
    }

    public final void A0A() {
        if (!this.A01) {
            this.A01 = true;
            this.A04.post(this.A0A);
        }
    }

    public final void A0B(InterfaceC9464dl interfaceC9464dl) {
        this.A09.AGh(interfaceC9464dl);
    }

    public final void A0C(InterfaceC9462dj interfaceC9462dj) {
        this.A00 = interfaceC9462dj;
    }
}
