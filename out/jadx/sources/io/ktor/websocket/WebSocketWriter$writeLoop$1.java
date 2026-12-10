package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.WebSocketWriter", m151441f = "WebSocketWriter.kt", m151442l = {46, 48}, m151443m = "writeLoop")
final class WebSocketWriter$writeLoop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170636l;

    /* JADX INFO: renamed from: m */
    Object f170637m;

    /* JADX INFO: renamed from: n */
    Object f170638n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f170639o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ WebSocketWriter f170640p;

    /* JADX INFO: renamed from: q */
    int f170641q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketWriter$writeLoop$1(WebSocketWriter webSocketWriter, Continuation continuation) {
        super(continuation);
        this.f170640p = webSocketWriter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170639o = obj;
        this.f170641q |= Integer.MIN_VALUE;
        return this.f170640p.m149344g(null, this);
    }
}
