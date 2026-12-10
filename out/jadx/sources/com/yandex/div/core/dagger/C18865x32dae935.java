package com.yandex.div.core.dagger;

import com.yandex.div.histogram.HistogramColdTypeChecker;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: renamed from: com.yandex.div.core.dagger.DivHistogramsModuleKt$createHistogramReporterDelegate$histogramCallTypeProvider$1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
/* synthetic */ class C18865x32dae935 extends FunctionReferenceImpl implements Function0<HistogramColdTypeChecker> {
    C18865x32dae935(Object obj) {
        super(0, obj, Provider.class, "get", "get()Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final HistogramColdTypeChecker invoke() {
        return (HistogramColdTypeChecker) ((Provider) this.receiver).get();
    }
}
