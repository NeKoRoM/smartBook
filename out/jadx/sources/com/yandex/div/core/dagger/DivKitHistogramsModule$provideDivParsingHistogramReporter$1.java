package com.yandex.div.core.dagger;

import com.yandex.div.histogram.reporter.HistogramReporter;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
/* synthetic */ class DivKitHistogramsModule$provideDivParsingHistogramReporter$1 extends FunctionReferenceImpl implements Function0<HistogramReporter> {
    DivKitHistogramsModule$provideDivParsingHistogramReporter$1(Object obj) {
        super(0, obj, Provider.class, "get", "get()Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final HistogramReporter invoke() {
        return (HistogramReporter) ((Provider) this.receiver).get();
    }
}
