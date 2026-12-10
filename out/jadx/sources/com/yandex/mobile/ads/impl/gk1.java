package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
final class gk1 extends AbstractC21675gi {
    gk1() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: a */
    public final void mo134966a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.f152797b.f160878c;
        if (i4 == 3) {
            i3 *= 2;
        } else if (i4 == 4) {
            i3 /= 2;
        } else if (i4 != 268435456) {
            if (i4 != 536870912) {
                if (i4 != 805306368) {
                    throw new IllegalStateException();
                }
                i3 /= 2;
            } else {
                i3 /= 3;
                i3 *= 2;
            }
        }
        ByteBuffer byteBufferM136704a = m136704a(i3);
        int i5 = this.f152797b.f160878c;
        if (i5 == 3) {
            while (iPosition < iLimit) {
                byteBufferM136704a.put((byte) 0);
                byteBufferM136704a.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i5 == 4) {
            while (iPosition < iLimit) {
                float f3 = byteBuffer.getFloat(iPosition);
                int i6 = u12.f159069a;
                short sMax = (short) (Math.max(-1.0f, Math.min(f3, 1.0f)) * 32767.0f);
                byteBufferM136704a.put((byte) (sMax & 255));
                byteBufferM136704a.put((byte) ((sMax >> 8) & 255));
                iPosition += 4;
            }
        } else if (i5 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM136704a.put(byteBuffer.get(iPosition + 1));
                byteBufferM136704a.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i5 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferM136704a.put(byteBuffer.get(iPosition + 1));
                byteBufferM136704a.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i5 != 805306368) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferM136704a.put(byteBuffer.get(iPosition + 2));
                byteBufferM136704a.put(byteBuffer.get(iPosition + 3));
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
        if (i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 536870912 || i3 == 805306368 || i3 == 4) {
            return i3 != 2 ? new InterfaceC22755xf.a(aVar.f160876a, aVar.f160877b, 2) : InterfaceC22755xf.a.f160875e;
        }
        throw new InterfaceC22755xf.b(aVar);
    }
}
