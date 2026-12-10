package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.F6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7965F6 {
    public final int A00;
    public final C7952Et A01;
    public final long A02;
    public final CopyOnWriteArrayList<C7964F5> A03;

    public C7965F6() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public C7965F6(CopyOnWriteArrayList<C7964F5> copyOnWriteArrayList, int i3, C7952Et c7952Et, long j3) {
        this.A03 = copyOnWriteArrayList;
        this.A00 = i3;
        this.A01 = c7952Et;
        this.A02 = j3;
    }

    private long A00(long j3) {
        long jA01 = AbstractC76469b.A01(j3);
        if (jA01 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        long mediaTimeMs = this.A02;
        return mediaTimeMs + jA01;
    }

    private void A01(Handler handler, Runnable runnable) {
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public final C7965F6 A02(int i3, C7952Et c7952Et, long j3) {
        return new C7965F6(this.A03, i3, c7952Et, j3);
    }

    public final void A03() {
        AbstractC8120Hf.A04(this.A01 != null);
        for (C7964F5 c7964f5 : this.A03) {
            InterfaceC7968F9 listener = c7964f5.A01;
            A01(c7964f5.A00, new RunnableC7955Ew(this, listener));
        }
    }

    public final void A04() {
        AbstractC8120Hf.A04(this.A01 != null);
        for (C7964F5 c7964f5 : this.A03) {
            InterfaceC7968F9 listener = c7964f5.A01;
            A01(c7964f5.A00, new RunnableC7956Ex(this, listener));
        }
    }

    public final void A05() {
        AbstractC8120Hf.A04(this.A01 != null);
        for (C7964F5 c7964f5 : this.A03) {
            InterfaceC7968F9 listener = c7964f5.A01;
            A01(c7964f5.A00, new RunnableC7961F2(this, listener));
        }
    }

    public final void A06(int i3, Format format, int i4, Object obj, long j3) {
        A0C(new C7967F8(1, i3, format, i4, obj, A00(j3), C16907C.TIME_UNSET));
    }

    public final void A07(Handler handler, InterfaceC7968F9 interfaceC7968F9) {
        AbstractC8120Hf.A03((handler == null || interfaceC7968F9 == null) ? false : true);
        this.A03.add(new C7964F5(handler, interfaceC7968F9));
    }

    public final void A08(C7966F7 c7966f7, C7967F8 c7967f8) {
        for (C7964F5 c7964f5 : this.A03) {
            InterfaceC7968F9 listener = c7964f5.A01;
            A01(c7964f5.A00, new RunnableC7959F0(this, listener, c7966f7, c7967f8));
        }
    }

    public final void A09(C7966F7 c7966f7, C7967F8 c7967f8) {
        for (C7964F5 c7964f5 : this.A03) {
            InterfaceC7968F9 listener = c7964f5.A01;
            A01(c7964f5.A00, new RunnableC7958Ez(this, listener, c7966f7, c7967f8));
        }
    }

    public final void A0A(C7966F7 c7966f7, C7967F8 c7967f8) {
        for (C7964F5 c7964f5 : this.A03) {
            InterfaceC7968F9 listener = c7964f5.A01;
            A01(c7964f5.A00, new RunnableC7957Ey(this, listener, c7966f7, c7967f8));
        }
    }

    public final void A0B(C7966F7 c7966f7, C7967F8 c7967f8, IOException iOException, boolean z2) {
        for (C7964F5 c7964f5 : this.A03) {
            A01(c7964f5.A00, new RunnableC7960F1(this, c7964f5.A01, c7966f7, c7967f8, iOException, z2));
        }
    }

    public final void A0C(C7967F8 c7967f8) {
        for (C7964F5 c7964f5 : this.A03) {
            InterfaceC7968F9 listener = c7964f5.A01;
            A01(c7964f5.A00, new RunnableC7963F4(this, listener, c7967f8));
        }
    }

    public final void A0D(InterfaceC7968F9 interfaceC7968F9) {
        for (C7964F5 listenerAndHandler : this.A03) {
            if (listenerAndHandler.A01 == interfaceC7968F9) {
                this.A03.remove(listenerAndHandler);
            }
        }
    }

    public final void A0E(C8082H3 c8082h3, int i3, int i4, Format format, int i5, Object obj, long j3, long j4, long j5) {
        A0A(new C7966F7(c8082h3, j5, 0L, 0L), new C7967F8(i3, i4, format, i5, obj, A00(j3), A00(j4)));
    }

    public final void A0F(C8082H3 c8082h3, int i3, int i4, Format format, int i5, Object obj, long j3, long j4, long j5, long j6, long j7) {
        A08(new C7966F7(c8082h3, j5, j6, j7), new C7967F8(i3, i4, format, i5, obj, A00(j3), A00(j4)));
    }

    public final void A0G(C8082H3 c8082h3, int i3, int i4, Format format, int i5, Object obj, long j3, long j4, long j5, long j6, long j7) {
        A09(new C7966F7(c8082h3, j5, j6, j7), new C7967F8(i3, i4, format, i5, obj, A00(j3), A00(j4)));
    }

    public final void A0H(C8082H3 c8082h3, int i3, int i4, Format format, int i5, Object obj, long j3, long j4, long j5, long j6, long j7, IOException iOException, boolean z2) {
        A0B(new C7966F7(c8082h3, j5, j6, j7), new C7967F8(i3, i4, format, i5, obj, A00(j3), A00(j4)), iOException, z2);
    }
}
