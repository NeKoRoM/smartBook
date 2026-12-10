package org.threeten.p424bp.format;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Locale;
import org.threeten.p424bp.DateTimeException;
import org.threeten.p424bp.Instant;
import org.threeten.p424bp.ZoneId;
import org.threeten.p424bp.ZoneOffset;
import org.threeten.p424bp.chrono.ChronoLocalDate;
import org.threeten.p424bp.chrono.Chronology;
import org.threeten.p424bp.chrono.IsoChronology;
import org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor;
import org.threeten.p424bp.jdk8.Jdk8Methods;
import org.threeten.p424bp.temporal.ChronoField;
import org.threeten.p424bp.temporal.TemporalAccessor;
import org.threeten.p424bp.temporal.TemporalField;
import org.threeten.p424bp.temporal.TemporalQueries;
import org.threeten.p424bp.temporal.TemporalQuery;
import org.threeten.p424bp.temporal.ValueRange;

/* JADX INFO: loaded from: classes3.dex */
final class DateTimePrintContext {
    private Locale locale;
    private int optional;
    private DecimalStyle symbols;
    private TemporalAccessor temporal;

    DateTimePrintContext(TemporalAccessor temporalAccessor, Locale locale, DecimalStyle decimalStyle) {
        this.temporal = temporalAccessor;
        this.locale = locale;
        this.symbols = decimalStyle;
    }

    DateTimePrintContext(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        this.temporal = adjust(temporalAccessor, dateTimeFormatter);
        this.locale = dateTimeFormatter.getLocale();
        this.symbols = dateTimeFormatter.getDecimalStyle();
    }

    private static TemporalAccessor adjust(final TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        Chronology chronology = dateTimeFormatter.getChronology();
        ZoneId zone = dateTimeFormatter.getZone();
        if (chronology == null && zone == null) {
            return temporalAccessor;
        }
        Chronology chronology2 = (Chronology) temporalAccessor.query(TemporalQueries.chronology());
        final ZoneId zoneId = (ZoneId) temporalAccessor.query(TemporalQueries.zoneId());
        final ChronoLocalDate chronoLocalDateDate = null;
        if (Jdk8Methods.equals(chronology2, chronology)) {
            chronology = null;
        }
        if (Jdk8Methods.equals(zoneId, zone)) {
            zone = null;
        }
        if (chronology == null && zone == null) {
            return temporalAccessor;
        }
        final Chronology chronology3 = chronology != null ? chronology : chronology2;
        if (zone != null) {
            zoneId = zone;
        }
        if (zone != null) {
            if (temporalAccessor.isSupported(ChronoField.INSTANT_SECONDS)) {
                if (chronology3 == null) {
                    chronology3 = IsoChronology.INSTANCE;
                }
                return chronology3.zonedDateTime(Instant.from(temporalAccessor), zone);
            }
            ZoneId zoneIdNormalized = zone.normalized();
            ZoneOffset zoneOffset = (ZoneOffset) temporalAccessor.query(TemporalQueries.offset());
            if ((zoneIdNormalized instanceof ZoneOffset) && zoneOffset != null && !zoneIdNormalized.equals(zoneOffset)) {
                throw new DateTimeException("Invalid override zone for temporal: " + zone + " " + temporalAccessor);
            }
        }
        if (chronology != null) {
            if (temporalAccessor.isSupported(ChronoField.EPOCH_DAY)) {
                chronoLocalDateDate = chronology3.date(temporalAccessor);
            } else if (chronology != IsoChronology.INSTANCE || chronology2 != null) {
                for (ChronoField chronoField : ChronoField.values()) {
                    if (chronoField.isDateBased() && temporalAccessor.isSupported(chronoField)) {
                        throw new DateTimeException("Invalid override chronology for temporal: " + chronology + " " + temporalAccessor);
                    }
                }
            }
        }
        return new DefaultInterfaceTemporalAccessor() { // from class: org.threeten.bp.format.DateTimePrintContext.1
            @Override // org.threeten.p424bp.temporal.TemporalAccessor
            public long getLong(TemporalField temporalField) {
                return (chronoLocalDateDate == null || !temporalField.isDateBased()) ? temporalAccessor.getLong(temporalField) : chronoLocalDateDate.getLong(temporalField);
            }

            @Override // org.threeten.p424bp.temporal.TemporalAccessor
            public boolean isSupported(TemporalField temporalField) {
                return (chronoLocalDateDate == null || !temporalField.isDateBased()) ? temporalAccessor.isSupported(temporalField) : chronoLocalDateDate.isSupported(temporalField);
            }

            @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
            public <R> R query(TemporalQuery<R> temporalQuery) {
                if (temporalQuery == TemporalQueries.chronology()) {
                    return (R) chronology3;
                }
                if (temporalQuery == TemporalQueries.zoneId()) {
                    return (R) zoneId;
                }
                return temporalQuery == TemporalQueries.precision() ? (R) temporalAccessor.query(temporalQuery) : temporalQuery.queryFrom(this);
            }

            @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
            public ValueRange range(TemporalField temporalField) {
                return (chronoLocalDateDate == null || !temporalField.isDateBased()) ? temporalAccessor.range(temporalField) : chronoLocalDateDate.range(temporalField);
            }
        };
    }

    void endOptional() {
        this.optional--;
    }

    Locale getLocale() {
        return this.locale;
    }

    DecimalStyle getSymbols() {
        return this.symbols;
    }

    TemporalAccessor getTemporal() {
        return this.temporal;
    }

    Long getValue(TemporalField temporalField) {
        try {
            return Long.valueOf(this.temporal.getLong(temporalField));
        } catch (DateTimeException e3) {
            if (this.optional > 0) {
                return null;
            }
            throw e3;
        }
    }

    <R> R getValue(TemporalQuery<R> temporalQuery) {
        R r2 = (R) this.temporal.query(temporalQuery);
        if (r2 != null || this.optional != 0) {
            return r2;
        }
        throw new DateTimeException("Unable to extract value: " + this.temporal.getClass());
    }

    void setDateTime(TemporalAccessor temporalAccessor) {
        Jdk8Methods.requireNonNull(temporalAccessor, "temporal");
        this.temporal = temporalAccessor;
    }

    void setLocale(Locale locale) {
        Jdk8Methods.requireNonNull(locale, CommonUrlParts.LOCALE);
        this.locale = locale;
    }

    void startOptional() {
        this.optional++;
    }

    public String toString() {
        return this.temporal.toString();
    }
}
