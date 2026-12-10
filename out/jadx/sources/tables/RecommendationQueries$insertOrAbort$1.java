package tables;

import com.google.android.gms.drive.MetadataChangeSet;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.RecommendationQueries", m151441f = "RecommendationQueries.kt", m151442l = {MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES}, m151443m = "insertOrAbort")
final class RecommendationQueries$insertOrAbort$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f195050l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f195051m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RecommendationQueries f195052n;

    /* JADX INFO: renamed from: o */
    int f195053o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendationQueries$insertOrAbort$1(RecommendationQueries recommendationQueries, Continuation continuation) {
        super(continuation);
        this.f195052n = recommendationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f195051m = obj;
        this.f195053o |= Integer.MIN_VALUE;
        return this.f195052n.m167970T(null, null, this);
    }
}
