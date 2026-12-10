package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.ClientUpgradeContent;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.URLProtocolKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/Sender;", "request", "Lio/ktor/client/request/HttpRequestBuilder;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpTimeout$Plugin$install$1", m151441f = "HttpTimeout.kt", m151442l = {143, 170}, m151443m = "invokeSuspend")
final class HttpTimeout$Plugin$install$1 extends SuspendLambda implements Function3<Sender, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {

    /* JADX INFO: renamed from: l */
    int f166932l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166933m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166934n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpTimeout f166935o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpClient f166936p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpTimeout$Plugin$install$1(HttpTimeout httpTimeout, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.f166935o = httpTimeout;
        this.f166936p = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Sender sender, HttpRequestBuilder httpRequestBuilder, Continuation continuation) {
        HttpTimeout$Plugin$install$1 httpTimeout$Plugin$install$1 = new HttpTimeout$Plugin$install$1(this.f166935o, this.f166936p, continuation);
        httpTimeout$Plugin$install$1.f166933m = sender;
        httpTimeout$Plugin$install$1.f166934n = httpRequestBuilder;
        return httpTimeout$Plugin$install$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166932l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            }
            if (i3 == 2) {
                ResultKt.m150695b(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Sender sender = (Sender) this.f166933m;
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.f166934n;
        if (URLProtocolKt.m147246b(httpRequestBuilder.getUrl().getProtocol()) || (httpRequestBuilder.getBody() instanceof ClientUpgradeContent)) {
            this.f166933m = null;
            this.f166932l = 1;
            obj = sender.mo146415a(httpRequestBuilder, this);
            return obj == objF ? objF : obj;
        }
        HttpTimeout.Companion companion = HttpTimeout.INSTANCE;
        HttpTimeout.HttpTimeoutCapabilityConfiguration httpTimeoutCapabilityConfiguration = (HttpTimeout.HttpTimeoutCapabilityConfiguration) httpRequestBuilder.m146724f(companion);
        if (httpTimeoutCapabilityConfiguration == null && this.f166935o.m146424f()) {
            httpTimeoutCapabilityConfiguration = new HttpTimeout.HttpTimeoutCapabilityConfiguration(null, null, null, 7, null);
            httpRequestBuilder.m146730l(companion, httpTimeoutCapabilityConfiguration);
        }
        if (httpTimeoutCapabilityConfiguration != null) {
            HttpTimeout httpTimeout = this.f166935o;
            HttpClient httpClient = this.f166936p;
            Long l2 = httpTimeoutCapabilityConfiguration.get_connectTimeoutMillis();
            if (l2 == null) {
                l2 = httpTimeout.connectTimeoutMillis;
            }
            httpTimeoutCapabilityConfiguration.m146430f(l2);
            Long l3 = httpTimeoutCapabilityConfiguration.get_socketTimeoutMillis();
            if (l3 == null) {
                l3 = httpTimeout.socketTimeoutMillis;
            }
            httpTimeoutCapabilityConfiguration.m146432h(l3);
            Long l4 = httpTimeoutCapabilityConfiguration.get_requestTimeoutMillis();
            if (l4 == null) {
                l4 = httpTimeout.requestTimeoutMillis;
            }
            httpTimeoutCapabilityConfiguration.m146431g(l4);
            Long l5 = httpTimeoutCapabilityConfiguration.get_requestTimeoutMillis();
            if (l5 == null) {
                l5 = httpTimeout.requestTimeoutMillis;
            }
            if (l5 != null && l5.longValue() != Long.MAX_VALUE) {
                final Job jobM158294d = BuildersKt__Builders_commonKt.m158294d(httpClient, null, null, new HttpTimeout$Plugin$install$1$1$killer$1(l5, httpRequestBuilder, httpRequestBuilder.getExecutionContext(), null), 3, null);
                httpRequestBuilder.getExecutionContext().mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.client.plugins.HttpTimeout$Plugin$install$1$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Throwable) obj2);
                        return Unit.f175455a;
                    }

                    public final void invoke(Throwable th) {
                        Job.DefaultImpls.m158513a(jobM158294d, null, 1, null);
                    }
                });
            }
        }
        this.f166933m = null;
        this.f166932l = 2;
        obj = sender.mo146415a(httpRequestBuilder, this);
        return obj == objF ? objF : obj;
    }
}
