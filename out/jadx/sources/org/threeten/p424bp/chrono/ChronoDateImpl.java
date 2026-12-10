package org.threeten.p424bp.chrono;

import java.io.Serializable;
import org.threeten.p424bp.DateTimeException;
import org.threeten.p424bp.LocalDate;
import org.threeten.p424bp.LocalTime;
import org.threeten.p424bp.chrono.ChronoLocalDate;
import org.threeten.p424bp.jdk8.Jdk8Methods;
import org.threeten.p424bp.temporal.ChronoUnit;
import org.threeten.p424bp.temporal.Temporal;
import org.threeten.p424bp.temporal.TemporalAccessor;
import org.threeten.p424bp.temporal.TemporalAdjuster;
import org.threeten.p424bp.temporal.TemporalUnit;

/* JADX INFO: loaded from: classes12.dex */
abstract class ChronoDateImpl<D extends ChronoLocalDate> extends ChronoLocalDate implements Temporal, TemporalAdjuster, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    /* JADX INFO: renamed from: org.threeten.bp.chrono.ChronoDateImpl$1 */
    static /* synthetic */ class C259841 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoUnit;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoUnit = iArr;
            try {
                iArr[ChronoUnit.DAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.WEEKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MONTHS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.YEARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.DECADES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.CENTURIES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MILLENNIA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    ChronoDateImpl() {
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public ChronoLocalDateTime<?> atTime(LocalTime localTime) {
        return ChronoLocalDateTimeImpl.m165380of(this, localTime);
    }

    ChronoDateImpl<D> minusDays(long j3) {
        return j3 == Long.MIN_VALUE ? plusDays(Long.MAX_VALUE).plusDays(1L) : plusDays(-j3);
    }

    ChronoDateImpl<D> minusMonths(long j3) {
        return j3 == Long.MIN_VALUE ? plusMonths(Long.MAX_VALUE).plusMonths(1L) : plusMonths(-j3);
    }

    ChronoDateImpl<D> minusWeeks(long j3) {
        return j3 == Long.MIN_VALUE ? plusWeeks(Long.MAX_VALUE).plusWeeks(1L) : plusWeeks(-j3);
    }

    ChronoDateImpl<D> minusYears(long j3) {
        return j3 == Long.MIN_VALUE ? plusYears(Long.MAX_VALUE).plusYears(1L) : plusYears(-j3);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.temporal.Temporal
    public ChronoDateImpl<D> plus(long j3, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (ChronoDateImpl) getChronology().ensureChronoLocalDate(temporalUnit.addTo(this, j3));
        }
        switch (C259841.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return plusDays(j3);
            case 2:
                return plusDays(Jdk8Methods.safeMultiply(j3, 7));
            case 3:
                return plusMonths(j3);
            case 4:
                return plusYears(j3);
            case 5:
                return plusYears(Jdk8Methods.safeMultiply(j3, 10));
            case 6:
                return plusYears(Jdk8Methods.safeMultiply(j3, 100));
            case 7:
                return plusYears(Jdk8Methods.safeMultiply(j3, 1000));
            default:
                throw new DateTimeException(temporalUnit + " not valid for chronology " + getChronology().getId());
        }
    }

    abstract ChronoDateImpl<D> plusDays(long j3);

    abstract ChronoDateImpl<D> plusMonths(long j3);

    ChronoDateImpl<D> plusWeeks(long j3) {
        return plusDays(Jdk8Methods.safeMultiply(j3, 7));
    }

    abstract ChronoDateImpl<D> plusYears(long j3);

    @Override // org.threeten.p424bp.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        ChronoLocalDate chronoLocalDateDate = getChronology().date(temporal);
        return temporalUnit instanceof ChronoUnit ? LocalDate.from((TemporalAccessor) this).until(chronoLocalDateDate, temporalUnit) : temporalUnit.between(this, chronoLocalDateDate);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public ChronoPeriod until(ChronoLocalDate chronoLocalDate) {
        throw new UnsupportedOperationException("Not supported in ThreeTen backport");
    }
}
