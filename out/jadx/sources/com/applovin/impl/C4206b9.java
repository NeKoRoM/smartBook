package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.b9 */
/* JADX INFO: loaded from: classes4.dex */
final class C4206b9 extends AbstractC5338z1 {

    /* JADX INFO: renamed from: i */
    private static final int f53295i = Float.floatToIntBits(Float.NaN);

    C4206b9() {
    }

    /* JADX INFO: renamed from: a */
    private static void m46519a(int i3, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i3) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f53295i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: a */
    public void mo46220a(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM54302a;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.f60746b.f57334c;
        if (i4 == 536870912) {
            byteBufferM54302a = m54302a((i3 / 3) * 4);
            while (iPosition < iLimit) {
                m46519a(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferM54302a);
                iPosition += 3;
            }
        } else {
            if (i4 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferM54302a = m54302a(i3);
            while (iPosition < iLimit) {
                m46519a((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferM54302a);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM54302a.flip();
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: b */
    public InterfaceC4817p1.a mo46222b(InterfaceC4817p1.a aVar) throws InterfaceC4817p1.b {
        int i3 = aVar.f57334c;
        if (AbstractC5288xp.m53992f(i3)) {
            return i3 != 4 ? new InterfaceC4817p1.a(aVar.f57332a, aVar.f57333b, 4) : InterfaceC4817p1.a.f57331e;
        }
        throw new InterfaceC4817p1.b(aVar);
    }
}
