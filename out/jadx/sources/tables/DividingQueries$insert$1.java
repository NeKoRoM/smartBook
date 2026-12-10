package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.DividingQueries", m151441f = "DividingQueries.kt", m151442l = {69}, m151443m = "insert")
final class DividingQueries$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194812l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194813m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DividingQueries f194814n;

    /* JADX INFO: renamed from: o */
    int f194815o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DividingQueries$insert$1(DividingQueries dividingQueries, Continuation continuation) {
        super(continuation);
        this.f194814n = dividingQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194813m = obj;
        this.f194815o |= Integer.MIN_VALUE;
        return this.f194814n.m167594O(0L, null, null, 0L, this);
    }
}
