package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class yz1 extends AbstractC21675gi {

    /* JADX INFO: renamed from: i */
    private int f161718i;

    /* JADX INFO: renamed from: j */
    private int f161719j;

    /* JADX INFO: renamed from: k */
    private boolean f161720k;

    /* JADX INFO: renamed from: l */
    private int f161721l;

    /* JADX INFO: renamed from: m */
    private byte[] f161722m = u12.f159074f;

    /* JADX INFO: renamed from: n */
    private int f161723n;

    /* JADX INFO: renamed from: o */
    private long f161724o;

    /* JADX INFO: renamed from: a */
    public final void m143460a(int i3, int i4) {
        this.f161718i = i3;
        this.f161719j = i4;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: a */
    public final void mo134966a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        if (i3 == 0) {
            return;
        }
        int iMin = Math.min(i3, this.f161721l);
        this.f161724o += (long) (iMin / this.f152797b.f160879d);
        this.f161721l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f161721l > 0) {
            return;
        }
        int i4 = i3 - iMin;
        int length = (this.f161723n + i4) - this.f161722m.length;
        ByteBuffer byteBufferM136704a = m136704a(length);
        int i5 = this.f161723n;
        int i6 = u12.f159069a;
        int iMax = Math.max(0, Math.min(length, i5));
        byteBufferM136704a.put(this.f161722m, 0, iMax);
        int iMax2 = Math.max(0, Math.min(length - iMax, i4));
        byteBuffer.limit(byteBuffer.position() + iMax2);
        byteBufferM136704a.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i7 = i4 - iMax2;
        int i8 = this.f161723n - iMax;
        this.f161723n = i8;
        byte[] bArr = this.f161722m;
        System.arraycopy(bArr, iMax, bArr, 0, i8);
        byteBuffer.get(this.f161722m, this.f161723n, i7);
        this.f161723n += i7;
        byteBufferM136704a.flip();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi, com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: a */
    public final boolean mo136705a() {
        return super.mo136705a() && this.f161723n == 0;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: b */
    public final InterfaceC22755xf.a mo134968b(InterfaceC22755xf.a aVar) throws InterfaceC22755xf.b {
        if (aVar.f160878c != 2) {
            throw new InterfaceC22755xf.b(aVar);
        }
        this.f161720k = true;
        return (this.f161718i == 0 && this.f161719j == 0) ? InterfaceC22755xf.a.f160875e : aVar;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi, com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: c */
    public final ByteBuffer mo136707c() {
        int i3;
        if (super.mo136705a() && (i3 = this.f161723n) > 0) {
            m136704a(i3).put(this.f161722m, 0, this.f161723n).flip();
            this.f161723n = 0;
        }
        return super.mo136707c();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: f */
    protected final void mo134969f() {
        if (this.f161720k) {
            this.f161720k = false;
            int i3 = this.f161719j;
            int i4 = this.f152797b.f160879d;
            this.f161722m = new byte[i3 * i4];
            this.f161721l = this.f161718i * i4;
        }
        this.f161723n = 0;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: g */
    protected final void mo136710g() {
        if (this.f161720k) {
            int i3 = this.f161723n;
            if (i3 > 0) {
                this.f161724o += (long) (i3 / this.f152797b.f160879d);
            }
            this.f161723n = 0;
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: h */
    protected final void mo134970h() {
        this.f161722m = u12.f159074f;
    }

    /* JADX INFO: renamed from: i */
    public final long m143461i() {
        return this.f161724o;
    }

    /* JADX INFO: renamed from: j */
    public final void m143462j() {
        this.f161724o = 0L;
    }
}
