package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.WebSocketWriter", m151441f = "WebSocketWriter.kt", m151442l = {121}, m151443m = "drainQueueAndSerialize")
final class WebSocketWriter$drainQueueAndSerialize$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170623l;

    /* JADX INFO: renamed from: m */
    Object f170624m;

    /* JADX INFO: renamed from: n */
    Object f170625n;

    /* JADX INFO: renamed from: o */
    int f170626o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f170627p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ WebSocketWriter f170628q;

    /* JADX INFO: renamed from: r */
    int f170629r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketWriter$drainQueueAndSerialize$1(WebSocketWriter webSocketWriter, Continuation continuation) {
        super(continuation);
        this.f170628q = webSocketWriter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170627p = obj;
        this.f170629r |= Integer.MIN_VALUE;
        return this.f170628q.m149343d(null, null, this);
    }
}
