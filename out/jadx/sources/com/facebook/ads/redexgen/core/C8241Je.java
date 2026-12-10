package com.facebook.ads.redexgen.core;

import com.json.InterfaceC13347c3;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Je */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8241Je {
    public final InterfaceC8239Jc A0B;
    public final boolean A0F;
    public final String A0C = C8241Je.class.getSimpleName();
    public final int A07 = 101;
    public final int A0A = 102;
    public final int A08 = InterfaceC13347c3.d.b.f99513d;
    public final int A03 = 104;
    public final int A09 = 105;
    public final int A02 = 106;
    public final int A04 = 107;
    public final int A05 = 108;
    public final int A06 = InterfaceC13347c3.d.b.f99516g;
    public final int A01 = InterfaceC13347c3.d.b.f99517h;
    public final boolean A0E = false;
    public long A00 = -1;
    public final List<C8240Jd> A0D = new LinkedList();

    public C8241Je(C75317j c75317j, InterfaceC8239Jc interfaceC8239Jc) {
        int nativeViewabilityHistorySamplingRate = AbstractC8189Io.A0D(c75317j);
        if (nativeViewabilityHistorySamplingRate < 1) {
            this.A0F = false;
        } else {
            this.A0F = c75317j.A08().A00() < 1.0d / ((double) nativeViewabilityHistorySamplingRate);
        }
        this.A0B = interfaceC8239Jc;
    }

    private int A00() {
        return this.A0B.A70();
    }

    private int A01() {
        if (this.A00 > 0) {
            return (int) (System.currentTimeMillis() - this.A00);
        }
        return -1;
    }

    private void A03(C8240Jd c8240Jd) {
        synchronized (this.A0D) {
            this.A0D.add(c8240Jd);
        }
    }

    public final void A04() {
        if (!this.A0F) {
            return;
        }
        A03(new C8240Jd(A01(), InterfaceC13347c3.d.b.f99517h, A00(), null));
    }

    public final void A05() {
        if (!this.A0F) {
            return;
        }
        A03(new C8240Jd(A01(), 106, A00(), null));
    }

    public final void A06() {
        if (!this.A0F) {
            return;
        }
        A03(new C8240Jd(A01(), 104, A00(), null));
    }

    public final void A07() {
        if (!this.A0F) {
            return;
        }
        A03(new C8240Jd(A01(), InterfaceC13347c3.d.b.f99516g, -1, null));
    }

    public final void A08() {
        if (!this.A0F) {
            return;
        }
        A03(new C8240Jd(A01(), 108, A00(), null));
    }

    public final void A09() {
        if (!this.A0F) {
            return;
        }
        this.A00 = System.currentTimeMillis();
        A03(new C8240Jd(0, 101, -1, null));
    }

    public final void A0A() {
        if (!this.A0F) {
            return;
        }
        A03(new C8240Jd(A01(), 105, A00(), null));
    }

    public final void A0B() {
        if (!this.A0F) {
            return;
        }
        A03(new C8240Jd(A01(), 102, A00(), null));
    }

    public final void A0C(C75317j c75317j, String str) {
        if (!this.A0F) {
            return;
        }
        A03(new C8240Jd(A01(), InterfaceC13347c3.d.b.f99513d, A00(), null));
        ExecutorC8390M8.A06.execute(new RunnableC8238Jb(this, str, c75317j));
    }
}
