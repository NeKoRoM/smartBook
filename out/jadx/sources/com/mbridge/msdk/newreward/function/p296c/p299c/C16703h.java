package com.mbridge.msdk.newreward.function.p296c.p299c;

import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.h */
/* JADX INFO: loaded from: classes11.dex */
public final class C16703h extends AbstractC16698c {
    public C16703h(C16686b c16686b, C16685a c16685a) {
        super(c16686b, c16685a);
        m113959b(true);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16698c
    /* JADX INFO: renamed from: a_ */
    protected final boolean mo113968a_() {
        return true;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: b_ */
    public final int mo113971b_() {
        return 8;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: j */
    public final String mo113972j() {
        return (m113960c() == null || m113960c().m113847h() == null) ? "" : m113960c().m113847h().getEndScreenUrl();
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: l */
    public final AbstractC16712q mo113973l() {
        return new C16717v(m113958b(), m113960c(), this);
    }
}
