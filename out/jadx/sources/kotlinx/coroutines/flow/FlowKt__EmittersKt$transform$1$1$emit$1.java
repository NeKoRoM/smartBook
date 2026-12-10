package kotlinx.coroutines.flow;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1", m151441f = "Emitters.kt", m151442l = {C24020c9.f164484K}, m151443m = "emit")
public final class FlowKt__EmittersKt$transform$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181491l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FlowKt__EmittersKt$transform$1.C251611 f181492m;

    /* JADX INFO: renamed from: n */
    int f181493n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__EmittersKt$transform$1$1$emit$1(FlowKt__EmittersKt$transform$1.C251611 c251611, Continuation continuation) {
        super(continuation);
        this.f181492m = c251611;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181491l = obj;
        this.f181493n |= Integer.MIN_VALUE;
        return this.f181492m.emit(null, this);
    }
}
