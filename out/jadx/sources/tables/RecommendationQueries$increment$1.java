package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.RecommendationQueries", m151441f = "RecommendationQueries.kt", m151442l = {94}, m151443m = "increment")
final class RecommendationQueries$increment$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f195046l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f195047m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RecommendationQueries f195048n;

    /* JADX INFO: renamed from: o */
    int f195049o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendationQueries$increment$1(RecommendationQueries recommendationQueries, Continuation continuation) {
        super(continuation);
        this.f195048n = recommendationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f195047m = obj;
        this.f195049o |= Integer.MIN_VALUE;
        return this.f195048n.m167969Q(null, null, this);
    }
}
