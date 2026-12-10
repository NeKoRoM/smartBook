package org.threeten.p424bp;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.threeten.p424bp.format.DateTimeParseException;
import org.threeten.p424bp.jdk8.Jdk8Methods;
import org.threeten.p424bp.temporal.ChronoField;
import org.threeten.p424bp.temporal.ChronoUnit;
import org.threeten.p424bp.temporal.Temporal;
import org.threeten.p424bp.temporal.TemporalAmount;
import org.threeten.p424bp.temporal.TemporalUnit;
import org.threeten.p424bp.temporal.UnsupportedTemporalTypeException;

/* JADX INFO: loaded from: classes9.dex */
public final class Duration implements TemporalAmount, Comparable<Duration>, Serializable {
    private static final int NANOS_PER_MILLI = 1000000;
    private static final int NANOS_PER_SECOND = 1000000000;
    private static final long serialVersionUID = 3078945930695997490L;
    private final int nanos;
    private final long seconds;
    public static final Duration ZERO = new Duration(0, 0);
    private static final BigInteger BI_NANOS_PER_SECOND = BigInteger.valueOf(C16907C.NANOS_PER_SECOND);
    private static final Pattern PATTERN = Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)D)?(T(?:([-+]?[0-9]+)H)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)(?:[.,]([0-9]{0,9}))?S)?)?", 2);

    /* JADX INFO: renamed from: org.threeten.bp.Duration$1 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C259571 {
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
        }
    }

    private Duration(long j3, int i3) {
        this.seconds = j3;
        this.nanos = i3;
    }

    public static Duration between(Temporal temporal, Temporal temporal2) {
        ChronoUnit chronoUnit = ChronoUnit.SECONDS;
        long jUntil = temporal.until(temporal2, chronoUnit);
        ChronoField chronoField = ChronoField.NANO_OF_SECOND;
        long j3 = 0;
        if (temporal.isSupported(chronoField) && temporal2.isSupported(chronoField)) {
            try {
                long j4 = temporal.getLong(chronoField);
                long j5 = temporal2.getLong(chronoField) - j4;
                if (jUntil > 0 && j5 < 0) {
                    j5 += C16907C.NANOS_PER_SECOND;
                } else if (jUntil < 0 && j5 > 0) {
                    j5 -= C16907C.NANOS_PER_SECOND;
                } else if (jUntil == 0 && j5 != 0) {
                    try {
                        jUntil = temporal.until(temporal2.with(chronoField, j4), chronoUnit);
                    } catch (ArithmeticException | DateTimeException unused) {
                    }
                }
                j3 = j5;
            } catch (ArithmeticException | DateTimeException unused2) {
            }
        }
        return ofSeconds(jUntil, j3);
    }

    private static Duration create(long j3, int i3) {
        return (((long) i3) | j3) == 0 ? ZERO : new Duration(j3, i3);
    }

    private static Duration create(BigDecimal bigDecimal) {
        BigInteger bigIntegerExact = bigDecimal.movePointRight(9).toBigIntegerExact();
        BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerExact.divideAndRemainder(BI_NANOS_PER_SECOND);
        if (bigIntegerArrDivideAndRemainder[0].bitLength() <= 63) {
            return ofSeconds(bigIntegerArrDivideAndRemainder[0].longValue(), bigIntegerArrDivideAndRemainder[1].intValue());
        }
        throw new ArithmeticException("Exceeds capacity of Duration: " + bigIntegerExact);
    }

    private static Duration create(boolean z2, long j3, long j4, long j5, long j6, int i3) {
        long jSafeAdd = Jdk8Methods.safeAdd(j3, Jdk8Methods.safeAdd(j4, Jdk8Methods.safeAdd(j5, j6)));
        return z2 ? ofSeconds(jSafeAdd, i3).negated() : ofSeconds(jSafeAdd, i3);
    }

    public static Duration from(TemporalAmount temporalAmount) {
        Jdk8Methods.requireNonNull(temporalAmount, "amount");
        Duration durationPlus = ZERO;
        for (TemporalUnit temporalUnit : temporalAmount.getUnits()) {
            durationPlus = durationPlus.plus(temporalAmount.get(temporalUnit), temporalUnit);
        }
        return durationPlus;
    }

    /* JADX INFO: renamed from: of */
    public static Duration m165349of(long j3, TemporalUnit temporalUnit) {
        return ZERO.plus(j3, temporalUnit);
    }

    public static Duration ofDays(long j3) {
        return create(Jdk8Methods.safeMultiply(j3, 86400), 0);
    }

    public static Duration ofHours(long j3) {
        return create(Jdk8Methods.safeMultiply(j3, 3600), 0);
    }

    public static Duration ofMillis(long j3) {
        long j4 = j3 / 1000;
        int i3 = (int) (j3 % 1000);
        if (i3 < 0) {
            i3 += 1000;
            j4--;
        }
        return create(j4, i3 * NANOS_PER_MILLI);
    }

    public static Duration ofMinutes(long j3) {
        return create(Jdk8Methods.safeMultiply(j3, 60), 0);
    }

    public static Duration ofNanos(long j3) {
        long j4 = j3 / C16907C.NANOS_PER_SECOND;
        int i3 = (int) (j3 % C16907C.NANOS_PER_SECOND);
        if (i3 < 0) {
            i3 += 1000000000;
            j4--;
        }
        return create(j4, i3);
    }

    public static Duration ofSeconds(long j3) {
        return create(j3, 0);
    }

    public static Duration ofSeconds(long j3, long j4) {
        return create(Jdk8Methods.safeAdd(j3, Jdk8Methods.floorDiv(j4, C16907C.NANOS_PER_SECOND)), Jdk8Methods.floorMod(j4, 1000000000));
    }

    public static Duration parse(CharSequence charSequence) {
        Jdk8Methods.requireNonNull(charSequence, "text");
        Matcher matcher = PATTERN.matcher(charSequence);
        if (matcher.matches() && !RequestConfiguration.MAX_AD_CONTENT_RATING_T.equals(matcher.group(3))) {
            int i3 = 1;
            boolean zEquals = "-".equals(matcher.group(1));
            String strGroup = matcher.group(2);
            String strGroup2 = matcher.group(4);
            String strGroup3 = matcher.group(5);
            String strGroup4 = matcher.group(6);
            String strGroup5 = matcher.group(7);
            if (strGroup != null || strGroup2 != null || strGroup3 != null || strGroup4 != null) {
                long number = parseNumber(charSequence, strGroup, 86400, "days");
                long number2 = parseNumber(charSequence, strGroup2, 3600, "hours");
                long number3 = parseNumber(charSequence, strGroup3, 60, "minutes");
                long number4 = parseNumber(charSequence, strGroup4, 1, "seconds");
                if (strGroup4 != null && strGroup4.charAt(0) == '-') {
                    i3 = -1;
                }
                try {
                    return create(zEquals, number, number2, number3, number4, parseFraction(charSequence, strGroup5, i3));
                } catch (ArithmeticException e3) {
                    throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: overflow", charSequence, 0).initCause(e3));
                }
            }
        }
        throw new DateTimeParseException("Text cannot be parsed to a Duration", charSequence, 0);
    }

    private static int parseFraction(CharSequence charSequence, String str, int i3) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        try {
            return Integer.parseInt((str + "000000000").substring(0, 9)) * i3;
        } catch (ArithmeticException e3) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: fraction", charSequence, 0).initCause(e3));
        } catch (NumberFormatException e4) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: fraction", charSequence, 0).initCause(e4));
        }
    }

    private static long parseNumber(CharSequence charSequence, String str, int i3, String str2) {
        if (str == null) {
            return 0L;
        }
        try {
            if (str.startsWith("+")) {
                str = str.substring(1);
            }
            return Jdk8Methods.safeMultiply(Long.parseLong(str), i3);
        } catch (ArithmeticException e3) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: " + str2, charSequence, 0).initCause(e3));
        } catch (NumberFormatException e4) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: " + str2, charSequence, 0).initCause(e4));
        }
    }

    private Duration plus(long j3, long j4) {
        if ((j3 | j4) == 0) {
            return this;
        }
        return ofSeconds(Jdk8Methods.safeAdd(Jdk8Methods.safeAdd(this.seconds, j3), j4 / C16907C.NANOS_PER_SECOND), ((long) this.nanos) + (j4 % C16907C.NANOS_PER_SECOND));
    }

    static Duration readExternal(DataInput dataInput) throws IOException {
        return ofSeconds(dataInput.readLong(), dataInput.readInt());
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private BigDecimal toSeconds() {
        return BigDecimal.valueOf(this.seconds).add(BigDecimal.valueOf(this.nanos, 9));
    }

    private Object writeReplace() {
        return new Ser((byte) 1, this);
    }

    public Duration abs() {
        return isNegative() ? negated() : this;
    }

    @Override // org.threeten.p424bp.temporal.TemporalAmount
    public Temporal addTo(Temporal temporal) {
        long j3 = this.seconds;
        if (j3 != 0) {
            temporal = temporal.plus(j3, ChronoUnit.SECONDS);
        }
        int i3 = this.nanos;
        return i3 != 0 ? temporal.plus(i3, ChronoUnit.NANOS) : temporal;
    }

    @Override // java.lang.Comparable
    public int compareTo(Duration duration) {
        int iCompareLongs = Jdk8Methods.compareLongs(this.seconds, duration.seconds);
        return iCompareLongs != 0 ? iCompareLongs : this.nanos - duration.nanos;
    }

    public Duration dividedBy(long j3) {
        if (j3 != 0) {
            return j3 == 1 ? this : create(toSeconds().divide(BigDecimal.valueOf(j3), RoundingMode.DOWN));
        }
        throw new ArithmeticException("Cannot divide by zero");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Duration)) {
            return false;
        }
        Duration duration = (Duration) obj;
        return this.seconds == duration.seconds && this.nanos == duration.nanos;
    }

    @Override // org.threeten.p424bp.temporal.TemporalAmount
    public long get(TemporalUnit temporalUnit) {
        if (temporalUnit == ChronoUnit.SECONDS) {
            return this.seconds;
        }
        if (temporalUnit == ChronoUnit.NANOS) {
            return this.nanos;
        }
        throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
    }

    public int getNano() {
        return this.nanos;
    }

    public long getSeconds() {
        return this.seconds;
    }

    @Override // org.threeten.p424bp.temporal.TemporalAmount
    public List<TemporalUnit> getUnits() {
        return Collections.unmodifiableList(Arrays.asList(ChronoUnit.SECONDS, ChronoUnit.NANOS));
    }

    public int hashCode() {
        long j3 = this.seconds;
        return ((int) (j3 ^ (j3 >>> 32))) + (this.nanos * 51);
    }

    public boolean isNegative() {
        return this.seconds < 0;
    }

    public boolean isZero() {
        return (this.seconds | ((long) this.nanos)) == 0;
    }

    public Duration minus(long j3, TemporalUnit temporalUnit) {
        return j3 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j3, temporalUnit);
    }

    public Duration minus(Duration duration) {
        long seconds = duration.getSeconds();
        int nano = duration.getNano();
        return seconds == Long.MIN_VALUE ? plus(Long.MAX_VALUE, -nano).plus(1L, 0L) : plus(-seconds, -nano);
    }

    public Duration minusDays(long j3) {
        return j3 == Long.MIN_VALUE ? plusDays(Long.MAX_VALUE).plusDays(1L) : plusDays(-j3);
    }

    public Duration minusHours(long j3) {
        return j3 == Long.MIN_VALUE ? plusHours(Long.MAX_VALUE).plusHours(1L) : plusHours(-j3);
    }

    public Duration minusMillis(long j3) {
        return j3 == Long.MIN_VALUE ? plusMillis(Long.MAX_VALUE).plusMillis(1L) : plusMillis(-j3);
    }

    public Duration minusMinutes(long j3) {
        return j3 == Long.MIN_VALUE ? plusMinutes(Long.MAX_VALUE).plusMinutes(1L) : plusMinutes(-j3);
    }

    public Duration minusNanos(long j3) {
        return j3 == Long.MIN_VALUE ? plusNanos(Long.MAX_VALUE).plusNanos(1L) : plusNanos(-j3);
    }

    public Duration minusSeconds(long j3) {
        return j3 == Long.MIN_VALUE ? plusSeconds(Long.MAX_VALUE).plusSeconds(1L) : plusSeconds(-j3);
    }

    public Duration multipliedBy(long j3) {
        if (j3 == 0) {
            return ZERO;
        }
        return j3 == 1 ? this : create(toSeconds().multiply(BigDecimal.valueOf(j3)));
    }

    public Duration negated() {
        return multipliedBy(-1L);
    }

    public Duration plus(long j3, TemporalUnit temporalUnit) {
        Jdk8Methods.requireNonNull(temporalUnit, "unit");
        if (temporalUnit == ChronoUnit.DAYS) {
            return plus(Jdk8Methods.safeMultiply(j3, 86400), 0L);
        }
        if (temporalUnit.isDurationEstimated()) {
            throw new DateTimeException("Unit must not have an estimated duration");
        }
        if (j3 == 0) {
            return this;
        }
        if (!(temporalUnit instanceof ChronoUnit)) {
            Duration durationMultipliedBy = temporalUnit.getDuration().multipliedBy(j3);
            return plusSeconds(durationMultipliedBy.getSeconds()).plusNanos(durationMultipliedBy.getNano());
        }
        int i3 = C259571.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()];
        if (i3 == 1) {
            return plusNanos(j3);
        }
        if (i3 == 2) {
            return plusSeconds((j3 / C16907C.NANOS_PER_SECOND) * 1000).plusNanos((j3 % C16907C.NANOS_PER_SECOND) * 1000);
        }
        if (i3 != 3) {
            return i3 != 4 ? plusSeconds(Jdk8Methods.safeMultiply(temporalUnit.getDuration().seconds, j3)) : plusSeconds(j3);
        }
        return plusMillis(j3);
    }

    public Duration plus(Duration duration) {
        return plus(duration.getSeconds(), duration.getNano());
    }

    public Duration plusDays(long j3) {
        return plus(Jdk8Methods.safeMultiply(j3, 86400), 0L);
    }

    public Duration plusHours(long j3) {
        return plus(Jdk8Methods.safeMultiply(j3, 3600), 0L);
    }

    public Duration plusMillis(long j3) {
        return plus(j3 / 1000, (j3 % 1000) * 1000000);
    }

    public Duration plusMinutes(long j3) {
        return plus(Jdk8Methods.safeMultiply(j3, 60), 0L);
    }

    public Duration plusNanos(long j3) {
        return plus(0L, j3);
    }

    public Duration plusSeconds(long j3) {
        return plus(j3, 0L);
    }

    @Override // org.threeten.p424bp.temporal.TemporalAmount
    public Temporal subtractFrom(Temporal temporal) {
        long j3 = this.seconds;
        if (j3 != 0) {
            temporal = temporal.minus(j3, ChronoUnit.SECONDS);
        }
        int i3 = this.nanos;
        return i3 != 0 ? temporal.minus(i3, ChronoUnit.NANOS) : temporal;
    }

    public long toDays() {
        return this.seconds / 86400;
    }

    public long toHours() {
        return this.seconds / 3600;
    }

    public long toMillis() {
        return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(this.seconds, 1000), this.nanos / NANOS_PER_MILLI);
    }

    public long toMinutes() {
        return this.seconds / 60;
    }

    public long toNanos() {
        return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(this.seconds, 1000000000), this.nanos);
    }

    public String toString() {
        if (this == ZERO) {
            return "PT0S";
        }
        long j3 = this.seconds;
        long j4 = j3 / 3600;
        int i3 = (int) ((j3 % 3600) / 60);
        int i4 = (int) (j3 % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j4 != 0) {
            sb.append(j4);
            sb.append('H');
        }
        if (i3 != 0) {
            sb.append(i3);
            sb.append('M');
        }
        if (i4 == 0 && this.nanos == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (i4 >= 0 || this.nanos <= 0) {
            sb.append(i4);
        } else if (i4 == -1) {
            sb.append("-0");
        } else {
            sb.append(i4 + 1);
        }
        if (this.nanos > 0) {
            int length = sb.length();
            if (i4 < 0) {
                sb.append(2000000000 - this.nanos);
            } else {
                sb.append(this.nanos + 1000000000);
            }
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, '.');
        }
        sb.append('S');
        return sb.toString();
    }

    public Duration withNanos(int i3) {
        ChronoField.NANO_OF_SECOND.checkValidIntValue(i3);
        return create(this.seconds, i3);
    }

    public Duration withSeconds(long j3) {
        return create(j3, this.nanos);
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeLong(this.seconds);
        dataOutput.writeInt(this.nanos);
    }
}
