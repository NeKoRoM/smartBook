package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cw */
/* JADX INFO: loaded from: classes7.dex */
public class C21434cw extends AbstractC21348bk {

    /* JADX INFO: renamed from: c */
    public final C22405rs f151160c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public ByteBuffer f151161d;

    /* JADX INFO: renamed from: e */
    public boolean f151162e;

    /* JADX INFO: renamed from: f */
    public long f151163f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public ByteBuffer f151164g;

    /* JADX INFO: renamed from: h */
    private final int f151165h;

    /* JADX INFO: renamed from: i */
    private final int f151166i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cw$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class a extends IllegalStateException {
        public a(int i3, int i4) {
            super("Buffer too small (" + i3 + " < " + i4 + ")");
        }
    }

    static {
        b30.m134178a("goog.exo.decoder");
    }

    public C21434cw(int i3) {
        this(i3, 0);
    }

    public C21434cw(int i3, int i4) {
        this.f151160c = new C22405rs();
        this.f151165h = i3;
        this.f151166i = 0;
    }

    /* JADX INFO: renamed from: j */
    public static C21434cw m135086j() {
        return new C21434cw(0, 0);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21348bk
    /* JADX INFO: renamed from: b */
    public void mo134512b() {
        super.mo134512b();
        ByteBuffer byteBuffer = this.f151161d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f151164g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f151162e = false;
    }

    @EnsuresNonNull
    /* JADX INFO: renamed from: e */
    public final void m135087e(int i3) {
        ByteBuffer byteBufferAllocateDirect;
        ByteBuffer byteBufferAllocateDirect2;
        int i4 = i3 + this.f151166i;
        ByteBuffer byteBuffer = this.f151161d;
        if (byteBuffer == null) {
            int i5 = this.f151165h;
            if (i5 == 1) {
                byteBufferAllocateDirect2 = ByteBuffer.allocate(i4);
            } else {
                if (i5 != 2) {
                    throw new a(byteBuffer != null ? byteBuffer.capacity() : 0, i4);
                }
                byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i4);
            }
            this.f151161d = byteBufferAllocateDirect2;
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i6 = i4 + iPosition;
        if (iCapacity >= i6) {
            this.f151161d = byteBuffer;
            return;
        }
        int i7 = this.f151165h;
        if (i7 == 1) {
            byteBufferAllocateDirect = ByteBuffer.allocate(i6);
        } else {
            if (i7 != 2) {
                ByteBuffer byteBuffer2 = this.f151161d;
                throw new a(byteBuffer2 != null ? byteBuffer2.capacity() : 0, i6);
            }
            byteBufferAllocateDirect = ByteBuffer.allocateDirect(i6);
        }
        byteBufferAllocateDirect.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferAllocateDirect.put(byteBuffer);
        }
        this.f151161d = byteBufferAllocateDirect;
    }

    /* JADX INFO: renamed from: h */
    public final void m135088h() {
        ByteBuffer byteBuffer = this.f151161d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f151164g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m135089i() {
        return m134515c(1073741824);
    }
}
