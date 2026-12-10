package com.fasterxml.jackson.databind.node;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: com.fasterxml.jackson.databind.node.a */
/* JADX INFO: loaded from: classes13.dex */
public abstract /* synthetic */ class AbstractC9519a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ BigDecimal m64921a(BigDecimal bigDecimal) {
        return bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros();
    }
}
