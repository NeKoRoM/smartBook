package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", m151441f = "Emitters.kt", m151442l = {212}, m151443m = "invokeSafely$FlowKt__EmittersKt")
final class FlowKt__EmittersKt$invokeSafely$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181454l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181455m;

    /* JADX INFO: renamed from: n */
    int f181456n;

    FlowKt__EmittersKt$invokeSafely$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181455m = obj;
        this.f181456n |= Integer.MIN_VALUE;
        return FlowKt__EmittersKt.m159166c(null, null, null, this);
    }
}
