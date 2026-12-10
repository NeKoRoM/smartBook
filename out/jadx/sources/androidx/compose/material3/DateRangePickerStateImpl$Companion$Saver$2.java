package androidx.compose.material3;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "", "value", "Landroidx/compose/material3/DateRangePickerStateImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)Landroidx/compose/material3/DateRangePickerStateImpl;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class DateRangePickerStateImpl$Companion$Saver$2 extends Lambda implements Function1<List, DateRangePickerStateImpl> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ SelectableDates f17736g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Locale f17737h;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DateRangePickerStateImpl invoke(List list) {
        Long l2 = (Long) list.get(0);
        Long l3 = (Long) list.get(1);
        Long l4 = (Long) list.get(2);
        Object obj = list.get(3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(4);
        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Int");
        IntRange intRange = new IntRange(iIntValue, ((Integer) obj2).intValue());
        Object obj3 = list.get(5);
        Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.Int");
        return new DateRangePickerStateImpl(l2, l3, l4, intRange, DisplayMode.m11626d(((Integer) obj3).intValue()), this.f17736g, this.f17737h, null);
    }
}
