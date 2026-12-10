package io.ktor.client.plugins.websocket;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.util.reflect.TypeInfoJvmKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2", m151441f = "builders.kt", m151442l = {239, 242, 49, 248, 248}, m151443m = "invokeSuspend")
final class BuildersKt$webSocketSession$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f167313l;

    /* JADX INFO: renamed from: m */
    Object f167314m;

    /* JADX INFO: renamed from: n */
    Object f167315n;

    /* JADX INFO: renamed from: o */
    int f167316o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpStatement f167317p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ CompletableDeferred f167318q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuildersKt$webSocketSession$2(HttpStatement httpStatement, CompletableDeferred completableDeferred, Continuation continuation) {
        super(2, continuation);
        this.f167317p = httpStatement;
        this.f167318q = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BuildersKt$webSocketSession$2(this.f167317p, this.f167318q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BuildersKt$webSocketSession$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b3 A[Catch: all -> 0x005d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x005d, blocks: (B:27:0x0059, B:46:0x00b3, B:54:0x00e7, B:55:0x00ee), top: B:69:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7 A[Catch: all -> 0x005d, TRY_ENTER, TryCatch #3 {all -> 0x005d, blocks: (B:27:0x0059, B:46:0x00b3, B:54:0x00e7, B:55:0x00ee), top: B:69:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpStatement httpStatement;
        CompletableDeferred completableDeferred;
        HttpResponse httpResponse;
        HttpStatement httpStatement2;
        CompletableDeferred completableDeferred2;
        HttpResponse httpResponse2;
        final CompletableDeferred completableDeferredM158361b;
        Throwable th;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f167316o;
        try {
            try {
                try {
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        HttpStatement httpStatement3 = this.f167317p;
                        CompletableDeferred completableDeferred3 = this.f167318q;
                        this.f167313l = httpStatement3;
                        this.f167314m = completableDeferred3;
                        this.f167316o = 1;
                        Object objM146814d = httpStatement3.m146814d(this);
                        if (objM146814d == objF) {
                            return objF;
                        }
                        httpStatement = httpStatement3;
                        obj = objM146814d;
                        completableDeferred = completableDeferred3;
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    httpResponse2 = (HttpResponse) this.f167314m;
                                    httpStatement = (HttpStatement) this.f167313l;
                                    try {
                                        ResultKt.m150695b(obj);
                                        this.f167313l = Unit.f175455a;
                                        this.f167314m = null;
                                        this.f167316o = 4;
                                        if (httpStatement.m146812b(httpResponse2, this) == objF) {
                                            return objF;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        HttpResponse httpResponse3 = httpResponse2;
                                        th = th;
                                        httpResponse = httpResponse3;
                                        this.f167313l = th;
                                        this.f167314m = null;
                                        this.f167315n = null;
                                        this.f167316o = 5;
                                        if (httpStatement.m146812b(httpResponse, this) == objF) {
                                            return objF;
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (i3 != 4) {
                                        if (i3 != 5) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        th = (Throwable) this.f167313l;
                                        ResultKt.m150695b(obj);
                                        throw th;
                                    }
                                    ResultKt.m150695b(obj);
                                }
                                return Unit.f175455a;
                            }
                            httpResponse2 = (HttpResponse) this.f167315n;
                            completableDeferred2 = (CompletableDeferred) this.f167314m;
                            httpStatement2 = (HttpStatement) this.f167313l;
                            try {
                                ResultKt.m150695b(obj);
                                if (obj != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession");
                                }
                                DefaultClientWebSocketSession defaultClientWebSocketSession = (DefaultClientWebSocketSession) obj;
                                completableDeferredM158361b = CompletableDeferredKt.m158361b(null, 1, null);
                                completableDeferred2.mo158355w(defaultClientWebSocketSession);
                                defaultClientWebSocketSession.mo146641l().mo147637z(new Function1<Throwable, Unit>() { // from class: io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2$1$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        invoke((Throwable) obj2);
                                        return Unit.f175455a;
                                    }

                                    public final void invoke(Throwable th3) {
                                        if (th3 != null) {
                                            completableDeferredM158361b.mo158354e(th3);
                                        } else {
                                            completableDeferredM158361b.mo158355w(Unit.f175455a);
                                        }
                                    }
                                });
                                this.f167313l = httpStatement2;
                                this.f167314m = httpResponse2;
                                this.f167315n = null;
                                this.f167316o = 3;
                                if (completableDeferredM158361b.mo158357d(this) == objF) {
                                    return objF;
                                }
                                httpStatement = httpStatement2;
                                this.f167313l = Unit.f175455a;
                                this.f167314m = null;
                                this.f167316o = 4;
                                if (httpStatement.m146812b(httpResponse2, this) == objF) {
                                    return objF;
                                }
                                return Unit.f175455a;
                            } catch (Throwable th3) {
                                th = th3;
                                httpStatement = httpStatement2;
                                HttpResponse httpResponse4 = httpResponse2;
                                th = th;
                                httpResponse = httpResponse4;
                                this.f167313l = th;
                                this.f167314m = null;
                                this.f167315n = null;
                                this.f167316o = 5;
                                if (httpStatement.m146812b(httpResponse, this) == objF) {
                                    return objF;
                                }
                                throw th;
                            }
                        }
                        CompletableDeferred completableDeferred4 = (CompletableDeferred) this.f167314m;
                        HttpStatement httpStatement4 = (HttpStatement) this.f167313l;
                        ResultKt.m150695b(obj);
                        completableDeferred = completableDeferred4;
                        httpStatement = httpStatement4;
                    }
                    HttpClientCall call = httpResponse.getCall();
                    KType kTypeM151779n = Reflection.m151779n(DefaultClientWebSocketSession.class);
                    TypeInfo typeInfoM148283b = TypeInfoJvmKt.m148283b(TypesJVMKt.m151954f(kTypeM151779n), Reflection.m151767b(DefaultClientWebSocketSession.class), kTypeM151779n);
                    this.f167313l = httpStatement;
                    this.f167314m = completableDeferred;
                    this.f167315n = httpResponse;
                    this.f167316o = 2;
                    Object objM146106b = call.m146106b(typeInfoM148283b, this);
                    if (objM146106b == objF) {
                        return objF;
                    }
                    httpStatement2 = httpStatement;
                    completableDeferred2 = completableDeferred;
                    httpResponse2 = httpResponse;
                    obj = objM146106b;
                    if (obj != null) {
                        throw new NullPointerException("null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession");
                    }
                    DefaultClientWebSocketSession defaultClientWebSocketSession2 = (DefaultClientWebSocketSession) obj;
                    completableDeferredM158361b = CompletableDeferredKt.m158361b(null, 1, null);
                    completableDeferred2.mo158355w(defaultClientWebSocketSession2);
                    defaultClientWebSocketSession2.mo146641l().mo147637z(new Function1<Throwable, Unit>() { // from class: io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Throwable) obj2);
                            return Unit.f175455a;
                        }

                        public final void invoke(Throwable th4) {
                            if (th4 != null) {
                                completableDeferredM158361b.mo158354e(th4);
                            } else {
                                completableDeferredM158361b.mo158355w(Unit.f175455a);
                            }
                        }
                    });
                    this.f167313l = httpStatement2;
                    this.f167314m = httpResponse2;
                    this.f167315n = null;
                    this.f167316o = 3;
                    if (completableDeferredM158361b.mo158357d(this) == objF) {
                        return objF;
                    }
                    httpStatement = httpStatement2;
                    this.f167313l = Unit.f175455a;
                    this.f167314m = null;
                    this.f167316o = 4;
                    if (httpStatement.m146812b(httpResponse2, this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                } catch (Throwable th4) {
                    th = th4;
                    this.f167313l = th;
                    this.f167314m = null;
                    this.f167315n = null;
                    this.f167316o = 5;
                    if (httpStatement.m146812b(httpResponse, this) == objF) {
                        return objF;
                    }
                    throw th;
                }
                httpResponse = (HttpResponse) obj;
            } catch (CancellationException e3) {
                throw ExceptionUtilsJvmKt.m146831a(e3);
            }
        } catch (Throwable th5) {
            this.f167318q.mo158354e(th5);
        }
    }
}
