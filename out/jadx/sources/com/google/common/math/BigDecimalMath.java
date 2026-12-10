package com.google.common.math;

import com.google.common.annotations.GwtIncompatible;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class BigDecimalMath {

    /* JADX INFO: loaded from: classes11.dex */
    private static class BigDecimalToDoubleRounder extends ToDoubleRounder<BigDecimal> {

        /* JADX INFO: renamed from: a */
        static final BigDecimalToDoubleRounder f87872a = new BigDecimalToDoubleRounder();

        private BigDecimalToDoubleRounder() {
        }
    }
}
