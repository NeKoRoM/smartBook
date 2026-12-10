package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m151441f = "Reduce.kt", m151442l = {179}, m151443m = "firstOrNull")
final class FlowKt__ReduceKt$firstOrNull$3<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181673l;

    /* JADX INFO: renamed from: m */
    Object f181674m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181675n;

    /* JADX INFO: renamed from: o */
    int f181676o;

    FlowKt__ReduceKt$firstOrNull$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181675n = obj;
        this.f181676o |= Integer.MIN_VALUE;
        return FlowKt.m159072D(null, null, this);
    }
}
