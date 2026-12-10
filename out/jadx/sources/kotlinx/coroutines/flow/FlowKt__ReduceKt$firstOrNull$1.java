package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m151441f = "Reduce.kt", m151442l = {179}, m151443m = "firstOrNull")
final class FlowKt__ReduceKt$firstOrNull$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181669l;

    /* JADX INFO: renamed from: m */
    Object f181670m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181671n;

    /* JADX INFO: renamed from: o */
    int f181672o;

    FlowKt__ReduceKt$firstOrNull$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181671n = obj;
        this.f181672o |= Integer.MIN_VALUE;
        return FlowKt.m159071C(null, this);
    }
}
