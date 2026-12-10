package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.Month;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0012\u0010\n\"\u0004\b\u0013\u0010\fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u0015\u0010\fR$\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\b\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\f¨\u0006!"}, m150671d2 = {"Lio/ktor/http/CookieDateBuilder;", "", "<init>", "()V", "Lio/ktor/util/date/GMTDate;", "a", "()Lio/ktor/util/date/GMTDate;", "", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "l", "(Ljava/lang/Integer;)V", "seconds", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "j", "minutes", "c", "i", "hours", "h", "dayOfMonth", "Lio/ktor/util/date/Month;", "e", "Lio/ktor/util/date/Month;", "()Lio/ktor/util/date/Month;", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/util/date/Month;)V", "month", "g", "m", "year", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CookieDateBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Integer seconds;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Integer minutes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Integer hours;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Integer dayOfMonth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Month month;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Integer year;

    /* JADX INFO: renamed from: a */
    public final GMTDate m146887a() {
        Integer num = this.seconds;
        Intrinsics.m151741g(num);
        int iIntValue = num.intValue();
        Integer num2 = this.minutes;
        Intrinsics.m151741g(num2);
        int iIntValue2 = num2.intValue();
        Integer num3 = this.hours;
        Intrinsics.m151741g(num3);
        int iIntValue3 = num3.intValue();
        Integer num4 = this.dayOfMonth;
        Intrinsics.m151741g(num4);
        int iIntValue4 = num4.intValue();
        Month month = this.month;
        Intrinsics.m151741g(month);
        Integer num5 = this.year;
        Intrinsics.m151741g(num5);
        return DateJvmKt.m148198a(iIntValue, iIntValue2, iIntValue3, iIntValue4, month, num5.intValue());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getDayOfMonth() {
        return this.dayOfMonth;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getMinutes() {
        return this.minutes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Month getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getSeconds() {
        return this.seconds;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: h */
    public final void m146894h(Integer num) {
        this.dayOfMonth = num;
    }

    /* JADX INFO: renamed from: i */
    public final void m146895i(Integer num) {
        this.hours = num;
    }

    /* JADX INFO: renamed from: j */
    public final void m146896j(Integer num) {
        this.minutes = num;
    }

    /* JADX INFO: renamed from: k */
    public final void m146897k(Month month) {
        this.month = month;
    }

    /* JADX INFO: renamed from: l */
    public final void m146898l(Integer num) {
        this.seconds = num;
    }

    /* JADX INFO: renamed from: m */
    public final void m146899m(Integer num) {
        this.year = num;
    }
}
