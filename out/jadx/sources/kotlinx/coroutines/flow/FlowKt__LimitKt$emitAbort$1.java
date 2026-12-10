package kotlinx.coroutines.flow;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__LimitKt", m151441f = "Limit.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "emitAbort$FlowKt__LimitKt")
final class FlowKt__LimitKt$emitAbort$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181562l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181563m;

    /* JADX INFO: renamed from: n */
    int f181564n;

    FlowKt__LimitKt$emitAbort$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181563m = obj;
        this.f181564n |= Integer.MIN_VALUE;
        return FlowKt__LimitKt.m159179e(null, null, null, this);
    }
}
