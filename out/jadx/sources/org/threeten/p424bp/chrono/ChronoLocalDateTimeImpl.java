package org.threeten.p424bp.chrono;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import org.threeten.p424bp.LocalTime;
import org.threeten.p424bp.ZoneId;
import org.threeten.p424bp.chrono.ChronoLocalDate;
import org.threeten.p424bp.jdk8.Jdk8Methods;
import org.threeten.p424bp.temporal.ChronoField;
import org.threeten.p424bp.temporal.ChronoUnit;
import org.threeten.p424bp.temporal.Temporal;
import org.threeten.p424bp.temporal.TemporalAdjuster;
import org.threeten.p424bp.temporal.TemporalField;
import org.threeten.p424bp.temporal.TemporalUnit;
import org.threeten.p424bp.temporal.ValueRange;

/* JADX INFO: loaded from: classes.dex */
final class ChronoLocalDateTimeImpl<D extends ChronoLocalDate> extends ChronoLocalDateTime<D> implements Temporal, TemporalAdjuster, Serializable {
    private static final int HOURS_PER_DAY = 24;
    private static final long MICROS_PER_DAY = 86400000000L;
    private static final long MILLIS_PER_DAY = 86400000;
    private static final int MINUTES_PER_DAY = 1440;
    private static final int MINUTES_PER_HOUR = 60;
    private static final long NANOS_PER_DAY = 86400000000000L;
    private static final long NANOS_PER_HOUR = 3600000000000L;
    private static final long NANOS_PER_MINUTE = 60000000000L;
    private static final long NANOS_PER_SECOND = 1000000000;
    private static final int SECONDS_PER_DAY = 86400;
    private static final int SECONDS_PER_HOUR = 3600;
    private static final int SECONDS_PER_MINUTE = 60;
    private static final long serialVersionUID = 4556003607393004514L;
    private final D date;
    private final LocalTime time;

    /* JADX INFO: renamed from: org.threeten.bp.chrono.ChronoLocalDateTimeImpl$1 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C259871 {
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

    private ChronoLocalDateTimeImpl(D d3, LocalTime localTime) {
        Jdk8Methods.requireNonNull(d3, "date");
        Jdk8Methods.requireNonNull(localTime, "time");
        this.date = d3;
        this.time = localTime;
    }

    /* JADX INFO: renamed from: of */
    static <R extends ChronoLocalDate> ChronoLocalDateTimeImpl<R> m165380of(R r2, LocalTime localTime) {
        return new ChronoLocalDateTimeImpl<>(r2, localTime);
    }

    private ChronoLocalDateTimeImpl<D> plusDays(long j3) {
        return with(this.date.plus(j3, ChronoUnit.DAYS), this.time);
    }

    private ChronoLocalDateTimeImpl<D> plusHours(long j3) {
        return plusWithOverflow(this.date, j3, 0L, 0L, 0L);
    }

    private ChronoLocalDateTimeImpl<D> plusMinutes(long j3) {
        return plusWithOverflow(this.date, 0L, j3, 0L, 0L);
    }

    private ChronoLocalDateTimeImpl<D> plusNanos(long j3) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j3);
    }

    private ChronoLocalDateTimeImpl<D> plusWithOverflow(D d3, long j3, long j4, long j5, long j6) {
        if ((j3 | j4 | j5 | j6) == 0) {
            return with(d3, this.time);
        }
        long j7 = (j6 / NANOS_PER_DAY) + (j5 / 86400) + (j4 / 1440) + (j3 / 24);
        long j8 = (j6 % NANOS_PER_DAY) + ((j5 % 86400) * 1000000000) + ((j4 % 1440) * NANOS_PER_MINUTE) + ((j3 % 24) * NANOS_PER_HOUR);
        long nanoOfDay = this.time.toNanoOfDay();
        long j9 = j8 + nanoOfDay;
        long jFloorDiv = j7 + Jdk8Methods.floorDiv(j9, NANOS_PER_DAY);
        long jFloorMod = Jdk8Methods.floorMod(j9, NANOS_PER_DAY);
        return with(d3.plus(jFloorDiv, ChronoUnit.DAYS), jFloorMod == nanoOfDay ? this.time : LocalTime.ofNanoOfDay(jFloorMod));
    }

    static ChronoLocalDateTime<?> readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        return ((ChronoLocalDate) objectInput.readObject()).atTime((LocalTime) objectInput.readObject());
    }

    private ChronoLocalDateTimeImpl<D> with(Temporal temporal, LocalTime localTime) {
        D d3 = this.date;
        return (d3 == temporal && this.time == localTime) ? this : new ChronoLocalDateTimeImpl<>(d3.getChronology().ensureChronoLocalDate(temporal), localTime);
    }

    private Object writeReplace() {
        return new Ser(Ascii.f52482FF, this);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public ChronoZonedDateTime<D> atZone(ZoneId zoneId) {
        return ChronoZonedDateTimeImpl.ofBest(this, zoneId, null);
    }

    @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isTimeBased() ? this.time.get(temporalField) : this.date.get(temporalField);
        }
        return range(temporalField).checkValidIntValue(getLong(temporalField), temporalField);
    }

    @Override // org.threeten.p424bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isTimeBased() ? this.time.getLong(temporalField) : this.date.getLong(temporalField);
        }
        return temporalField.getFrom(this);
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

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.temporal.Temporal
    public ChronoLocalDateTimeImpl<D> plus(long j3, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return this.date.getChronology().ensureChronoLocalDateTime(temporalUnit.addTo(this, j3));
        }
        switch (C259871.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return plusNanos(j3);
            case 2:
                return plusDays(j3 / MICROS_PER_DAY).plusNanos((j3 % MICROS_PER_DAY) * 1000);
            case 3:
                return plusDays(j3 / MILLIS_PER_DAY).plusNanos((j3 % MILLIS_PER_DAY) * 1000000);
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

    ChronoLocalDateTimeImpl<D> plusSeconds(long j3) {
        return plusWithOverflow(this.date, 0L, 0L, j3, 0L);
    }

    @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isTimeBased() ? this.time.range(temporalField) : this.date.range(temporalField);
        }
        return temporalField.rangeRefinedBy(this);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public D toLocalDate() {
        return this.date;
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime
    public LocalTime toLocalTime() {
        return this.time;
    }

    @Override // org.threeten.p424bp.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        ChronoLocalDateTime<?> chronoLocalDateTimeLocalDateTime = toLocalDate().getChronology().localDateTime(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            return temporalUnit.between(this, chronoLocalDateTimeLocalDateTime);
        }
        ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
        if (!chronoUnit.isTimeBased()) {
            ChronoLocalDate localDate = chronoLocalDateTimeLocalDateTime.toLocalDate();
            if (chronoLocalDateTimeLocalDateTime.toLocalTime().isBefore(this.time)) {
                localDate = localDate.minus(1L, (TemporalUnit) ChronoUnit.DAYS);
            }
            return this.date.until(localDate, temporalUnit);
        }
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        long jSafeMultiply = chronoLocalDateTimeLocalDateTime.getLong(chronoField) - this.date.getLong(chronoField);
        switch (C259871.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[chronoUnit.ordinal()]) {
            case 1:
                jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, NANOS_PER_DAY);
                break;
            case 2:
                jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, MICROS_PER_DAY);
                break;
            case 3:
                jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, MILLIS_PER_DAY);
                break;
            case 4:
                jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, SECONDS_PER_DAY);
                break;
            case 5:
                jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, MINUTES_PER_DAY);
                break;
            case 6:
                jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, 24);
                break;
            case 7:
                jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, 2);
                break;
        }
        return Jdk8Methods.safeAdd(jSafeMultiply, this.time.until(chronoLocalDateTimeLocalDateTime.toLocalTime(), temporalUnit));
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public ChronoLocalDateTimeImpl<D> with(TemporalAdjuster temporalAdjuster) {
        if (temporalAdjuster instanceof ChronoLocalDate) {
            return with((ChronoLocalDate) temporalAdjuster, this.time);
        }
        if (temporalAdjuster instanceof LocalTime) {
            return with(this.date, (LocalTime) temporalAdjuster);
        }
        return temporalAdjuster instanceof ChronoLocalDateTimeImpl ? this.date.getChronology().ensureChronoLocalDateTime((ChronoLocalDateTimeImpl) temporalAdjuster) : this.date.getChronology().ensureChronoLocalDateTime((ChronoLocalDateTimeImpl) temporalAdjuster.adjustInto(this));
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDateTime, org.threeten.p424bp.temporal.Temporal
    public ChronoLocalDateTimeImpl<D> with(TemporalField temporalField, long j3) {
        if (temporalField instanceof ChronoField) {
            return temporalField.isTimeBased() ? with(this.date, this.time.with(temporalField, j3)) : with(this.date.with(temporalField, j3), this.time);
        }
        return this.date.getChronology().ensureChronoLocalDateTime(temporalField.adjustInto(this, j3));
    }

    void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.date);
        objectOutput.writeObject(this.time);
    }
}
