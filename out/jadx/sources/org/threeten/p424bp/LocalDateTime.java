package org.threeten.p424bp;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import org.threeten.p424bp.chrono.ChronoLocalDateTime;
import org.threeten.p424bp.format.DateTimeFormatter;
import org.threeten.p424bp.jdk8.Jdk8Methods;
import org.threeten.p424bp.temporal.ChronoField;
import org.threeten.p424bp.temporal.ChronoUnit;
import org.threeten.p424bp.temporal.Temporal;
import org.threeten.p424bp.temporal.TemporalAccessor;
import org.threeten.p424bp.temporal.TemporalAdjuster;
import org.threeten.p424bp.temporal.TemporalAmount;
import org.threeten.p424bp.temporal.TemporalField;
import org.threeten.p424bp.temporal.TemporalQueries;
import org.threeten.p424bp.temporal.TemporalQuery;
import org.threeten.p424bp.temporal.TemporalUnit;
import org.threeten.p424bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.p424bp.temporal.ValueRange;

/* JADX INFO: loaded from: classes8.dex */
public final class LocalDateTime extends ChronoLocalDateTime<LocalDate> implements Temporal, TemporalAdjuster, Serializable {
    private static final long serialVersionUID = 6207766400415563566L;
    private final LocalDate date;
    private final LocalTime time;
    public static final LocalDateTime MIN = m165358of(LocalDate.MIN, LocalTime.MIN);
    public static final LocalDateTime MAX = m165358of(LocalDate.MAX, LocalTime.MAX);
    public static final TemporalQuery<LocalDateTime> FROM = new TemporalQuery<LocalDateTime>() { // from class: org.threeten.bp.LocalDateTime.1
        @Override // org.threeten.p424bp.temporal.TemporalQuery
        public LocalDateTime queryFrom(TemporalAccessor temporalAccessor) {
            return LocalDateTime.from(temporalAccessor);
        }
    };

    /* JADX INFO: renamed from: org.threeten.bp.LocalDateTime$2 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C259632 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoUnit;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoUnit = iArr;
            try {
                iArr[ChronoUnit.NANOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MICROS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MILLIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.HALF_DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.date = localDate;
        this.time = localTime;
    }

    private int compareTo0(LocalDateTime localDateTime) {
        int iCompareTo0 = this.date.compareTo0(localDateTime.toLocalDate());
        return iCompareTo0 == 0 ? this.time.compareTo(localDateTime.toLocalTime()) : iCompareTo0;
    }

    public static LocalDateTime from(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (temporalAccessor instanceof ZonedDateTime) {
            return ((ZonedDateTime) temporalAccessor).toLocalDateTime();
        }
        try {
            return new LocalDateTime(LocalDate.from(temporalAccessor), LocalTime.from(temporalAccessor));
        } catch (DateTimeException unused) {
            throw new DateTimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + temporalAccessor + ", type " + temporalAccessor.getClass().getName());
        }
    }

    public static LocalDateTime now() {
        return now(Clock.systemDefaultZone());
    }

    public static LocalDateTime now(Clock clock) {
        Jdk8Methods.requireNonNull(clock, "clock");
        Instant instant = clock.instant();
        return ofEpochSecond(instant.getEpochSecond(), instant.getNano(), clock.getZone().getRules().getOffset(instant));
    }

    public static LocalDateTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    /* JADX INFO: renamed from: of */
    public static LocalDateTime m165352of(int i3, int i4, int i5, int i6, int i7) {
        return new LocalDateTime(LocalDate.m165350of(i3, i4, i5), LocalTime.m165359of(i6, i7));
    }

    /* JADX INFO: renamed from: of */
    public static LocalDateTime m165353of(int i3, int i4, int i5, int i6, int i7, int i8) {
        return new LocalDateTime(LocalDate.m165350of(i3, i4, i5), LocalTime.m165360of(i6, i7, i8));
    }

    /* JADX INFO: renamed from: of */
    public static LocalDateTime m165354of(int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        return new LocalDateTime(LocalDate.m165350of(i3, i4, i5), LocalTime.m165361of(i6, i7, i8, i9));
    }

    /* JADX INFO: renamed from: of */
    public static LocalDateTime m165355of(int i3, Month month, int i4, int i5, int i6) {
        return new LocalDateTime(LocalDate.m165351of(i3, month, i4), LocalTime.m165359of(i5, i6));
    }

    /* JADX INFO: renamed from: of */
    public static LocalDateTime m165356of(int i3, Month month, int i4, int i5, int i6, int i7) {
        return new LocalDateTime(LocalDate.m165351of(i3, month, i4), LocalTime.m165360of(i5, i6, i7));
    }

    /* JADX INFO: renamed from: of */
    public static LocalDateTime m165357of(int i3, Month month, int i4, int i5, int i6, int i7, int i8) {
        return new LocalDateTime(LocalDate.m165351of(i3, month, i4), LocalTime.m165361of(i5, i6, i7, i8));
    }

    /* JADX INFO: renamed from: of */
    public static LocalDateTime m165358of(LocalDate localDate, LocalTime localTime) {
        Jdk8Methods.requireNonNull(localDate, "date");
        Jdk8Methods.requireNonNull(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }

    public static LocalDateTime ofEpochSecond(long j3, int i3, ZoneOffset zoneOffset) {
        Jdk8Methods.requireNonNull(zoneOffset, "offset");
        long totalSeconds = j3 + ((long) zoneOffset.getTotalSeconds());
        return new LocalDateTime(LocalDate.ofEpochDay(Jdk8Methods.floorDiv(totalSeconds, 86400L)), LocalTime.ofSecondOfDay(Jdk8Methods.floorMod(totalSeconds, 86400), i3));
    }

    public static LocalDateTime ofInstant(Instant instant, ZoneId zoneId) {
        Jdk8Methods.requireNonNull(instant, "instant");
        Jdk8Methods.requireNonNull(zoneId, "zone");
        return ofEpochSecond(instant.getEpochSecond(), instant.getNano(), zoneId.getRules().getOffset(instant));
    }

    public static LocalDateTime parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    public static LocalDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDateTime) dateTimeFormatter.parse(charSequence, FROM);
    }

    private LocalDateTime plusWithOverflow(LocalDate localDate, long j3, long j4, long j5, long j6, int i3) {
        if ((j3 | j4 | j5 | j6) == 0) {
            return with(localDate, this.time);
        }
        long j7 = i3;
        long j8 = (j6 % 86400000000000L) + ((j5 % 86400) * C16907C.NANOS_PER_SECOND) + ((j4 % 1440) * 60000000000L) + ((j3 % 24) * 3600000000000L);
        long nanoOfDay = this.time.toNanoOfDay();
        long j9 = (j8 * j7) + nanoOfDay;
        long jFloorDiv = (((j6 / 86400000000000L) + (j5 / 86400) + (j4 / 1440) + (j3 / 24)) * j7) + Jdk8Methods.floorDiv(j9, 86400000000000L);
        long jFloorMod = Jdk8Methods.floorMod(j9, 86400000000000L);
        return with(localDate.plusDays(jFloorDiv), jFloorMod == nanoOfDay ? this.time : LocalTime.ofNanoOfDay(jFloorMod));
    }

    static LocalDateTime readExternal(DataInput dataInput) throws IOException {
        return m165358of(LocalDate.readExternal(dataInput), LocalTime.readExternal(dataInput));
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private LocalDateTime with(LocalDate localDate, LocalTime localTime) {
        return (this.date == localDate && this.time == localTime) ? this : new LocalDateTime(localDate, localTime);
    }

    private Object writeReplace() {
        return new Ser((byte) 4, this);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        return super.adjustInto(temporal);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.m165367of(this, zoneOffset);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.m165379of(this, zoneId);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, java.lang.Comparable
    public int compareTo(ChronoLocalDateTime<?> chronoLocalDateTime) {
        return chronoLocalDateTime instanceof LocalDateTime ? compareTo0((LocalDateTime) chronoLocalDateTime) : super.compareTo(chronoLocalDateTime);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalDateTime)) {
            return false;
        }
        LocalDateTime localDateTime = (LocalDateTime) obj;
        return this.date.equals(localDateTime.date) && this.time.equals(localDateTime.time);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public String format(DateTimeFormatter dateTimeFormatter) {
        return super.format(dateTimeFormatter);
    }

    @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isTimeBased() ? this.time.get(temporalField) : this.date.get(temporalField);
        }
        return super.get(temporalField);
    }

    public int getDayOfMonth() {
        return this.date.getDayOfMonth();
    }

    public DayOfWeek getDayOfWeek() {
        return this.date.getDayOfWeek();
    }

    public int getDayOfYear() {
        return this.date.getDayOfYear();
    }

    public int getHour() {
        return this.time.getHour();
    }

    @Override // org.threeten.p424bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isTimeBased() ? this.time.getLong(temporalField) : this.date.getLong(temporalField);
        }
        return temporalField.getFrom(this);
    }

    public int getMinute() {
        return this.time.getMinute();
    }

    public Month getMonth() {
        return this.date.getMonth();
    }

    public int getMonthValue() {
        return this.date.getMonthValue();
    }

    public int getNano() {
        return this.time.getNano();
    }

    public int getSecond() {
        return this.time.getSecond();
    }

    public int getYear() {
        return this.date.getYear();
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public int hashCode() {
        return this.date.hashCode() ^ this.time.hashCode();
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public boolean isAfter(ChronoLocalDateTime<?> chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return compareTo0((LocalDateTime) chronoLocalDateTime) > 0;
        }
        return super.isAfter(chronoLocalDateTime);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public boolean isBefore(ChronoLocalDateTime<?> chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return compareTo0((LocalDateTime) chronoLocalDateTime) < 0;
        }
        return super.isBefore(chronoLocalDateTime);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public boolean isEqual(ChronoLocalDateTime<?> chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return compareTo0((LocalDateTime) chronoLocalDateTime) == 0;
        }
        return super.isEqual(chronoLocalDateTime);
    }

    @Override // org.threeten.p424bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isDateBased() || temporalField.isTimeBased();
        }
        return temporalField != null && temporalField.isSupportedBy(this);
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public boolean isSupported(TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return temporalUnit.isDateBased() || temporalUnit.isTimeBased();
        }
        return temporalUnit != null && temporalUnit.isSupportedBy(this);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public LocalDateTime minus(long j3, TemporalUnit temporalUnit) {
        return j3 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j3, temporalUnit);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public LocalDateTime minus(TemporalAmount temporalAmount) {
        return (LocalDateTime) temporalAmount.subtractFrom(this);
    }

    public LocalDateTime minusDays(long j3) {
        return j3 == Long.MIN_VALUE ? plusDays(Long.MAX_VALUE).plusDays(1L) : plusDays(-j3);
    }

    public LocalDateTime minusHours(long j3) {
        return plusWithOverflow(this.date, j3, 0L, 0L, 0L, -1);
    }

    public LocalDateTime minusMinutes(long j3) {
        return plusWithOverflow(this.date, 0L, j3, 0L, 0L, -1);
    }

    public LocalDateTime minusMonths(long j3) {
        return j3 == Long.MIN_VALUE ? plusMonths(Long.MAX_VALUE).plusMonths(1L) : plusMonths(-j3);
    }

    public LocalDateTime minusNanos(long j3) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j3, -1);
    }

    public LocalDateTime minusSeconds(long j3) {
        return plusWithOverflow(this.date, 0L, 0L, j3, 0L, -1);
    }

    public LocalDateTime minusWeeks(long j3) {
        return j3 == Long.MIN_VALUE ? plusWeeks(Long.MAX_VALUE).plusWeeks(1L) : plusWeeks(-j3);
    }

    public LocalDateTime minusYears(long j3) {
        return j3 == Long.MIN_VALUE ? plusYears(Long.MAX_VALUE).plusYears(1L) : plusYears(-j3);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.temporal.Temporal
    public LocalDateTime plus(long j3, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (LocalDateTime) temporalUnit.addTo(this, j3);
        }
        switch (C259632.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return plusNanos(j3);
            case 2:
                return plusDays(j3 / 86400000000L).plusNanos((j3 % 86400000000L) * 1000);
            case 3:
                return plusDays(j3 / 86400000).plusNanos((j3 % 86400000) * 1000000);
            case 4:
                return plusSeconds(j3);
            case 5:
                return plusMinutes(j3);
            case 6:
                return plusHours(j3);
            case 7:
                return plusDays(j3 / 256).plusHours((j3 % 256) * 12);
            default:
                return with(this.date.plus(j3, temporalUnit), this.time);
        }
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public LocalDateTime plus(TemporalAmount temporalAmount) {
        return (LocalDateTime) temporalAmount.addTo(this);
    }

    public LocalDateTime plusDays(long j3) {
        return with(this.date.plusDays(j3), this.time);
    }

    public LocalDateTime plusHours(long j3) {
        return plusWithOverflow(this.date, j3, 0L, 0L, 0L, 1);
    }

    public LocalDateTime plusMinutes(long j3) {
        return plusWithOverflow(this.date, 0L, j3, 0L, 0L, 1);
    }

    public LocalDateTime plusMonths(long j3) {
        return with(this.date.plusMonths(j3), this.time);
    }

    public LocalDateTime plusNanos(long j3) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j3, 1);
    }

    public LocalDateTime plusSeconds(long j3) {
        return plusWithOverflow(this.date, 0L, 0L, j3, 0L, 1);
    }

    public LocalDateTime plusWeeks(long j3) {
        return with(this.date.plusWeeks(j3), this.time);
    }

    public LocalDateTime plusYears(long j3) {
        return with(this.date.plusYears(j3), this.time);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
    public <R> R query(TemporalQuery<R> temporalQuery) {
        return temporalQuery == TemporalQueries.localDate() ? (R) toLocalDate() : (R) super.query(temporalQuery);
    }

    @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isTimeBased() ? this.time.range(temporalField) : this.date.range(temporalField);
        }
        return temporalField.rangeRefinedBy(this);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public LocalDate toLocalDate() {
        return this.date;
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public LocalTime toLocalTime() {
        return this.time;
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public String toString() {
        return this.date.toString() + 'T' + this.time.toString();
    }

    public LocalDateTime truncatedTo(TemporalUnit temporalUnit) {
        return with(this.date, this.time.truncatedTo(temporalUnit));
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        LocalDateTime localDateTimeFrom = from((TemporalAccessor) temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            return temporalUnit.between(this, localDateTimeFrom);
        }
        ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
        if (!chronoUnit.isTimeBased()) {
            LocalDate localDatePlusDays = localDateTimeFrom.date;
            if (localDatePlusDays.isAfter(this.date) && localDateTimeFrom.time.isBefore(this.time)) {
                localDatePlusDays = localDatePlusDays.minusDays(1L);
            } else if (localDatePlusDays.isBefore(this.date) && localDateTimeFrom.time.isAfter(this.time)) {
                localDatePlusDays = localDatePlusDays.plusDays(1L);
            }
            return this.date.until(localDatePlusDays, temporalUnit);
        }
        long jDaysUntil = this.date.daysUntil(localDateTimeFrom.date);
        long nanoOfDay = localDateTimeFrom.time.toNanoOfDay() - this.time.toNanoOfDay();
        if (jDaysUntil > 0 && nanoOfDay < 0) {
            jDaysUntil--;
            nanoOfDay += 86400000000000L;
        } else if (jDaysUntil < 0 && nanoOfDay > 0) {
            jDaysUntil++;
            nanoOfDay -= 86400000000000L;
        }
        switch (C259632.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[chronoUnit.ordinal()]) {
            case 1:
                return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 86400000000000L), nanoOfDay);
            case 2:
                return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 86400000000L), nanoOfDay / 1000);
            case 3:
                return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 86400000L), nanoOfDay / 1000000);
            case 4:
                return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 86400), nanoOfDay / C16907C.NANOS_PER_SECOND);
            case 5:
                return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 1440), nanoOfDay / 60000000000L);
            case 6:
                return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 24), nanoOfDay / 3600000000000L);
            case 7:
                return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 2), nanoOfDay / 43200000000000L);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
        }
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public LocalDateTime with(TemporalAdjuster temporalAdjuster) {
        if (temporalAdjuster instanceof LocalDate) {
            return with((LocalDate) temporalAdjuster, this.time);
        }
        if (temporalAdjuster instanceof LocalTime) {
            return with(this.date, (LocalTime) temporalAdjuster);
        }
        return temporalAdjuster instanceof LocalDateTime ? (LocalDateTime) temporalAdjuster : (LocalDateTime) temporalAdjuster.adjustInto(this);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.temporal.Temporal
    public LocalDateTime with(TemporalField temporalField, long j3) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isTimeBased() ? with(this.date, this.time.with(temporalField, j3)) : with(this.date.with(temporalField, j3), this.time);
        }
        return (LocalDateTime) temporalField.adjustInto(this, j3);
    }

    public LocalDateTime withDayOfMonth(int i3) {
        return with(this.date.withDayOfMonth(i3), this.time);
    }

    public LocalDateTime withDayOfYear(int i3) {
        return with(this.date.withDayOfYear(i3), this.time);
    }

    public LocalDateTime withHour(int i3) {
        return with(this.date, this.time.withHour(i3));
    }

    public LocalDateTime withMinute(int i3) {
        return with(this.date, this.time.withMinute(i3));
    }

    public LocalDateTime withMonth(int i3) {
        return with(this.date.withMonth(i3), this.time);
    }

    public LocalDateTime withNano(int i3) {
        return with(this.date, this.time.withNano(i3));
    }

    public LocalDateTime withSecond(int i3) {
        return with(this.date, this.time.withSecond(i3));
    }

    public LocalDateTime withYear(int i3) {
        return with(this.date.withYear(i3), this.time);
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        this.date.writeExternal(dataOutput);
        this.time.writeExternal(dataOutput);
    }
}
