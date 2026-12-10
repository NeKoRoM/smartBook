package com.yandex.mobile.ads.impl;

import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes14.dex */
public final class k20 extends yr1 {
    @Override // com.yandex.mobile.ads.impl.yr1
    /* JADX INFO: renamed from: a */
    protected final Metadata mo116276a(mv0 mv0Var, ByteBuffer byteBuffer) {
        ca1 ca1Var = new ca1(byteBuffer.limit(), byteBuffer.array());
        String strM134779q = ca1Var.m134779q();
        strM134779q.getClass();
        String strM134779q2 = ca1Var.m134779q();
        strM134779q2.getClass();
        return new Metadata(new EventMessage(strM134779q, strM134779q2, ca1Var.m134778p(), ca1Var.m134778p(), Arrays.copyOfRange(ca1Var.m134762c(), ca1Var.m134763d(), ca1Var.m134765e())));
    }
}
