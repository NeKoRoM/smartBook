package io.ktor.network.selector;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.selector.ActorSelectorManager", m151441f = "ActorSelectorManager.kt", m151442l = {162}, m151443m = "receiveOrNullSuspend")
final class ActorSelectorManager$receiveOrNullSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168395l;

    /* JADX INFO: renamed from: m */
    Object f168396m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f168397n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ActorSelectorManager f168398o;

    /* JADX INFO: renamed from: p */
    int f168399p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActorSelectorManager$receiveOrNullSuspend$1(ActorSelectorManager actorSelectorManager, Continuation continuation) {
        super(continuation);
        this.f168398o = actorSelectorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168397n = obj;
        this.f168399p |= Integer.MIN_VALUE;
        return this.f168398o.m147522W(null, this);
    }
}
