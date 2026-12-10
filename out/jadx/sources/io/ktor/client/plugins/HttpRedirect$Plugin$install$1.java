package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/Sender;", "context", "Lio/ktor/client/request/HttpRequestBuilder;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpRedirect$Plugin$install$1", m151441f = "HttpRedirect.kt", m151442l = {61, 66}, m151443m = "invokeSuspend")
final class HttpRedirect$Plugin$install$1 extends SuspendLambda implements Function3<Sender, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {

    /* JADX INFO: renamed from: l */
    int f166829l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166830m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166831n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpRedirect f166832o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpClient f166833p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpRedirect$Plugin$install$1(HttpRedirect httpRedirect, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.f166832o = httpRedirect;
        this.f166833p = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Sender sender, HttpRequestBuilder httpRequestBuilder, Continuation continuation) {
        HttpRedirect$Plugin$install$1 httpRedirect$Plugin$install$1 = new HttpRedirect$Plugin$install$1(this.f166832o, this.f166833p, continuation);
        httpRedirect$Plugin$install$1.f166830m = sender;
        httpRedirect$Plugin$install$1.f166831n = httpRequestBuilder;
        return httpRedirect$Plugin$install$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Sender sender;
        HttpRequestBuilder httpRequestBuilder;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166829l;
        if (i3 != 0) {
            if (i3 == 1) {
                HttpRequestBuilder httpRequestBuilder2 = (HttpRequestBuilder) this.f166831n;
                Sender sender2 = (Sender) this.f166830m;
                ResultKt.m150695b(obj);
                httpRequestBuilder = httpRequestBuilder2;
                sender = sender2;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        }
        ResultKt.m150695b(obj);
        Sender sender3 = (Sender) this.f166830m;
        HttpRequestBuilder httpRequestBuilder3 = (HttpRequestBuilder) this.f166831n;
        this.f166830m = sender3;
        this.f166831n = httpRequestBuilder3;
        this.f166829l = 1;
        Object objMo146415a = sender3.mo146415a(httpRequestBuilder3, this);
        if (objMo146415a == objF) {
            return objF;
        }
        sender = sender3;
        httpRequestBuilder = httpRequestBuilder3;
        obj = objMo146415a;
        HttpClientCall httpClientCall = (HttpClientCall) obj;
        if (this.f166832o.checkHttpMethod && !HttpRedirectKt.f166834a.contains(httpClientCall.m146109e().getMethod())) {
            return httpClientCall;
        }
        HttpRedirect.Companion companion = HttpRedirect.INSTANCE;
        boolean z2 = this.f166832o.allowHttpsDowngrade;
        HttpClient httpClient = this.f166833p;
        this.f166830m = null;
        this.f166831n = null;
        this.f166829l = 2;
        obj = companion.m146338e(sender, httpRequestBuilder, httpClientCall, z2, httpClient, this);
        return obj == objF ? objF : obj;
    }
}
