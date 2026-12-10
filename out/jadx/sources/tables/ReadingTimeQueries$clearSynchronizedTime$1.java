package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeQueries", m151441f = "ReadingTimeQueries.kt", m151442l = {271}, m151443m = "clearSynchronizedTime")
final class ReadingTimeQueries$clearSynchronizedTime$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194953l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194954m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeQueries f194955n;

    /* JADX INFO: renamed from: o */
    int f194956o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeQueries$clearSynchronizedTime$1(ReadingTimeQueries readingTimeQueries, Continuation continuation) {
        super(continuation);
        this.f194955n = readingTimeQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194954m = obj;
        this.f194956o |= Integer.MIN_VALUE;
        return this.f194955n.m167803F(this);
    }
}
