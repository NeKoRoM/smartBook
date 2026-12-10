package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", m151441f = "Errors.kt", m151442l = {154}, m151443m = "emit")
final class FlowKt__ErrorsKt$catchImpl$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181516l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181517m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FlowKt__ErrorsKt$catchImpl$2 f181518n;

    /* JADX INFO: renamed from: o */
    int f181519o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__ErrorsKt$catchImpl$2$emit$1(FlowKt__ErrorsKt$catchImpl$2 flowKt__ErrorsKt$catchImpl$2, Continuation continuation) {
        super(continuation);
        this.f181518n = flowKt__ErrorsKt$catchImpl$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181517m = obj;
        this.f181519o |= Integer.MIN_VALUE;
        return this.f181518n.emit(null, this);
    }
}
