package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.BookStatisticsQueries", m151441f = "BookStatisticsQueries.kt", m151442l = {210}, m151443m = "finishBook")
final class BookStatisticsQueries$finishBook$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194770l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194771m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsQueries f194772n;

    /* JADX INFO: renamed from: o */
    int f194773o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsQueries$finishBook$1(BookStatisticsQueries bookStatisticsQueries, Continuation continuation) {
        super(continuation);
        this.f194772n = bookStatisticsQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194771m = obj;
        this.f194773o |= Integer.MIN_VALUE;
        return this.f194772n.m167538X(null, this);
    }
}
