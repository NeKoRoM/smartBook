package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.DefaultWebSocketSessionImpl", m151441f = "DefaultWebSocketSession.kt", m151442l = {319}, m151443m = "checkMaxFrameSize")
final class DefaultWebSocketSessionImpl$checkMaxFrameSize$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    int f170392l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170393m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DefaultWebSocketSessionImpl f170394n;

    /* JADX INFO: renamed from: o */
    int f170395o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultWebSocketSessionImpl$checkMaxFrameSize$1(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, Continuation continuation) {
        super(continuation);
        this.f170394n = defaultWebSocketSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170393m = obj;
        this.f170395o |= Integer.MIN_VALUE;
        return this.f170394n.m149215j(null, null, this);
    }
}
