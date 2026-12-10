package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.BookStatisticsQueries", m151441f = "BookStatisticsQueries.kt", m151442l = {220}, m151443m = "decrementReadWords")
final class BookStatisticsQueries$decrementReadWords$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194758l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194759m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsQueries f194760n;

    /* JADX INFO: renamed from: o */
    int f194761o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsQueries$decrementReadWords$1(BookStatisticsQueries bookStatisticsQueries, Continuation continuation) {
        super(continuation);
        this.f194760n = bookStatisticsQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194759m = obj;
        this.f194761o |= Integer.MIN_VALUE;
        return this.f194760n.m167535P(null, this);
    }
}
