package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.EmphasisQueries", m151441f = "EmphasisQueries.kt", m151442l = {88}, m151443m = "update")
final class EmphasisQueries$update$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194835l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194836m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EmphasisQueries f194837n;

    /* JADX INFO: renamed from: o */
    int f194838o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisQueries$update$1(EmphasisQueries emphasisQueries, Continuation continuation) {
        super(continuation);
        this.f194837n = emphasisQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194836m = obj;
        this.f194838o |= Integer.MIN_VALUE;
        return this.f194837n.m167634W(null, null, this);
    }
}
