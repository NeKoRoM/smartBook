package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.EmphasisQueries", m151441f = "EmphasisQueries.kt", m151442l = {98}, m151443m = "insert")
final class EmphasisQueries$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194831l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194832m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EmphasisQueries f194833n;

    /* JADX INFO: renamed from: o */
    int f194834o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisQueries$insert$1(EmphasisQueries emphasisQueries, Continuation continuation) {
        super(continuation);
        this.f194833n = emphasisQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194832m = obj;
        this.f194834o |= Integer.MIN_VALUE;
        return this.f194833n.m167633T(null, null, this);
    }
}
