package kotlinx.coroutines.flow;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m151441f = "Reduce.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "single")
final class FlowKt__ReduceKt$single$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181703l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181704m;

    /* JADX INFO: renamed from: n */
    int f181705n;

    FlowKt__ReduceKt$single$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181704m = obj;
        this.f181705n |= Integer.MIN_VALUE;
        return FlowKt.m159092X(null, this);
    }
}
