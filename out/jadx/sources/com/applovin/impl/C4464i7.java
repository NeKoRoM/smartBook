package com.applovin.impl;

import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.i7 */
/* JADX INFO: loaded from: classes5.dex */
public final class C4464i7 extends AbstractC4329ek {

    /* JADX INFO: renamed from: o */
    private final C4500j7 f55128o;

    public C4464i7(List list) {
        super("DvbDecoder");
        C4177ah c4177ah = new C4177ah((byte[]) list.get(0));
        this.f55128o = new C4500j7(c4177ah.m46074C(), c4177ah.m46074C());
    }

    @Override // com.applovin.impl.AbstractC4329ek
    /* JADX INFO: renamed from: a */
    protected InterfaceC4763nl mo47658a(byte[] bArr, int i3, boolean z2) {
        if (z2) {
            this.f55128o.m48954d();
        }
        return new C4537k7(this.f55128o.m48953a(bArr, i3));
    }
}
