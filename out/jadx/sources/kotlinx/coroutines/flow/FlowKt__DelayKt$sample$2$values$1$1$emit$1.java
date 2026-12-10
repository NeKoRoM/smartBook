package kotlinx.coroutines.flow;

import com.mbridge.msdk.newreward.player.view.floatview.FloatWebTemplateView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$1", m151441f = "Delay.kt", m151442l = {FloatWebTemplateView.FLOAT_MINI_CARD}, m151443m = "emit")
final class FlowKt__DelayKt$sample$2$values$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181438l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FlowKt__DelayKt$sample$2$values$1.C251571 f181439m;

    /* JADX INFO: renamed from: n */
    int f181440n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$sample$2$values$1$1$emit$1(FlowKt__DelayKt$sample$2$values$1.C251571 c251571, Continuation continuation) {
        super(continuation);
        this.f181439m = c251571;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181438l = obj;
        this.f181440n |= Integer.MIN_VALUE;
        return this.f181439m.emit(null, this);
    }
}
