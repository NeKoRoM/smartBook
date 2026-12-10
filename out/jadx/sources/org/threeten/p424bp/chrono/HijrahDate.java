package org.threeten.p424bp.chrono;

import com.kursx.smartbook.p211db.model.Word;
import java.io.BufferedReader;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.text.ParseException;
import java.util.HashMap;
import java.util.StringTokenizer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.threeten.p424bp.Clock;
import org.threeten.p424bp.DateTimeException;
import org.threeten.p424bp.DayOfWeek;
import org.threeten.p424bp.LocalDate;
import org.threeten.p424bp.LocalTime;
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

/* JADX INFO: loaded from: classes13.dex */
public final class HijrahDate extends ChronoDateImpl<HijrahDate> implements Serializable {
    private static final Long[] ADJUSTED_CYCLES;
    private static final HashMap<Integer, Integer[]> ADJUSTED_CYCLE_YEARS;
    private static final Integer[] ADJUSTED_LEAST_MAX_VALUES;
    private static final Integer[] ADJUSTED_MAX_VALUES;
    private static final Integer[] ADJUSTED_MIN_VALUES;
    private static final HashMap<Integer, Integer[]> ADJUSTED_MONTH_DAYS;
    private static final HashMap<Integer, Integer[]> ADJUSTED_MONTH_LENGTHS;
    private static final String DEFAULT_CONFIG_FILENAME = "hijrah_deviation.cfg";
    private static final String DEFAULT_CONFIG_PATH;
    private static final Integer[] DEFAULT_CYCLE_YEARS;
    private static final Integer[] DEFAULT_LEAP_MONTH_DAYS;
    private static final Integer[] DEFAULT_LEAP_MONTH_LENGTHS;
    private static final Integer[] DEFAULT_MONTH_DAYS;
    private static final Integer[] DEFAULT_MONTH_LENGTHS;
    private static final char FILE_SEP;
    private static final int HIJRAH_JAN_1_1_GREGORIAN_DAY = -492148;
    private static final int MAX_ADJUSTED_CYCLE = 334;
    public static final int MIN_VALUE_OF_ERA = 1;
    private static final int[] NUM_DAYS;
    private static final String PATH_SEP;
    private static final int POSITION_DAY_OF_MONTH = 5;
    private static final int POSITION_DAY_OF_YEAR = 6;
    private static final long serialVersionUID = -5207853542612002020L;
    private final transient int dayOfMonth;
    private final transient DayOfWeek dayOfWeek;
    private final transient int dayOfYear;
    private final transient HijrahEra era;
    private final long gregorianEpochDay;
    private final transient boolean isLeapYear;
    private final transient int monthOfYear;
    private final transient int yearOfEra;
    private static final int[] LEAP_NUM_DAYS = {0, 30, 59, 89, 118, 148, 177, 207, 236, 266, 295, 325};
    private static final int[] MONTH_LENGTH = {30, 29, 30, 29, 30, 29, 30, 29, 30, 29, 30, 29};
    private static final int[] LEAP_MONTH_LENGTH = {30, 29, 30, 29, 30, 29, 30, 29, 30, 29, 30, 30};
    private static final int[] MIN_VALUES = {0, 1, 0, 1, 0, 1, 1};
    public static final int MAX_VALUE_OF_ERA = 9999;
    private static final int[] LEAST_MAX_VALUES = {1, MAX_VALUE_OF_ERA, 11, 51, 5, 29, 354};
    private static final int[] MAX_VALUES = {1, MAX_VALUE_OF_ERA, 11, 52, 6, 30, 355};
    private static final int[] CYCLEYEAR_START_DATE = {0, 354, 709, 1063, 1417, 1772, 2126, 2481, 2835, 3189, 3544, 3898, 4252, 4607, 4961, 5315, 5670, 6024, 6379, 6733, 7087, 7442, 7796, 8150, 8505, 8859, 9214, 9568, 9922, 10277};

    /* JADX INFO: renamed from: org.threeten.bp.chrono.HijrahDate$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class C259931 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoField;

        static {
            int[] iArr = new int[ChronoField.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoField = iArr;
            try {
                iArr[ChronoField.DAY_OF_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.DAY_OF_YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR_OF_ERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.DAY_OF_WEEK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.EPOCH_DAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_YEAR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MONTH_OF_YEAR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ERA.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        int i3 = 0;
        int[] iArr = {0, 30, 59, 89, 118, 148, 177, 207, 236, 266, 295, 325};
        NUM_DAYS = iArr;
        char c3 = File.separatorChar;
        FILE_SEP = c3;
        PATH_SEP = File.pathSeparator;
        DEFAULT_CONFIG_PATH = "org" + c3 + "threeten" + c3 + "bp" + c3 + "chrono";
        ADJUSTED_MONTH_DAYS = new HashMap<>();
        ADJUSTED_MONTH_LENGTHS = new HashMap<>();
        ADJUSTED_CYCLE_YEARS = new HashMap<>();
        DEFAULT_MONTH_DAYS = new Integer[iArr.length];
        int i4 = 0;
        while (true) {
            int[] iArr2 = NUM_DAYS;
            if (i4 >= iArr2.length) {
                break;
            }
            DEFAULT_MONTH_DAYS[i4] = Integer.valueOf(iArr2[i4]);
            i4++;
        }
        DEFAULT_LEAP_MONTH_DAYS = new Integer[LEAP_NUM_DAYS.length];
        int i5 = 0;
        while (true) {
            int[] iArr3 = LEAP_NUM_DAYS;
            if (i5 >= iArr3.length) {
                break;
            }
            DEFAULT_LEAP_MONTH_DAYS[i5] = Integer.valueOf(iArr3[i5]);
            i5++;
        }
        DEFAULT_MONTH_LENGTHS = new Integer[MONTH_LENGTH.length];
        int i6 = 0;
        while (true) {
            int[] iArr4 = MONTH_LENGTH;
            if (i6 >= iArr4.length) {
                break;
            }
            DEFAULT_MONTH_LENGTHS[i6] = Integer.valueOf(iArr4[i6]);
            i6++;
        }
        DEFAULT_LEAP_MONTH_LENGTHS = new Integer[LEAP_MONTH_LENGTH.length];
        int i7 = 0;
        while (true) {
            int[] iArr5 = LEAP_MONTH_LENGTH;
            if (i7 >= iArr5.length) {
                break;
            }
            DEFAULT_LEAP_MONTH_LENGTHS[i7] = Integer.valueOf(iArr5[i7]);
            i7++;
        }
        DEFAULT_CYCLE_YEARS = new Integer[CYCLEYEAR_START_DATE.length];
        int i8 = 0;
        while (true) {
            int[] iArr6 = CYCLEYEAR_START_DATE;
            if (i8 >= iArr6.length) {
                break;
            }
            DEFAULT_CYCLE_YEARS[i8] = Integer.valueOf(iArr6[i8]);
            i8++;
        }
        ADJUSTED_CYCLES = new Long[MAX_ADJUSTED_CYCLE];
        int i9 = 0;
        while (true) {
            Long[] lArr = ADJUSTED_CYCLES;
            if (i9 >= lArr.length) {
                break;
            }
            lArr[i9] = Long.valueOf(i9 * 10631);
            i9++;
        }
        ADJUSTED_MIN_VALUES = new Integer[MIN_VALUES.length];
        int i10 = 0;
        while (true) {
            int[] iArr7 = MIN_VALUES;
            if (i10 >= iArr7.length) {
                break;
            }
            ADJUSTED_MIN_VALUES[i10] = Integer.valueOf(iArr7[i10]);
            i10++;
        }
        ADJUSTED_LEAST_MAX_VALUES = new Integer[LEAST_MAX_VALUES.length];
        int i11 = 0;
        while (true) {
            int[] iArr8 = LEAST_MAX_VALUES;
            if (i11 >= iArr8.length) {
                break;
            }
            ADJUSTED_LEAST_MAX_VALUES[i11] = Integer.valueOf(iArr8[i11]);
            i11++;
        }
        ADJUSTED_MAX_VALUES = new Integer[MAX_VALUES.length];
        while (true) {
            int[] iArr9 = MAX_VALUES;
            if (i3 >= iArr9.length) {
                try {
                    readDeviationConfig();
                    return;
                } catch (IOException | ParseException unused) {
                    return;
                }
            } else {
                ADJUSTED_MAX_VALUES[i3] = Integer.valueOf(iArr9[i3]);
                i3++;
            }
        }
    }

    private HijrahDate(long j3) {
        int[] hijrahDateInfo = getHijrahDateInfo(j3);
        checkValidYearOfEra(hijrahDateInfo[1]);
        checkValidMonth(hijrahDateInfo[2]);
        checkValidDayOfMonth(hijrahDateInfo[3]);
        checkValidDayOfYear(hijrahDateInfo[4]);
        this.era = HijrahEra.m165385of(hijrahDateInfo[0]);
        int i3 = hijrahDateInfo[1];
        this.yearOfEra = i3;
        this.monthOfYear = hijrahDateInfo[2];
        this.dayOfMonth = hijrahDateInfo[3];
        this.dayOfYear = hijrahDateInfo[4];
        this.dayOfWeek = DayOfWeek.m165348of(hijrahDateInfo[5]);
        this.gregorianEpochDay = j3;
        this.isLeapYear = isLeapYear(i3);
    }

    private static void addDeviationAsHijrah(int i3, int i4, int i5, int i6, int i7) {
        if (i3 < 1) {
            throw new IllegalArgumentException("startYear < 1");
        }
        if (i5 < 1) {
            throw new IllegalArgumentException("endYear < 1");
        }
        if (i4 < 0 || i4 > 11) {
            throw new IllegalArgumentException("startMonth < 0 || startMonth > 11");
        }
        if (i6 < 0 || i6 > 11) {
            throw new IllegalArgumentException("endMonth < 0 || endMonth > 11");
        }
        if (i5 > 9999) {
            throw new IllegalArgumentException("endYear > 9999");
        }
        if (i5 < i3) {
            throw new IllegalArgumentException("startYear > endYear");
        }
        if (i5 == i3 && i6 < i4) {
            throw new IllegalArgumentException("startYear == endYear && endMonth < startMonth");
        }
        boolean zIsLeapYear = isLeapYear(i3);
        Integer[] numArr = ADJUSTED_MONTH_DAYS.get(Integer.valueOf(i3));
        if (numArr == null) {
            if (!zIsLeapYear) {
                numArr = new Integer[NUM_DAYS.length];
                int i8 = 0;
                while (true) {
                    int[] iArr = NUM_DAYS;
                    if (i8 >= iArr.length) {
                        break;
                    }
                    numArr[i8] = Integer.valueOf(iArr[i8]);
                    i8++;
                }
            } else {
                numArr = new Integer[LEAP_NUM_DAYS.length];
                int i9 = 0;
                while (true) {
                    int[] iArr2 = LEAP_NUM_DAYS;
                    if (i9 >= iArr2.length) {
                        break;
                    }
                    numArr[i9] = Integer.valueOf(iArr2[i9]);
                    i9++;
                }
            }
        }
        Integer[] numArr2 = new Integer[numArr.length];
        for (int i10 = 0; i10 < 12; i10++) {
            if (i10 > i4) {
                numArr2[i10] = Integer.valueOf(numArr[i10].intValue() - i7);
            } else {
                Integer num = numArr[i10];
                num.intValue();
                numArr2[i10] = num;
            }
        }
        ADJUSTED_MONTH_DAYS.put(Integer.valueOf(i3), numArr2);
        Integer[] numArr3 = ADJUSTED_MONTH_LENGTHS.get(Integer.valueOf(i3));
        if (numArr3 == null) {
            if (!zIsLeapYear) {
                numArr3 = new Integer[MONTH_LENGTH.length];
                int i11 = 0;
                while (true) {
                    int[] iArr3 = MONTH_LENGTH;
                    if (i11 >= iArr3.length) {
                        break;
                    }
                    numArr3[i11] = Integer.valueOf(iArr3[i11]);
                    i11++;
                }
            } else {
                numArr3 = new Integer[LEAP_MONTH_LENGTH.length];
                int i12 = 0;
                while (true) {
                    int[] iArr4 = LEAP_MONTH_LENGTH;
                    if (i12 >= iArr4.length) {
                        break;
                    }
                    numArr3[i12] = Integer.valueOf(iArr4[i12]);
                    i12++;
                }
            }
        }
        Integer[] numArr4 = new Integer[numArr3.length];
        for (int i13 = 0; i13 < 12; i13++) {
            if (i13 == i4) {
                numArr4[i13] = Integer.valueOf(numArr3[i13].intValue() - i7);
            } else {
                Integer num2 = numArr3[i13];
                num2.intValue();
                numArr4[i13] = num2;
            }
        }
        ADJUSTED_MONTH_LENGTHS.put(Integer.valueOf(i3), numArr4);
        if (i3 != i5) {
            int i14 = i3 - 1;
            int i15 = i14 / 30;
            int i16 = i14 % 30;
            Integer[] numArr5 = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i15));
            if (numArr5 == null) {
                int length = CYCLEYEAR_START_DATE.length;
                Integer[] numArr6 = new Integer[length];
                for (int i17 = 0; i17 < length; i17++) {
                    numArr6[i17] = Integer.valueOf(CYCLEYEAR_START_DATE[i17]);
                }
                numArr5 = numArr6;
            }
            for (int i18 = i16 + 1; i18 < CYCLEYEAR_START_DATE.length; i18++) {
                numArr5[i18] = Integer.valueOf(numArr5[i18].intValue() - i7);
            }
            ADJUSTED_CYCLE_YEARS.put(Integer.valueOf(i15), numArr5);
            int i19 = i5 - 1;
            int i20 = i19 / 30;
            if (i15 != i20) {
                int i21 = i15 + 1;
                while (true) {
                    Long[] lArr = ADJUSTED_CYCLES;
                    if (i21 >= lArr.length) {
                        break;
                    }
                    lArr[i21] = Long.valueOf(lArr[i21].longValue() - ((long) i7));
                    i21++;
                }
                int i22 = i20 + 1;
                while (true) {
                    Long[] lArr2 = ADJUSTED_CYCLES;
                    if (i22 >= lArr2.length) {
                        break;
                    }
                    lArr2[i22] = Long.valueOf(lArr2[i22].longValue() + ((long) i7));
                    i22++;
                    i20 = i20;
                }
            }
            int i23 = i20;
            int i24 = i19 % 30;
            Integer[] numArr7 = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i23));
            if (numArr7 == null) {
                int length2 = CYCLEYEAR_START_DATE.length;
                Integer[] numArr8 = new Integer[length2];
                for (int i25 = 0; i25 < length2; i25++) {
                    numArr8[i25] = Integer.valueOf(CYCLEYEAR_START_DATE[i25]);
                }
                numArr7 = numArr8;
            }
            for (int i26 = i24 + 1; i26 < CYCLEYEAR_START_DATE.length; i26++) {
                numArr7[i26] = Integer.valueOf(numArr7[i26].intValue() + i7);
            }
            ADJUSTED_CYCLE_YEARS.put(Integer.valueOf(i23), numArr7);
        }
        boolean zIsLeapYear2 = isLeapYear(i5);
        Integer[] numArr9 = ADJUSTED_MONTH_DAYS.get(Integer.valueOf(i5));
        if (numArr9 == null) {
            if (!zIsLeapYear2) {
                numArr9 = new Integer[NUM_DAYS.length];
                int i27 = 0;
                while (true) {
                    int[] iArr5 = NUM_DAYS;
                    if (i27 >= iArr5.length) {
                        break;
                    }
                    numArr9[i27] = Integer.valueOf(iArr5[i27]);
                    i27++;
                }
            } else {
                numArr9 = new Integer[LEAP_NUM_DAYS.length];
                int i28 = 0;
                while (true) {
                    int[] iArr6 = LEAP_NUM_DAYS;
                    if (i28 >= iArr6.length) {
                        break;
                    }
                    numArr9[i28] = Integer.valueOf(iArr6[i28]);
                    i28++;
                }
            }
        }
        Integer[] numArr10 = new Integer[numArr9.length];
        for (int i29 = 0; i29 < 12; i29++) {
            if (i29 > i6) {
                numArr10[i29] = Integer.valueOf(numArr9[i29].intValue() + i7);
            } else {
                Integer num3 = numArr9[i29];
                num3.intValue();
                numArr10[i29] = num3;
            }
        }
        ADJUSTED_MONTH_DAYS.put(Integer.valueOf(i5), numArr10);
        Integer[] numArr11 = ADJUSTED_MONTH_LENGTHS.get(Integer.valueOf(i5));
        if (numArr11 == null) {
            if (!zIsLeapYear2) {
                numArr11 = new Integer[MONTH_LENGTH.length];
                int i30 = 0;
                while (true) {
                    int[] iArr7 = MONTH_LENGTH;
                    if (i30 >= iArr7.length) {
                        break;
                    }
                    numArr11[i30] = Integer.valueOf(iArr7[i30]);
                    i30++;
                }
            } else {
                numArr11 = new Integer[LEAP_MONTH_LENGTH.length];
                int i31 = 0;
                while (true) {
                    int[] iArr8 = LEAP_MONTH_LENGTH;
                    if (i31 >= iArr8.length) {
                        break;
                    }
                    numArr11[i31] = Integer.valueOf(iArr8[i31]);
                    i31++;
                }
            }
        }
        Integer[] numArr12 = new Integer[numArr11.length];
        for (int i32 = 0; i32 < 12; i32++) {
            if (i32 == i6) {
                numArr12[i32] = Integer.valueOf(numArr11[i32].intValue() + i7);
            } else {
                Integer num4 = numArr11[i32];
                num4.intValue();
                numArr12[i32] = num4;
            }
        }
        HashMap<Integer, Integer[]> map = ADJUSTED_MONTH_LENGTHS;
        map.put(Integer.valueOf(i5), numArr12);
        Integer[] numArr13 = map.get(Integer.valueOf(i3));
        Integer[] numArr14 = map.get(Integer.valueOf(i5));
        HashMap<Integer, Integer[]> map2 = ADJUSTED_MONTH_DAYS;
        Integer[] numArr15 = map2.get(Integer.valueOf(i3));
        Integer[] numArr16 = map2.get(Integer.valueOf(i5));
        int iIntValue = numArr13[i4].intValue();
        int iIntValue2 = numArr14[i6].intValue();
        int iIntValue3 = numArr15[11].intValue() + numArr13[11].intValue();
        int iIntValue4 = numArr16[11].intValue() + numArr14[11].intValue();
        Integer[] numArr17 = ADJUSTED_MAX_VALUES;
        int iIntValue5 = numArr17[5].intValue();
        Integer[] numArr18 = ADJUSTED_LEAST_MAX_VALUES;
        int iIntValue6 = numArr18[5].intValue();
        if (iIntValue5 < iIntValue) {
            iIntValue5 = iIntValue;
        }
        if (iIntValue5 < iIntValue2) {
            iIntValue5 = iIntValue2;
        }
        numArr17[5] = Integer.valueOf(iIntValue5);
        if (iIntValue6 <= iIntValue) {
            iIntValue = iIntValue6;
        }
        if (iIntValue <= iIntValue2) {
            iIntValue2 = iIntValue;
        }
        numArr18[5] = Integer.valueOf(iIntValue2);
        int iIntValue7 = numArr17[6].intValue();
        int iIntValue8 = numArr18[6].intValue();
        if (iIntValue7 < iIntValue3) {
            iIntValue7 = iIntValue3;
        }
        if (iIntValue7 < iIntValue4) {
            iIntValue7 = iIntValue4;
        }
        numArr17[6] = Integer.valueOf(iIntValue7);
        if (iIntValue8 <= iIntValue3) {
            iIntValue3 = iIntValue8;
        }
        if (iIntValue3 <= iIntValue4) {
            iIntValue4 = iIntValue3;
        }
        numArr18[6] = Integer.valueOf(iIntValue4);
    }

    private static void checkValidDayOfMonth(int i3) {
        if (i3 < 1 || i3 > getMaximumDayOfMonth()) {
            throw new DateTimeException("Invalid day of month of Hijrah date, day " + i3 + " greater than " + getMaximumDayOfMonth() + " or less than 1");
        }
    }

    private static void checkValidDayOfYear(int i3) {
        if (i3 < 1 || i3 > getMaximumDayOfYear()) {
            throw new DateTimeException("Invalid day of year of Hijrah date");
        }
    }

    private static void checkValidMonth(int i3) {
        if (i3 < 1 || i3 > 12) {
            throw new DateTimeException("Invalid month of Hijrah date");
        }
    }

    private static void checkValidYearOfEra(int i3) {
        if (i3 < 1 || i3 > 9999) {
            throw new DateTimeException("Invalid year of Hijrah Era");
        }
    }

    public static HijrahDate from(TemporalAccessor temporalAccessor) {
        return HijrahChronology.INSTANCE.date(temporalAccessor);
    }

    private static Integer[] getAdjustedCycle(int i3) {
        Integer[] numArr;
        try {
            numArr = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i3));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        return numArr == null ? DEFAULT_CYCLE_YEARS : numArr;
    }

    private static Integer[] getAdjustedMonthDays(int i3) {
        Integer[] numArr;
        try {
            numArr = ADJUSTED_MONTH_DAYS.get(Integer.valueOf(i3));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        if (numArr == null) {
            return isLeapYear((long) i3) ? DEFAULT_LEAP_MONTH_DAYS : DEFAULT_MONTH_DAYS;
        }
        return numArr;
    }

    private static Integer[] getAdjustedMonthLength(int i3) {
        Integer[] numArr;
        try {
            numArr = ADJUSTED_MONTH_LENGTHS.get(Integer.valueOf(i3));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        if (numArr == null) {
            return isLeapYear((long) i3) ? DEFAULT_LEAP_MONTH_LENGTHS : DEFAULT_MONTH_LENGTHS;
        }
        return numArr;
    }

    private static InputStream getConfigFileInputStream() throws IOException {
        ZipFile zipFile;
        String property = System.getProperty("org.threeten.bp.i18n.HijrahDate.deviationConfigFile");
        if (property == null) {
            property = DEFAULT_CONFIG_FILENAME;
        }
        String property2 = System.getProperty("org.threeten.bp.i18n.HijrahDate.deviationConfigDir");
        if (property2 != null) {
            if (property2.length() != 0 || !property2.endsWith(System.getProperty("file.separator"))) {
                property2 = property2 + System.getProperty("file.separator");
            }
            File file = new File(property2 + FILE_SEP + property);
            if (file.exists()) {
                return new FileInputStream(file);
            }
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(System.getProperty("java.class.path"), PATH_SEP);
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            File file2 = new File(strNextToken);
            if (file2.exists()) {
                if (file2.isDirectory()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(strNextToken);
                    char c3 = FILE_SEP;
                    sb.append(c3);
                    String str = DEFAULT_CONFIG_PATH;
                    sb.append(str);
                    if (new File(sb.toString(), property).exists()) {
                        return new FileInputStream(strNextToken + c3 + str + c3 + property);
                    }
                } else {
                    try {
                        zipFile = new ZipFile(file2);
                    } catch (IOException unused) {
                        zipFile = null;
                    }
                    if (zipFile != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(DEFAULT_CONFIG_PATH);
                        char c4 = FILE_SEP;
                        sb2.append(c4);
                        sb2.append(property);
                        String string = sb2.toString();
                        ZipEntry entry = zipFile.getEntry(string);
                        if (entry == null) {
                            if (c4 == '/') {
                                string = string.replace('/', '\\');
                            } else if (c4 == '\\') {
                                string = string.replace('\\', '/');
                            }
                            entry = zipFile.getEntry(string);
                        }
                        if (entry != null) {
                            return zipFile.getInputStream(entry);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    private static int getCycleNumber(long j3) {
        Long[] lArr = ADJUSTED_CYCLES;
        for (int i3 = 0; i3 < lArr.length; i3++) {
            try {
                if (j3 < lArr[i3].longValue()) {
                    return i3 - 1;
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
                return ((int) j3) / 10631;
            }
        }
        return ((int) j3) / 10631;
    }

    private static int getDayOfCycle(long j3, int i3) {
        Long lValueOf;
        try {
            lValueOf = ADJUSTED_CYCLES[i3];
        } catch (ArrayIndexOutOfBoundsException unused) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            lValueOf = Long.valueOf(i3 * 10631);
        }
        return (int) (j3 - lValueOf.longValue());
    }

    private static int getDayOfMonth(int i3, int i4, int i5) {
        int iIntValue;
        Integer[] adjustedMonthDays = getAdjustedMonthDays(i5);
        if (i3 < 0) {
            i3 = isLeapYear((long) i5) ? i3 + 355 : i3 + 354;
            if (i4 <= 0) {
                return i3;
            }
            iIntValue = adjustedMonthDays[i4].intValue();
        } else {
            if (i4 <= 0) {
                return i3;
            }
            iIntValue = adjustedMonthDays[i4].intValue();
        }
        return i3 - iIntValue;
    }

    private static int getDayOfYear(int i3, int i4, int i5) {
        Integer[] adjustedCycle = getAdjustedCycle(i3);
        return i4 > 0 ? i4 - adjustedCycle[i5].intValue() : adjustedCycle[i5].intValue() + i4;
    }

    private static long getGregorianEpochDay(int i3, int i4, int i5) {
        return yearToGregorianEpochDay(i3) + ((long) getMonthDays(i4 - 1, i3)) + ((long) i5);
    }

    private static int[] getHijrahDateInfo(long j3) {
        int i3;
        int dayOfYear;
        int monthOfYear;
        int dayOfMonth;
        int value;
        long j4 = j3 - (-492148);
        if (j4 >= 0) {
            int cycleNumber = getCycleNumber(j4);
            int dayOfCycle = getDayOfCycle(j4, cycleNumber);
            int yearInCycle = getYearInCycle(cycleNumber, dayOfCycle);
            dayOfYear = getDayOfYear(cycleNumber, dayOfCycle, yearInCycle);
            i3 = (cycleNumber * 30) + yearInCycle + 1;
            monthOfYear = getMonthOfYear(dayOfYear, i3);
            dayOfMonth = getDayOfMonth(dayOfYear, monthOfYear, i3) + 1;
            value = HijrahEra.AH.getValue();
        } else {
            int i4 = (int) j4;
            int i5 = i4 / 10631;
            int i6 = i4 % 10631;
            if (i6 == 0) {
                i5++;
                i6 = -10631;
            }
            int yearInCycle2 = getYearInCycle(i5, i6);
            int dayOfYear2 = getDayOfYear(i5, i6, yearInCycle2);
            i3 = 1 - ((i5 * 30) - yearInCycle2);
            dayOfYear = isLeapYear((long) i3) ? dayOfYear2 + 355 : dayOfYear2 + 354;
            monthOfYear = getMonthOfYear(dayOfYear, i3);
            dayOfMonth = getDayOfMonth(dayOfYear, monthOfYear, i3) + 1;
            value = HijrahEra.BEFORE_AH.getValue();
        }
        int i7 = (int) ((j3 - (-492153)) % 7);
        return new int[]{value, i3, monthOfYear + 1, dayOfMonth, dayOfYear + 1, i7 + (i7 <= 0 ? 7 : 0)};
    }

    static int getMaximumDayOfMonth() {
        return ADJUSTED_MAX_VALUES[5].intValue();
    }

    static int getMaximumDayOfYear() {
        return ADJUSTED_MAX_VALUES[6].intValue();
    }

    private static int getMonthDays(int i3, int i4) {
        return getAdjustedMonthDays(i4)[i3].intValue();
    }

    static int getMonthLength(int i3, int i4) {
        return getAdjustedMonthLength(i4)[i3].intValue();
    }

    private static int getMonthOfYear(int i3, int i4) {
        Integer[] adjustedMonthDays = getAdjustedMonthDays(i4);
        int i5 = 0;
        if (i3 >= 0) {
            while (i5 < adjustedMonthDays.length) {
                if (i3 < adjustedMonthDays[i5].intValue()) {
                    return i5 - 1;
                }
                i5++;
            }
            return 11;
        }
        int i6 = isLeapYear((long) i4) ? i3 + 355 : i3 + 354;
        while (i5 < adjustedMonthDays.length) {
            if (i6 < adjustedMonthDays[i5].intValue()) {
                return i5 - 1;
            }
            i5++;
        }
        return 11;
    }

    static int getSmallestMaximumDayOfMonth() {
        return ADJUSTED_LEAST_MAX_VALUES[5].intValue();
    }

    static int getSmallestMaximumDayOfYear() {
        return ADJUSTED_LEAST_MAX_VALUES[6].intValue();
    }

    private static int getYearInCycle(int i3, long j3) {
        Integer[] adjustedCycle = getAdjustedCycle(i3);
        int i4 = 0;
        if (j3 == 0) {
            return 0;
        }
        if (j3 > 0) {
            while (i4 < adjustedCycle.length) {
                if (j3 < adjustedCycle[i4].intValue()) {
                    return i4 - 1;
                }
                i4++;
            }
            return 29;
        }
        long j4 = -j3;
        while (i4 < adjustedCycle.length) {
            if (j4 <= adjustedCycle[i4].intValue()) {
                return i4 - 1;
            }
            i4++;
        }
        return 29;
    }

    static int getYearLength(int i3) {
        Integer[] numArr;
        int i4 = i3 - 1;
        int i5 = i4 / 30;
        try {
            numArr = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i5));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        if (numArr == null) {
            return isLeapYear((long) i3) ? 355 : 354;
        }
        int i6 = i4 % 30;
        if (i6 != 29) {
            return numArr[i6 + 1].intValue() - numArr[i6].intValue();
        }
        Long[] lArr = ADJUSTED_CYCLES;
        return (lArr[i5 + 1].intValue() - lArr[i5].intValue()) - numArr[i6].intValue();
    }

    static boolean isLeapYear(long j3) {
        if (j3 <= 0) {
            j3 = -j3;
        }
        return ((j3 * 11) + 14) % 30 < 11;
    }

    public static HijrahDate now() {
        return now(Clock.systemDefaultZone());
    }

    public static HijrahDate now(Clock clock) {
        return HijrahChronology.INSTANCE.dateNow(clock);
    }

    public static HijrahDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    /* JADX INFO: renamed from: of */
    public static HijrahDate m165382of(int i3, int i4, int i5) {
        return i3 >= 1 ? m165384of(HijrahEra.AH, i3, i4, i5) : m165384of(HijrahEra.BEFORE_AH, 1 - i3, i4, i5);
    }

    /* JADX INFO: renamed from: of */
    static HijrahDate m165383of(LocalDate localDate) {
        return new HijrahDate(localDate.toEpochDay());
    }

    /* JADX INFO: renamed from: of */
    static HijrahDate m165384of(HijrahEra hijrahEra, int i3, int i4, int i5) {
        Jdk8Methods.requireNonNull(hijrahEra, "era");
        checkValidYearOfEra(i3);
        checkValidMonth(i4);
        checkValidDayOfMonth(i5);
        return new HijrahDate(getGregorianEpochDay(hijrahEra.prolepticYear(i3), i4, i5));
    }

    static HijrahDate ofEpochDay(long j3) {
        return new HijrahDate(j3);
    }

    private static void parseLine(String str, int i3) throws ParseException {
        StringTokenizer stringTokenizer = new StringTokenizer(str, Word.TAGS_SPLITTER);
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(58);
            if (iIndexOf == -1) {
                throw new ParseException("Offset has incorrect format at line " + i3 + ".", i3);
            }
            try {
                int i4 = Integer.parseInt(strNextToken.substring(iIndexOf + 1, strNextToken.length()));
                int iIndexOf2 = strNextToken.indexOf(45);
                if (iIndexOf2 == -1) {
                    throw new ParseException("Start and end year/month has incorrect format at line " + i3 + ".", i3);
                }
                String strSubstring = strNextToken.substring(0, iIndexOf2);
                String strSubstring2 = strNextToken.substring(iIndexOf2 + 1, iIndexOf);
                int iIndexOf3 = strSubstring.indexOf(47);
                int iIndexOf4 = strSubstring2.indexOf(47);
                if (iIndexOf3 == -1) {
                    throw new ParseException("Start year/month has incorrect format at line " + i3 + ".", i3);
                }
                String strSubstring3 = strSubstring.substring(0, iIndexOf3);
                String strSubstring4 = strSubstring.substring(iIndexOf3 + 1, strSubstring.length());
                try {
                    int i5 = Integer.parseInt(strSubstring3);
                    try {
                        int i6 = Integer.parseInt(strSubstring4);
                        if (iIndexOf4 == -1) {
                            throw new ParseException("End year/month has incorrect format at line " + i3 + ".", i3);
                        }
                        String strSubstring5 = strSubstring2.substring(0, iIndexOf4);
                        String strSubstring6 = strSubstring2.substring(iIndexOf4 + 1, strSubstring2.length());
                        try {
                            int i7 = Integer.parseInt(strSubstring5);
                            try {
                                int i8 = Integer.parseInt(strSubstring6);
                                if (i5 == -1 || i6 == -1 || i7 == -1 || i8 == -1) {
                                    throw new ParseException("Unknown error at line " + i3 + ".", i3);
                                }
                                addDeviationAsHijrah(i5, i6, i7, i8, i4);
                            } catch (NumberFormatException unused) {
                                throw new ParseException("End month is not properly set at line " + i3 + ".", i3);
                            }
                        } catch (NumberFormatException unused2) {
                            throw new ParseException("End year is not properly set at line " + i3 + ".", i3);
                        }
                    } catch (NumberFormatException unused3) {
                        throw new ParseException("Start month is not properly set at line " + i3 + ".", i3);
                    }
                } catch (NumberFormatException unused4) {
                    throw new ParseException("Start year is not properly set at line " + i3 + ".", i3);
                }
            } catch (NumberFormatException unused5) {
                throw new ParseException("Offset is not properly set at line " + i3 + ".", i3);
            }
        }
    }

    private static void readDeviationConfig() throws Throwable {
        InputStream configFileInputStream = getConfigFileInputStream();
        if (configFileInputStream == null) {
            return;
        }
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(configFileInputStream));
            int i3 = 0;
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        bufferedReader2.close();
                        return;
                    } else {
                        i3++;
                        parseLine(line.trim(), i3);
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    static ChronoLocalDate readExternal(DataInput dataInput) throws IOException {
        return HijrahChronology.INSTANCE.date(dataInput.readInt(), (int) dataInput.readByte(), (int) dataInput.readByte());
    }

    private Object readResolve() {
        return new HijrahDate(this.gregorianEpochDay);
    }

    private static HijrahDate resolvePreviousValid(int i3, int i4, int i5) {
        int monthDays = getMonthDays(i4 - 1, i3);
        if (i5 > monthDays) {
            i5 = monthDays;
        }
        return m165382of(i3, i4, i5);
    }

    private Object writeReplace() {
        return new Ser((byte) 3, this);
    }

    private static long yearToGregorianEpochDay(int i3) {
        Long lValueOf;
        int i4 = i3 - 1;
        int i5 = i4 / 30;
        int i6 = i4 % 30;
        int iIntValue = getAdjustedCycle(i5)[Math.abs(i6)].intValue();
        if (i6 < 0) {
            iIntValue = -iIntValue;
        }
        try {
            lValueOf = ADJUSTED_CYCLES[i5];
        } catch (ArrayIndexOutOfBoundsException unused) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            lValueOf = Long.valueOf(i5 * 10631);
        }
        return (lValueOf.longValue() + ((long) iIntValue)) - 492149;
    }

    @Override // org.threeten.p424bp.chrono.ChronoDateImpl, org.threeten.p424bp.chrono.ChronoLocalDate
    public final ChronoLocalDateTime<HijrahDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public HijrahChronology getChronology() {
        return HijrahChronology.INSTANCE;
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public HijrahEra getEra() {
        return this.era;
    }

    @Override // org.threeten.p424bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        int value;
        int i3;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        switch (C259931.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()]) {
            case 1:
                value = this.dayOfMonth;
                return value;
            case 2:
                value = this.dayOfYear;
                return value;
            case 3:
                i3 = (this.dayOfMonth - 1) / 7;
                value = i3 + 1;
                return value;
            case 4:
                value = this.yearOfEra;
                return value;
            case 5:
                value = this.dayOfWeek.getValue();
                return value;
            case 6:
                i3 = (this.dayOfMonth - 1) % 7;
                value = i3 + 1;
                return value;
            case 7:
                i3 = (this.dayOfYear - 1) % 7;
                value = i3 + 1;
                return value;
            case 8:
                return toEpochDay();
            case 9:
                i3 = (this.dayOfYear - 1) / 7;
                value = i3 + 1;
                return value;
            case 10:
                value = this.monthOfYear;
                return value;
            case 11:
                value = this.yearOfEra;
                return value;
            case 12:
                value = this.era.getValue();
                return value;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public boolean isLeapYear() {
        return this.isLeapYear;
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public int lengthOfMonth() {
        return getMonthLength(this.monthOfYear - 1, this.yearOfEra);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public int lengthOfYear() {
        return getYearLength(this.yearOfEra);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public HijrahDate minus(long j3, TemporalUnit temporalUnit) {
        return (HijrahDate) super.minus(j3, temporalUnit);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public HijrahDate minus(TemporalAmount temporalAmount) {
        return (HijrahDate) super.minus(temporalAmount);
    }

    @Override // org.threeten.p424bp.chrono.ChronoDateImpl, org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.temporal.Temporal
    public HijrahDate plus(long j3, TemporalUnit temporalUnit) {
        return (HijrahDate) super.plus(j3, temporalUnit);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public HijrahDate plus(TemporalAmount temporalAmount) {
        return (HijrahDate) super.plus(temporalAmount);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.threeten.p424bp.chrono.ChronoDateImpl
    public HijrahDate plusDays(long j3) {
        return new HijrahDate(this.gregorianEpochDay + j3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.threeten.p424bp.chrono.ChronoDateImpl
    public HijrahDate plusMonths(long j3) {
        if (j3 == 0) {
            return this;
        }
        int i3 = (this.monthOfYear - 1) + ((int) j3);
        int iSafeSubtract = i3 / 12;
        int i4 = i3 % 12;
        while (i4 < 0) {
            i4 += 12;
            iSafeSubtract = Jdk8Methods.safeSubtract(iSafeSubtract, 1);
        }
        return m165384of(this.era, Jdk8Methods.safeAdd(this.yearOfEra, iSafeSubtract), i4 + 1, this.dayOfMonth);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.threeten.p424bp.chrono.ChronoDateImpl
    public HijrahDate plusYears(long j3) {
        if (j3 == 0) {
            return this;
        }
        return m165384of(this.era, Jdk8Methods.safeAdd(this.yearOfEra, (int) j3), this.monthOfYear, this.dayOfMonth);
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
        int i3 = C259931.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()];
        if (i3 == 1) {
            return ValueRange.m165395of(1L, lengthOfMonth());
        }
        if (i3 == 2) {
            return ValueRange.m165395of(1L, lengthOfYear());
        }
        if (i3 != 3) {
            return i3 != 4 ? getChronology().range(chronoField) : ValueRange.m165395of(1L, 1000L);
        }
        return ValueRange.m165395of(1L, 5L);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate
    public long toEpochDay() {
        return getGregorianEpochDay(this.yearOfEra, this.monthOfYear, this.dayOfMonth);
    }

    @Override // org.threeten.p424bp.chrono.ChronoDateImpl, org.threeten.p424bp.temporal.Temporal
    public /* bridge */ /* synthetic */ long until(Temporal temporal, TemporalUnit temporalUnit) {
        return super.until(temporal, temporalUnit);
    }

    @Override // org.threeten.p424bp.chrono.ChronoDateImpl, org.threeten.p424bp.chrono.ChronoLocalDate
    public /* bridge */ /* synthetic */ ChronoPeriod until(ChronoLocalDate chronoLocalDate) {
        return super.until(chronoLocalDate);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.jdk8.DefaultInterfaceTemporal, org.threeten.p424bp.temporal.Temporal
    public HijrahDate with(TemporalAdjuster temporalAdjuster) {
        return (HijrahDate) super.with(temporalAdjuster);
    }

    @Override // org.threeten.p424bp.chrono.ChronoLocalDate, org.threeten.p424bp.temporal.Temporal
    public HijrahDate with(TemporalField temporalField, long j3) {
        if (!(temporalField instanceof ChronoField)) {
            return (HijrahDate) temporalField.adjustInto(this, j3);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.checkValidValue(j3);
        int i3 = (int) j3;
        switch (C259931.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()]) {
            case 1:
                return resolvePreviousValid(this.yearOfEra, this.monthOfYear, i3);
            case 2:
                int i4 = i3 - 1;
                return resolvePreviousValid(this.yearOfEra, (i4 / 30) + 1, (i4 % 30) + 1);
            case 3:
                return plusDays((j3 - getLong(ChronoField.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                if (this.yearOfEra < 1) {
                    i3 = 1 - i3;
                }
                return resolvePreviousValid(i3, this.monthOfYear, this.dayOfMonth);
            case 5:
                return plusDays(j3 - ((long) this.dayOfWeek.getValue()));
            case 6:
                return plusDays(j3 - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return plusDays(j3 - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return new HijrahDate(i3);
            case 9:
                return plusDays((j3 - getLong(ChronoField.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 10:
                return resolvePreviousValid(this.yearOfEra, i3, this.dayOfMonth);
            case 11:
                return resolvePreviousValid(i3, this.monthOfYear, this.dayOfMonth);
            case 12:
                return resolvePreviousValid(1 - this.yearOfEra, this.monthOfYear, this.dayOfMonth);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(get(ChronoField.YEAR));
        dataOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        dataOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }
}
