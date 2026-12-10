package io.ktor.websocket;

import com.mbridge.msdk.newreward.player.view.floatview.FloatWebTemplateView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.DefaultWebSocketSessionImpl", m151441f = "DefaultWebSocketSession.kt", m151442l = {FloatWebTemplateView.FLOAT_MINI_CARD}, m151443m = "sendCloseSequence")
final class DefaultWebSocketSessionImpl$sendCloseSequence$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170418l;

    /* JADX INFO: renamed from: m */
    Object f170419m;

    /* JADX INFO: renamed from: n */
    Object f170420n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f170421o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DefaultWebSocketSessionImpl f170422p;

    /* JADX INFO: renamed from: q */
    int f170423q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultWebSocketSessionImpl$sendCloseSequence$1(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, Continuation continuation) {
        super(continuation);
        this.f170422p = defaultWebSocketSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170421o = obj;
        this.f170423q |= Integer.MIN_VALUE;
        return this.f170422p.m149222v(null, null, this);
    }
}
