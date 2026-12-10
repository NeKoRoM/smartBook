package com.yandex.div.histogram;

import com.yandex.div.histogram.util.Cancelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\tJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/histogram/CpuUsageHistogramReporter;", "", "", "histogramName", "", "threadId", "Lcom/yandex/div/histogram/util/Cancelable;", "a", "(Ljava/lang/String;I)Lcom/yandex/div/histogram/util/Cancelable;", "NoOp", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface CpuUsageHistogramReporter {

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/histogram/CpuUsageHistogramReporter$NoOp;", "Lcom/yandex/div/histogram/CpuUsageHistogramReporter;", "<init>", "()V", "", "histogramName", "", "threadId", "Lcom/yandex/div/histogram/util/Cancelable;", "a", "(Ljava/lang/String;I)Lcom/yandex/div/histogram/util/Cancelable;", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class NoOp implements CpuUsageHistogramReporter {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m123134c() {
        }

        @Override // com.yandex.div.histogram.CpuUsageHistogramReporter
        /* JADX INFO: renamed from: a */
        public Cancelable mo123132a(String histogramName, int threadId) {
            Intrinsics.m151744j(histogramName, "histogramName");
            return new Cancelable() { // from class: com.yandex.div.histogram.a
                @Override // com.yandex.div.histogram.util.Cancelable
                public final void cancel() {
                    CpuUsageHistogramReporter.NoOp.m123134c();
                }
            };
        }
    }

    /* JADX INFO: renamed from: a */
    Cancelable mo123132a(String histogramName, int threadId);
}
