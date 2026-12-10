package com.applovin.impl;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.w7 */
/* JADX INFO: loaded from: classes6.dex */
public final class C5233w7 extends AbstractC4292dk {
    @Override // com.applovin.impl.AbstractC4292dk
    /* JADX INFO: renamed from: a */
    protected C4175af mo45732a(C4287df c4287df, ByteBuffer byteBuffer) {
        return new C4175af(m53374a(new C4177ah(byteBuffer.array(), byteBuffer.limit())));
    }

    /* JADX INFO: renamed from: a */
    public C5196v7 m53374a(C4177ah c4177ah) {
        return new C5196v7((String) AbstractC4198b1.m46363a((Object) c4177ah.m46108t()), (String) AbstractC4198b1.m46363a((Object) c4177ah.m46108t()), c4177ah.m46107s(), c4177ah.m46107s(), Arrays.copyOfRange(c4177ah.m46087c(), c4177ah.m46088d(), c4177ah.m46090e()));
    }
}
