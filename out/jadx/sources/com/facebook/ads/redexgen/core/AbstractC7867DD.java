package com.facebook.ads.redexgen.core;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.DD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7867DD implements InterfaceC9088XQ {
    public static String[] A06 = {"z2muy9QJdv6UNqkrRX5Tg36TVvjaRGqW", "YxwD1MugG7ZhXNTXvxibfreR7ej", "rT3nprJIB6deoGRocSgDtQnW", "BfDIjN", "UzZd8wX", "7tX", "IQas6CvLP2cXmM1lvwO9WgYKNIICj7B2", "QvQ"};
    public long A00;
    public long A01;
    public C73664q A02;
    public final ArrayDeque<C73664q> A03 = new ArrayDeque<>();
    public final ArrayDeque<AbstractC7876DM> A04;
    public final PriorityQueue<C73664q> A05;

    public abstract C9085XN A0N();

    public abstract void A0P(C7878DO c7878do);

    public abstract boolean A0R();

    public AbstractC7867DD() {
        for (int i3 = 0; i3 < 10; i3++) {
            this.A03.add(new C73664q());
        }
        this.A04 = new ArrayDeque<>();
        for (int i4 = 0; i4 < 2; i4++) {
            this.A04.add(new C73634n(this));
        }
        this.A05 = new PriorityQueue<>();
    }

    private void A0K(C73664q c73664q) {
        c73664q.A07();
        this.A03.add(c73664q);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7748BG
    /* JADX INFO: renamed from: A0L, reason: merged with bridge method [inline-methods] */
    public C7878DO A5Q() throws C8013Fu {
        AbstractC8120Hf.A04(this.A02 == null);
        if (this.A03.isEmpty()) {
            return null;
        }
        this.A02 = this.A03.pollFirst();
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7748BG
    /* JADX INFO: renamed from: A0M, reason: merged with bridge method [inline-methods] */
    public AbstractC7876DM A5R() throws C8013Fu {
        if (this.A04.isEmpty()) {
            return null;
        }
        while (!this.A05.isEmpty() && ((C9179Yw) this.A05.peek()).A00 <= this.A00) {
            C73664q c73664qPoll = this.A05.poll();
            if (c73664qPoll.A04()) {
                AbstractC7876DM outputBuffer = this.A04.pollFirst();
                outputBuffer.A00(4);
                A0K(c73664qPoll);
                return outputBuffer;
            }
            A0P(c73664qPoll);
            if (A0R()) {
                C9085XN c9085xnA0N = A0N();
                if (!c73664qPoll.A03()) {
                    AbstractC7876DM abstractC7876DMPollFirst = this.A04.pollFirst();
                    abstractC7876DMPollFirst.A09(((C9179Yw) c73664qPoll).A00, c9085xnA0N, Long.MAX_VALUE);
                    A0K(c73664qPoll);
                    return abstractC7876DMPollFirst;
                }
            }
            A0K(c73664qPoll);
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7748BG
    /* JADX INFO: renamed from: A0O, reason: merged with bridge method [inline-methods] */
    public void AEj(C7878DO c7878do) throws C8013Fu {
        AbstractC8120Hf.A03(c7878do == this.A02);
        if (c7878do.A03()) {
            A0K(this.A02);
        } else {
            C73664q c73664q = this.A02;
            long j3 = this.A01;
            this.A01 = 1 + j3;
            c73664q.A00 = j3;
            if (A06[6].charAt(25) == 'n') {
                throw new RuntimeException();
            }
            A06[0] = "AtrTuyLMED6qzWt7DVqAVoSQD1pO5Y9g";
            this.A05.add(this.A02);
        }
        this.A02 = null;
    }

    public final void A0Q(AbstractC7876DM abstractC7876DM) {
        abstractC7876DM.A07();
        this.A04.add(abstractC7876DM);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7748BG
    public void AEy() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9088XQ
    public void AGb(long j3) {
        this.A00 = j3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7748BG
    public void flush() {
        this.A01 = 0L;
        this.A00 = 0L;
        while (!this.A05.isEmpty()) {
            A0K(this.A05.poll());
        }
        if (this.A02 != null) {
            A0K(this.A02);
            this.A02 = null;
        }
    }
}
