package io.ktor.http;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.date.GMTDate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/http/CookieDateParser;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "source", "name", "field", "", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "", "requirement", "Lkotlin/Function0;", NotificationCompat.CATEGORY_MESSAGE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "Lio/ktor/util/date/GMTDate;", "c", "(Ljava/lang/String;)Lio/ktor/util/date/GMTDate;", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CookieDateParser {
    /* JADX INFO: renamed from: a */
    private final void m146900a(String source, String name, Object field) {
        if (field != null) {
            return;
        }
        throw new InvalidCookieDateException(source, "Could not find " + name);
    }

    /* JADX INFO: renamed from: b */
    private final void m146901b(String source, boolean requirement, Function0 msg) {
        if (!requirement) {
            throw new InvalidCookieDateException(source, (String) msg.invoke());
        }
    }

    /* JADX INFO: renamed from: c */
    public final GMTDate m146902c(String source) {
        Intrinsics.m151744j(source, "source");
        StringLexer stringLexer = new StringLexer(source);
        CookieDateBuilder cookieDateBuilder = new CookieDateBuilder();
        stringLexer.m147177b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieDateParser$parse$1
            /* JADX INFO: renamed from: b */
            public final Boolean m146903b(char c3) {
                return Boolean.valueOf(CookieUtilsKt.m146925b(c3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m146903b(((Character) obj).charValue());
            }
        });
        while (stringLexer.m147178c()) {
            if (stringLexer.m147181f(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieDateParser$parse$2
                /* JADX INFO: renamed from: b */
                public final Boolean m146904b(char c3) {
                    return Boolean.valueOf(CookieUtilsKt.m146927d(c3));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m146904b(((Character) obj).charValue());
                }
            })) {
                int index = stringLexer.getIndex();
                stringLexer.m147177b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieDateParser$parse$token$1$1
                    /* JADX INFO: renamed from: b */
                    public final Boolean m146911b(char c3) {
                        return Boolean.valueOf(CookieUtilsKt.m146927d(c3));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m146911b(((Character) obj).charValue());
                    }
                });
                String strSubstring = stringLexer.getSource().substring(index, stringLexer.getIndex());
                Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                CookieUtilsKt.m146924a(cookieDateBuilder, strSubstring);
                stringLexer.m147177b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieDateParser$parse$3
                    /* JADX INFO: renamed from: b */
                    public final Boolean m146905b(char c3) {
                        return Boolean.valueOf(CookieUtilsKt.m146925b(c3));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m146905b(((Character) obj).charValue());
                    }
                });
            }
        }
        Integer year = cookieDateBuilder.getYear();
        IntRange intRange = new IntRange(70, 99);
        if (year == null || !intRange.m151882m(year.intValue())) {
            IntRange intRange2 = new IntRange(0, 69);
            if (year != null && intRange2.m151882m(year.intValue())) {
                Integer year2 = cookieDateBuilder.getYear();
                Intrinsics.m151741g(year2);
                cookieDateBuilder.m146899m(Integer.valueOf(year2.intValue() + 2000));
            }
        } else {
            Integer year3 = cookieDateBuilder.getYear();
            Intrinsics.m151741g(year3);
            cookieDateBuilder.m146899m(Integer.valueOf(year3.intValue() + 1900));
        }
        m146900a(source, "day-of-month", cookieDateBuilder.getDayOfMonth());
        m146900a(source, "month", cookieDateBuilder.getMonth());
        m146900a(source, "year", cookieDateBuilder.getYear());
        m146900a(source, "time", cookieDateBuilder.getHours());
        m146900a(source, "time", cookieDateBuilder.getMinutes());
        m146900a(source, "time", cookieDateBuilder.getSeconds());
        IntRange intRange3 = new IntRange(1, 31);
        Integer dayOfMonth = cookieDateBuilder.getDayOfMonth();
        m146901b(source, dayOfMonth != null && intRange3.m151882m(dayOfMonth.intValue()), new Function0<String>() { // from class: io.ktor.http.CookieDateParser$parse$4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "day-of-month not in [1,31]";
            }
        });
        Integer year4 = cookieDateBuilder.getYear();
        Intrinsics.m151741g(year4);
        m146901b(source, year4.intValue() >= 1601, new Function0<String>() { // from class: io.ktor.http.CookieDateParser$parse$5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "year >= 1601";
            }
        });
        Integer hours = cookieDateBuilder.getHours();
        Intrinsics.m151741g(hours);
        m146901b(source, hours.intValue() <= 23, new Function0<String>() { // from class: io.ktor.http.CookieDateParser$parse$6
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "hours > 23";
            }
        });
        Integer minutes = cookieDateBuilder.getMinutes();
        Intrinsics.m151741g(minutes);
        m146901b(source, minutes.intValue() <= 59, new Function0<String>() { // from class: io.ktor.http.CookieDateParser$parse$7
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "minutes > 59";
            }
        });
        Integer seconds = cookieDateBuilder.getSeconds();
        Intrinsics.m151741g(seconds);
        m146901b(source, seconds.intValue() <= 59, new Function0<String>() { // from class: io.ktor.http.CookieDateParser$parse$8
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "seconds > 59";
            }
        });
        return cookieDateBuilder.m146887a();
    }
}
