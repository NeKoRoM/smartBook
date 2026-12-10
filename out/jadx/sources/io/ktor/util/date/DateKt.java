package io.ktor.util.date;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u001c\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lio/ktor/util/date/GMTDate;", "", "milliseconds", "a", "(Lio/ktor/util/date/GMTDate;J)Lio/ktor/util/date/GMTDate;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DateKt {
    /* JADX INFO: renamed from: a */
    public static final GMTDate m148203a(GMTDate gMTDate, long j3) {
        Intrinsics.m151744j(gMTDate, "<this>");
        return DateJvmKt.m148199b(Long.valueOf(gMTDate.getTimestamp() + j3));
    }
}
