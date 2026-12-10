package org.threeten.p424bp.chrono;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Calendar;
import org.threeten.p424bp.Clock;
import org.threeten.p424bp.DateTimeException;
import org.threeten.p424bp.LocalDate;
import org.threeten.p424bp.LocalTime;
import org.threeten.p424bp.Period;
import org.threeten.p424bp.ZoneId;
import org.threeten.p424bp.jdk8.Jdk8Methods;
import org.threeten.p424bp.temporal.ChronoField;
import org.threeten.p424bp.temporal.Temporal;
import org.threeten.p424bp.temporal.TemporalAccessor;
import org.threeten.p424bp.temporal.TemporalAdjuster;
import org.threeten.p424bp.temporal.TemporalAmount;
import org.threeten.p424bp.temporal.TemporalField;
import org.threeten.p424bp.temporal.TemporalUnit;
import org.threeten.p424bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.p424bp.temporal.ValueRange;

/* JADX INFO: loaded from: classes3.dex */
public final class JapaneseDate extends ChronoDateImpl<JapaneseDate> implements Serializable {
    static final LocalDate MIN_DATE = LocalDate.m165350of(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;
    private transient JapaneseEra era;
    private final LocalDate isoDate;
    private transient int yearOfEra;

    /* JADX INFO: renamed from: org.threeten.bp.chrono.JapaneseDate$1 */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class C259951 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoField;

        static {
            int[] iArr = new int[ChronoField.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoField = iArr;
            try {
                iArr[ChronoField.DAY_OF_YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR_OF_ERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_YEAR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    JapaneseDate(LocalDate localDate) {
        if (localDate.isBefore(MIN_DATE)) {
            throw new DateTimeException("Minimum supported date is January 1st Meiji 6");
        }
        JapaneseEra japaneseEraFrom = JapaneseEra.from(localDate);
        this.era = japaneseEraFrom;
        this.yearOfEra = localDate.getYear() - (japaneseEraFrom.startDate().getYear() - 1);
        this.isoDate = localDate;
    }

    JapaneseDate(JapaneseEra japaneseEra, int i3, LocalDate localDate) {
        if (localDate.isBefore(MIN_DATE)) {
            throw new DateTimeException("Minimum supported date is January 1st Meiji 6");
        }
        this.era = japaneseEra;
        this.yearOfEra = i3;
        this.isoDate = localDate;
    }

    private ValueRange actualRange(int i3) {
        Calendar calendar = Calendar.getInstance(JapaneseChronology.LOCALE);
        calendar.set(0, this.era.getValue() + 2);
        calendar.set(this.yearOfEra, this.isoDate.getMonthValue() - 1, this.isoDate.getDayOfMonth());
        return ValueRange.m165395of(calendar.getActualMinimum(i3), calendar.getActualMaximum(i3));
    }

    public static JapaneseDate from(TemporalAccessor temporalAccessor) {
        return JapaneseChronology.INSTANCE.date(temporalAccessor);
    }

    private long getDayOfYear() {
        return this.yearOfEra == 1 ? (this.isoDate.getDayOfYear() - this.era.startDate().getDayOfYear()) + 1 : this.isoDate.getDayOfYear();
    }

    public static JapaneseDate now() {
        return now(Clock.systemDefaultZone());
    }

    public static JapaneseDate now(Clock clock) {
        return new JapaneseDate(LocalDate.now(clock));
    }

    public static JapaneseDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    /* JADX INFO: renamed from: of */
    public static JapaneseDate m165387of(int i3, int i4, int i5) {
        return new JapaneseDate(LocalDate.m165350of(i3, i4, i5));
    }

    /* JADX INFO: renamed from: of */
    public static JapaneseDate m165388of(JapaneseEra japaneseEra, int i3, int i4, int i5) {
        Jdk8Methods.requireNonNull(japaneseEra, "era");
        if (i3 < 1) {
            throw new DateTimeException("Invalid YearOfEra: " + i3);
        }
        LocalDate localDateStartDate = japaneseEra.startDate();
        LocalDate localDateEndDate = japaneseEra.endDate();
        LocalDate localDateM165350of = LocalDate.m165350of((localDateStartDate.getYear() - 1) + i3, i4, i5);
        if (!localDateM165350of.isBefore(localDateStartDate) && !localDateM165350of.isAfter(localDateEndDate)) {
            return new JapaneseDate(japaneseEra, i3, localDateM165350of);
        }
        throw new DateTimeException("Requested date is outside bounds of era " + japaneseEra);
    }

    static JapaneseDate ofYearDay(JapaneseEra japaneseEra, int i3, int i4) {
        Jdk8Methods.requireNonNull(japaneseEra, "era");
        if (i3 < 1) {
            throw new DateTimeException("Invalid YearOfEra: " + i3);
        }
        LocalDate localDateStartDate = japaneseEra.startDate();
        LocalDate localDateEndDate = japaneseEra.endDate();
        if (i3 == 1 && (i4 = i4 + (localDateStartDate.getDayOfYear() - 1)) > localDateStartDate.lengthOfYear()) {
            throw new DateTimeException("DayOfYear exceeds maximum allowed in the first year of era " + japaneseEra);
        }
        LocalDate localDateOfYearDay = LocalDate.ofYearDay((localDateStartDate.getYear() - 1) + i3, i4);
        if (!localDateOfYearDay.isBefore(localDateStartDate) && !localDateOfYearDay.isAfter(localDateEndDate)) {
            return new JapaneseDate(japaneseEra, i3, localDateOfYearDay);
        }
        throw new DateTimeException("Requested date is outside bounds of era " + japaneseEra);
    }

    static ChronoLocalDate readExternal(DataInput dataInput) throws IOException {
        return JapaneseChronology.INSTANCE.date(dataInput.readInt(), (int) dataInput.readByte(), (int) dataInput.readByte());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        JapaneseEra japaneseEraFrom = JapaneseEra.from(this.isoDate);
        this.era = japaneseEraFrom;
        this.yearOfEra = this.isoDate.getYear() - (japaneseEraFrom.startDate().getYear() - 1);
    }

    private JapaneseDate with(LocalDate localDate) {
        return localDate.equals(this.isoDate) ? this : new JapaneseDate(localDate);
    }

    private JapaneseDate withYear(int i3) {
        return withYear(getEra(), i3);
    }

    private JapaneseDate withYear(JapaneseEra japaneseEra, int i3) {
        return with(this.isoDate.withYear(JapaneseChronology.INSTANCE.prolepticYear(japaneseEra, i3)));
    }

    private Object writeReplace() {
        return new Ser((byte) 1, this);
    }

    @Override // org.threeten.p424bp.chrono.ChronoDateImpl, org.threeten.p424bp.chrono.ChronoLocalDate
    public final ChronoLocalDateTime<JapaneseDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JapaneseDate) {
            return this.isoDate.equals(((JapaneseDate) obj).isoDate);
        }
        return false;
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public JapaneseChronology getChronology() {
        return JapaneseChronology.INSTANCE;
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public JapaneseEra getEra() {
        return this.era;
    }

    @Override // org.threeten.p424bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        switch (C259951.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return getDayOfYear();
            case 2:
                return this.yearOfEra;
            case 3:
            case 4:
            case 5:
            case 6:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
            case 7:
                return this.era.getValue();
            default:
                return this.isoDate.getLong(temporalField);
        }
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public int hashCode() {
        return getChronology().getId().hashCode() ^ this.isoDate.hashCode();
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        if (temporalField == ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH || temporalField == ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR || temporalField == ChronoField.ALIGNED_WEEK_OF_MONTH || temporalField == ChronoField.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        return super.isSupported(temporalField);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public int lengthOfMonth() {
        return this.isoDate.lengthOfMonth();
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public int lengthOfYear() {
        Calendar calendar = Calendar.getInstance(JapaneseChronology.LOCALE);
        calendar.set(0, this.era.getValue() + 2);
        calendar.set(this.yearOfEra, this.isoDate.getMonthValue() - 1, this.isoDate.getDayOfMonth());
        return calendar.getActualMaximum(6);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public JapaneseDate minus(long j3, TemporalUnit temporalUnit) {
        return (JapaneseDate) super.minus(j3, temporalUnit);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public JapaneseDate minus(TemporalAmount temporalAmount) {
        return (JapaneseDate) super.minus(temporalAmount);
    }

    @Override // org.threeten.p424bp.chrono.ChronoDateImpl, org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.temporal.Temporal
    public JapaneseDate plus(long j3, TemporalUnit temporalUnit) {
        return (JapaneseDate) super.plus(j3, temporalUnit);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public JapaneseDate plus(TemporalAmount temporalAmount) {
        return (JapaneseDate) super.plus(temporalAmount);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.threeten.p424bp.chrono.ChronoDateImpl
    public JapaneseDate plusDays(long j3) {
        return with(this.isoDate.plusDays(j3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.threeten.p424bp.chrono.ChronoDateImpl
    public JapaneseDate plusMonths(long j3) {
        return with(this.isoDate.plusMonths(j3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.threeten.p424bp.chrono.ChronoDateImpl
    public JapaneseDate plusYears(long j3) {
        return with(this.isoDate.plusYears(j3));
    }

    @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.rangeRefinedBy(this);
        }
        if (!isSupported(temporalField)) {
            throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i3 = C259951.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? getChronology().range(chronoField) : actualRange(1);
        }
        return actualRange(6);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public long toEpochDay() {
        return this.isoDate.toEpochDay();
    }

    @Override // org.threeten.p424bp.chrono.ChronoDateImpl, org.threeten.p424bp.temporal.Temporal
    public /* bridge */ /* synthetic */ long until(Temporal temporal, TemporalUnit temporalUnit) {
        return super.until(temporal, temporalUnit);
    }

    @Override // org.threeten.p424bp.chrono.ChronoDateImpl, org.threeten.p424bp.chrono.ChronoLocalDate
    public ChronoPeriod until(ChronoLocalDate chronoLocalDate) {
        Period periodUntil = this.isoDate.until(chronoLocalDate);
        return getChronology().period(periodUntil.getYears(), periodUntil.getMonths(), periodUntil.getDays());
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public JapaneseDate with(TemporalAdjuster temporalAdjuster) {
        return (JapaneseDate) super.with(temporalAdjuster);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.temporal.Temporal
    public JapaneseDate with(TemporalField temporalField, long j3) {
        if (!(temporalField instanceof ChronoField)) {
            return (JapaneseDate) temporalField.adjustInto(this, j3);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        if (getLong(chronoField) == j3) {
            return this;
        }
        int[] iArr = C259951.$SwitchMap$org$threeten$bp$temporal$ChronoField;
        int i3 = iArr[chronoField.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 7) {
            int iCheckValidIntValue = getChronology().range(chronoField).checkValidIntValue(j3, chronoField);
            int i4 = iArr[chronoField.ordinal()];
            if (i4 == 1) {
                return with(this.isoDate.plusDays(((long) iCheckValidIntValue) - getDayOfYear()));
            }
            if (i4 == 2) {
                return withYear(iCheckValidIntValue);
            }
            if (i4 == 7) {
                return withYear(JapaneseEra.m165389of(iCheckValidIntValue), this.yearOfEra);
            }
        }
        return with(this.isoDate.with(temporalField, j3));
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(get(ChronoField.YEAR));
        dataOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        dataOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }
}
