package com.yandex.div.evaluable.types;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.util.Calendar;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR#\u0010 \u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u0018\u0010\u001fR\u001a\u0010$\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0012R\u0014\u0010&\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0015¨\u0006)"}, m150671d2 = {"Lcom/yandex/div/evaluable/types/DateTime;", "", "", "timestampMillis", "Ljava/util/TimeZone;", "timezone", "<init>", "(JLjava/util/TimeZone;)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/evaluable/types/DateTime;)I", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", "c", "Ljava/util/TimeZone;", "e", "()Ljava/util/TimeZone;", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "Lkotlin/Lazy;", "()Ljava/util/Calendar;", "calendar", "f", "I", "getTimezoneMinutes$div_evaluable", "timezoneMinutes", "g", "timestampUtc", "h", "Companion", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DateTime implements Comparable<DateTime> {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    private static final SimpleTimeZone f135382i = new SimpleTimeZone(0, "UTC");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long timestampMillis;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TimeZone timezone;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy calendar;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int timezoneMinutes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long timestampUtc;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/evaluable/types/DateTime$Companion;", "", "<init>", "()V", "Ljava/util/Calendar;", "c", "", "a", "(Ljava/util/Calendar;)Ljava/lang/String;", "DEFAULT_FORMAT_PATTERN", "Ljava/lang/String;", "Ljava/util/SimpleTimeZone;", "utcTimezone", "Ljava/util/SimpleTimeZone;", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m123121a(Calendar c3) {
            Intrinsics.m151744j(c3, "c");
            return String.valueOf(c3.get(1)) + '-' + StringsKt.m158058x0(String.valueOf(c3.get(2) + 1), 2, '0') + '-' + StringsKt.m158058x0(String.valueOf(c3.get(5)), 2, '0') + ' ' + StringsKt.m158058x0(String.valueOf(c3.get(11)), 2, '0') + ':' + StringsKt.m158058x0(String.valueOf(c3.get(12)), 2, '0') + ':' + StringsKt.m158058x0(String.valueOf(c3.get(13)), 2, '0');
        }
    }

    public DateTime(long j3, TimeZone timezone) {
        Intrinsics.m151744j(timezone, "timezone");
        this.timestampMillis = j3;
        this.timezone = timezone;
        this.calendar = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<Calendar>() { // from class: com.yandex.div.evaluable.types.DateTime$calendar$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Calendar invoke() {
                Calendar calendar = Calendar.getInstance(DateTime.f135382i);
                calendar.setTimeInMillis(this.f135388g.getTimestampMillis());
                return calendar;
            }
        });
        int rawOffset = timezone.getRawOffset() / 60;
        this.timezoneMinutes = rawOffset;
        this.timestampUtc = j3 - ((long) (rawOffset * MBridgeCommon.DEFAULT_LOAD_TIMEOUT));
    }

    /* JADX INFO: renamed from: c */
    private final Calendar m123117c() {
        return (Calendar) this.calendar.getValue();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(DateTime other) {
        Intrinsics.m151744j(other, "other");
        return Intrinsics.m151747m(this.timestampUtc, other.timestampUtc);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTimestampMillis() {
        return this.timestampMillis;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TimeZone getTimezone() {
        return this.timezone;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DateTime) && this.timestampUtc == ((DateTime) other).timestampUtc;
    }

    public int hashCode() {
        return AbstractC3742q.m42684a(this.timestampUtc);
    }

    public String toString() {
        Companion companion = INSTANCE;
        Calendar calendar = m123117c();
        Intrinsics.m151743i(calendar, "calendar");
        return companion.m123121a(calendar);
    }
}
