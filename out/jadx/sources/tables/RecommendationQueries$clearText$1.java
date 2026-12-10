package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.RecommendationQueries", m151441f = "RecommendationQueries.kt", m151442l = {113}, m151443m = "clearText")
final class RecommendationQueries$clearText$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f195038l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f195039m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RecommendationQueries f195040n;

    /* JADX INFO: renamed from: o */
    int f195041o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendationQueries$clearText$1(RecommendationQueries recommendationQueries, Continuation continuation) {
        super(continuation);
        this.f195040n = recommendationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f195039m = obj;
        this.f195041o |= Integer.MIN_VALUE;
        return this.f195040n.m167966J(this);
    }
}
