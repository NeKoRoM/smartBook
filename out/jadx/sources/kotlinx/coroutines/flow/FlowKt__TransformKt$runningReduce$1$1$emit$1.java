package kotlinx.coroutines.flow;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1", m151441f = "Transform.kt", m151442l = {127, TsExtractor.TS_STREAM_TYPE_AC3}, m151443m = "emit")
final class FlowKt__TransformKt$runningReduce$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181843l;

    /* JADX INFO: renamed from: m */
    Object f181844m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181845n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FlowKt__TransformKt$runningReduce$1$1 f181846o;

    /* JADX INFO: renamed from: p */
    int f181847p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__TransformKt$runningReduce$1$1$emit$1(FlowKt__TransformKt$runningReduce$1$1 flowKt__TransformKt$runningReduce$1$1, Continuation continuation) {
        super(continuation);
        this.f181846o = flowKt__TransformKt$runningReduce$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181845n = obj;
        this.f181847p |= Integer.MIN_VALUE;
        return this.f181846o.emit(null, this);
    }
}
