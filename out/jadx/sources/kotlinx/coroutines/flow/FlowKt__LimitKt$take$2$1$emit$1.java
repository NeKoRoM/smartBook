package kotlinx.coroutines.flow;

import com.json.C13864o6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", m151441f = "Limit.kt", m151442l = {58, C13864o6.f102389f}, m151443m = "emit")
final class FlowKt__LimitKt$take$2$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181575l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FlowKt__LimitKt$take$2$1 f181576m;

    /* JADX INFO: renamed from: n */
    int f181577n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__LimitKt$take$2$1$emit$1(FlowKt__LimitKt$take$2$1 flowKt__LimitKt$take$2$1, Continuation continuation) {
        super(continuation);
        this.f181576m = flowKt__LimitKt$take$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181575l = obj;
        this.f181577n |= Integer.MIN_VALUE;
        return this.f181576m.emit(null, this);
    }
}
