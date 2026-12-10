package io.ktor.client.plugins;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/Sender;", "request", "Lio/ktor/client/request/HttpRequestBuilder;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpCallValidator$Companion$install$3", m151441f = "HttpCallValidator.kt", m151442l = {147, 148}, m151443m = "invokeSuspend")
final class HttpCallValidator$Companion$install$3 extends SuspendLambda implements Function3<Sender, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {

    /* JADX INFO: renamed from: l */
    int f166767l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166768m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166769n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpCallValidator f166770o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCallValidator$Companion$install$3(HttpCallValidator httpCallValidator, Continuation continuation) {
        super(3, continuation);
        this.f166770o = httpCallValidator;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Sender sender, HttpRequestBuilder httpRequestBuilder, Continuation continuation) {
        HttpCallValidator$Companion$install$3 httpCallValidator$Companion$install$3 = new HttpCallValidator$Companion$install$3(this.f166770o, continuation);
        httpCallValidator$Companion$install$3.f166768m = sender;
        httpCallValidator$Companion$install$3.f166769n = httpRequestBuilder;
        return httpCallValidator$Companion$install$3.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166767l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Sender sender = (Sender) this.f166768m;
            HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.f166769n;
            this.f166768m = null;
            this.f166767l = 1;
            obj = sender.mo146415a(httpRequestBuilder, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                HttpClientCall httpClientCall = (HttpClientCall) this.f166768m;
                ResultKt.m150695b(obj);
                return httpClientCall;
            }
            ResultKt.m150695b(obj);
        }
        HttpClientCall httpClientCall2 = (HttpClientCall) obj;
        HttpCallValidator httpCallValidator = this.f166770o;
        HttpResponse httpResponseM146110f = httpClientCall2.m146110f();
        this.f166768m = httpClientCall2;
        this.f166767l = 2;
        return httpCallValidator.m146300f(httpResponseM146110f, this) == objF ? objF : httpClientCall2;
    }
}
