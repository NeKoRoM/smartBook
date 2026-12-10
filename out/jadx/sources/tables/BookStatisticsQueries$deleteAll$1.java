package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.BookStatisticsQueries", m151441f = "BookStatisticsQueries.kt", m151442l = {227}, m151443m = "deleteAll")
final class BookStatisticsQueries$deleteAll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194766l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194767m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsQueries f194768n;

    /* JADX INFO: renamed from: o */
    int f194769o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsQueries$deleteAll$1(BookStatisticsQueries bookStatisticsQueries, Continuation continuation) {
        super(continuation);
        this.f194768n = bookStatisticsQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194767m = obj;
        this.f194769o |= Integer.MIN_VALUE;
        return this.f194768n.m167537V(this);
    }
}
