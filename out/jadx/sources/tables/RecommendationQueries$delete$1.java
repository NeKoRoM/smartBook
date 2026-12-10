package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.RecommendationQueries", m151441f = "RecommendationQueries.kt", m151442l = {105}, m151443m = "delete")
final class RecommendationQueries$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f195042l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f195043m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RecommendationQueries f195044n;

    /* JADX INFO: renamed from: o */
    int f195045o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendationQueries$delete$1(RecommendationQueries recommendationQueries, Continuation continuation) {
        super(continuation);
        this.f195044n = recommendationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f195043m = obj;
        this.f195045o |= Integer.MIN_VALUE;
        return this.f195044n.m167968N(null, null, this);
    }
}
