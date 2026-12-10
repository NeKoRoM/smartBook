package io.ktor.client.statement;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.statement.HttpStatement", m151441f = "HttpStatement.kt", m151442l = {108}, m151443m = "executeUnsafe")
final class HttpStatement$executeUnsafe$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f167567l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HttpStatement f167568m;

    /* JADX INFO: renamed from: n */
    int f167569n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpStatement$executeUnsafe$1(HttpStatement httpStatement, Continuation continuation) {
        super(continuation);
        this.f167568m = httpStatement;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167567l = obj;
        this.f167569n |= Integer.MIN_VALUE;
        return this.f167568m.m146814d(this);
    }
}
