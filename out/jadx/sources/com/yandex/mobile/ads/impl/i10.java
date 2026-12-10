package com.yandex.mobile.ads.impl;

import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class i10 extends as1 {

    /* JADX INFO: renamed from: m */
    private final j10 f153424m;

    public i10(List<byte[]> list) {
        ca1 ca1Var = new ca1(list.get(0));
        this.f153424m = new j10(ca1Var.m134788z(), ca1Var.m134788z());
    }

    @Override // com.yandex.mobile.ads.impl.as1
    /* JADX INFO: renamed from: a */
    protected final kw1 mo134083a(byte[] bArr, int i3, boolean z2) {
        if (z2) {
            this.f153424m.m137655d();
        }
        return new k10(this.f153424m.m137654a(i3, bArr));
    }
}
