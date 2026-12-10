package com.yandex.div.histogram;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/histogram/RenderConfiguration;", "", "Lcom/yandex/div/histogram/HistogramFilter;", "measureFilter", "layoutFilter", "drawFilter", "totalFilter", "<init>", "(Lcom/yandex/div/histogram/HistogramFilter;Lcom/yandex/div/histogram/HistogramFilter;Lcom/yandex/div/histogram/HistogramFilter;Lcom/yandex/div/histogram/HistogramFilter;)V", "a", "Lcom/yandex/div/histogram/HistogramFilter;", "c", "()Lcom/yandex/div/histogram/HistogramFilter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class RenderConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final HistogramFilter measureFilter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HistogramFilter layoutFilter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final HistogramFilter drawFilter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final HistogramFilter totalFilter;

    public RenderConfiguration(HistogramFilter measureFilter, HistogramFilter layoutFilter, HistogramFilter drawFilter, HistogramFilter totalFilter) {
        Intrinsics.m151744j(measureFilter, "measureFilter");
        Intrinsics.m151744j(layoutFilter, "layoutFilter");
        Intrinsics.m151744j(drawFilter, "drawFilter");
        Intrinsics.m151744j(totalFilter, "totalFilter");
        this.measureFilter = measureFilter;
        this.layoutFilter = layoutFilter;
        this.drawFilter = drawFilter;
        this.totalFilter = totalFilter;
    }

    public /* synthetic */ RenderConfiguration(HistogramFilter histogramFilter, HistogramFilter histogramFilter2, HistogramFilter histogramFilter3, HistogramFilter histogramFilter4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? HistogramFilter.INSTANCE.m123188e() : histogramFilter, (i3 & 2) != 0 ? HistogramFilter.INSTANCE.m123188e() : histogramFilter2, (i3 & 4) != 0 ? HistogramFilter.INSTANCE.m123188e() : histogramFilter3, (i3 & 8) != 0 ? HistogramFilter.INSTANCE.m123189f() : histogramFilter4);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final HistogramFilter getDrawFilter() {
        return this.drawFilter;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HistogramFilter getLayoutFilter() {
        return this.layoutFilter;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final HistogramFilter getMeasureFilter() {
        return this.measureFilter;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final HistogramFilter getTotalFilter() {
        return this.totalFilter;
    }
}
