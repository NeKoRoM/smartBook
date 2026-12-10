package org.threeten.p424bp;

import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import okhttp3.internal.http2.Http2Connection;
import org.threeten.p424bp.format.DateTimeFormatter;
import org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor;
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

/* JADX INFO: loaded from: classes14.dex */
public final class LocalTime extends DefaultInterfaceTemporalAccessor implements Temporal, TemporalAdjuster, Comparable<LocalTime>, Serializable {
    public static final TemporalQuery<LocalTime> FROM = new TemporalQuery<LocalTime>() { // from class: org.threeten.bp.LocalTime.1
        @Override // org.threeten.p424bp.temporal.TemporalQuery
        public LocalTime queryFrom(TemporalAccessor temporalAccessor) {
            return LocalTime.from(temporalAccessor);
        }
    };
    private static final LocalTime[] HOURS = new LocalTime[24];
    static final int HOURS_PER_DAY = 24;
    public static final LocalTime MAX;
    static final long MICROS_PER_DAY = 86400000000L;
    public static final LocalTime MIDNIGHT;
    static final long MILLIS_PER_DAY = 86400000;
    public static final LocalTime MIN;
    static final int MINUTES_PER_DAY = 1440;
    static final int MINUTES_PER_HOUR = 60;
    static final long NANOS_PER_DAY = 86400000000000L;
    static final long NANOS_PER_HOUR = 3600000000000L;
    static final long NANOS_PER_MINUTE = 60000000000L;
    static final long NANOS_PER_SECOND = 1000000000;
    public static final LocalTime NOON;
    static final int SECONDS_PER_DAY = 86400;
    static final int SECONDS_PER_HOUR = 3600;
    static final int SECONDS_PER_MINUTE = 60;
    private static final long serialVersionUID = 6414437269572265201L;
    private final byte hour;
    private final byte minute;
    private final int nano;
    private final byte second;

    /* JADX INFO: renamed from: org.threeten.bp.LocalTime$2 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C259652 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoField;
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
            int[] iArr2 = new int[ChronoField.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoField = iArr2;
            try {
                iArr2[ChronoField.NANO_OF_SECOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.NANO_OF_DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MICRO_OF_SECOND.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MICRO_OF_DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MILLI_OF_SECOND.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MILLI_OF_DAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.SECOND_OF_MINUTE.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.SECOND_OF_DAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MINUTE_OF_HOUR.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MINUTE_OF_DAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.HOUR_OF_AMPM.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.CLOCK_HOUR_OF_AMPM.ordinal()] = 12;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.HOUR_OF_DAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.CLOCK_HOUR_OF_DAY.ordinal()] = 14;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.AMPM_OF_DAY.ordinal()] = 15;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    static {
        int i3 = 0;
        while (true) {
            LocalTime[] localTimeArr = HOURS;
            if (i3 >= localTimeArr.length) {
                LocalTime localTime = localTimeArr[0];
                MIDNIGHT = localTime;
                NOON = localTimeArr[12];
                MIN = localTime;
                MAX = new LocalTime(23, 59, 59, Year.MAX_VALUE);
                return;
            }
            localTimeArr[i3] = new LocalTime(i3, 0, 0, 0);
            i3++;
        }
    }

    private LocalTime(int i3, int i4, int i5, int i6) {
        this.hour = (byte) i3;
        this.minute = (byte) i4;
        this.second = (byte) i5;
        this.nano = i6;
    }

    private static LocalTime create(int i3, int i4, int i5, int i6) {
        return ((i4 | i5) | i6) == 0 ? HOURS[i3] : new LocalTime(i3, i4, i5, i6);
    }

    public static LocalTime from(TemporalAccessor temporalAccessor) {
        LocalTime localTime = (LocalTime) temporalAccessor.query(TemporalQueries.localTime());
        if (localTime != null) {
            return localTime;
        }
        throw new DateTimeException("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + ", type " + temporalAccessor.getClass().getName());
    }

    private int get0(TemporalField temporalField) {
        switch (C259652.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return this.nano;
            case 2:
                throw new DateTimeException("Field too large for an int: " + temporalField);
            case 3:
                return this.nano / 1000;
            case 4:
                throw new DateTimeException("Field too large for an int: " + temporalField);
            case 5:
                return this.nano / 1000000;
            case 6:
                return (int) (toNanoOfDay() / 1000000);
            case 7:
                return this.second;
            case 8:
                return toSecondOfDay();
            case 9:
                return this.minute;
            case 10:
                return (this.hour * 60) + this.minute;
            case 11:
                return this.hour % Ascii.f52482FF;
            case 12:
                int i3 = this.hour % Ascii.f52482FF;
                if (i3 % 12 == 0) {
                    return 12;
                }
                return i3;
            case 13:
                return this.hour;
            case 14:
                byte b3 = this.hour;
                if (b3 == 0) {
                    return 24;
                }
                return b3;
            case 15:
                return this.hour / Ascii.f52482FF;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    public static LocalTime now() {
        return now(Clock.systemDefaultZone());
    }

    public static LocalTime now(Clock clock) {
        Jdk8Methods.requireNonNull(clock, "clock");
        Instant instant = clock.instant();
        long epochSecond = ((instant.getEpochSecond() % 86400) + ((long) clock.getZone().getRules().getOffset(instant).getTotalSeconds())) % 86400;
        if (epochSecond < 0) {
            epochSecond += 86400;
        }
        return ofSecondOfDay(epochSecond, instant.getNano());
    }

    public static LocalTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    /* JADX INFO: renamed from: of */
    public static LocalTime m165359of(int i3, int i4) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i3);
        if (i4 == 0) {
            return HOURS[i3];
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i4);
        return new LocalTime(i3, i4, 0, 0);
    }

    /* JADX INFO: renamed from: of */
    public static LocalTime m165360of(int i3, int i4, int i5) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i3);
        if ((i4 | i5) == 0) {
            return HOURS[i3];
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i4);
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i5);
        return new LocalTime(i3, i4, i5, 0);
    }

    /* JADX INFO: renamed from: of */
    public static LocalTime m165361of(int i3, int i4, int i5, int i6) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i3);
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i4);
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i5);
        ChronoField.NANO_OF_SECOND.checkValidValue(i6);
        return create(i3, i4, i5, i6);
    }

    public static LocalTime ofNanoOfDay(long j3) {
        ChronoField.NANO_OF_DAY.checkValidValue(j3);
        int i3 = (int) (j3 / NANOS_PER_HOUR);
        long j4 = j3 - (((long) i3) * NANOS_PER_HOUR);
        int i4 = (int) (j4 / NANOS_PER_MINUTE);
        long j5 = j4 - (((long) i4) * NANOS_PER_MINUTE);
        int i5 = (int) (j5 / 1000000000);
        return create(i3, i4, i5, (int) (j5 - (((long) i5) * 1000000000)));
    }

    public static LocalTime ofSecondOfDay(long j3) {
        ChronoField.SECOND_OF_DAY.checkValidValue(j3);
        int i3 = (int) (j3 / 3600);
        long j4 = j3 - ((long) (i3 * SECONDS_PER_HOUR));
        int i4 = (int) (j4 / 60);
        return create(i3, i4, (int) (j4 - ((long) (i4 * 60))), 0);
    }

    static LocalTime ofSecondOfDay(long j3, int i3) {
        ChronoField.SECOND_OF_DAY.checkValidValue(j3);
        ChronoField.NANO_OF_SECOND.checkValidValue(i3);
        int i4 = (int) (j3 / 3600);
        long j4 = j3 - ((long) (i4 * SECONDS_PER_HOUR));
        int i5 = (int) (j4 / 60);
        return create(i4, i5, (int) (j4 - ((long) (i5 * 60))), i3);
    }

    public static LocalTime parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.ISO_LOCAL_TIME);
    }

    public static LocalTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalTime) dateTimeFormatter.parse(charSequence, FROM);
    }

    static LocalTime readExternal(DataInput dataInput) throws IOException {
        int i3;
        int i4;
        int i5 = dataInput.readByte();
        int i6 = 0;
        if (i5 >= 0) {
            byte b3 = dataInput.readByte();
            if (b3 < 0) {
                int i7 = ~b3;
                i4 = 0;
                i6 = i7;
                i3 = 0;
            } else {
                byte b4 = dataInput.readByte();
                if (b4 < 0) {
                    i3 = ~b4;
                    i6 = b3;
                } else {
                    int i8 = dataInput.readInt();
                    i3 = b4;
                    i4 = i8;
                    i6 = b3;
                }
            }
            return m165361of(i5, i6, i3, i4);
        }
        i5 = ~i5;
        i3 = 0;
        i4 = 0;
        return m165361of(i5, i6, i3, i4);
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 5, this);
    }

    @Override // org.threeten.p424bp.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        return temporal.with(ChronoField.NANO_OF_DAY, toNanoOfDay());
    }

    public LocalDateTime atDate(LocalDate localDate) {
        return LocalDateTime.m165358of(localDate, this);
    }

    public OffsetTime atOffset(ZoneOffset zoneOffset) {
        return OffsetTime.m165369of(this, zoneOffset);
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalTime localTime) {
        int iCompareInts = Jdk8Methods.compareInts(this.hour, localTime.hour);
        if (iCompareInts != 0) {
            return iCompareInts;
        }
        int iCompareInts2 = Jdk8Methods.compareInts(this.minute, localTime.minute);
        if (iCompareInts2 != 0) {
            return iCompareInts2;
        }
        int iCompareInts3 = Jdk8Methods.compareInts(this.second, localTime.second);
        return iCompareInts3 == 0 ? Jdk8Methods.compareInts(this.nano, localTime.nano) : iCompareInts3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalTime)) {
            return false;
        }
        LocalTime localTime = (LocalTime) obj;
        return this.hour == localTime.hour && this.minute == localTime.minute && this.second == localTime.second && this.nano == localTime.nano;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? get0(temporalField) : super.get(temporalField);
    }

    public int getHour() {
        return this.hour;
    }

    @Override // org.threeten.p424bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        if (temporalField == ChronoField.NANO_OF_DAY) {
            return toNanoOfDay();
        }
        return temporalField == ChronoField.MICRO_OF_DAY ? toNanoOfDay() / 1000 : get0(temporalField);
    }

    public int getMinute() {
        return this.minute;
    }

    public int getNano() {
        return this.nano;
    }

    public int getSecond() {
        return this.second;
    }

    public int hashCode() {
        long nanoOfDay = toNanoOfDay();
        return (int) (nanoOfDay ^ (nanoOfDay >>> 32));
    }

    public boolean isAfter(LocalTime localTime) {
        return compareTo(localTime) > 0;
    }

    public boolean isBefore(LocalTime localTime) {
        return compareTo(localTime) < 0;
    }

    @Override // org.threeten.p424bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isTimeBased();
        }
        return temporalField != null && temporalField.isSupportedBy(this);
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public boolean isSupported(TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return temporalUnit.isTimeBased();
        }
        return temporalUnit != null && temporalUnit.isSupportedBy(this);
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public LocalTime minus(long j3, TemporalUnit temporalUnit) {
        return j3 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j3, temporalUnit);
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public LocalTime minus(TemporalAmount temporalAmount) {
        return (LocalTime) temporalAmount.subtractFrom(this);
    }

    public LocalTime minusHours(long j3) {
        return plusHours(-(j3 % 24));
    }

    public LocalTime minusMinutes(long j3) {
        return plusMinutes(-(j3 % 1440));
    }

    public LocalTime minusNanos(long j3) {
        return plusNanos(-(j3 % NANOS_PER_DAY));
    }

    public LocalTime minusSeconds(long j3) {
        return plusSeconds(-(j3 % 86400));
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public LocalTime plus(long j3, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (LocalTime) temporalUnit.addTo(this, j3);
        }
        switch (C259652.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return plusNanos(j3);
            case 2:
                return plusNanos((j3 % MICROS_PER_DAY) * 1000);
            case 3:
                return plusNanos((j3 % MILLIS_PER_DAY) * 1000000);
            case 4:
                return plusSeconds(j3);
            case 5:
                return plusMinutes(j3);
            case 6:
                return plusHours(j3);
            case 7:
                return plusHours((j3 % 2) * 12);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
        }
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public LocalTime plus(TemporalAmount temporalAmount) {
        return (LocalTime) temporalAmount.addTo(this);
    }

    public LocalTime plusHours(long j3) {
        return j3 == 0 ? this : create(((((int) (j3 % 24)) + this.hour) + 24) % 24, this.minute, this.second, this.nano);
    }

    public LocalTime plusMinutes(long j3) {
        if (j3 == 0) {
            return this;
        }
        int i3 = (this.hour * 60) + this.minute;
        int i4 = ((((int) (j3 % 1440)) + i3) + MINUTES_PER_DAY) % MINUTES_PER_DAY;
        return i3 == i4 ? this : create(i4 / 60, i4 % 60, this.second, this.nano);
    }

    public LocalTime plusNanos(long j3) {
        if (j3 == 0) {
            return this;
        }
        long nanoOfDay = toNanoOfDay();
        long j4 = (((j3 % NANOS_PER_DAY) + nanoOfDay) + NANOS_PER_DAY) % NANOS_PER_DAY;
        return nanoOfDay == j4 ? this : create((int) (j4 / NANOS_PER_HOUR), (int) ((j4 / NANOS_PER_MINUTE) % 60), (int) ((j4 / 1000000000) % 60), (int) (j4 % 1000000000));
    }

    public LocalTime plusSeconds(long j3) {
        if (j3 == 0) {
            return this;
        }
        int i3 = (this.hour * Ascii.DLE) + (this.minute * 60) + this.second;
        int i4 = ((((int) (j3 % 86400)) + i3) + SECONDS_PER_DAY) % SECONDS_PER_DAY;
        return i3 == i4 ? this : create(i4 / SECONDS_PER_HOUR, (i4 / 60) % 60, i4 % 60, this.nano);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
    public <R> R query(TemporalQuery<R> temporalQuery) {
        if (temporalQuery == TemporalQueries.precision()) {
            return (R) ChronoUnit.NANOS;
        }
        if (temporalQuery == TemporalQueries.localTime()) {
            return this;
        }
        if (temporalQuery == TemporalQueries.chronology() || temporalQuery == TemporalQueries.zoneId() || temporalQuery == TemporalQueries.zone() || temporalQuery == TemporalQueries.offset() || temporalQuery == TemporalQueries.localDate()) {
            return null;
        }
        return temporalQuery.queryFrom(this);
    }

    @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        return super.range(temporalField);
    }

    public long toNanoOfDay() {
        return (((long) this.hour) * NANOS_PER_HOUR) + (((long) this.minute) * NANOS_PER_MINUTE) + (((long) this.second) * 1000000000) + ((long) this.nano);
    }

    public int toSecondOfDay() {
        return (this.hour * Ascii.DLE) + (this.minute * 60) + this.second;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b3 = this.hour;
        byte b4 = this.minute;
        byte b5 = this.second;
        int i3 = this.nano;
        sb.append(b3 < 10 ? "0" : "");
        sb.append((int) b3);
        String str = StringUtils.PROCESS_POSTFIX_DELIMITER;
        sb.append(b4 < 10 ? ":0" : StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append((int) b4);
        if (b5 > 0 || i3 > 0) {
            if (b5 < 10) {
                str = ":0";
            }
            sb.append(str);
            sb.append((int) b5);
            if (i3 > 0) {
                sb.append('.');
                if (i3 % 1000000 == 0) {
                    sb.append(Integer.toString((i3 / 1000000) + 1000).substring(1));
                } else if (i3 % 1000 == 0) {
                    sb.append(Integer.toString((i3 / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i3 + Http2Connection.DEGRADED_PONG_TIMEOUT_NS).substring(1));
                }
            }
        }
        return sb.toString();
    }

    public LocalTime truncatedTo(TemporalUnit temporalUnit) {
        if (temporalUnit == ChronoUnit.NANOS) {
            return this;
        }
        Duration duration = temporalUnit.getDuration();
        if (duration.getSeconds() > 86400) {
            throw new DateTimeException("Unit is too large to be used for truncation");
        }
        long nanos = duration.toNanos();
        if (NANOS_PER_DAY % nanos == 0) {
            return ofNanoOfDay((toNanoOfDay() / nanos) * nanos);
        }
        throw new DateTimeException("Unit must divide into a standard day without remainder");
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        LocalTime localTimeFrom = from(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            return temporalUnit.between(this, localTimeFrom);
        }
        long nanoOfDay = localTimeFrom.toNanoOfDay() - toNanoOfDay();
        switch (C259652.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return nanoOfDay;
            case 2:
                return nanoOfDay / 1000;
            case 3:
                return nanoOfDay / 1000000;
            case 4:
                return nanoOfDay / 1000000000;
            case 5:
                return nanoOfDay / NANOS_PER_MINUTE;
            case 6:
                return nanoOfDay / NANOS_PER_HOUR;
            case 7:
                return nanoOfDay / 43200000000000L;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
        }
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public LocalTime with(TemporalAdjuster temporalAdjuster) {
        return temporalAdjuster instanceof LocalTime ? (LocalTime) temporalAdjuster : (LocalTime) temporalAdjuster.adjustInto(this);
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public LocalTime with(TemporalField temporalField, long j3) {
        if (!(temporalField instanceof ChronoField)) {
            return (LocalTime) temporalField.adjustInto(this, j3);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.checkValidValue(j3);
        switch (C259652.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()]) {
            case 1:
                return withNano((int) j3);
            case 2:
                return ofNanoOfDay(j3);
            case 3:
                return withNano(((int) j3) * 1000);
            case 4:
                return ofNanoOfDay(j3 * 1000);
            case 5:
                return withNano(((int) j3) * 1000000);
            case 6:
                return ofNanoOfDay(j3 * 1000000);
            case 7:
                return withSecond((int) j3);
            case 8:
                return plusSeconds(j3 - ((long) toSecondOfDay()));
            case 9:
                return withMinute((int) j3);
            case 10:
                return plusMinutes(j3 - ((long) ((this.hour * 60) + this.minute)));
            case 11:
                return plusHours(j3 - ((long) (this.hour % Ascii.f52482FF)));
            case 12:
                if (j3 == 12) {
                    j3 = 0;
                }
                return plusHours(j3 - ((long) (this.hour % Ascii.f52482FF)));
            case 13:
                return withHour((int) j3);
            case 14:
                if (j3 == 24) {
                    j3 = 0;
                }
                return withHour((int) j3);
            case 15:
                return plusHours((j3 - ((long) (this.hour / Ascii.f52482FF))) * 12);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    public LocalTime withHour(int i3) {
        if (this.hour == i3) {
            return this;
        }
        ChronoField.HOUR_OF_DAY.checkValidValue(i3);
        return create(i3, this.minute, this.second, this.nano);
    }

    public LocalTime withMinute(int i3) {
        if (this.minute == i3) {
            return this;
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i3);
        return create(this.hour, i3, this.second, this.nano);
    }

    public LocalTime withNano(int i3) {
        if (this.nano == i3) {
            return this;
        }
        ChronoField.NANO_OF_SECOND.checkValidValue(i3);
        return create(this.hour, this.minute, this.second, i3);
    }

    public LocalTime withSecond(int i3) {
        if (this.second == i3) {
            return this;
        }
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i3);
        return create(this.hour, this.minute, i3, this.nano);
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        if (this.nano != 0) {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(this.minute);
            dataOutput.writeByte(this.second);
            dataOutput.writeInt(this.nano);
            return;
        }
        if (this.second != 0) {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(this.minute);
            dataOutput.writeByte(~this.second);
        } else if (this.minute == 0) {
            dataOutput.writeByte(~this.hour);
        } else {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(~this.minute);
        }
    }
}
