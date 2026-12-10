package com.yandex.div.histogram.reporter;

import com.yandex.div.histogram.HistogramRecorder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
final class HistogramReporterDelegateImpl$reportSize$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ HistogramReporterDelegateImpl f135456g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String f135457h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ int f135458i;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168508invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168508invoke() {
        ((HistogramRecorder) this.f135456g.histogramRecorder.get()).m123190a(this.f135457h + ".Size", RangesKt.m151903d(this.f135458i, 1));
    }
}
