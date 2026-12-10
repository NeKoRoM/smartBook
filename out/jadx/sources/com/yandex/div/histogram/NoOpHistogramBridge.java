package com.yandex.div.histogram;

import com.applovin.sdk.AppLovinMediationProvider;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/histogram/NoOpHistogramBridge;", "Lcom/yandex/div/histogram/HistogramBridge;", "<init>", "()V", "", "name", "", "sample", "min", AppLovinMediationProvider.MAX, "bucketCount", "", "c", "(Ljava/lang/String;IIII)V", "", IronSourceConstants.EVENTS_DURATION, "Ljava/util/concurrent/TimeUnit;", "unit", "a", "(Ljava/lang/String;JJJLjava/util/concurrent/TimeUnit;J)V", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class NoOpHistogramBridge implements HistogramBridge {
    @Override // com.yandex.div.histogram.HistogramBridge
    /* JADX INFO: renamed from: a */
    public void mo123163a(String name, long duration, long min, long max, TimeUnit unit, long bucketCount) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(unit, "unit");
    }

    @Override // com.yandex.div.histogram.HistogramBridge
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo123164b(String str, long j3, long j4, long j5, TimeUnit timeUnit, int i3) {
        AbstractC19023c.m123196a(this, str, j3, j4, j5, timeUnit, i3);
    }

    @Override // com.yandex.div.histogram.HistogramBridge
    /* JADX INFO: renamed from: c */
    public void mo123165c(String name, int sample, int min, int max, int bucketCount) {
        Intrinsics.m151744j(name, "name");
    }
}
