package com.mbridge.msdk.newreward.function.p296c.p299c;

import android.text.TextUtils;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.i */
/* JADX INFO: loaded from: classes10.dex */
public final class C16704i extends AbstractC16698c {
    public C16704i(C16686b c16686b, C16685a c16685a) {
        super(c16686b, c16685a);
        m113959b(true);
        m113957a(false);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16698c
    /* JADX INFO: renamed from: a_ */
    protected final boolean mo113968a_() {
        return true;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: b_ */
    public final int mo113971b_() {
        return 3;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: j */
    public final String mo113972j() {
        if (m113960c() == null) {
            return "";
        }
        String strM113853B = m113958b().m113853B();
        return TextUtils.isEmpty(strM113853B) ? "" : strM113853B;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: l */
    public final AbstractC16712q mo113973l() {
        return new C16721z(m113958b(), m113960c(), this);
    }
}
