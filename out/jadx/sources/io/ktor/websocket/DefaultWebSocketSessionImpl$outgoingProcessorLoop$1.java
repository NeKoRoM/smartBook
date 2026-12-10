package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.DefaultWebSocketSessionImpl", m151441f = "DefaultWebSocketSession.kt", m151442l = {244, 248, 258}, m151443m = "outgoingProcessorLoop")
final class DefaultWebSocketSessionImpl$outgoingProcessorLoop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170396l;

    /* JADX INFO: renamed from: m */
    Object f170397m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f170398n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ DefaultWebSocketSessionImpl f170399o;

    /* JADX INFO: renamed from: p */
    int f170400p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultWebSocketSessionImpl$outgoingProcessorLoop$1(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, Continuation continuation) {
        super(continuation);
        this.f170399o = defaultWebSocketSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170398n = obj;
        this.f170400p |= Integer.MIN_VALUE;
        return this.f170399o.m149216o(this);
    }
}
