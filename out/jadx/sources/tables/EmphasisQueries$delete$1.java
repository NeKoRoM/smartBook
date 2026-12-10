package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.EmphasisQueries", m151441f = "EmphasisQueries.kt", m151442l = {78}, m151443m = "delete")
final class EmphasisQueries$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194827l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194828m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EmphasisQueries f194829n;

    /* JADX INFO: renamed from: o */
    int f194830o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisQueries$delete$1(EmphasisQueries emphasisQueries, Continuation continuation) {
        super(continuation);
        this.f194829n = emphasisQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194828m = obj;
        this.f194830o |= Integer.MIN_VALUE;
        return this.f194829n.m167628I(null, this);
    }
}
