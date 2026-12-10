package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.wi */
/* JADX INFO: loaded from: classes4.dex */
final class C5244wi extends AbstractC5338z1 {
    C5244wi() {
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: a */
    public void mo46220a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.f60746b.f57334c;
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
        ByteBuffer byteBufferM54302a = m54302a(i3);
        int i5 = this.f60746b.f57334c;
        if (i5 == 3) {
            while (iPosition < iLimit) {
                byteBufferM54302a.put((byte) 0);
                byteBufferM54302a.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i5 == 4) {
            while (iPosition < iLimit) {
                short sM53910a = (short) (AbstractC5288xp.m53910a(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM54302a.put((byte) (sM53910a & 255));
                byteBufferM54302a.put((byte) ((sM53910a >> 8) & 255));
                iPosition += 4;
            }
        } else if (i5 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM54302a.put(byteBuffer.get(iPosition + 1));
                byteBufferM54302a.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i5 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferM54302a.put(byteBuffer.get(iPosition + 1));
                byteBufferM54302a.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i5 != 805306368) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferM54302a.put(byteBuffer.get(iPosition + 2));
                byteBufferM54302a.put(byteBuffer.get(iPosition + 3));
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
        if (i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 536870912 || i3 == 805306368 || i3 == 4) {
            return i3 != 2 ? new InterfaceC4817p1.a(aVar.f57332a, aVar.f57333b, 2) : InterfaceC4817p1.a.f57331e;
        }
        throw new InterfaceC4817p1.b(aVar);
    }
}
