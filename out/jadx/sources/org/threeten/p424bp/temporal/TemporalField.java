package org.threeten.p424bp.temporal;

import java.util.Locale;
import java.util.Map;
import org.threeten.p424bp.format.ResolverStyle;

/* JADX INFO: loaded from: classes11.dex */
public interface TemporalField {
    <R extends Temporal> R adjustInto(R r2, long j3);

    TemporalUnit getBaseUnit();

    String getDisplayName(Locale locale);

    long getFrom(TemporalAccessor temporalAccessor);

    TemporalUnit getRangeUnit();

    boolean isDateBased();

    boolean isSupportedBy(TemporalAccessor temporalAccessor);

    boolean isTimeBased();

    ValueRange range();

    ValueRange rangeRefinedBy(TemporalAccessor temporalAccessor);

    TemporalAccessor resolve(Map<TemporalField, Long> map, TemporalAccessor temporalAccessor, ResolverStyle resolverStyle);
}
