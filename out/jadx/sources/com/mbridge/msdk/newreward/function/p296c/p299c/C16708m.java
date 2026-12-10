package com.mbridge.msdk.newreward.function.p296c.p299c;

import android.text.TextUtils;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.m */
/* JADX INFO: loaded from: classes11.dex */
public final class C16708m extends AbstractC16698c {

    /* JADX INFO: renamed from: c */
    private final String f124577c;

    public C16708m(C16686b c16686b, C16685a c16685a, String str) {
        super(c16686b, c16685a);
        this.f124577c = str;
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
        return 7;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: j */
    public final String mo113972j() {
        return TextUtils.isEmpty(this.f124577c) ? "" : this.f124577c;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: l */
    public final AbstractC16712q mo113973l() {
        return new C16717v(m113958b(), m113960c(), this);
    }
}
