package io.ktor.client.plugins.api;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.Sender;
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
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/Sender;", "request", "Lio/ktor/client/request/HttpRequestBuilder;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.api.Send$install$1", m151441f = "CommonHooks.kt", m151442l = {41}, m151443m = "invokeSuspend")
final class Send$install$1 extends SuspendLambda implements Function3<Sender, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {

    /* JADX INFO: renamed from: l */
    int f166985l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166986m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166987n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function3 f166988o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Send$install$1(Function3 function3, Continuation continuation) {
        super(3, continuation);
        this.f166988o = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Sender sender, HttpRequestBuilder httpRequestBuilder, Continuation continuation) {
        Send$install$1 send$install$1 = new Send$install$1(this.f166988o, continuation);
        send$install$1.f166986m = sender;
        send$install$1.f166987n = httpRequestBuilder;
        return send$install$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166985l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Sender sender = (Sender) this.f166986m;
            HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.f166987n;
            Function3 function3 = this.f166988o;
            Send.Sender sender2 = new Send.Sender(sender);
            this.f166986m = null;
            this.f166985l = 1;
            obj = function3.invoke(sender2, httpRequestBuilder, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
