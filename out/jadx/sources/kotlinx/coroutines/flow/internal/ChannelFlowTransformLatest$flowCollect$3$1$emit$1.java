package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", m151441f = "Merge.kt", m151442l = {26}, m151443m = "emit")
final class ChannelFlowTransformLatest$flowCollect$3$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f182107l;

    /* JADX INFO: renamed from: m */
    Object f182108m;

    /* JADX INFO: renamed from: n */
    Object f182109n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f182110o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ChannelFlowTransformLatest$flowCollect$3.C252151 f182111p;

    /* JADX INFO: renamed from: q */
    int f182112q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelFlowTransformLatest$flowCollect$3$1$emit$1(ChannelFlowTransformLatest$flowCollect$3.C252151 c252151, Continuation continuation) {
        super(continuation);
        this.f182111p = c252151;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182110o = obj;
        this.f182112q |= Integer.MIN_VALUE;
        return this.f182111p.emit(null, this);
    }
}
