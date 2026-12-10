package androidx.compose.material3;

import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes9.dex */
@Stable
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00028fX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00028fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001c\u0010\u0011\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00128&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/material3/DateRangePickerState;", "", "", "startDateMillis", "endDateMillis", "", "i", "(Ljava/lang/Long;Ljava/lang/Long;)V", CampaignEx.JSON_KEY_AD_K, "()Ljava/lang/Long;", "selectedStartDateMillis", "h", "selectedEndDateMillis", "f", "()J", "a", "(J)V", "displayedMonthMillis", "Landroidx/compose/material3/DisplayMode;", "e", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "displayMode", "Lkotlin/ranges/IntRange;", "c", "()Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/SelectableDates;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/material3/SelectableDates;", "selectableDates", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface DateRangePickerState {
    /* JADX INFO: renamed from: a */
    void m11596a(long j3);

    /* JADX INFO: renamed from: b */
    SelectableDates m11597b();

    /* JADX INFO: renamed from: c */
    IntRange m11598c();

    /* JADX INFO: renamed from: d */
    void mo11599d(int i3);

    /* JADX INFO: renamed from: e */
    int mo11600e();

    /* JADX INFO: renamed from: f */
    long m11601f();

    /* JADX INFO: renamed from: h */
    Long mo11602h();

    /* JADX INFO: renamed from: i */
    void mo11603i(Long startDateMillis, Long endDateMillis);

    /* JADX INFO: renamed from: k */
    Long mo11604k();
}
