package io.ktor.utils.p391io.internal;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.internal.AwaitingSlot", m151441f = "AwaitingSlot.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA}, m151443m = "trySuspend")
final class AwaitingSlot$trySuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    int f170174l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170175m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AwaitingSlot f170176n;

    /* JADX INFO: renamed from: o */
    int f170177o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AwaitingSlot$trySuspend$1(AwaitingSlot awaitingSlot, Continuation continuation) {
        super(continuation);
        this.f170176n = awaitingSlot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170175m = obj;
        this.f170177o |= Integer.MIN_VALUE;
        return this.f170176n.m149035e(null, this);
    }
}
