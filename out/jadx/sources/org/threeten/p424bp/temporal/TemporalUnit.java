package org.threeten.p424bp.temporal;

import org.threeten.p424bp.Duration;

/* JADX INFO: loaded from: classes13.dex */
public interface TemporalUnit {
    <R extends Temporal> R addTo(R r2, long j3);

    long between(Temporal temporal, Temporal temporal2);

    Duration getDuration();

    boolean isDateBased();

    boolean isDurationEstimated();

    boolean isSupportedBy(Temporal temporal);

    boolean isTimeBased();

    String toString();
}
