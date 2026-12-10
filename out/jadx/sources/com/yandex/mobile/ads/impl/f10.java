package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class f10 implements ty1 {

    /* JADX INFO: renamed from: a */
    private final byte[] f152256a = new byte[4096];

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: a */
    public final int mo136063a(InterfaceC21369bt interfaceC21369bt, int i3, boolean z2) throws IOException {
        int i4 = interfaceC21369bt.read(this.f152256a, 0, Math.min(this.f152256a.length, i3));
        if (i4 != -1) {
            return i4;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo136064a(int i3, ca1 ca1Var) {
        xt2.m142827a(this, i3, ca1Var);
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: a */
    public final void mo136065a(long j3, int i3, int i4, int i5, @Nullable ty1.C22530a c22530a) {
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: a */
    public final void mo136066a(k80 k80Var) {
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: b */
    public /* synthetic */ int mo136067b(InterfaceC21369bt interfaceC21369bt, int i3, boolean z2) {
        return xt2.m142828b(this, interfaceC21369bt, i3, z2);
    }

    @Override // com.yandex.mobile.ads.impl.ty1
    /* JADX INFO: renamed from: b */
    public final void mo136068b(int i3, ca1 ca1Var) {
        ca1Var.m134768f(i3);
    }
}
