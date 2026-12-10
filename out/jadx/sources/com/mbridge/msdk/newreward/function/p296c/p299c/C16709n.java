package com.mbridge.msdk.newreward.function.p296c.p299c;

import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.n */
/* JADX INFO: loaded from: classes12.dex */
public final class C16709n extends AbstractC16696a<File> {

    /* JADX INFO: renamed from: b */
    private final C16720y f124578b;

    /* JADX INFO: renamed from: c */
    private File f124579c;

    public C16709n(C16686b c16686b, C16685a c16685a) {
        super(c16686b, c16685a);
        this.f124578b = new C16720y(m113958b(), m113960c(), this, 100);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16696a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ File mo113955a() {
        return this.f124579c;
    }

    /* JADX INFO: renamed from: a */
    public final void m113975a(File file) {
        this.f124579c = file;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: b_ */
    public final int mo113971b_() {
        return 1;
    }

    /* JADX INFO: renamed from: g */
    public final File m113976g() {
        return this.f124579c;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: h */
    public final boolean mo113966h() {
        if (m113960c() == null || m113960c().m113847h() == null) {
            return true;
        }
        ArrayList<Integer> rsIgnoreCheckRule = m113960c().m113847h().getRsIgnoreCheckRule();
        if (rsIgnoreCheckRule == null) {
            return false;
        }
        return rsIgnoreCheckRule.contains(0);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: j */
    public final String mo113972j() {
        return (m113960c() == null || m113960c().m113847h() == null) ? "" : m113960c().m113847h().getVideoUrlEncode();
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: k */
    public final boolean mo113970k() {
        return true;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: l */
    public final AbstractC16712q mo113973l() {
        return this.f124578b;
    }
}
