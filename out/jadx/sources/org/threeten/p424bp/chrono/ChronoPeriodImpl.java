package org.threeten.p424bp.chrono;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.threeten.p424bp.DateTimeException;
import org.threeten.p424bp.jdk8.Jdk8Methods;
import org.threeten.p424bp.temporal.ChronoField;
import org.threeten.p424bp.temporal.ChronoUnit;
import org.threeten.p424bp.temporal.Temporal;
import org.threeten.p424bp.temporal.TemporalAmount;
import org.threeten.p424bp.temporal.TemporalQueries;
import org.threeten.p424bp.temporal.TemporalUnit;
import org.threeten.p424bp.temporal.UnsupportedTemporalTypeException;

/* JADX INFO: loaded from: classes4.dex */
final class ChronoPeriodImpl extends ChronoPeriod implements Serializable {
    private static final long serialVersionUID = 275618735781L;
    private final Chronology chronology;
    private final int days;
    private final int months;
    private final int years;

    public ChronoPeriodImpl(Chronology chronology, int i3, int i4, int i5) {
        this.chronology = chronology;
        this.years = i3;
        this.months = i4;
        this.days = i5;
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod, org.threeten.p424bp.temporal.TemporalAmount
    public Temporal addTo(Temporal temporal) {
        Jdk8Methods.requireNonNull(temporal, "temporal");
        Chronology chronology = (Chronology) temporal.query(TemporalQueries.chronology());
        if (chronology != null && !this.chronology.equals(chronology)) {
            throw new DateTimeException("Invalid chronology, required: " + this.chronology.getId() + ", but was: " + chronology.getId());
        }
        int i3 = this.years;
        if (i3 != 0) {
            temporal = temporal.plus(i3, ChronoUnit.YEARS);
        }
        int i4 = this.months;
        if (i4 != 0) {
            temporal = temporal.plus(i4, ChronoUnit.MONTHS);
        }
        int i5 = this.days;
        return i5 != 0 ? temporal.plus(i5, ChronoUnit.DAYS) : temporal;
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChronoPeriodImpl)) {
            return false;
        }
        ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) obj;
        return this.years == chronoPeriodImpl.years && this.months == chronoPeriodImpl.months && this.days == chronoPeriodImpl.days && this.chronology.equals(chronoPeriodImpl.chronology);
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod, org.threeten.p424bp.temporal.TemporalAmount
    public long get(TemporalUnit temporalUnit) {
        int i3;
        if (temporalUnit == ChronoUnit.YEARS) {
            i3 = this.years;
        } else if (temporalUnit == ChronoUnit.MONTHS) {
            i3 = this.months;
        } else {
            if (temporalUnit != ChronoUnit.DAYS) {
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
            }
            i3 = this.days;
        }
        return i3;
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod
    public Chronology getChronology() {
        return this.chronology;
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod, org.threeten.p424bp.temporal.TemporalAmount
    public List<TemporalUnit> getUnits() {
        return Collections.unmodifiableList(Arrays.asList(ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS));
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod
    public int hashCode() {
        return this.chronology.hashCode() + Integer.rotateLeft(this.years, 16) + Integer.rotateLeft(this.months, 8) + this.days;
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod
    public ChronoPeriod minus(TemporalAmount temporalAmount) {
        if (temporalAmount instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) temporalAmount;
            if (chronoPeriodImpl.getChronology().equals(getChronology())) {
                return new ChronoPeriodImpl(this.chronology, Jdk8Methods.safeSubtract(this.years, chronoPeriodImpl.years), Jdk8Methods.safeSubtract(this.months, chronoPeriodImpl.months), Jdk8Methods.safeSubtract(this.days, chronoPeriodImpl.days));
            }
        }
        throw new DateTimeException("Unable to subtract amount: " + temporalAmount);
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod
    public ChronoPeriod multipliedBy(int i3) {
        return new ChronoPeriodImpl(this.chronology, Jdk8Methods.safeMultiply(this.years, i3), Jdk8Methods.safeMultiply(this.months, i3), Jdk8Methods.safeMultiply(this.days, i3));
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod
    public ChronoPeriod normalized() {
        Chronology chronology = this.chronology;
        ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
        if (!chronology.range(chronoField).isFixed()) {
            return this;
        }
        long maximum = (this.chronology.range(chronoField).getMaximum() - this.chronology.range(chronoField).getMinimum()) + 1;
        long j3 = (((long) this.years) * maximum) + ((long) this.months);
        return new ChronoPeriodImpl(this.chronology, Jdk8Methods.safeToInt(j3 / maximum), Jdk8Methods.safeToInt(j3 % maximum), this.days);
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod
    public ChronoPeriod plus(TemporalAmount temporalAmount) {
        if (temporalAmount instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) temporalAmount;
            if (chronoPeriodImpl.getChronology().equals(getChronology())) {
                return new ChronoPeriodImpl(this.chronology, Jdk8Methods.safeAdd(this.years, chronoPeriodImpl.years), Jdk8Methods.safeAdd(this.months, chronoPeriodImpl.months), Jdk8Methods.safeAdd(this.days, chronoPeriodImpl.days));
            }
        }
        throw new DateTimeException("Unable to add amount: " + temporalAmount);
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod, org.threeten.p424bp.temporal.TemporalAmount
    public Temporal subtractFrom(Temporal temporal) {
        Jdk8Methods.requireNonNull(temporal, "temporal");
        Chronology chronology = (Chronology) temporal.query(TemporalQueries.chronology());
        if (chronology != null && !this.chronology.equals(chronology)) {
            throw new DateTimeException("Invalid chronology, required: " + this.chronology.getId() + ", but was: " + chronology.getId());
        }
        int i3 = this.years;
        if (i3 != 0) {
            temporal = temporal.minus(i3, ChronoUnit.YEARS);
        }
        int i4 = this.months;
        if (i4 != 0) {
            temporal = temporal.minus(i4, ChronoUnit.MONTHS);
        }
        int i5 = this.days;
        return i5 != 0 ? temporal.minus(i5, ChronoUnit.DAYS) : temporal;
    }

    @Override // org.threeten.p424bp.chrono.ChronoPeriod
    public String toString() {
        if (isZero()) {
            return this.chronology + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.chronology);
        sb.append(' ');
        sb.append('P');
        int i3 = this.years;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('Y');
        }
        int i4 = this.months;
        if (i4 != 0) {
            sb.append(i4);
            sb.append('M');
        }
        int i5 = this.days;
        if (i5 != 0) {
            sb.append(i5);
            sb.append('D');
        }
        return sb.toString();
    }
}
