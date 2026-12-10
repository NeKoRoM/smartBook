package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.I8 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8149I8 {
    public final Object A01 = new Object();
    public final PriorityQueue<Integer> A02 = new PriorityQueue<>(10, Collections.reverseOrder());
    public int A00 = Integer.MIN_VALUE;

    public final void A00(int i3) {
        synchronized (this.A01) {
            this.A02.add(Integer.valueOf(i3));
            this.A00 = Math.max(this.A00, i3);
        }
    }

    public final void A01(int i3) throws InterruptedException {
        synchronized (this.A01) {
            while (this.A00 != i3) {
                this.A01.wait();
            }
        }
    }

    public final void A02(int i3) throws C8148I7 {
        synchronized (this.A01) {
            if (this.A00 != i3) {
                throw new C8148I7(i3, this.A00);
            }
        }
    }

    public final void A03(int i3) {
        synchronized (this.A01) {
            this.A02.remove(Integer.valueOf(i3));
            this.A00 = this.A02.isEmpty() ? Integer.MIN_VALUE : this.A02.peek().intValue();
            this.A01.notifyAll();
        }
    }
}
