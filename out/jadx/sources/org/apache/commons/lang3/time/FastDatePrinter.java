package org.apache.commons.lang3.time;

import com.google.protobuf.DescriptorProtos;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.commons.lang3.LocaleUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;

/* JADX INFO: loaded from: classes10.dex */
public class FastDatePrinter implements DatePrinter, Serializable {

    /* JADX INFO: renamed from: h */
    private static final Rule[] f185861h = new Rule[0];

    /* JADX INFO: renamed from: i */
    private static final ConcurrentMap f185862i = new ConcurrentHashMap(7);

    /* JADX INFO: renamed from: b */
    private final String f185863b;

    /* JADX INFO: renamed from: c */
    private final TimeZone f185864c;

    /* JADX INFO: renamed from: d */
    private final Locale f185865d;

    /* JADX INFO: renamed from: f */
    private transient Rule[] f185866f;

    /* JADX INFO: renamed from: g */
    private transient int f185867g;

    /* JADX INFO: loaded from: classes2.dex */
    private static class CharacterLiteral implements Rule {

        /* JADX INFO: renamed from: a */
        private final char f185868a;

        CharacterLiteral(char c3) {
            this.f185868a = c3;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return 1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            appendable.append(this.f185868a);
        }
    }

    private static class DayInWeekField implements NumberRule {

        /* JADX INFO: renamed from: a */
        private final NumberRule f185869a;

        DayInWeekField(NumberRule numberRule) {
            this.f185869a = numberRule;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.NumberRule
        /* JADX INFO: renamed from: a */
        public void mo163576a(Appendable appendable, int i3) {
            this.f185869a.mo163576a(appendable, i3);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return this.f185869a.mo163574b();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) {
            int i3 = calendar.get(7);
            this.f185869a.mo163576a(appendable, i3 != 1 ? i3 - 1 : 7);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class Iso8601_Rule implements Rule {

        /* JADX INFO: renamed from: b */
        static final Iso8601_Rule f185870b = new Iso8601_Rule(3);

        /* JADX INFO: renamed from: c */
        static final Iso8601_Rule f185871c = new Iso8601_Rule(5);

        /* JADX INFO: renamed from: d */
        static final Iso8601_Rule f185872d = new Iso8601_Rule(6);

        /* JADX INFO: renamed from: a */
        final int f185873a;

        Iso8601_Rule(int i3) {
            this.f185873a = i3;
        }

        /* JADX INFO: renamed from: d */
        static Iso8601_Rule m163577d(int i3) {
            if (i3 == 1) {
                return f185870b;
            }
            if (i3 == 2) {
                return f185871c;
            }
            if (i3 == 3) {
                return f185872d;
            }
            throw new IllegalArgumentException("invalid number of X");
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return this.f185873a;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            int i3 = calendar.get(15) + calendar.get(16);
            if (i3 == 0) {
                appendable.append("Z");
                return;
            }
            if (i3 < 0) {
                appendable.append('-');
                i3 = -i3;
            } else {
                appendable.append('+');
            }
            int i4 = i3 / 3600000;
            FastDatePrinter.m163556c(appendable, i4);
            int i5 = this.f185873a;
            if (i5 < 5) {
                return;
            }
            if (i5 == 6) {
                appendable.append(':');
            }
            FastDatePrinter.m163556c(appendable, (i3 / MBridgeCommon.DEFAULT_LOAD_TIMEOUT) - (i4 * 60));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private interface NumberRule extends Rule {
        /* JADX INFO: renamed from: a */
        void mo163576a(Appendable appendable, int i3);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class PaddedNumberField implements NumberRule {

        /* JADX INFO: renamed from: a */
        private final int f185874a;

        /* JADX INFO: renamed from: b */
        private final int f185875b;

        PaddedNumberField(int i3, int i4) {
            if (i4 < 3) {
                throw new IllegalArgumentException();
            }
            this.f185874a = i3;
            this.f185875b = i4;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.NumberRule
        /* JADX INFO: renamed from: a */
        public final void mo163576a(Appendable appendable, int i3) throws IOException {
            FastDatePrinter.m163557d(appendable, i3, this.f185875b);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return this.f185875b;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            mo163576a(appendable, calendar.get(this.f185874a));
        }
    }

    private interface Rule {
        /* JADX INFO: renamed from: b */
        int mo163574b();

        /* JADX INFO: renamed from: c */
        void mo163575c(Appendable appendable, Calendar calendar);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class StringLiteral implements Rule {

        /* JADX INFO: renamed from: a */
        private final String f185876a;

        StringLiteral(String str) {
            this.f185876a = str;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return this.f185876a.length();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            appendable.append(this.f185876a);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class TextField implements Rule {

        /* JADX INFO: renamed from: a */
        private final int f185877a;

        /* JADX INFO: renamed from: b */
        private final String[] f185878b;

        TextField(int i3, String[] strArr) {
            this.f185877a = i3;
            this.f185878b = strArr;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            int length = this.f185878b.length;
            int i3 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    return i3;
                }
                int length2 = this.f185878b[length].length();
                if (length2 > i3) {
                    i3 = length2;
                }
            }
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            appendable.append(this.f185878b[calendar.get(this.f185877a)]);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class TimeZoneDisplayKey {

        /* JADX INFO: renamed from: a */
        private final TimeZone f185879a;

        /* JADX INFO: renamed from: b */
        private final int f185880b;

        /* JADX INFO: renamed from: c */
        private final Locale f185881c;

        TimeZoneDisplayKey(TimeZone timeZone, boolean z2, int i3, Locale locale) {
            this.f185879a = timeZone;
            if (z2) {
                this.f185880b = Integer.MIN_VALUE | i3;
            } else {
                this.f185880b = i3;
            }
            this.f185881c = LocaleUtils.m163077a(locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TimeZoneDisplayKey)) {
                return false;
            }
            TimeZoneDisplayKey timeZoneDisplayKey = (TimeZoneDisplayKey) obj;
            return this.f185879a.equals(timeZoneDisplayKey.f185879a) && this.f185880b == timeZoneDisplayKey.f185880b && this.f185881c.equals(timeZoneDisplayKey.f185881c);
        }

        public int hashCode() {
            return (((this.f185880b * 31) + this.f185881c.hashCode()) * 31) + this.f185879a.hashCode();
        }
    }

    private static class TimeZoneNameRule implements Rule {

        /* JADX INFO: renamed from: a */
        private final Locale f185882a;

        /* JADX INFO: renamed from: b */
        private final int f185883b;

        /* JADX INFO: renamed from: c */
        private final String f185884c;

        /* JADX INFO: renamed from: d */
        private final String f185885d;

        TimeZoneNameRule(TimeZone timeZone, Locale locale, int i3) {
            this.f185882a = LocaleUtils.m163077a(locale);
            this.f185883b = i3;
            this.f185884c = FastDatePrinter.m163560q(timeZone, false, i3, locale);
            this.f185885d = FastDatePrinter.m163560q(timeZone, true, i3, locale);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return Math.max(this.f185884c.length(), this.f185885d.length());
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            TimeZone timeZone = calendar.getTimeZone();
            if (calendar.get(16) == 0) {
                appendable.append(FastDatePrinter.m163560q(timeZone, false, this.f185883b, this.f185882a));
            } else {
                appendable.append(FastDatePrinter.m163560q(timeZone, true, this.f185883b, this.f185882a));
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class TimeZoneNumberRule implements Rule {

        /* JADX INFO: renamed from: b */
        static final TimeZoneNumberRule f185886b = new TimeZoneNumberRule(true);

        /* JADX INFO: renamed from: c */
        static final TimeZoneNumberRule f185887c = new TimeZoneNumberRule(false);

        /* JADX INFO: renamed from: a */
        final boolean f185888a;

        TimeZoneNumberRule(boolean z2) {
            this.f185888a = z2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return 5;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            int i3 = calendar.get(15) + calendar.get(16);
            if (i3 < 0) {
                appendable.append('-');
                i3 = -i3;
            } else {
                appendable.append('+');
            }
            int i4 = i3 / 3600000;
            FastDatePrinter.m163556c(appendable, i4);
            if (this.f185888a) {
                appendable.append(':');
            }
            FastDatePrinter.m163556c(appendable, (i3 / MBridgeCommon.DEFAULT_LOAD_TIMEOUT) - (i4 * 60));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class TwelveHourField implements NumberRule {

        /* JADX INFO: renamed from: a */
        private final NumberRule f185889a;

        TwelveHourField(NumberRule numberRule) {
            this.f185889a = numberRule;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.NumberRule
        /* JADX INFO: renamed from: a */
        public void mo163576a(Appendable appendable, int i3) {
            this.f185889a.mo163576a(appendable, i3);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return this.f185889a.mo163574b();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) {
            int leastMaximum = calendar.get(10);
            if (leastMaximum == 0) {
                leastMaximum = calendar.getLeastMaximum(10) + 1;
            }
            this.f185889a.mo163576a(appendable, leastMaximum);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class TwentyFourHourField implements NumberRule {

        /* JADX INFO: renamed from: a */
        private final NumberRule f185890a;

        TwentyFourHourField(NumberRule numberRule) {
            this.f185890a = numberRule;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.NumberRule
        /* JADX INFO: renamed from: a */
        public void mo163576a(Appendable appendable, int i3) {
            this.f185890a.mo163576a(appendable, i3);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return this.f185890a.mo163574b();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) {
            int maximum = calendar.get(11);
            if (maximum == 0) {
                maximum = calendar.getMaximum(11) + 1;
            }
            this.f185890a.mo163576a(appendable, maximum);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class TwoDigitMonthField implements NumberRule {

        /* JADX INFO: renamed from: a */
        static final TwoDigitMonthField f185891a = new TwoDigitMonthField();

        TwoDigitMonthField() {
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.NumberRule
        /* JADX INFO: renamed from: a */
        public final void mo163576a(Appendable appendable, int i3) throws IOException {
            FastDatePrinter.m163556c(appendable, i3);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            mo163576a(appendable, calendar.get(2) + 1);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class TwoDigitNumberField implements NumberRule {

        /* JADX INFO: renamed from: a */
        private final int f185892a;

        TwoDigitNumberField(int i3) {
            this.f185892a = i3;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.NumberRule
        /* JADX INFO: renamed from: a */
        public final void mo163576a(Appendable appendable, int i3) throws IOException {
            if (i3 < 100) {
                FastDatePrinter.m163556c(appendable, i3);
            } else {
                FastDatePrinter.m163557d(appendable, i3, 2);
            }
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            mo163576a(appendable, calendar.get(this.f185892a));
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class TwoDigitYearField implements NumberRule {

        /* JADX INFO: renamed from: a */
        static final TwoDigitYearField f185893a = new TwoDigitYearField();

        TwoDigitYearField() {
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.NumberRule
        /* JADX INFO: renamed from: a */
        public final void mo163576a(Appendable appendable, int i3) throws IOException {
            FastDatePrinter.m163556c(appendable, i3 % 100);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            mo163576a(appendable, calendar.get(1) % 100);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class UnpaddedMonthField implements NumberRule {

        /* JADX INFO: renamed from: a */
        static final UnpaddedMonthField f185894a = new UnpaddedMonthField();

        UnpaddedMonthField() {
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.NumberRule
        /* JADX INFO: renamed from: a */
        public final void mo163576a(Appendable appendable, int i3) throws IOException {
            if (i3 < 10) {
                appendable.append((char) (i3 + 48));
            } else {
                FastDatePrinter.m163556c(appendable, i3);
            }
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            mo163576a(appendable, calendar.get(2) + 1);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class UnpaddedNumberField implements NumberRule {

        /* JADX INFO: renamed from: a */
        private final int f185895a;

        UnpaddedNumberField(int i3) {
            this.f185895a = i3;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.NumberRule
        /* JADX INFO: renamed from: a */
        public final void mo163576a(Appendable appendable, int i3) throws IOException {
            if (i3 < 10) {
                appendable.append((char) (i3 + 48));
            } else if (i3 < 100) {
                FastDatePrinter.m163556c(appendable, i3);
            } else {
                FastDatePrinter.m163557d(appendable, i3, 1);
            }
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return 4;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) throws IOException {
            mo163576a(appendable, calendar.get(this.f185895a));
        }
    }

    private static class WeekYear implements NumberRule {

        /* JADX INFO: renamed from: a */
        private final NumberRule f185896a;

        WeekYear(NumberRule numberRule) {
            this.f185896a = numberRule;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.NumberRule
        /* JADX INFO: renamed from: a */
        public void mo163576a(Appendable appendable, int i3) {
            this.f185896a.mo163576a(appendable, i3);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: b */
        public int mo163574b() {
            return this.f185896a.mo163574b();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.Rule
        /* JADX INFO: renamed from: c */
        public void mo163575c(Appendable appendable, Calendar calendar) {
            this.f185896a.mo163576a(appendable, calendar.getWeekYear());
        }
    }

    protected FastDatePrinter(String str, TimeZone timeZone, Locale locale) {
        this.f185863b = str;
        this.f185864c = timeZone;
        this.f185865d = LocaleUtils.m163077a(locale);
        m163561r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m163556c(Appendable appendable, int i3) throws IOException {
        appendable.append((char) ((i3 / 10) + 48));
        appendable.append((char) ((i3 % 10) + 48));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static void m163557d(Appendable appendable, int i3, int i4) throws IOException {
        int i5;
        if (i3 < 10000) {
            if (i3 >= 1000) {
                i5 = 4;
            } else if (i3 < 100) {
                i5 = i3 < 10 ? 1 : 2;
            } else {
                i5 = 3;
            }
            for (int i6 = i4 - i5; i6 > 0; i6--) {
                appendable.append('0');
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 != 4) {
                            return;
                        }
                        appendable.append((char) ((i3 / 1000) + 48));
                        i3 %= 1000;
                    }
                    if (i3 >= 100) {
                        appendable.append((char) ((i3 / 100) + 48));
                        i3 %= 100;
                    } else {
                        appendable.append('0');
                    }
                }
                if (i3 >= 10) {
                    appendable.append((char) ((i3 / 10) + 48));
                    i3 %= 10;
                } else {
                    appendable.append('0');
                }
            }
            appendable.append((char) (i3 + 48));
            return;
        }
        char[] cArr = new char[10];
        int i7 = 0;
        while (i3 != 0) {
            cArr[i7] = (char) ((i3 % 10) + 48);
            i3 /= 10;
            i7++;
        }
        while (i7 < i4) {
            appendable.append('0');
            i4--;
        }
        while (true) {
            i7--;
            if (i7 < 0) {
                return;
            } else {
                appendable.append(cArr[i7]);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private Appendable m163558e(Calendar calendar, Appendable appendable) {
        try {
            for (Rule rule : this.f185866f) {
                rule.mo163575c(appendable, calendar);
            }
        } catch (IOException e3) {
            ExceptionUtils.m163319b(e3);
        }
        return appendable;
    }

    /* JADX INFO: renamed from: f */
    private String m163559f(Calendar calendar) {
        return ((StringBuilder) m163558e(calendar, new StringBuilder(this.f185867g))).toString();
    }

    /* JADX INFO: renamed from: q */
    static String m163560q(TimeZone timeZone, boolean z2, int i3, Locale locale) {
        TimeZoneDisplayKey timeZoneDisplayKey = new TimeZoneDisplayKey(timeZone, z2, i3, locale);
        ConcurrentMap concurrentMap = f185862i;
        String str = (String) concurrentMap.get(timeZoneDisplayKey);
        if (str != null) {
            return str;
        }
        String displayName = timeZone.getDisplayName(z2, i3, locale);
        String str2 = (String) concurrentMap.putIfAbsent(timeZoneDisplayKey, displayName);
        return str2 != null ? str2 : displayName;
    }

    /* JADX INFO: renamed from: r */
    private void m163561r() {
        Rule[] ruleArr = (Rule[]) m163571t().toArray(f185861h);
        this.f185866f = ruleArr;
        int length = ruleArr.length;
        int iMo163574b = 0;
        while (true) {
            length--;
            if (length < 0) {
                this.f185867g = iMo163574b;
                return;
            }
            iMo163574b += this.f185866f[length].mo163574b();
        }
    }

    /* JADX INFO: renamed from: s */
    private Calendar m163562s() {
        return Calendar.getInstance(this.f185864c, this.f185865d);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FastDatePrinter)) {
            return false;
        }
        FastDatePrinter fastDatePrinter = (FastDatePrinter) obj;
        return this.f185863b.equals(fastDatePrinter.f185863b) && this.f185864c.equals(fastDatePrinter.f185864c) && this.f185865d.equals(fastDatePrinter.f185865d);
    }

    /* JADX INFO: renamed from: g */
    public Appendable m163563g(Calendar calendar, Appendable appendable) {
        if (!calendar.getTimeZone().equals(this.f185864c)) {
            calendar = (Calendar) calendar.clone();
            calendar.setTimeZone(this.f185864c);
        }
        return m163558e(calendar, appendable);
    }

    public int hashCode() {
        return this.f185863b.hashCode() + ((this.f185864c.hashCode() + (this.f185865d.hashCode() * 13)) * 13);
    }

    /* JADX INFO: renamed from: i */
    public String m163564i(long j3) {
        Calendar calendarM163562s = m163562s();
        calendarM163562s.setTimeInMillis(j3);
        return m163559f(calendarM163562s);
    }

    /* JADX INFO: renamed from: j */
    String m163565j(Object obj) {
        if (obj instanceof Date) {
            return m163567m((Date) obj);
        }
        if (obj instanceof Calendar) {
            return m163566k((Calendar) obj);
        }
        if (obj instanceof Long) {
            return m163564i(((Long) obj).longValue());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unknown class: ");
        sb.append(obj == null ? "<null>" : obj.getClass().getName());
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: k */
    public String m163566k(Calendar calendar) {
        return ((StringBuilder) m163563g(calendar, new StringBuilder(this.f185867g))).toString();
    }

    /* JADX INFO: renamed from: m */
    public String m163567m(Date date) {
        Calendar calendarM163562s = m163562s();
        calendarM163562s.setTime(date);
        return m163559f(calendarM163562s);
    }

    /* JADX INFO: renamed from: n */
    public Locale m163568n() {
        return this.f185865d;
    }

    /* JADX INFO: renamed from: o */
    public String m163569o() {
        return this.f185863b;
    }

    /* JADX INFO: renamed from: p */
    public TimeZone m163570p() {
        return this.f185864c;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:65:0x0164  */
    /* JADX WARN: Code duplicated, block: B:66:0x0167  */
    /* JADX WARN: Code duplicated, block: B:69:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [org.apache.commons.lang3.time.FastDatePrinter$TimeZoneNameRule] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v5, types: [org.apache.commons.lang3.time.FastDatePrinter$NumberRule] */
    /* JADX WARN: Type inference failed for: r11v53 */
    /* JADX WARN: Type inference failed for: r11v54 */
    /* JADX WARN: Type inference failed for: r11v55 */
    /* JADX WARN: Type inference failed for: r11v56 */
    /* JADX WARN: Type inference failed for: r11v57 */
    /* JADX WARN: Type inference failed for: r11v58 */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v60 */
    /* JADX WARN: Type inference failed for: r11v61 */
    /* JADX WARN: Type inference failed for: r11v62 */
    /* JADX WARN: Type inference failed for: r11v63 */
    /* JADX WARN: Type inference failed for: r11v64 */
    /* JADX WARN: Type inference failed for: r11v65 */
    /* JADX WARN: Type inference failed for: r11v66 */
    /* JADX WARN: Type inference failed for: r11v67 */
    /* JADX WARN: Type inference failed for: r11v68 */
    /* JADX WARN: Type inference failed for: r11v69 */
    /* JADX WARN: Type inference failed for: r11v70 */
    /* JADX WARN: Type inference failed for: r11v71 */
    /* JADX WARN: Type inference failed for: r11v72 */
    /* JADX WARN: Type inference failed for: r11v73 */
    /* JADX WARN: Type inference failed for: r11v74 */
    /* JADX WARN: Type inference failed for: r11v75 */
    /* JADX WARN: Type inference failed for: r11v76 */
    /* JADX WARN: Type inference failed for: r11v77 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
    /* JADX INFO: renamed from: t */
    protected List m163571t() {
        ?? weekYear;
        Object dayInWeekField;
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(this.f185865d);
        ArrayList arrayList = new ArrayList();
        String[] eras = dateFormatSymbols.getEras();
        String[] months = dateFormatSymbols.getMonths();
        String[] shortMonths = dateFormatSymbols.getShortMonths();
        String[] weekdays = dateFormatSymbols.getWeekdays();
        String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
        String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        int length = this.f185863b.length();
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            int[] iArr = {i4};
            String strM163572u = m163572u(this.f185863b, iArr);
            int i5 = iArr[i3];
            int length2 = strM163572u.length();
            if (length2 == 0) {
                return arrayList;
            }
            char cCharAt = strM163572u.charAt(i3);
            if (cCharAt == 'y') {
                if (length2 == 2) {
                    weekYear = TwoDigitYearField.f185893a;
                } else {
                    weekYear = m163573v(1, Math.max(length2, 4));
                }
                if (cCharAt == 'Y') {
                    weekYear = new WeekYear(weekYear);
                    continue;
                }
            } else if (cCharAt != 'z') {
                switch (cCharAt) {
                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        String strSubstring = strM163572u.substring(1);
                        weekYear = strSubstring.length() == 1 ? new CharacterLiteral(strSubstring.charAt(0)) : new StringLiteral(strSubstring);
                        break;
                    case 'K':
                        weekYear = m163573v(10, length2);
                        break;
                    case 'M':
                        if (length2 >= 4) {
                            weekYear = new TextField(2, months);
                        } else if (length2 != 3) {
                            weekYear = length2 != 2 ? UnpaddedMonthField.f185894a : TwoDigitMonthField.f185891a;
                        } else {
                            weekYear = new TextField(2, shortMonths);
                        }
                        break;
                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                        weekYear = m163573v(14, length2);
                        break;
                    case 'a':
                        weekYear = new TextField(9, amPmStrings);
                        break;
                    case 'd':
                        weekYear = m163573v(5, length2);
                        break;
                    case 'h':
                        weekYear = new TwelveHourField(m163573v(10, length2));
                        break;
                    case 'k':
                        weekYear = new TwentyFourHourField(m163573v(11, length2));
                        break;
                    case InterfaceC13347c3.d.b.f99516g /* 109 */:
                        weekYear = m163573v(12, length2);
                        break;
                    case BuildConfig.API_LEVEL /* 115 */:
                        weekYear = m163573v(13, length2);
                        break;
                    case 'u':
                        dayInWeekField = new DayInWeekField(m163573v(7, length2));
                        weekYear = dayInWeekField;
                        break;
                    case 'w':
                        weekYear = m163573v(3, length2);
                        break;
                    default:
                        switch (cCharAt) {
                            case 'D':
                                weekYear = m163573v(6, length2);
                                break;
                            case 'E':
                                dayInWeekField = new TextField(7, length2 < 4 ? shortWeekdays : weekdays);
                                weekYear = dayInWeekField;
                                break;
                            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                                weekYear = m163573v(8, length2);
                                break;
                            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                                weekYear = new TextField(0, eras);
                                break;
                            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                                weekYear = m163573v(11, length2);
                                break;
                            default:
                                switch (cCharAt) {
                                    case 'W':
                                        weekYear = m163573v(4, length2);
                                        break;
                                    case 'X':
                                        weekYear = Iso8601_Rule.m163577d(length2);
                                        break;
                                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                        if (length2 == 2) {
                                            weekYear = TwoDigitYearField.f185893a;
                                        } else {
                                            weekYear = m163573v(1, Math.max(length2, 4));
                                        }
                                        if (cCharAt == 'Y') {
                                            weekYear = new WeekYear(weekYear);
                                            continue;
                                        }
                                        break;
                                    case 'Z':
                                        if (length2 != 1) {
                                            weekYear = length2 != 2 ? TimeZoneNumberRule.f185886b : Iso8601_Rule.f185872d;
                                        } else {
                                            weekYear = TimeZoneNumberRule.f185887c;
                                        }
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Illegal pattern component: " + strM163572u);
                                }
                                break;
                        }
                        break;
                }
            } else if (length2 >= 4) {
                weekYear = new TimeZoneNameRule(this.f185864c, this.f185865d, 1);
            } else {
                weekYear = new TimeZoneNameRule(this.f185864c, this.f185865d, 0);
            }
            arrayList.add(weekYear);
            i4 = i5 + 1;
            i3 = 0;
        }
        return arrayList;
    }

    public String toString() {
        return "FastDatePrinter[" + this.f185863b + StringUtils.COMMA + this.f185865d + StringUtils.COMMA + this.f185864c.getID() + C14170v8.i.f104248e;
    }

    /* JADX INFO: renamed from: u */
    protected String m163572u(String str, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int i3 = iArr[0];
        int length = str.length();
        char cCharAt = str.charAt(i3);
        if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
            sb.append('\'');
            boolean z2 = false;
            while (i3 < length) {
                char cCharAt2 = str.charAt(i3);
                if (cCharAt2 != '\'') {
                    if (!z2 && ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || (cCharAt2 >= 'a' && cCharAt2 <= 'z'))) {
                        i3--;
                        break;
                    }
                    sb.append(cCharAt2);
                } else {
                    int i4 = i3 + 1;
                    if (i4 >= length || str.charAt(i4) != '\'') {
                        z2 = !z2;
                    } else {
                        sb.append(cCharAt2);
                        i3 = i4;
                    }
                }
                i3++;
            }
        } else {
            sb.append(cCharAt);
            while (true) {
                int i5 = i3 + 1;
                if (i5 >= length || str.charAt(i5) != cCharAt) {
                    break;
                }
                sb.append(cCharAt);
                i3 = i5;
            }
        }
        iArr[0] = i3;
        return sb.toString();
    }

    /* JADX INFO: renamed from: v */
    protected NumberRule m163573v(int i3, int i4) {
        if (i4 != 1) {
            return i4 != 2 ? new PaddedNumberField(i3, i4) : new TwoDigitNumberField(i3);
        }
        return new UnpaddedNumberField(i3);
    }
}
