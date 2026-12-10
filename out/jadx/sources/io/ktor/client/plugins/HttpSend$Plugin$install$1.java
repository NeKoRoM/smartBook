package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfoJvmKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "content"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpSend$Plugin$install$1", m151441f = "HttpSend.kt", m151442l = {104, 105}, m151443m = "invokeSuspend")
final class HttpSend$Plugin$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166917l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166918m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166919n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpSend f166920o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpClient f166921p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpSend$Plugin$install$1(HttpSend httpSend, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.f166920o = httpSend;
        this.f166921p = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, Object obj, Continuation continuation) {
        HttpSend$Plugin$install$1 httpSend$Plugin$install$1 = new HttpSend$Plugin$install$1(this.f166920o, this.f166921p, continuation);
        httpSend$Plugin$install$1.f166918m = pipelineContext;
        httpSend$Plugin$install$1.f166919n = obj;
        return httpSend$Plugin$install$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PipelineContext pipelineContext;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166917l;
        if (i3 != 0) {
            if (i3 == 1) {
                pipelineContext = (PipelineContext) this.f166918m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        pipelineContext = (PipelineContext) this.f166918m;
        Object obj2 = this.f166919n;
        if (!(obj2 instanceof OutgoingContent)) {
            throw new IllegalStateException(StringsKt.m157941h("\n|Fail to prepare request body for sending. \n|The body type is: " + Reflection.m151767b(obj2.getClass()) + ", with Content-Type: " + HttpMessagePropertiesKt.m147032e((HttpMessageBuilder) pipelineContext.getContext()) + ".\n|\n|If you expect serialized body, please check that you have installed the corresponding plugin(like `ContentNegotiation`) and set `Content-Type` header.", null, 1, null).toString());
        }
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) pipelineContext.getContext();
        if (obj2 == null) {
            httpRequestBuilder.m146728j(NullBody.f168315a);
            KType kTypeM151779n = Reflection.m151779n(OutgoingContent.class);
            httpRequestBuilder.m146729k(TypeInfoJvmKt.m148283b(TypesJVMKt.m151954f(kTypeM151779n), Reflection.m151767b(OutgoingContent.class), kTypeM151779n));
        } else if (obj2 instanceof OutgoingContent) {
            httpRequestBuilder.m146728j(obj2);
            httpRequestBuilder.m146729k(null);
        } else {
            httpRequestBuilder.m146728j(obj2);
            KType kTypeM151779n2 = Reflection.m151779n(OutgoingContent.class);
            httpRequestBuilder.m146729k(TypeInfoJvmKt.m148283b(TypesJVMKt.m151954f(kTypeM151779n2), Reflection.m151767b(OutgoingContent.class), kTypeM151779n2));
        }
        HttpSend.DefaultSender defaultSender = new HttpSend.DefaultSender(this.f166920o.maxSendCount, this.f166921p);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f175969b = defaultSender;
        IntProgression intProgressionR = RangesKt.m151917r(CollectionsKt.m151044p(this.f166920o.interceptors), 0);
        HttpSend httpSend = this.f166920o;
        Iterator<Integer> it = intProgressionR.iterator();
        while (it.hasNext()) {
            objectRef.f175969b = new HttpSend.InterceptedSender((Function3) httpSend.interceptors.get(((IntIterator) it).mo2657a()), (Sender) objectRef.f175969b);
        }
        Sender sender = (Sender) objectRef.f175969b;
        HttpRequestBuilder httpRequestBuilder2 = (HttpRequestBuilder) pipelineContext.getContext();
        this.f166918m = pipelineContext;
        this.f166917l = 1;
        obj = sender.mo146415a(httpRequestBuilder2, this);
        if (obj == objF) {
            return objF;
        }
        this.f166918m = null;
        this.f166917l = 2;
        if (pipelineContext.mo148233f((HttpClientCall) obj, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
