package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cm */
/* JADX INFO: loaded from: classes12.dex */
final class C21416cm extends AbstractC21675gi {

    /* JADX INFO: renamed from: i */
    @Nullable
    private int[] f151065i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private int[] f151066j;

    C21416cm() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: a */
    public final void mo134966a(ByteBuffer byteBuffer) {
        int[] iArr = this.f151066j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM136704a = m136704a(((iLimit - iPosition) / this.f152797b.f160879d) * this.f152798c.f160879d);
        while (iPosition < iLimit) {
            for (int i3 : iArr) {
                byteBufferM136704a.putShort(byteBuffer.getShort((i3 * 2) + iPosition));
            }
            iPosition += this.f152797b.f160879d;
        }
        byteBuffer.position(iLimit);
        byteBufferM136704a.flip();
    }

    /* JADX INFO: renamed from: a */
    public final void m134967a(@Nullable int[] iArr) {
        this.f151065i = iArr;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: b */
    public final InterfaceC22755xf.a mo134968b(InterfaceC22755xf.a aVar) throws InterfaceC22755xf.b {
        int[] iArr = this.f151065i;
        if (iArr == null) {
            return InterfaceC22755xf.a.f160875e;
        }
        if (aVar.f160878c != 2) {
            throw new InterfaceC22755xf.b(aVar);
        }
        boolean z2 = aVar.f160877b != iArr.length;
        int i3 = 0;
        while (i3 < iArr.length) {
            int i4 = iArr[i3];
            if (i4 >= aVar.f160877b) {
                throw new InterfaceC22755xf.b(aVar);
            }
            z2 |= i4 != i3;
            i3++;
        }
        return z2 ? new InterfaceC22755xf.a(aVar.f160876a, iArr.length, 2) : InterfaceC22755xf.a.f160875e;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: f */
    protected final void mo134969f() {
        this.f151066j = this.f151065i;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21675gi
    /* JADX INFO: renamed from: h */
    protected final void mo134970h() {
        this.f151066j = null;
        this.f151065i = null;
    }
}
