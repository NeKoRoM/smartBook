package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.BookStatisticsQueries", m151441f = "BookStatisticsQueries.kt", m151442l = {292}, m151443m = "delete")
final class BookStatisticsQueries$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194762l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194763m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsQueries f194764n;

    /* JADX INFO: renamed from: o */
    int f194765o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsQueries$delete$1(BookStatisticsQueries bookStatisticsQueries, Continuation continuation) {
        super(continuation);
        this.f194764n = bookStatisticsQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194763m = obj;
        this.f194765o |= Integer.MIN_VALUE;
        return this.f194764n.m167536S(0L, this);
    }
}
