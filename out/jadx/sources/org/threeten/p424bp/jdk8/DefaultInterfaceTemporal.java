package org.threeten.p424bp.jdk8;

import org.threeten.p424bp.temporal.Temporal;
import org.threeten.p424bp.temporal.TemporalAdjuster;
import org.threeten.p424bp.temporal.TemporalAmount;
import org.threeten.p424bp.temporal.TemporalUnit;

/* JADX INFO: loaded from: classes14.dex */
public abstract class DefaultInterfaceTemporal extends DefaultInterfaceTemporalAccessor implements Temporal {
    public Temporal minus(long j3, TemporalUnit temporalUnit) {
        return j3 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j3, temporalUnit);
    }

    public Temporal minus(TemporalAmount temporalAmount) {
        return temporalAmount.subtractFrom(this);
    }

    public Temporal plus(TemporalAmount temporalAmount) {
        return temporalAmount.addTo(this);
    }

    public Temporal with(TemporalAdjuster temporalAdjuster) {
        return temporalAdjuster.adjustInto(this);
    }
}
