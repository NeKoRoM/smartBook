package com.applovin.impl;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.a2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC4121a2 implements InterfaceC4425h5 {

    /* JADX INFO: renamed from: a */
    private final boolean f52803a;

    /* JADX INFO: renamed from: b */
    private final ArrayList f52804b = new ArrayList(1);

    /* JADX INFO: renamed from: c */
    private int f52805c;

    /* JADX INFO: renamed from: d */
    private C4535k5 f52806d;

    protected AbstractC4121a2(boolean z2) {
        this.f52803a = z2;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public final void mo45733a(InterfaceC5287xo interfaceC5287xo) {
        AbstractC4198b1.m46363a(interfaceC5287xo);
        if (this.f52804b.contains(interfaceC5287xo)) {
            return;
        }
        this.f52804b.add(interfaceC5287xo);
        this.f52805c++;
    }

    /* JADX INFO: renamed from: b */
    protected final void m45734b(C4535k5 c4535k5) {
        for (int i3 = 0; i3 < this.f52805c; i3++) {
            ((InterfaceC5287xo) this.f52804b.get(i3)).mo51426b(this, c4535k5, this.f52803a);
        }
    }

    /* JADX INFO: renamed from: c */
    protected final void m45735c(C4535k5 c4535k5) {
        this.f52806d = c4535k5;
        for (int i3 = 0; i3 < this.f52805c; i3++) {
            ((InterfaceC5287xo) this.f52804b.get(i3)).mo51423a(this, c4535k5, this.f52803a);
        }
    }

    /* JADX INFO: renamed from: d */
    protected final void m45736d(int i3) {
        C4535k5 c4535k5 = (C4535k5) AbstractC5288xp.m53932a(this.f52806d);
        for (int i4 = 0; i4 < this.f52805c; i4++) {
            ((InterfaceC5287xo) this.f52804b.get(i4)).mo51424a(this, c4535k5, this.f52803a, i3);
        }
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: e */
    public /* synthetic */ Map mo45737e() {
        return AbstractC5333yx.m54291a(this);
    }

    /* JADX INFO: renamed from: g */
    protected final void m45738g() {
        C4535k5 c4535k5 = (C4535k5) AbstractC5288xp.m53932a(this.f52806d);
        for (int i3 = 0; i3 < this.f52805c; i3++) {
            ((InterfaceC5287xo) this.f52804b.get(i3)).mo51427c(this, c4535k5, this.f52803a);
        }
        this.f52806d = null;
    }
}
