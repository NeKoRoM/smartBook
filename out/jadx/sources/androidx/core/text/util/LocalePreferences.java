package androidx.core.text.util;

import android.icu.number.NumberFormatter;
import android.icu.number.UnlocalizedNumberFormatter;
import android.icu.text.DateFormat;
import android.icu.text.DateTimePatternGenerator;
import android.icu.util.Calendar;
import android.icu.util.MeasureUnit;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
public final class LocalePreferences {

    /* JADX INFO: renamed from: a */
    private static final String[] f35834a = {"BS", "BZ", "KY", "PR", "PW", "US"};

    /* JADX INFO: renamed from: androidx.core.text.util.LocalePreferences$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C20261 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f35835a;

        static {
            int[] iArr = new int[DateFormat.HourCycle.values().length];
            f35835a = iArr;
            try {
                iArr[DateFormat.HourCycle.HOUR_CYCLE_11.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35835a[DateFormat.HourCycle.HOUR_CYCLE_12.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35835a[DateFormat.HourCycle.HOUR_CYCLE_23.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35835a[DateFormat.HourCycle.HOUR_CYCLE_24.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m27627a(@NonNull Locale locale) {
            return Calendar.getInstance(locale).getType();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Locale m27628b() {
            return Locale.getDefault(Locale.Category.FORMAT);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m27629a(@NonNull Locale locale) {
            return m27630b(DateTimePatternGenerator.getInstance(locale).getDefaultHourCycle());
        }

        /* JADX INFO: renamed from: b */
        private static String m27630b(DateFormat.HourCycle hourCycle) {
            int i3 = C20261.f35835a[hourCycle.ordinal()];
            if (i3 == 1) {
                return "h11";
            }
            if (i3 == 2) {
                return "h12";
            }
            if (i3 != 3) {
                return i3 != 4 ? "" : "h24";
            }
            return "h23";
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static String m27631c(@NonNull Locale locale) {
            String identifier = ((UnlocalizedNumberFormatter) ((UnlocalizedNumberFormatter) NumberFormatter.with().usage("weather")).unit(MeasureUnit.CELSIUS)).locale(locale).format(1L).getOutputUnit().getIdentifier();
            return identifier.startsWith("fahrenhe") ? "fahrenhe" : identifier;
        }
    }

    public static class CalendarType {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface CalendarTypes {
        }
    }

    public static class FirstDayOfWeek {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface Days {
        }
    }

    public static class HourCycle {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface HourCycleTypes {
        }
    }

    public static class TemperatureUnit {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface TemperatureUnits {
        }
    }
}
