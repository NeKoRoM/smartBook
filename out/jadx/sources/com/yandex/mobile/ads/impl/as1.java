package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
public abstract class as1 extends vr1<ow1, pw1, mw1> implements lw1 {
    protected as1() {
        super(new ow1[2], new pw1[2]);
        m142236f();
    }

    /* JADX INFO: renamed from: a */
    protected abstract kw1 mo134083a(byte[] bArr, int i3, boolean z2) throws mw1;

    @Override // com.yandex.mobile.ads.impl.vr1
    @Nullable
    /* JADX INFO: renamed from: a */
    protected final mw1 mo134084a(C21434cw c21434cw, AbstractC21504dw abstractC21504dw, boolean z2) {
        ow1 ow1Var = (ow1) c21434cw;
        pw1 pw1Var = (pw1) abstractC21504dw;
        try {
            ByteBuffer byteBuffer = ow1Var.f151161d;
            byteBuffer.getClass();
            pw1Var.m139912a(ow1Var.f151163f, mo134083a(byteBuffer.array(), byteBuffer.limit(), z2), ow1Var.f156507j);
            pw1Var.m134514c();
            return null;
        } catch (mw1 e3) {
            return e3;
        }
    }

    @Override // com.yandex.mobile.ads.impl.lw1
    /* JADX INFO: renamed from: a */
    public final void mo134085a(long j3) {
    }

    @Override // com.yandex.mobile.ads.impl.vr1
    /* JADX INFO: renamed from: c */
    protected final ow1 mo134086c() {
        return new ow1();
    }

    @Override // com.yandex.mobile.ads.impl.vr1
    /* JADX INFO: renamed from: d */
    protected final AbstractC21504dw mo134087d() {
        return new zr1(this);
    }
}
