package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.BufferedChannel", m151441f = "BufferedChannel.kt", m151442l = {3117}, m151443m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
final class BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f180895l;

    /* JADX INFO: renamed from: m */
    Object f180896m;

    /* JADX INFO: renamed from: n */
    int f180897n;

    /* JADX INFO: renamed from: o */
    long f180898o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f180899p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ BufferedChannel f180900q;

    /* JADX INFO: renamed from: r */
    int f180901r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(BufferedChannel bufferedChannel, Continuation continuation) {
        super(continuation);
        this.f180900q = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180899p = obj;
        this.f180901r |= Integer.MIN_VALUE;
        Object objM158772i1 = this.f180900q.m158772i1(null, 0, 0L, this);
        return objM158772i1 == IntrinsicsKt.m151432f() ? objM158772i1 : ChannelResult.m158893b(objM158772i1);
    }
}
