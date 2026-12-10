package org.threeten.p424bp.format;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.threeten.p424bp.Period;
import org.threeten.p424bp.ZoneId;
import org.threeten.p424bp.chrono.Chronology;
import org.threeten.p424bp.chrono.IsoChronology;
import org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor;
import org.threeten.p424bp.jdk8.Jdk8Methods;
import org.threeten.p424bp.temporal.TemporalField;
import org.threeten.p424bp.temporal.TemporalQueries;
import org.threeten.p424bp.temporal.TemporalQuery;
import org.threeten.p424bp.temporal.UnsupportedTemporalTypeException;

/* JADX INFO: loaded from: classes5.dex */
final class DateTimeParseContext {
    private boolean caseSensitive;
    private Locale locale;
    private Chronology overrideChronology;
    private ZoneId overrideZone;
    private final ArrayList<Parsed> parsed;
    private boolean strict;
    private DecimalStyle symbols;

    /* JADX INFO: loaded from: classes.dex */
    final class Parsed extends DefaultInterfaceTemporalAccessor {
        List<Object[]> callbacks;
        Chronology chrono;
        Period excessDays;
        final Map<TemporalField, Long> fieldValues;
        boolean leapSecond;
        ZoneId zone;

        private Parsed() {
            this.chrono = null;
            this.zone = null;
            this.fieldValues = new HashMap();
            this.excessDays = Period.ZERO;
        }

        protected Parsed copy() {
            Parsed parsed = DateTimeParseContext.this.new Parsed();
            parsed.chrono = this.chrono;
            parsed.zone = this.zone;
            parsed.fieldValues.putAll(this.fieldValues);
            parsed.leapSecond = this.leapSecond;
            return parsed;
        }

        @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
        public int get(TemporalField temporalField) {
            if (this.fieldValues.containsKey(temporalField)) {
                return Jdk8Methods.safeToInt(this.fieldValues.get(temporalField).longValue());
            }
            throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }

        @Override // org.threeten.p424bp.temporal.TemporalAccessor
        public long getLong(TemporalField temporalField) {
            if (this.fieldValues.containsKey(temporalField)) {
                return this.fieldValues.get(temporalField).longValue();
            }
            throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }

        @Override // org.threeten.p424bp.temporal.TemporalAccessor
        public boolean isSupported(TemporalField temporalField) {
            return this.fieldValues.containsKey(temporalField);
        }

        @Override // org.threeten.p424bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p424bp.temporal.TemporalAccessor
        public <R> R query(TemporalQuery<R> temporalQuery) {
            if (temporalQuery == TemporalQueries.chronology()) {
                return (R) this.chrono;
            }
            return (temporalQuery == TemporalQueries.zoneId() || temporalQuery == TemporalQueries.zone()) ? (R) this.zone : (R) super.query(temporalQuery);
        }

        DateTimeBuilder toBuilder() {
            DateTimeBuilder dateTimeBuilder = new DateTimeBuilder();
            dateTimeBuilder.fieldValues.putAll(this.fieldValues);
            dateTimeBuilder.chrono = DateTimeParseContext.this.getEffectiveChronology();
            ZoneId zoneId = this.zone;
            if (zoneId != null) {
                dateTimeBuilder.zone = zoneId;
            } else {
                dateTimeBuilder.zone = DateTimeParseContext.this.overrideZone;
            }
            dateTimeBuilder.leapSecond = this.leapSecond;
            dateTimeBuilder.excessDays = this.excessDays;
            return dateTimeBuilder;
        }

        public String toString() {
            return this.fieldValues.toString() + StringUtils.COMMA + this.chrono + StringUtils.COMMA + this.zone;
        }
    }

    DateTimeParseContext(Locale locale, DecimalStyle decimalStyle, Chronology chronology) {
        this.caseSensitive = true;
        this.strict = true;
        ArrayList<Parsed> arrayList = new ArrayList<>();
        this.parsed = arrayList;
        this.locale = locale;
        this.symbols = decimalStyle;
        this.overrideChronology = chronology;
        this.overrideZone = null;
        arrayList.add(new Parsed());
    }

    DateTimeParseContext(DateTimeFormatter dateTimeFormatter) {
        this.caseSensitive = true;
        this.strict = true;
        ArrayList<Parsed> arrayList = new ArrayList<>();
        this.parsed = arrayList;
        this.locale = dateTimeFormatter.getLocale();
        this.symbols = dateTimeFormatter.getDecimalStyle();
        this.overrideChronology = dateTimeFormatter.getChronology();
        this.overrideZone = dateTimeFormatter.getZone();
        arrayList.add(new Parsed());
    }

    DateTimeParseContext(DateTimeParseContext dateTimeParseContext) {
        this.caseSensitive = true;
        this.strict = true;
        ArrayList<Parsed> arrayList = new ArrayList<>();
        this.parsed = arrayList;
        this.locale = dateTimeParseContext.locale;
        this.symbols = dateTimeParseContext.symbols;
        this.overrideChronology = dateTimeParseContext.overrideChronology;
        this.overrideZone = dateTimeParseContext.overrideZone;
        this.caseSensitive = dateTimeParseContext.caseSensitive;
        this.strict = dateTimeParseContext.strict;
        arrayList.add(new Parsed());
    }

    static boolean charEqualsIgnoreCase(char c3, char c4) {
        return c3 == c4 || Character.toUpperCase(c3) == Character.toUpperCase(c4) || Character.toLowerCase(c3) == Character.toLowerCase(c4);
    }

    private Parsed currentParsed() {
        ArrayList<Parsed> arrayList = this.parsed;
        return arrayList.get(arrayList.size() - 1);
    }

    void addChronologyChangedParser(DateTimeFormatterBuilder.ReducedPrinterParser reducedPrinterParser, long j3, int i3, int i4) {
        Parsed parsedCurrentParsed = currentParsed();
        if (parsedCurrentParsed.callbacks == null) {
            parsedCurrentParsed.callbacks = new ArrayList(2);
        }
        parsedCurrentParsed.callbacks.add(new Object[]{reducedPrinterParser, Long.valueOf(j3), Integer.valueOf(i3), Integer.valueOf(i4)});
    }

    boolean charEquals(char c3, char c4) {
        if (isCaseSensitive()) {
            return c3 == c4;
        }
        return charEqualsIgnoreCase(c3, c4);
    }

    DateTimeParseContext copy() {
        return new DateTimeParseContext(this);
    }

    void endOptional(boolean z2) {
        if (z2) {
            ArrayList<Parsed> arrayList = this.parsed;
            arrayList.remove(arrayList.size() - 2);
        } else {
            ArrayList<Parsed> arrayList2 = this.parsed;
            arrayList2.remove(arrayList2.size() - 1);
        }
    }

    Chronology getEffectiveChronology() {
        Chronology chronology = currentParsed().chrono;
        if (chronology != null) {
            return chronology;
        }
        Chronology chronology2 = this.overrideChronology;
        return chronology2 == null ? IsoChronology.INSTANCE : chronology2;
    }

    Locale getLocale() {
        return this.locale;
    }

    Long getParsed(TemporalField temporalField) {
        return currentParsed().fieldValues.get(temporalField);
    }

    DecimalStyle getSymbols() {
        return this.symbols;
    }

    boolean isCaseSensitive() {
        return this.caseSensitive;
    }

    boolean isStrict() {
        return this.strict;
    }

    void setCaseSensitive(boolean z2) {
        this.caseSensitive = z2;
    }

    void setLocale(Locale locale) {
        Jdk8Methods.requireNonNull(locale, CommonUrlParts.LOCALE);
        this.locale = locale;
    }

    void setParsed(ZoneId zoneId) {
        Jdk8Methods.requireNonNull(zoneId, "zone");
        currentParsed().zone = zoneId;
    }

    void setParsed(Chronology chronology) {
        Jdk8Methods.requireNonNull(chronology, "chrono");
        Parsed parsedCurrentParsed = currentParsed();
        parsedCurrentParsed.chrono = chronology;
        if (parsedCurrentParsed.callbacks != null) {
            ArrayList<Object[]> arrayList = new ArrayList(parsedCurrentParsed.callbacks);
            parsedCurrentParsed.callbacks.clear();
            for (Object[] objArr : arrayList) {
                ((DateTimeFormatterBuilder.ReducedPrinterParser) objArr[0]).setValue(this, ((Long) objArr[1]).longValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue());
            }
        }
    }

    int setParsedField(TemporalField temporalField, long j3, int i3, int i4) {
        Jdk8Methods.requireNonNull(temporalField, "field");
        Long lPut = currentParsed().fieldValues.put(temporalField, Long.valueOf(j3));
        return (lPut == null || lPut.longValue() == j3) ? i4 : ~i3;
    }

    void setParsedLeapSecond() {
        currentParsed().leapSecond = true;
    }

    void setStrict(boolean z2) {
        this.strict = z2;
    }

    void startOptional() {
        this.parsed.add(currentParsed().copy());
    }

    boolean subSequenceEquals(CharSequence charSequence, int i3, CharSequence charSequence2, int i4, int i5) {
        if (i3 + i5 > charSequence.length() || i4 + i5 > charSequence2.length()) {
            return false;
        }
        if (isCaseSensitive()) {
            for (int i6 = 0; i6 < i5; i6++) {
                if (charSequence.charAt(i3 + i6) != charSequence2.charAt(i4 + i6)) {
                    return false;
                }
            }
            return true;
        }
        for (int i7 = 0; i7 < i5; i7++) {
            char cCharAt = charSequence.charAt(i3 + i7);
            char cCharAt2 = charSequence2.charAt(i4 + i7);
            if (cCharAt != cCharAt2 && Character.toUpperCase(cCharAt) != Character.toUpperCase(cCharAt2) && Character.toLowerCase(cCharAt) != Character.toLowerCase(cCharAt2)) {
                return false;
            }
        }
        return true;
    }

    Parsed toParsed() {
        return currentParsed();
    }

    public String toString() {
        return currentParsed().toString();
    }
}
