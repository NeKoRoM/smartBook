package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.DividingQueries", m151441f = "DividingQueries.kt", m151442l = {88}, m151443m = "delete")
final class DividingQueries$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194800l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194801m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DividingQueries f194802n;

    /* JADX INFO: renamed from: o */
    int f194803o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DividingQueries$delete$1(DividingQueries dividingQueries, Continuation continuation) {
        super(continuation);
        this.f194802n = dividingQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194801m = obj;
        this.f194803o |= Integer.MIN_VALUE;
        return this.f194802n.m167589C(0L, 0L, this);
    }
}
