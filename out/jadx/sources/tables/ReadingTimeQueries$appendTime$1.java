package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeQueries", m151441f = "ReadingTimeQueries.kt", m151442l = {243}, m151443m = "appendTime")
final class ReadingTimeQueries$appendTime$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194949l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194950m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeQueries f194951n;

    /* JADX INFO: renamed from: o */
    int f194952o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeQueries$appendTime$1(ReadingTimeQueries readingTimeQueries, Continuation continuation) {
        super(continuation);
        this.f194951n = readingTimeQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194950m = obj;
        this.f194952o |= Integer.MIN_VALUE;
        return this.f194951n.m167802C(0L, 0L, null, null, null, this);
    }
}
