package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.BookStatisticsQueries", m151441f = "BookStatisticsQueries.kt", m151442l = {254}, m151443m = "insert")
final class BookStatisticsQueries$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194774l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194775m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsQueries f194776n;

    /* JADX INFO: renamed from: o */
    int f194777o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsQueries$insert$1(BookStatisticsQueries bookStatisticsQueries, Continuation continuation) {
        super(continuation);
        this.f194776n = bookStatisticsQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194775m = obj;
        this.f194777o |= Integer.MIN_VALUE;
        return this.f194776n.m167550w0(null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, this);
    }
}
