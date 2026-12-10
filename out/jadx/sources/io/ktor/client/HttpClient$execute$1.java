package io.ktor.client;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.HttpClient", m151441f = "HttpClient.kt", m151442l = {191}, m151443m = "execute$ktor_client_core")
final class HttpClient$execute$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f166373l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HttpClient f166374m;

    /* JADX INFO: renamed from: n */
    int f166375n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpClient$execute$1(HttpClient httpClient, Continuation continuation) {
        super(continuation);
        this.f166374m = httpClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166373l = obj;
        this.f166375n |= Integer.MIN_VALUE;
        return this.f166374m.m146081a(null, this);
    }
}
