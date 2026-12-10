package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes11.dex */
public final class pr1 extends AbstractC21675gi {

    /* JADX INFO: renamed from: i */
    private final long f156844i = 150000;

    /* JADX INFO: renamed from: j */
    private final long f156845j = 20000;

    /* JADX INFO: renamed from: k */
    private final short f156846k = 1024;

    /* JADX INFO: renamed from: l */
    private int f156847l;

    /* JADX INFO: renamed from: m */
    private boolean f156848m;

    /* JADX INFO: renamed from: n */
    private byte[] f156849n;

    /* JADX INFO: renamed from: o */
    private byte[] f156850o;

    /* JADX INFO: renamed from: p */
    private int f156851p;

    /* JADX INFO: renamed from: q */
    private int f156852q;

    /* JADX INFO: renamed from: r */
    private int f156853r;

    /* JADX INFO: renamed from: s */
    private boolean f156854s;

    /* JADX INFO: renamed from: t */
    private long f156855t;

    public pr1(int i3) {
        byte[] bArr = u12.f159074f;
        this.f156849n = bArr;
        this.f156850o = bArr;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: a */
    public final void mo134966a(ByteBuffer byteBuffer) {
        int iLimit;
        int iLimit2;
        int iPosition;
        while (byteBuffer.hasRemaining() && !m136709e()) {
            int i3 = this.f156851p;
            if (i3 == 0) {
                int iLimit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit3, byteBuffer.position() + this.f156849n.length));
                int iLimit4 = byteBuffer.limit() - 2;
                while (true) {
                    if (iLimit4 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else {
                        if (Math.abs((int) byteBuffer.getShort(iLimit4)) > this.f156846k) {
                            int i4 = this.f156847l;
                            iPosition = ((iLimit4 / i4) * i4) + i4;
                            break;
                        }
                        iLimit4 -= 2;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.f156851p = 1;
                } else {
                    byteBuffer.limit(iPosition);
                    int iRemaining = byteBuffer.remaining();
                    m136704a(iRemaining).put(byteBuffer).flip();
                    if (iRemaining > 0) {
                        this.f156854s = true;
                    }
                }
                byteBuffer.limit(iLimit3);
            } else if (i3 == 1) {
                int iLimit5 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position();
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit2 = byteBuffer.limit();
                        break;
                    } else {
                        if (Math.abs((int) byteBuffer.getShort(iPosition2)) > this.f156846k) {
                            int i5 = this.f156847l;
                            iLimit2 = (iPosition2 / i5) * i5;
                            break;
                        }
                        iPosition2 += 2;
                    }
                }
                int iPosition3 = iLimit2 - byteBuffer.position();
                byte[] bArr = this.f156849n;
                int length = bArr.length;
                int i6 = this.f156852q;
                int i7 = length - i6;
                if (iLimit2 >= iLimit5 || iPosition3 >= i7) {
                    int iMin = Math.min(iPosition3, i7);
                    byteBuffer.limit(byteBuffer.position() + iMin);
                    byteBuffer.get(this.f156849n, this.f156852q, iMin);
                    int i8 = this.f156852q + iMin;
                    this.f156852q = i8;
                    byte[] bArr2 = this.f156849n;
                    if (i8 == bArr2.length) {
                        if (this.f156854s) {
                            int i9 = this.f156853r;
                            m136704a(i9).put(bArr2, 0, i9).flip();
                            if (i9 > 0) {
                                this.f156854s = true;
                            }
                            this.f156855t += (long) ((this.f156852q - (this.f156853r * 2)) / this.f156847l);
                        } else {
                            this.f156855t += (long) ((i8 - this.f156853r) / this.f156847l);
                        }
                        byte[] bArr3 = this.f156849n;
                        int i10 = this.f156852q;
                        int iMin2 = Math.min(byteBuffer.remaining(), this.f156853r);
                        int i11 = this.f156853r - iMin2;
                        System.arraycopy(bArr3, i10 - i11, this.f156850o, 0, i11);
                        byteBuffer.position(byteBuffer.limit() - iMin2);
                        byteBuffer.get(this.f156850o, i11, iMin2);
                        this.f156852q = 0;
                        this.f156851p = 2;
                    }
                    byteBuffer.limit(iLimit5);
                } else {
                    m136704a(i6).put(bArr, 0, i6).flip();
                    if (i6 > 0) {
                        this.f156854s = true;
                    }
                    this.f156852q = 0;
                    this.f156851p = 0;
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException();
                }
                int iLimit6 = byteBuffer.limit();
                int iPosition4 = byteBuffer.position();
                while (true) {
                    if (iPosition4 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    } else {
                        if (Math.abs((int) byteBuffer.getShort(iPosition4)) > this.f156846k) {
                            int i12 = this.f156847l;
                            iLimit = (iPosition4 / i12) * i12;
                            break;
                        }
                        iPosition4 += 2;
                    }
                }
                byteBuffer.limit(iLimit);
                this.f156855t += (long) (byteBuffer.remaining() / this.f156847l);
                byte[] bArr4 = this.f156850o;
                int i13 = this.f156853r;
                int iMin3 = Math.min(byteBuffer.remaining(), this.f156853r);
                int i14 = this.f156853r - iMin3;
                System.arraycopy(bArr4, i13 - i14, this.f156850o, 0, i14);
                byteBuffer.position(byteBuffer.limit() - iMin3);
                byteBuffer.get(this.f156850o, i14, iMin3);
                if (iLimit < iLimit6) {
                    byte[] bArr5 = this.f156850o;
                    int i15 = this.f156853r;
                    m136704a(i15).put(bArr5, 0, i15).flip();
                    if (i15 > 0) {
                        this.f156854s = true;
                    }
                    this.f156851p = 0;
                    byteBuffer.limit(iLimit6);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139858a(boolean z2) {
        this.f156848m = z2;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: b */
    public final InterfaceC22755xf.a mo134968b(InterfaceC22755xf.a aVar) throws InterfaceC22755xf.b {
        if (aVar.f160878c == 2) {
            return this.f156848m ? aVar : InterfaceC22755xf.a.f160875e;
        }
        throw new InterfaceC22755xf.b(aVar);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: f */
    protected final void mo134969f() {
        if (this.f156848m) {
            InterfaceC22755xf.a aVar = this.f152797b;
            int i3 = aVar.f160879d;
            this.f156847l = i3;
            long j3 = this.f156844i;
            long j4 = aVar.f160876a;
            int i4 = ((int) ((j3 * j4) / 1000000)) * i3;
            if (this.f156849n.length != i4) {
                this.f156849n = new byte[i4];
            }
            int i5 = ((int) ((this.f156845j * j4) / 1000000)) * i3;
            this.f156853r = i5;
            if (this.f156850o.length != i5) {
                this.f156850o = new byte[i5];
            }
        }
        this.f156851p = 0;
        this.f156855t = 0L;
        this.f156852q = 0;
        this.f156854s = false;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: g */
    protected final void mo136710g() {
        int i3 = this.f156852q;
        if (i3 > 0) {
            m136704a(i3).put(this.f156849n, 0, i3).flip();
            if (i3 > 0) {
                this.f156854s = true;
            }
        }
        if (this.f156854s) {
            return;
        }
        this.f156855t += (long) (this.f156853r / this.f156847l);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: h */
    protected final void mo134970h() {
        this.f156848m = false;
        this.f156853r = 0;
        byte[] bArr = u12.f159074f;
        this.f156849n = bArr;
        this.f156850o = bArr;
    }

    /* JADX INFO: renamed from: i */
    public final long m139859i() {
        return this.f156855t;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi, com.yandex.mobile.ads.impl.InterfaceC22755xf
    public final boolean isActive() {
        return this.f156848m;
    }
}
