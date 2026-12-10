package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$unsafeTransform$1$1", m151441f = "Emitters.kt", m151442l = {49}, m151443m = "emit")
public final class FlowKt__EmittersKt$unsafeTransform$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181501l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FlowKt__EmittersKt$unsafeTransform$1$1 f181502m;

    /* JADX INFO: renamed from: n */
    int f181503n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__EmittersKt$unsafeTransform$1$1$emit$1(FlowKt__EmittersKt$unsafeTransform$1$1 flowKt__EmittersKt$unsafeTransform$1$1, Continuation continuation) {
        super(continuation);
        this.f181502m = flowKt__EmittersKt$unsafeTransform$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181501l = obj;
        this.f181503n |= Integer.MIN_VALUE;
        return this.f181502m.emit(null, this);
    }
}
