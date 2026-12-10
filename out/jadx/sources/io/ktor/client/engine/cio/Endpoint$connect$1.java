package io.ktor.client.engine.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.Endpoint", m151441f = "Endpoint.kt", m151442l = {162, 164, 178, 184}, m151443m = "connect")
final class Endpoint$connect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166586l;

    /* JADX INFO: renamed from: m */
    Object f166587m;

    /* JADX INFO: renamed from: n */
    Object f166588n;

    /* JADX INFO: renamed from: o */
    Object f166589o;

    /* JADX INFO: renamed from: p */
    Object f166590p;

    /* JADX INFO: renamed from: q */
    int f166591q;

    /* JADX INFO: renamed from: r */
    int f166592r;

    /* JADX INFO: renamed from: s */
    long f166593s;

    /* JADX INFO: renamed from: t */
    long f166594t;

    /* JADX INFO: renamed from: u */
    /* synthetic */ Object f166595u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ Endpoint f166596v;

    /* JADX INFO: renamed from: w */
    int f166597w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Endpoint$connect$1(Endpoint endpoint, Continuation continuation) {
        super(continuation);
        this.f166596v = endpoint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166595u = obj;
        this.f166597w |= Integer.MIN_VALUE;
        return this.f166596v.m146211p(null, this);
    }
}
