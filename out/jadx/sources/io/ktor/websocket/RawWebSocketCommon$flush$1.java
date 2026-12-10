package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.RawWebSocketCommon", m151441f = "RawWebSocketCommon.kt", m151442l = {119, 122, 127}, m151443m = "flush")
final class RawWebSocketCommon$flush$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170502l;

    /* JADX INFO: renamed from: m */
    Object f170503m;

    /* JADX INFO: renamed from: n */
    Object f170504n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f170505o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ RawWebSocketCommon f170506p;

    /* JADX INFO: renamed from: q */
    int f170507q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RawWebSocketCommon$flush$1(RawWebSocketCommon rawWebSocketCommon, Continuation continuation) {
        super(continuation);
        this.f170506p = rawWebSocketCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170505o = obj;
        this.f170507q |= Integer.MIN_VALUE;
        return this.f170506p.mo146642u(this);
    }
}
