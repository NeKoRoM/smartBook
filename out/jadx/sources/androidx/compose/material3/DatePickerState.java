package androidx.compose.material3;

import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes12.dex */
@Stable
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028f@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0012\u001a\u00020\r8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/material3/DatePickerState;", "", "", "j", "()Ljava/lang/Long;", "g", "(Ljava/lang/Long;)V", "selectedDateMillis", "f", "()J", "a", "(J)V", "displayedMonthMillis", "Landroidx/compose/material3/DisplayMode;", "e", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "displayMode", "Lkotlin/ranges/IntRange;", "c", "()Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/SelectableDates;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/material3/SelectableDates;", "selectableDates", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface DatePickerState {
    /* JADX INFO: renamed from: a */
    void m11526a(long j3);

    /* JADX INFO: renamed from: b */
    SelectableDates m11527b();

    /* JADX INFO: renamed from: c */
    IntRange m11528c();

    /* JADX INFO: renamed from: d */
    void mo11529d(int i3);

    /* JADX INFO: renamed from: e */
    int mo11530e();

    /* JADX INFO: renamed from: f */
    long m11531f();

    /* JADX INFO: renamed from: g */
    void mo11532g(Long l2);

    /* JADX INFO: renamed from: j */
    Long mo11533j();
}
