package io.ktor.client.plugins;

import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.BuildConfig;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.ByteChannelsKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteReadChannelKt;
import io.ktor.utils.p391io.CoroutinesKt;
import io.ktor.utils.p391io.WriterJob;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.Input;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<name for destructuring parameter 0>"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2", m151441f = "DefaultTransform.kt", m151442l = {64, 68, 68, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY, 77, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, BuildConfig.API_LEVEL}, m151443m = "invokeSuspend")
final class DefaultTransformKt$defaultTransformers$2 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f166735l;

    /* JADX INFO: renamed from: m */
    int f166736m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f166737n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f166738o;

    DefaultTransformKt$defaultTransformers$2(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, HttpResponseContainer httpResponseContainer, Continuation continuation) {
        DefaultTransformKt$defaultTransformers$2 defaultTransformKt$defaultTransformers$2 = new DefaultTransformKt$defaultTransformers$2(continuation);
        defaultTransformKt$defaultTransformers$2.f166737n = pipelineContext;
        defaultTransformKt$defaultTransformers$2.f166738o = httpResponseContainer;
        return defaultTransformKt$defaultTransformers$2.invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0123 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x016d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0171  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a9 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x0171, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TypeInfo expectedType;
        HttpResponse httpResponseM146110f;
        Object objM148058b;
        PipelineContext pipelineContext;
        Object objM148607a;
        PipelineContext pipelineContext2;
        Object objM148607a2;
        PipelineContext pipelineContext3;
        HttpResponseContainer httpResponseContainer;
        HttpResponseContainer httpResponseContainer2;
        byte[] bArr;
        Long lM147030c;
        HttpResponseContainer httpResponseContainer3;
        Object objF = IntrinsicsKt.m151432f();
        switch (this.f166736m) {
            case 0:
                ResultKt.m150695b(obj);
                PipelineContext pipelineContext4 = (PipelineContext) this.f166737n;
                HttpResponseContainer httpResponseContainer4 = (HttpResponseContainer) this.f166738o;
                expectedType = httpResponseContainer4.getExpectedType();
                Object response = httpResponseContainer4.getResponse();
                if (!(response instanceof ByteReadChannel)) {
                    return Unit.f175455a;
                }
                httpResponseM146110f = ((HttpClientCall) pipelineContext4.getContext()).m146110f();
                KClass type = expectedType.getType();
                if (Intrinsics.m151739e(type, Reflection.m151767b(Unit.class))) {
                    ByteReadChannelKt.m148613a((ByteReadChannel) response);
                    HttpResponseContainer httpResponseContainer5 = new HttpResponseContainer(expectedType, Unit.f175455a);
                    this.f166737n = null;
                    this.f166736m = 1;
                    if (pipelineContext4.mo148233f(httpResponseContainer5, this) == objF) {
                        return objF;
                    }
                } else if (Intrinsics.m151739e(type, Reflection.m151767b(Integer.TYPE))) {
                    this.f166737n = pipelineContext4;
                    this.f166738o = expectedType;
                    this.f166736m = 2;
                    objM148607a2 = ByteReadChannel.DefaultImpls.m148607a((ByteReadChannel) response, 0L, this, 1, null);
                    if (objM148607a2 == objF) {
                        return objF;
                    }
                    pipelineContext3 = pipelineContext4;
                    httpResponseContainer = new HttpResponseContainer(expectedType, Boxing.m151437e(Integer.parseInt(Input.m148850D0((Input) objM148607a2, 0, 0, 3, null))));
                    this.f166737n = null;
                    this.f166738o = null;
                    this.f166736m = 3;
                    if (pipelineContext3.mo148233f(httpResponseContainer, this) == objF) {
                        return objF;
                    }
                } else {
                    if (Intrinsics.m151739e(type, Reflection.m151767b(ByteReadPacket.class)) ? true : Intrinsics.m151739e(type, Reflection.m151767b(Input.class))) {
                        this.f166737n = pipelineContext4;
                        this.f166738o = expectedType;
                        this.f166736m = 4;
                        objM148607a = ByteReadChannel.DefaultImpls.m148607a((ByteReadChannel) response, 0L, this, 1, null);
                        if (objM148607a == objF) {
                            return objF;
                        }
                        pipelineContext2 = pipelineContext4;
                        httpResponseContainer2 = new HttpResponseContainer(expectedType, objM148607a);
                        this.f166737n = null;
                        this.f166738o = null;
                        this.f166736m = 5;
                        if (pipelineContext2.mo148233f(httpResponseContainer2, this) == objF) {
                            return objF;
                        }
                    } else if (Intrinsics.m151739e(type, Reflection.m151767b(byte[].class))) {
                        this.f166737n = pipelineContext4;
                        this.f166738o = expectedType;
                        this.f166735l = httpResponseM146110f;
                        this.f166736m = 6;
                        objM148058b = ByteChannelsKt.m148058b((ByteReadChannel) response, this);
                        if (objM148058b == objF) {
                            return objF;
                        }
                        pipelineContext = pipelineContext4;
                        bArr = (byte[]) objM148058b;
                        lM147030c = HttpMessagePropertiesKt.m147030c(httpResponseM146110f);
                        if (httpResponseM146110f.getHeaders().get(HttpHeaders.f167841a.m147008i()) == null && lM147030c != null && lM147030c.longValue() > 0) {
                            if (!(bArr.length == ((int) lM147030c.longValue()))) {
                                throw new IllegalStateException(("Expected " + lM147030c + ", actual " + bArr.length).toString());
                            }
                        }
                        httpResponseContainer3 = new HttpResponseContainer(expectedType, bArr);
                        this.f166737n = null;
                        this.f166738o = null;
                        this.f166735l = null;
                        this.f166736m = 7;
                        if (pipelineContext.mo148233f(httpResponseContainer3, this) == objF) {
                            return objF;
                        }
                    } else if (Intrinsics.m151739e(type, Reflection.m151767b(ByteReadChannel.class))) {
                        final CompletableJob completableJobM158522a = JobKt.m158522a((Job) httpResponseM146110f.getCoroutineContext().get(Job.INSTANCE));
                        WriterJob writerJobM148661g = CoroutinesKt.m148661g(pipelineContext4, httpResponseM146110f.getCoroutineContext(), false, new DefaultTransformKt$defaultTransformers$2$channel$1(response, httpResponseM146110f, null), 2, null);
                        writerJobM148661g.mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2$channel$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Throwable) obj2);
                                return Unit.f175455a;
                            }

                            public final void invoke(Throwable th) {
                                completableJobM158522a.mo158363b();
                            }
                        });
                        HttpResponseContainer httpResponseContainer6 = new HttpResponseContainer(expectedType, writerJobM148661g.mo148638y());
                        this.f166737n = null;
                        this.f166736m = 8;
                        if (pipelineContext4.mo148233f(httpResponseContainer6, this) == objF) {
                            return objF;
                        }
                    } else if (Intrinsics.m151739e(type, Reflection.m151767b(HttpStatusCode.class))) {
                        ByteReadChannelKt.m148613a((ByteReadChannel) response);
                        HttpResponseContainer httpResponseContainer7 = new HttpResponseContainer(expectedType, httpResponseM146110f.getStatus());
                        this.f166737n = null;
                        this.f166736m = 9;
                        if (pipelineContext4.mo148233f(httpResponseContainer7, this) == objF) {
                            return objF;
                        }
                    }
                }
                return Unit.f175455a;
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 9:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            case 2:
                TypeInfo typeInfo = (TypeInfo) this.f166738o;
                pipelineContext3 = (PipelineContext) this.f166737n;
                ResultKt.m150695b(obj);
                expectedType = typeInfo;
                objM148607a2 = obj;
                httpResponseContainer = new HttpResponseContainer(expectedType, Boxing.m151437e(Integer.parseInt(Input.m148850D0((Input) objM148607a2, 0, 0, 3, null))));
                this.f166737n = null;
                this.f166738o = null;
                this.f166736m = 3;
                if (pipelineContext3.mo148233f(httpResponseContainer, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 4:
                TypeInfo typeInfo2 = (TypeInfo) this.f166738o;
                pipelineContext2 = (PipelineContext) this.f166737n;
                ResultKt.m150695b(obj);
                expectedType = typeInfo2;
                objM148607a = obj;
                httpResponseContainer2 = new HttpResponseContainer(expectedType, objM148607a);
                this.f166737n = null;
                this.f166738o = null;
                this.f166736m = 5;
                if (pipelineContext2.mo148233f(httpResponseContainer2, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 6:
                HttpResponse httpResponse = (HttpResponse) this.f166735l;
                TypeInfo typeInfo3 = (TypeInfo) this.f166738o;
                pipelineContext = (PipelineContext) this.f166737n;
                ResultKt.m150695b(obj);
                expectedType = typeInfo3;
                httpResponseM146110f = httpResponse;
                objM148058b = obj;
                bArr = (byte[]) objM148058b;
                lM147030c = HttpMessagePropertiesKt.m147030c(httpResponseM146110f);
                if (httpResponseM146110f.getHeaders().get(HttpHeaders.f167841a.m147008i()) == null) {
                    if (!(bArr.length == ((int) lM147030c.longValue()))) {
                        throw new IllegalStateException(("Expected " + lM147030c + ", actual " + bArr.length).toString());
                    }
                }
                httpResponseContainer3 = new HttpResponseContainer(expectedType, bArr);
                this.f166737n = null;
                this.f166738o = null;
                this.f166735l = null;
                this.f166736m = 7;
                if (pipelineContext.mo148233f(httpResponseContainer3, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
