package com.yandex.mobile.ads.impl;

import androidx.annotation.IntRange;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xi */
/* JADX INFO: loaded from: classes7.dex */
final class C22763xi extends C21434cw {

    /* JADX INFO: renamed from: j */
    private long f160959j;

    /* JADX INFO: renamed from: k */
    private int f160960k;

    /* JADX INFO: renamed from: l */
    private int f160961l;

    public C22763xi() {
        super(2);
        this.f160961l = 32;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m142784a(C21434cw c21434cw) {
        ByteBuffer byteBuffer;
        if (c21434cw.m135089i()) {
            throw new IllegalArgumentException();
        }
        if (c21434cw.m134517d()) {
            throw new IllegalArgumentException();
        }
        if (c21434cw.m134519f()) {
            throw new IllegalArgumentException();
        }
        if (m142788m()) {
            if (this.f160960k >= this.f160961l || c21434cw.m134518e() != m134518e()) {
                return false;
            }
            ByteBuffer byteBuffer2 = c21434cw.f151161d;
            if (byteBuffer2 != null && (byteBuffer = this.f151161d) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i3 = this.f160960k;
        this.f160960k = i3 + 1;
        if (i3 == 0) {
            this.f151163f = c21434cw.f151163f;
            if (c21434cw.m134520g()) {
                m134516d(1);
            }
        }
        if (c21434cw.m134518e()) {
            m134516d(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer3 = c21434cw.f151161d;
        if (byteBuffer3 != null) {
            m135087e(byteBuffer3.remaining());
            this.f151161d.put(byteBuffer3);
        }
        this.f160959j = c21434cw.f151163f;
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.C21434cw, com.yandex.mobile.ads.impl.AbstractC21348bk
    /* JADX INFO: renamed from: b */
    public final void mo134512b() {
        super.mo134512b();
        this.f160960k = 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m142785f(@IntRange int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException();
        }
        this.f160961l = i3;
    }

    /* JADX INFO: renamed from: k */
    public final long m142786k() {
        return this.f160959j;
    }

    /* JADX INFO: renamed from: l */
    public final int m142787l() {
        return this.f160960k;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m142788m() {
        return this.f160960k > 0;
    }
}
