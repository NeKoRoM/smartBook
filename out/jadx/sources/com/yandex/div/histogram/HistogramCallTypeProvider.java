package com.yandex.div.histogram;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/histogram/HistogramCallTypeProvider;", "Lcom/yandex/div/histogram/HistogramCallTypeChecker;", "Lkotlin/Function0;", "Lcom/yandex/div/histogram/HistogramColdTypeChecker;", "histogramColdTypeChecker", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "histogramName", "c", "(Ljava/lang/String;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class HistogramCallTypeProvider extends HistogramCallTypeChecker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 histogramColdTypeChecker;

    public HistogramCallTypeProvider(Function0 histogramColdTypeChecker) {
        Intrinsics.m151744j(histogramColdTypeChecker, "histogramColdTypeChecker");
        this.histogramColdTypeChecker = histogramColdTypeChecker;
    }

    /* JADX INFO: renamed from: c */
    public final String m123169c(String histogramName) {
        Intrinsics.m151744j(histogramName, "histogramName");
        if (!((HistogramColdTypeChecker) this.histogramColdTypeChecker.invoke()).m123167a(histogramName)) {
            return m123167a(histogramName) ? "Cool" : "Warm";
        }
        m123167a(histogramName);
        return "Cold";
    }
}
