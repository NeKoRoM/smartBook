package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m151441f = "Channels.kt", m151442l = {32, 33}, m151443m = "emitAllImpl$FlowKt__ChannelsKt")
final class FlowKt__ChannelsKt$emitAllImpl$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181361l;

    /* JADX INFO: renamed from: m */
    Object f181362m;

    /* JADX INFO: renamed from: n */
    Object f181363n;

    /* JADX INFO: renamed from: o */
    boolean f181364o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f181365p;

    /* JADX INFO: renamed from: q */
    int f181366q;

    FlowKt__ChannelsKt$emitAllImpl$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181365p = obj;
        this.f181366q |= Integer.MIN_VALUE;
        return FlowKt__ChannelsKt.m159134d(null, null, false, this);
    }
}
