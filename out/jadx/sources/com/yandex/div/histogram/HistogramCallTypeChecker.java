package com.yandex.div.histogram;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR'\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/histogram/HistogramCallTypeChecker;", "", "<init>", "()V", "", "histogramName", "", "a", "(Ljava/lang/String;)Z", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/concurrent/ConcurrentHashMap;", "reportedHistograms", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class HistogramCallTypeChecker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lazy reportedHistograms = LazyKt.m150666b(new Function0<ConcurrentHashMap<String, Unit>>() { // from class: com.yandex.div.histogram.HistogramCallTypeChecker$reportedHistograms$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ConcurrentHashMap invoke() {
            return new ConcurrentHashMap();
        }
    });

    /* JADX INFO: renamed from: b */
    private final ConcurrentHashMap m123166b() {
        return (ConcurrentHashMap) this.reportedHistograms.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m123167a(String histogramName) {
        Intrinsics.m151744j(histogramName, "histogramName");
        return !m123166b().containsKey(histogramName) && m123166b().putIfAbsent(histogramName, Unit.f175455a) == null;
    }
}
