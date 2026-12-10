package com.yandex.div.histogram;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class HistogramRecorder {

    /* JADX INFO: renamed from: a */
    private final HistogramBridge f135435a;

    public HistogramRecorder(HistogramBridge histogramBridge) {
        this.f135435a = histogramBridge;
    }

    /* JADX INFO: renamed from: a */
    public void m123190a(String str, int i3) {
        this.f135435a.mo123165c(str, i3, 1, DefaultOggSeeker.MATCH_BYTE_RANGE, 50);
    }

    /* JADX INFO: renamed from: b */
    public void m123191b(String str, long j3, TimeUnit timeUnit) {
        this.f135435a.mo123164b(str, timeUnit.toMillis(j3), 1L, 10000L, TimeUnit.MILLISECONDS, 50);
    }
}
