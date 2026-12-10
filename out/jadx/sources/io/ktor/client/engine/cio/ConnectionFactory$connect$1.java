package io.ktor.client.engine.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.ConnectionFactory", m151441f = "ConnectionFactory.kt", m151442l = {24, 26, 29}, m151443m = "connect")
final class ConnectionFactory$connect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166527l;

    /* JADX INFO: renamed from: m */
    Object f166528m;

    /* JADX INFO: renamed from: n */
    Object f166529n;

    /* JADX INFO: renamed from: o */
    Object f166530o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f166531p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ConnectionFactory f166532q;

    /* JADX INFO: renamed from: r */
    int f166533r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConnectionFactory$connect$1(ConnectionFactory connectionFactory, Continuation continuation) {
        super(continuation);
        this.f166532q = connectionFactory;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166531p = obj;
        this.f166533r |= Integer.MIN_VALUE;
        return this.f166532q.m146186b(null, null, this);
    }
}
