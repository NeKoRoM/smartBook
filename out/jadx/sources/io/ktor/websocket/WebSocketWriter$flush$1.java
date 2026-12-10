package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.WebSocketWriter", m151441f = "WebSocketWriter.kt", m151442l = {155, 158, 163}, m151443m = "flush")
final class WebSocketWriter$flush$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170630l;

    /* JADX INFO: renamed from: m */
    Object f170631m;

    /* JADX INFO: renamed from: n */
    Object f170632n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f170633o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ WebSocketWriter f170634p;

    /* JADX INFO: renamed from: q */
    int f170635q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketWriter$flush$1(WebSocketWriter webSocketWriter, Continuation continuation) {
        super(continuation);
        this.f170634p = webSocketWriter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170633o = obj;
        this.f170635q |= Integer.MIN_VALUE;
        return this.f170634p.m149348u(this);
    }
}
