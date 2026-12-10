package com.yandex.div.core.dagger;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
/* synthetic */ class DivKitHistogramsModule$provideDivParsingHistogramReporter$2 extends FunctionReferenceImpl implements Function0<Executor> {
    DivKitHistogramsModule$provideDivParsingHistogramReporter$2(Object obj) {
        super(0, obj, Provider.class, "get", "get()Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final Executor invoke() {
        return (Executor) ((Provider) this.receiver).get();
    }
}
