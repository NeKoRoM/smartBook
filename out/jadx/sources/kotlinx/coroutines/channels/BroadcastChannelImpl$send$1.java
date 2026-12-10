package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.BroadcastChannelImpl", m151441f = "BroadcastChannel.kt", m151442l = {227}, m151443m = "send")
final class BroadcastChannelImpl$send$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f180850l;

    /* JADX INFO: renamed from: m */
    Object f180851m;

    /* JADX INFO: renamed from: n */
    Object f180852n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f180853o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ BroadcastChannelImpl f180854p;

    /* JADX INFO: renamed from: q */
    int f180855q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BroadcastChannelImpl$send$1(BroadcastChannelImpl broadcastChannelImpl, Continuation continuation) {
        super(continuation);
        this.f180854p = broadcastChannelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180853o = obj;
        this.f180855q |= Integer.MIN_VALUE;
        return this.f180854p.mo147631H(null, this);
    }
}
