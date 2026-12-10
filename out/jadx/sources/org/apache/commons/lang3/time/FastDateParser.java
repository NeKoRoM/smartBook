package org.apache.commons.lang3.time;

import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.LocaleUtils;

/* JADX INFO: loaded from: classes7.dex */
public class FastDateParser implements DateParser, Serializable {

    /* JADX INFO: renamed from: b */
    private final String f185837b;

    /* JADX INFO: renamed from: c */
    private final TimeZone f185838c;

    /* JADX INFO: renamed from: d */
    private final Locale f185839d;

    /* JADX INFO: renamed from: f */
    private final int f185840f;

    /* JADX INFO: renamed from: g */
    private final int f185841g;

    /* JADX INFO: renamed from: h */
    private transient List f185842h;

    /* JADX INFO: renamed from: i */
    static final Locale f185819i = new Locale("ja", "JP", "JP");

    /* JADX INFO: renamed from: j */
    private static final Comparator f185820j = Comparator.reverseOrder();

    /* JADX INFO: renamed from: k */
    private static final ConcurrentMap[] f185821k = new ConcurrentMap[17];

    /* JADX INFO: renamed from: l */
    private static final Strategy f185822l = new NumberStrategy(1) { // from class: org.apache.commons.lang3.time.FastDateParser.1
        @Override // org.apache.commons.lang3.time.FastDateParser.NumberStrategy
        /* JADX INFO: renamed from: c */
        int mo163542c(FastDateParser fastDateParser, int i3) {
            return i3 < 100 ? fastDateParser.m163531i(i3) : i3;
        }
    };

    /* JADX INFO: renamed from: m */
    private static final Strategy f185823m = new NumberStrategy(2) { // from class: org.apache.commons.lang3.time.FastDateParser.2
        @Override // org.apache.commons.lang3.time.FastDateParser.NumberStrategy
        /* JADX INFO: renamed from: c */
        int mo163542c(FastDateParser fastDateParser, int i3) {
            return i3 - 1;
        }
    };

    /* JADX INFO: renamed from: n */
    private static final Strategy f185824n = new NumberStrategy(1);

    /* JADX INFO: renamed from: o */
    private static final Strategy f185825o = new NumberStrategy(3);

    /* JADX INFO: renamed from: p */
    private static final Strategy f185826p = new NumberStrategy(4);

    /* JADX INFO: renamed from: q */
    private static final Strategy f185827q = new NumberStrategy(6);

    /* JADX INFO: renamed from: r */
    private static final Strategy f185828r = new NumberStrategy(5);

    /* JADX INFO: renamed from: s */
    private static final Strategy f185829s = new NumberStrategy(7) { // from class: org.apache.commons.lang3.time.FastDateParser.3
        @Override // org.apache.commons.lang3.time.FastDateParser.NumberStrategy
        /* JADX INFO: renamed from: c */
        int mo163542c(FastDateParser fastDateParser, int i3) {
            if (i3 == 7) {
                return 1;
            }
            return 1 + i3;
        }
    };

    /* JADX INFO: renamed from: t */
    private static final Strategy f185830t = new NumberStrategy(8);

    /* JADX INFO: renamed from: u */
    private static final Strategy f185831u = new NumberStrategy(11);

    /* JADX INFO: renamed from: v */
    private static final Strategy f185832v = new NumberStrategy(11) { // from class: org.apache.commons.lang3.time.FastDateParser.4
        @Override // org.apache.commons.lang3.time.FastDateParser.NumberStrategy
        /* JADX INFO: renamed from: c */
        int mo163542c(FastDateParser fastDateParser, int i3) {
            if (i3 == 24) {
                return 0;
            }
            return i3;
        }
    };

    /* JADX INFO: renamed from: w */
    private static final Strategy f185833w = new NumberStrategy(10) { // from class: org.apache.commons.lang3.time.FastDateParser.5
        @Override // org.apache.commons.lang3.time.FastDateParser.NumberStrategy
        /* JADX INFO: renamed from: c */
        int mo163542c(FastDateParser fastDateParser, int i3) {
            if (i3 == 12) {
                return 0;
            }
            return i3;
        }
    };

    /* JADX INFO: renamed from: x */
    private static final Strategy f185834x = new NumberStrategy(10);

    /* JADX INFO: renamed from: y */
    private static final Strategy f185835y = new NumberStrategy(12);

    /* JADX INFO: renamed from: z */
    private static final Strategy f185836z = new NumberStrategy(13);

    /* JADX INFO: renamed from: A */
    private static final Strategy f185818A = new NumberStrategy(14);

    /* JADX INFO: loaded from: classes11.dex */
    private static class CaseInsensitiveTextStrategy extends PatternStrategy {

        /* JADX INFO: renamed from: b */
        private final int f185843b;

        /* JADX INFO: renamed from: c */
        final Locale f185844c;

        /* JADX INFO: renamed from: d */
        private final Map f185845d;

        CaseInsensitiveTextStrategy(int i3, Calendar calendar, Locale locale) {
            super();
            this.f185843b = i3;
            this.f185844c = LocaleUtils.m163077a(locale);
            StringBuilder sb = new StringBuilder();
            sb.append("((?iu)");
            this.f185845d = FastDateParser.m163532j(calendar, locale, i3, sb);
            sb.setLength(sb.length() - 1);
            sb.append(")");
            m163549d(sb);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        /* JADX INFO: renamed from: e */
        void mo163543e(FastDateParser fastDateParser, Calendar calendar, String str) {
            String lowerCase = str.toLowerCase(this.f185844c);
            Integer num = (Integer) this.f185845d.get(lowerCase);
            if (num == null) {
                num = (Integer) this.f185845d.get(lowerCase + '.');
            }
            calendar.set(this.f185843b, num.intValue());
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        public String toString() {
            return "CaseInsensitiveTextStrategy [field=" + this.f185843b + ", locale=" + this.f185844c + ", lKeyValues=" + this.f185845d + ", pattern=" + this.f185851a + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class CopyQuotedStrategy extends Strategy {

        /* JADX INFO: renamed from: a */
        private final String f185846a;

        CopyQuotedStrategy(String str) {
            super();
            this.f185846a = str;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        /* JADX INFO: renamed from: a */
        boolean mo163544a() {
            return false;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        /* JADX INFO: renamed from: b */
        boolean mo163545b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i3) {
            for (int i4 = 0; i4 < this.f185846a.length(); i4++) {
                int index = parsePosition.getIndex() + i4;
                if (index == str.length()) {
                    parsePosition.setErrorIndex(index);
                    return false;
                }
                if (this.f185846a.charAt(i4) != str.charAt(index)) {
                    parsePosition.setErrorIndex(index);
                    return false;
                }
            }
            parsePosition.setIndex(this.f185846a.length() + parsePosition.getIndex());
            return true;
        }

        public String toString() {
            return "CopyQuotedStrategy [formatField=" + this.f185846a + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class ISO8601TimeZoneStrategy extends PatternStrategy {

        /* JADX INFO: renamed from: b */
        private static final Strategy f185847b = new ISO8601TimeZoneStrategy("(Z|(?:[+-]\\d{2}))");

        /* JADX INFO: renamed from: c */
        private static final Strategy f185848c = new ISO8601TimeZoneStrategy("(Z|(?:[+-]\\d{2}\\d{2}))");

        /* JADX INFO: renamed from: d */
        private static final Strategy f185849d = new ISO8601TimeZoneStrategy("(Z|(?:[+-]\\d{2}(?::)\\d{2}))");

        ISO8601TimeZoneStrategy(String str) {
            super();
            m163548c(str);
        }

        /* JADX INFO: renamed from: g */
        static Strategy m163547g(int i3) {
            if (i3 == 1) {
                return f185847b;
            }
            if (i3 == 2) {
                return f185848c;
            }
            if (i3 == 3) {
                return f185849d;
            }
            throw new IllegalArgumentException("invalid number of X");
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        /* JADX INFO: renamed from: e */
        void mo163543e(FastDateParser fastDateParser, Calendar calendar, String str) {
            calendar.setTimeZone(FastTimeZone.m163579b(str));
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class NumberStrategy extends Strategy {

        /* JADX INFO: renamed from: a */
        private final int f185850a;

        NumberStrategy(int i3) {
            super();
            this.f185850a = i3;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        /* JADX INFO: renamed from: a */
        boolean mo163544a() {
            return true;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        /* JADX INFO: renamed from: b */
        boolean mo163545b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i3) {
            int index = parsePosition.getIndex();
            int length = str.length();
            if (i3 == 0) {
                while (index < length && Character.isWhitespace(str.charAt(index))) {
                    index++;
                }
                parsePosition.setIndex(index);
            } else {
                int i4 = i3 + index;
                if (length > i4) {
                    length = i4;
                }
            }
            while (index < length && Character.isDigit(str.charAt(index))) {
                index++;
            }
            if (parsePosition.getIndex() == index) {
                parsePosition.setErrorIndex(index);
                return false;
            }
            int i5 = Integer.parseInt(str.substring(parsePosition.getIndex(), index));
            parsePosition.setIndex(index);
            calendar.set(this.f185850a, mo163542c(fastDateParser, i5));
            return true;
        }

        /* JADX INFO: renamed from: c */
        int mo163542c(FastDateParser fastDateParser, int i3) {
            return i3;
        }

        public String toString() {
            return "NumberStrategy [field=" + this.f185850a + C14170v8.i.f104248e;
        }
    }

    private static abstract class PatternStrategy extends Strategy {

        /* JADX INFO: renamed from: a */
        Pattern f185851a;

        private PatternStrategy() {
            super();
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        /* JADX INFO: renamed from: a */
        boolean mo163544a() {
            return false;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        /* JADX INFO: renamed from: b */
        boolean mo163545b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i3) {
            Matcher matcher = this.f185851a.matcher(str.substring(parsePosition.getIndex()));
            if (!matcher.lookingAt()) {
                parsePosition.setErrorIndex(parsePosition.getIndex());
                return false;
            }
            parsePosition.setIndex(parsePosition.getIndex() + matcher.end(1));
            mo163543e(fastDateParser, calendar, matcher.group(1));
            return true;
        }

        /* JADX INFO: renamed from: c */
        void m163548c(String str) {
            this.f185851a = Pattern.compile(str);
        }

        /* JADX INFO: renamed from: d */
        void m163549d(StringBuilder sb) {
            m163548c(sb.toString());
        }

        /* JADX INFO: renamed from: e */
        abstract void mo163543e(FastDateParser fastDateParser, Calendar calendar, String str);

        public String toString() {
            return getClass().getSimpleName() + " [pattern=" + this.f185851a + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static abstract class Strategy {
        private Strategy() {
        }

        /* JADX INFO: renamed from: a */
        boolean mo163544a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        abstract boolean mo163545b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i3);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class StrategyAndWidth {

        /* JADX INFO: renamed from: a */
        final Strategy f185852a;

        /* JADX INFO: renamed from: b */
        final int f185853b;

        StrategyAndWidth(Strategy strategy, int i3) {
            this.f185852a = strategy;
            this.f185853b = i3;
        }

        /* JADX INFO: renamed from: a */
        int m163550a(ListIterator listIterator) {
            if (!this.f185852a.mo163544a() || !listIterator.hasNext()) {
                return 0;
            }
            Strategy strategy = ((StrategyAndWidth) listIterator.next()).f185852a;
            listIterator.previous();
            if (strategy.mo163544a()) {
                return this.f185853b;
            }
            return 0;
        }

        public String toString() {
            return "StrategyAndWidth [strategy=" + this.f185852a + ", width=" + this.f185853b + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class StrategyParser {

        /* JADX INFO: renamed from: a */
        private final Calendar f185854a;

        /* JADX INFO: renamed from: b */
        private int f185855b;

        StrategyParser(Calendar calendar) {
            this.f185854a = calendar;
        }

        /* JADX INFO: renamed from: b */
        private StrategyAndWidth m163551b(char c3) {
            int i3 = this.f185855b;
            do {
                int i4 = this.f185855b + 1;
                this.f185855b = i4;
                if (i4 >= FastDateParser.this.f185837b.length()) {
                    break;
                }
            } while (FastDateParser.this.f185837b.charAt(this.f185855b) == c3);
            int i5 = this.f185855b - i3;
            return new StrategyAndWidth(FastDateParser.this.m163535n(c3, i5, this.f185854a), i5);
        }

        /* JADX INFO: renamed from: c */
        private StrategyAndWidth m163552c() {
            StringBuilder sb = new StringBuilder();
            boolean z2 = false;
            while (this.f185855b < FastDateParser.this.f185837b.length()) {
                char cCharAt = FastDateParser.this.f185837b.charAt(this.f185855b);
                if (!z2 && FastDateParser.m163537p(cCharAt)) {
                    break;
                }
                if (cCharAt == '\'') {
                    int i3 = this.f185855b + 1;
                    this.f185855b = i3;
                    if (i3 == FastDateParser.this.f185837b.length() || FastDateParser.this.f185837b.charAt(this.f185855b) != '\'') {
                        z2 = !z2;
                    }
                }
                this.f185855b++;
                sb.append(cCharAt);
            }
            if (z2) {
                throw new IllegalArgumentException("Unterminated quote");
            }
            String string = sb.toString();
            return new StrategyAndWidth(new CopyQuotedStrategy(string), string.length());
        }

        /* JADX INFO: renamed from: a */
        StrategyAndWidth m163553a() {
            if (this.f185855b >= FastDateParser.this.f185837b.length()) {
                return null;
            }
            char cCharAt = FastDateParser.this.f185837b.charAt(this.f185855b);
            return FastDateParser.m163537p(cCharAt) ? m163551b(cCharAt) : m163552c();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static class TimeZoneStrategy extends PatternStrategy {

        /* JADX INFO: renamed from: b */
        private final Locale f185857b;

        /* JADX INFO: renamed from: c */
        private final Map f185858c;

        private static class TzInfo {

            /* JADX INFO: renamed from: a */
            final TimeZone f185859a;

            /* JADX INFO: renamed from: b */
            final int f185860b;

            TzInfo(TimeZone timeZone, boolean z2) {
                this.f185859a = timeZone;
                this.f185860b = z2 ? timeZone.getDSTSavings() : 0;
            }
        }

        TimeZoneStrategy(Locale locale) {
            super();
            this.f185858c = new HashMap();
            this.f185857b = LocaleUtils.m163077a(locale);
            StringBuilder sb = new StringBuilder();
            sb.append("((?iu)[+-]\\d{4}|GMT[+-]\\d{1,2}:\\d{2}");
            TreeSet<String> treeSet = new TreeSet(FastDateParser.f185820j);
            for (String[] strArr : DateFormatSymbols.getInstance(locale).getZoneStrings()) {
                String str = strArr[0];
                if (!str.equalsIgnoreCase("GMT")) {
                    TimeZone timeZone = TimeZone.getTimeZone(str);
                    TzInfo tzInfo = new TzInfo(timeZone, false);
                    TzInfo tzInfo2 = tzInfo;
                    for (int i3 = 1; i3 < strArr.length; i3++) {
                        if (i3 == 3) {
                            tzInfo2 = new TzInfo(timeZone, true);
                        } else if (i3 == 5) {
                            tzInfo2 = tzInfo;
                        }
                        String str2 = strArr[i3];
                        if (str2 != null) {
                            String lowerCase = str2.toLowerCase(locale);
                            if (treeSet.add(lowerCase)) {
                                this.f185858c.put(lowerCase, tzInfo2);
                            }
                        }
                    }
                }
            }
            for (String str3 : treeSet) {
                sb.append('|');
                FastDateParser.m163538t(sb, str3);
            }
            sb.append(")");
            m163549d(sb);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        /* JADX INFO: renamed from: e */
        void mo163543e(FastDateParser fastDateParser, Calendar calendar, String str) {
            TimeZone timeZoneM163579b = FastTimeZone.m163579b(str);
            if (timeZoneM163579b != null) {
                calendar.setTimeZone(timeZoneM163579b);
                return;
            }
            String lowerCase = str.toLowerCase(this.f185857b);
            TzInfo tzInfo = (TzInfo) this.f185858c.get(lowerCase);
            if (tzInfo == null) {
                tzInfo = (TzInfo) this.f185858c.get(lowerCase + '.');
            }
            calendar.set(16, tzInfo.f185860b);
            calendar.set(15, tzInfo.f185859a.getRawOffset());
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        public String toString() {
            return "TimeZoneStrategy [locale=" + this.f185857b + ", tzNames=" + this.f185858c + ", pattern=" + this.f185851a + C14170v8.i.f104248e;
        }
    }

    protected FastDateParser(String str, TimeZone timeZone, Locale locale, Date date) {
        int i3;
        this.f185837b = str;
        this.f185838c = timeZone;
        Locale localeM163077a = LocaleUtils.m163077a(locale);
        this.f185839d = localeM163077a;
        Calendar calendar = Calendar.getInstance(timeZone, localeM163077a);
        if (date != null) {
            calendar.setTime(date);
            i3 = calendar.get(1);
        } else if (localeM163077a.equals(f185819i)) {
            i3 = 0;
        } else {
            calendar.setTime(new Date());
            i3 = calendar.get(1) - 80;
        }
        int i4 = (i3 / 100) * 100;
        this.f185840f = i4;
        this.f185841g = i3 - i4;
        m163536o(calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public int m163531i(int i3) {
        int i4 = this.f185840f + i3;
        return i3 >= this.f185841g ? i4 : i4 + 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static Map m163532j(Calendar calendar, Locale locale, int i3, StringBuilder sb) {
        HashMap map = new HashMap();
        Locale localeM163077a = LocaleUtils.m163077a(locale);
        Map<String, Integer> displayNames = calendar.getDisplayNames(i3, 0, localeM163077a);
        TreeSet treeSet = new TreeSet(f185820j);
        for (Map.Entry<String, Integer> entry : displayNames.entrySet()) {
            String lowerCase = entry.getKey().toLowerCase(localeM163077a);
            if (treeSet.add(lowerCase)) {
                map.put(lowerCase, entry.getValue());
            }
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            m163538t(sb, (String) it.next()).append('|');
        }
        return map;
    }

    /* JADX INFO: renamed from: k */
    private static ConcurrentMap m163533k(int i3) {
        ConcurrentMap concurrentMap;
        ConcurrentMap[] concurrentMapArr = f185821k;
        synchronized (concurrentMapArr) {
            try {
                if (concurrentMapArr[i3] == null) {
                    concurrentMapArr[i3] = new ConcurrentHashMap(3);
                }
                concurrentMap = concurrentMapArr[i3];
            } catch (Throwable th) {
                throw th;
            }
        }
        return concurrentMap;
    }

    /* JADX INFO: renamed from: m */
    private Strategy m163534m(int i3, Calendar calendar) {
        ConcurrentMap concurrentMapM163533k = m163533k(i3);
        Strategy timeZoneStrategy = (Strategy) concurrentMapM163533k.get(this.f185839d);
        if (timeZoneStrategy == null) {
            timeZoneStrategy = i3 == 15 ? new TimeZoneStrategy(this.f185839d) : new CaseInsensitiveTextStrategy(i3, calendar, this.f185839d);
            Strategy strategy = (Strategy) concurrentMapM163533k.putIfAbsent(this.f185839d, timeZoneStrategy);
            if (strategy != null) {
                return strategy;
            }
        }
        return timeZoneStrategy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public Strategy m163535n(char c3, int i3, Calendar calendar) {
        if (c3 != 'y') {
            if (c3 != 'z') {
                switch (c3) {
                    case 'D':
                        return f185827q;
                    case 'E':
                        return m163534m(7, calendar);
                    case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                        return f185830t;
                    case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                        return m163534m(0, calendar);
                    case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                        return f185831u;
                    default:
                        switch (c3) {
                            case 'K':
                                return f185834x;
                            case 'M':
                                return i3 >= 3 ? m163534m(2, calendar) : f185823m;
                            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                                return f185818A;
                            case 'a':
                                return m163534m(9, calendar);
                            case 'd':
                                return f185828r;
                            case 'h':
                                return f185833w;
                            case 'k':
                                return f185832v;
                            case InterfaceC13347c3.d.b.f99516g /* 109 */:
                                return f185835y;
                            case BuildConfig.API_LEVEL /* 115 */:
                                return f185836z;
                            case 'u':
                                return f185829s;
                            case 'w':
                                return f185825o;
                            default:
                                switch (c3) {
                                    case 'W':
                                        return f185826p;
                                    case 'X':
                                        return ISO8601TimeZoneStrategy.m163547g(i3);
                                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                        break;
                                    case 'Z':
                                        if (i3 == 2) {
                                            return ISO8601TimeZoneStrategy.f185849d;
                                        }
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Format '" + c3 + "' not supported");
                                }
                                break;
                        }
                        break;
                }
            }
            return m163534m(15, calendar);
        }
        return i3 > 2 ? f185824n : f185822l;
    }

    /* JADX INFO: renamed from: o */
    private void m163536o(Calendar calendar) {
        this.f185842h = new ArrayList();
        StrategyParser strategyParser = new StrategyParser(calendar);
        while (true) {
            StrategyAndWidth strategyAndWidthM163553a = strategyParser.m163553a();
            if (strategyAndWidthM163553a == null) {
                return;
            } else {
                this.f185842h.add(strategyAndWidthM163553a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static boolean m163537p(char c3) {
        return (c3 >= 'A' && c3 <= 'Z') || (c3 >= 'a' && c3 <= 'z');
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    /* JADX INFO: renamed from: t */
    public static StringBuilder m163538t(StringBuilder sb, String str) {
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '$' && cCharAt != '.' && cCharAt != '?' && cCharAt != '^' && cCharAt != '[' && cCharAt != '\\' && cCharAt != '{' && cCharAt != '|') {
                switch (cCharAt) {
                    case '(':
                    case ')':
                    case '*':
                    case '+':
                        sb.append('\\');
                        break;
                }
            } else {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        if (sb.charAt(sb.length() - 1) == '.') {
            sb.append('?');
        }
        return sb;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FastDateParser)) {
            return false;
        }
        FastDateParser fastDateParser = (FastDateParser) obj;
        return this.f185837b.equals(fastDateParser.f185837b) && this.f185838c.equals(fastDateParser.f185838c) && this.f185839d.equals(fastDateParser.f185839d);
    }

    public int hashCode() {
        return this.f185837b.hashCode() + ((this.f185838c.hashCode() + (this.f185839d.hashCode() * 13)) * 13);
    }

    /* JADX INFO: renamed from: q */
    public Date m163539q(String str, ParsePosition parsePosition) {
        Calendar calendar = Calendar.getInstance(this.f185838c, this.f185839d);
        calendar.clear();
        if (m163540r(str, parsePosition, calendar)) {
            return calendar.getTime();
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public boolean m163540r(String str, ParsePosition parsePosition, Calendar calendar) {
        ListIterator listIterator = this.f185842h.listIterator();
        while (listIterator.hasNext()) {
            StrategyAndWidth strategyAndWidth = (StrategyAndWidth) listIterator.next();
            if (!strategyAndWidth.f185852a.mo163545b(this, calendar, str, parsePosition, strategyAndWidth.m163550a(listIterator))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public Object m163541s(String str, ParsePosition parsePosition) {
        return m163539q(str, parsePosition);
    }

    public String toString() {
        return "FastDateParser[" + this.f185837b + ", " + this.f185839d + ", " + this.f185838c.getID() + C14170v8.i.f104248e;
    }
}
