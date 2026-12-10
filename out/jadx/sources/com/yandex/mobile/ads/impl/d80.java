package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class d80 extends AbstractC21675gi {

    /* JADX INFO: renamed from: i */
    private static final int f151327i = Float.floatToIntBits(Float.NaN);

    d80() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: a */
    public final void mo134966a(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM136704a;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.f152797b.f160878c;
        if (i4 == 536870912) {
            byteBufferM136704a = m136704a((i3 / 3) * 4);
            while (iPosition < iLimit) {
                int iFloatToIntBits = Float.floatToIntBits((float) (((double) (((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits == f151327i) {
                    iFloatToIntBits = Float.floatToIntBits(0.0f);
                }
                byteBufferM136704a.putInt(iFloatToIntBits);
                iPosition += 3;
            }
        } else {
            if (i4 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferM136704a = m136704a(i3);
            while (iPosition < iLimit) {
                int iFloatToIntBits2 = Float.floatToIntBits((float) (((double) ((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits2 == f151327i) {
                    iFloatToIntBits2 = Float.floatToIntBits(0.0f);
                }
                byteBufferM136704a.putInt(iFloatToIntBits2);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM136704a.flip();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: b */
    public final InterfaceC22755xf.a mo134968b(InterfaceC22755xf.a aVar) throws InterfaceC22755xf.b {
        int i3 = aVar.f160878c;
        if (i3 == 536870912 || i3 == 805306368 || i3 == 4) {
            return i3 != 4 ? new InterfaceC22755xf.a(aVar.f160876a, aVar.f160877b, 4) : InterfaceC22755xf.a.f160875e;
        }
        throw new InterfaceC22755xf.b(aVar);
    }
}
