package kotlinx.coroutines.flow;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", m151441f = "Limit.kt", m151442l = {33, DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER, 36}, m151443m = "emit")
final class FlowKt__LimitKt$dropWhile$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181557l;

    /* JADX INFO: renamed from: m */
    Object f181558m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181559n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FlowKt__LimitKt$dropWhile$1$1 f181560o;

    /* JADX INFO: renamed from: p */
    int f181561p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__LimitKt$dropWhile$1$1$emit$1(FlowKt__LimitKt$dropWhile$1$1 flowKt__LimitKt$dropWhile$1$1, Continuation continuation) {
        super(continuation);
        this.f181560o = flowKt__LimitKt$dropWhile$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181559n = obj;
        this.f181561p |= Integer.MIN_VALUE;
        return this.f181560o.emit(null, this);
    }
}
