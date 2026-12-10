package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.DividingQueries", m151441f = "DividingQueries.kt", m151442l = {78}, m151443m = "deleteById")
final class DividingQueries$deleteById$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194808l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194809m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DividingQueries f194810n;

    /* JADX INFO: renamed from: o */
    int f194811o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DividingQueries$deleteById$1(DividingQueries dividingQueries, Continuation continuation) {
        super(continuation);
        this.f194810n = dividingQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194809m = obj;
        this.f194811o |= Integer.MIN_VALUE;
        return this.f194810n.m167591H(0L, this);
    }
}
