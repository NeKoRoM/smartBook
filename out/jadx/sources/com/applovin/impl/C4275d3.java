package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.d3 */
/* JADX INFO: loaded from: classes11.dex */
final class C4275d3 extends AbstractC5338z1 {

    /* JADX INFO: renamed from: i */
    private int[] f53784i;

    /* JADX INFO: renamed from: j */
    private int[] f53785j;

    C4275d3() {
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: a */
    public void mo46220a(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) AbstractC4198b1.m46363a(this.f53785j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM54302a = m54302a(((iLimit - iPosition) / this.f60746b.f57335d) * this.f60747c.f57335d);
        while (iPosition < iLimit) {
            for (int i3 : iArr) {
                byteBufferM54302a.putShort(byteBuffer.getShort((i3 * 2) + iPosition));
            }
            iPosition += this.f60746b.f57335d;
        }
        byteBuffer.position(iLimit);
        byteBufferM54302a.flip();
    }

    /* JADX INFO: renamed from: a */
    public void m47061a(int[] iArr) {
        this.f53784i = iArr;
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: b */
    public InterfaceC4817p1.a mo46222b(InterfaceC4817p1.a aVar) throws InterfaceC4817p1.b {
        int[] iArr = this.f53784i;
        if (iArr == null) {
            return InterfaceC4817p1.a.f57331e;
        }
        if (aVar.f57334c != 2) {
            throw new InterfaceC4817p1.b(aVar);
        }
        boolean z2 = aVar.f57333b != iArr.length;
        int i3 = 0;
        while (i3 < iArr.length) {
            int i4 = iArr[i3];
            if (i4 >= aVar.f57333b) {
                throw new InterfaceC4817p1.b(aVar);
            }
            z2 |= i4 != i3;
            i3++;
        }
        return z2 ? new InterfaceC4817p1.a(aVar.f57332a, iArr.length, 2) : InterfaceC4817p1.a.f57331e;
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: g */
    protected void mo46224g() {
        this.f53785j = this.f53784i;
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: i */
    protected void mo46226i() {
        this.f53785j = null;
        this.f53784i = null;
    }
}
