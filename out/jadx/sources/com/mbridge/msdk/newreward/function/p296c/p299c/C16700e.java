package com.mbridge.msdk.newreward.function.p296c.p299c;

import android.text.TextUtils;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.e */
/* JADX INFO: loaded from: classes10.dex */
public final class C16700e extends AbstractC16697b {

    /* JADX INFO: renamed from: b */
    private final C16714s f124572b;

    public C16700e(C16686b c16686b, C16685a c16685a) {
        super(c16686b, c16685a);
        this.f124572b = new C16714s(m113958b(), m113960c(), this);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: b_ */
    public final int mo113971b_() {
        return 3;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: j */
    public final String mo113972j() {
        return (m113958b() == null || TextUtils.isEmpty(m113958b().m113853B())) ? "" : m113958b().m113853B();
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: l */
    public final AbstractC16712q mo113973l() {
        return this.f124572b;
    }
}
