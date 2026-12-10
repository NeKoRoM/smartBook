package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.dk */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4292dk implements InterfaceC4212bf {
    @Override // com.applovin.impl.InterfaceC4212bf
    /* JADX INFO: renamed from: a */
    public final C4175af mo46567a(C4287df c4287df) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC4198b1.m46363a(c4287df.f57078c);
        AbstractC4198b1.m46366a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (c4287df.m49368d()) {
            return null;
        }
        return mo45732a(c4287df, byteBuffer);
    }

    /* JADX INFO: renamed from: a */
    protected abstract C4175af mo45732a(C4287df c4287df, ByteBuffer byteBuffer);
}
