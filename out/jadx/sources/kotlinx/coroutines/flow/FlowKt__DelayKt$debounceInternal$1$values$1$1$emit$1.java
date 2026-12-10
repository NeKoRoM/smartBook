package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", m151441f = "Delay.kt", m151442l = {204}, m151443m = "emit")
final class FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181414l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FlowKt__DelayKt$debounceInternal$1$values$1.C251561 f181415m;

    /* JADX INFO: renamed from: n */
    int f181416n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1(FlowKt__DelayKt$debounceInternal$1$values$1.C251561 c251561, Continuation continuation) {
        super(continuation);
        this.f181415m = c251561;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181414l = obj;
        this.f181416n |= Integer.MIN_VALUE;
        return this.f181415m.emit(null, this);
    }
}
