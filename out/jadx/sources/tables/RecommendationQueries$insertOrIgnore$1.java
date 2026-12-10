package tables;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.RecommendationQueries", m151441f = "RecommendationQueries.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_E_AC3}, m151443m = "insertOrIgnore")
final class RecommendationQueries$insertOrIgnore$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f195054l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f195055m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RecommendationQueries f195056n;

    /* JADX INFO: renamed from: o */
    int f195057o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendationQueries$insertOrIgnore$1(RecommendationQueries recommendationQueries, Continuation continuation) {
        super(continuation);
        this.f195056n = recommendationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f195055m = obj;
        this.f195057o |= Integer.MIN_VALUE;
        return this.f195056n.m167971W(null, null, this);
    }
}
