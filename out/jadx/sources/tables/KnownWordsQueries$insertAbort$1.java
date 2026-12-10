package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.KnownWordsQueries", m151441f = "KnownWordsQueries.kt", m151442l = {86}, m151443m = "insertAbort")
final class KnownWordsQueries$insertAbort$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194859l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194860m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ KnownWordsQueries f194861n;

    /* JADX INFO: renamed from: o */
    int f194862o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsQueries$insertAbort$1(KnownWordsQueries knownWordsQueries, Continuation continuation) {
        super(continuation);
        this.f194861n = knownWordsQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194860m = obj;
        this.f194862o |= Integer.MIN_VALUE;
        return this.f194861n.m167672S(null, null, this);
    }
}
