package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$1$1", m151441f = "Emitters.kt", m151442l = {181}, m151443m = "emit")
final class FlowKt__EmittersKt$onEmpty$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181474l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FlowKt__EmittersKt$onEmpty$1$1 f181475m;

    /* JADX INFO: renamed from: n */
    int f181476n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__EmittersKt$onEmpty$1$1$emit$1(FlowKt__EmittersKt$onEmpty$1$1 flowKt__EmittersKt$onEmpty$1$1, Continuation continuation) {
        super(continuation);
        this.f181475m = flowKt__EmittersKt$onEmpty$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181474l = obj;
        this.f181476n |= Integer.MIN_VALUE;
        return this.f181475m.emit(null, this);
    }
}
