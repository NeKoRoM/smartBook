package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$2$1", m151441f = "Transform.kt", m151442l = {159}, m151443m = "emit")
final class FlowKt__TransformKt$chunked$2$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181742l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181743m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FlowKt__TransformKt$chunked$2$1 f181744n;

    /* JADX INFO: renamed from: o */
    int f181745o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__TransformKt$chunked$2$1$emit$1(FlowKt__TransformKt$chunked$2$1 flowKt__TransformKt$chunked$2$1, Continuation continuation) {
        super(continuation);
        this.f181744n = flowKt__TransformKt$chunked$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181743m = obj;
        this.f181745o |= Integer.MIN_VALUE;
        return this.f181744n.emit(null, this);
    }
}
