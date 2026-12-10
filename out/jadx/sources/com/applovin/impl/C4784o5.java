package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.o5 */
/* JADX INFO: loaded from: classes11.dex */
public class C4784o5 extends AbstractC4569l2 {

    /* JADX INFO: renamed from: b */
    public final C5341z4 f57077b;

    /* JADX INFO: renamed from: c */
    public ByteBuffer f57078c;

    /* JADX INFO: renamed from: d */
    public boolean f57079d;

    /* JADX INFO: renamed from: f */
    public long f57080f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f57081g;

    /* JADX INFO: renamed from: h */
    private final int f57082h;

    /* JADX INFO: renamed from: i */
    private final int f57083i;

    /* JADX INFO: renamed from: com.applovin.impl.o5$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends IllegalStateException {

        /* JADX INFO: renamed from: a */
        public final int f57084a;

        /* JADX INFO: renamed from: b */
        public final int f57085b;

        public a(int i3, int i4) {
            super("Buffer too small (" + i3 + " < " + i4 + ")");
            this.f57084a = i3;
            this.f57085b = i4;
        }
    }

    public C4784o5(int i3) {
        this(i3, 0);
    }

    public C4784o5(int i3, int i4) {
        this.f57077b = new C5341z4();
        this.f57082h = i3;
        this.f57083i = i4;
    }

    /* JADX INFO: renamed from: f */
    private ByteBuffer m50367f(int i3) {
        int i4 = this.f57082h;
        if (i4 == 1) {
            return ByteBuffer.allocate(i3);
        }
        if (i4 == 2) {
            return ByteBuffer.allocateDirect(i3);
        }
        ByteBuffer byteBuffer = this.f57078c;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i3);
    }

    /* JADX INFO: renamed from: i */
    public static C4784o5 m50368i() {
        return new C4784o5(0);
    }

    @Override // com.applovin.impl.AbstractC4569l2
    /* JADX INFO: renamed from: b */
    public void mo48190b() {
        super.mo48190b();
        ByteBuffer byteBuffer = this.f57078c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f57081g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f57079d = false;
    }

    /* JADX INFO: renamed from: g */
    public final void m50369g() {
        ByteBuffer byteBuffer = this.f57078c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f57081g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m50370g(int i3) {
        int i4 = i3 + this.f57083i;
        ByteBuffer byteBuffer = this.f57078c;
        if (byteBuffer == null) {
            this.f57078c = m50367f(i4);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i5 = i4 + iPosition;
        if (iCapacity >= i5) {
            this.f57078c = byteBuffer;
            return;
        }
        ByteBuffer byteBufferM50367f = m50367f(i5);
        byteBufferM50367f.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferM50367f.put(byteBuffer);
        }
        this.f57078c = byteBufferM50367f;
    }

    /* JADX INFO: renamed from: h */
    public void m50371h(int i3) {
        ByteBuffer byteBuffer = this.f57081g;
        if (byteBuffer == null || byteBuffer.capacity() < i3) {
            this.f57081g = ByteBuffer.allocate(i3);
        } else {
            this.f57081g.clear();
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m50372h() {
        return m49369d(1073741824);
    }
}
