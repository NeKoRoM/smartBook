package io.ktor.client.statement;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.statement.HttpStatement", m151441f = "HttpStatement.kt", m151442l = {WebSocketProtocol.PAYLOAD_SHORT}, m151443m = "cleanup")
final class HttpStatement$cleanup$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167556l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f167557m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ HttpStatement f167558n;

    /* JADX INFO: renamed from: o */
    int f167559o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpStatement$cleanup$1(HttpStatement httpStatement, Continuation continuation) {
        super(continuation);
        this.f167558n = httpStatement;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167557m = obj;
        this.f167559o |= Integer.MIN_VALUE;
        return this.f167558n.m146812b(null, this);
    }
}
