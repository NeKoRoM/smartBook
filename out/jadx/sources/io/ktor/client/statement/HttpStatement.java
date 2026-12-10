package io.ktor.client.statement;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.utils.p391io.ByteReadChannelKt;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJL\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b21\u0010\u0012\u001a-\b\u0001\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\rH\u0081@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b*\u00020\rH\u0081@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR \u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u001d\u0012\u0004\b \u0010\n\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!"}, m150671d2 = {"Lio/ktor/client/statement/HttpStatement;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "builder", "Lio/ktor/client/HttpClient;", "client", "<init>", "(Lio/ktor/client/request/HttpRequestBuilder;Lio/ktor/client/HttpClient;)V", "", "a", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function2;", "Lio/ktor/client/statement/HttpResponse;", "Lkotlin/ParameterName;", "name", C13371cr.f99728n, "Lkotlin/coroutines/Continuation;", "block", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "Lio/ktor/client/request/HttpRequestBuilder;", "Lio/ktor/client/HttpClient;", "getClient", "()Lio/ktor/client/HttpClient;", "getClient$annotations", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpStatement {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final HttpRequestBuilder builder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HttpClient client;

    public HttpStatement(HttpRequestBuilder builder, HttpClient client) {
        Intrinsics.m151744j(builder, "builder");
        Intrinsics.m151744j(client, "client");
        this.builder = builder;
        this.client = client;
        m146811a();
    }

    /* JADX INFO: renamed from: a */
    private final void m146811a() {
        Set setKeySet;
        Map map = (Map) this.builder.getAttributes().mo148042e(HttpClientEngineCapabilityKt.m146149a());
        if (map == null || (setKeySet = map.keySet()) == null) {
            return;
        }
        ArrayList<HttpClientPlugin> arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (obj instanceof HttpClientPlugin) {
                arrayList.add(obj);
            }
        }
        for (HttpClientPlugin httpClientPlugin : arrayList) {
            if (HttpClientPluginKt.m146317c(this.client, httpClientPlugin) == null) {
                throw new IllegalArgumentException(("Consider installing " + httpClientPlugin + " plugin because the request requires it to be installed").toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m146812b(HttpResponse httpResponse, Continuation continuation) {
        HttpStatement$cleanup$1 httpStatement$cleanup$1;
        if (continuation instanceof HttpStatement$cleanup$1) {
            httpStatement$cleanup$1 = (HttpStatement$cleanup$1) continuation;
            int i3 = httpStatement$cleanup$1.f167559o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpStatement$cleanup$1.f167559o = i3 - Integer.MIN_VALUE;
            } else {
                httpStatement$cleanup$1 = new HttpStatement$cleanup$1(this, continuation);
            }
        } else {
            httpStatement$cleanup$1 = new HttpStatement$cleanup$1(this, continuation);
        }
        Object obj = httpStatement$cleanup$1.f167557m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpStatement$cleanup$1.f167559o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            CoroutineContext.Element element = httpResponse.getCoroutineContext().get(Job.INSTANCE);
            Intrinsics.m151741g(element);
            CompletableJob completableJob = (CompletableJob) element;
            completableJob.mo158363b();
            try {
                ByteReadChannelKt.m148613a(httpResponse.getContent());
            } catch (Throwable unused) {
            }
            httpStatement$cleanup$1.f167556l = completableJob;
            httpStatement$cleanup$1.f167559o = 1;
            if (completableJob.mo148636r0(httpStatement$cleanup$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m146813c(Function2 function2, Continuation continuation) throws Throwable {
        HttpStatement$execute$1 httpStatement$execute$1;
        HttpStatement httpStatement;
        HttpResponse httpResponse;
        HttpResponse httpResponse2;
        if (continuation instanceof HttpStatement$execute$1) {
            httpStatement$execute$1 = (HttpStatement$execute$1) continuation;
            int i3 = httpStatement$execute$1.f167564p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpStatement$execute$1.f167564p = i3 - Integer.MIN_VALUE;
            } else {
                httpStatement$execute$1 = new HttpStatement$execute$1(this, continuation);
            }
        } else {
            httpStatement$execute$1 = new HttpStatement$execute$1(this, continuation);
        }
        Object objM146814d = httpStatement$execute$1.f167562n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpStatement$execute$1.f167564p;
        try {
            try {
                if (i4 == 0) {
                    ResultKt.m150695b(objM146814d);
                    httpStatement$execute$1.f167560l = this;
                    httpStatement$execute$1.f167561m = function2;
                    httpStatement$execute$1.f167564p = 1;
                    objM146814d = m146814d(httpStatement$execute$1);
                    if (objM146814d == objF) {
                        return objF;
                    }
                    httpStatement = this;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                Object obj = httpStatement$execute$1.f167560l;
                                ResultKt.m150695b(objM146814d);
                                return obj;
                            }
                            if (i4 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            th = (Throwable) httpStatement$execute$1.f167560l;
                            ResultKt.m150695b(objM146814d);
                            throw th;
                        }
                        httpResponse2 = (HttpResponse) httpStatement$execute$1.f167561m;
                        httpStatement = (HttpStatement) httpStatement$execute$1.f167560l;
                        try {
                            ResultKt.m150695b(objM146814d);
                            httpStatement$execute$1.f167560l = objM146814d;
                            httpStatement$execute$1.f167561m = null;
                            httpStatement$execute$1.f167564p = 3;
                            if (httpStatement.m146812b(httpResponse2, httpStatement$execute$1) == objF) {
                                return objF;
                            }
                            return objM146814d;
                        } catch (Throwable th) {
                            httpResponse = httpResponse2;
                            th = th;
                            httpStatement$execute$1.f167560l = th;
                            httpStatement$execute$1.f167561m = null;
                            httpStatement$execute$1.f167564p = 4;
                            if (httpStatement.m146812b(httpResponse, httpStatement$execute$1) == objF) {
                                return objF;
                            }
                            throw th;
                        }
                    }
                    function2 = (Function2) httpStatement$execute$1.f167561m;
                    httpStatement = (HttpStatement) httpStatement$execute$1.f167560l;
                    ResultKt.m150695b(objM146814d);
                }
                httpStatement$execute$1.f167560l = httpStatement;
                httpStatement$execute$1.f167561m = httpResponse;
                httpStatement$execute$1.f167564p = 2;
                Object objInvoke = function2.invoke(httpResponse, httpStatement$execute$1);
                if (objInvoke == objF) {
                    return objF;
                }
                objM146814d = objInvoke;
                httpResponse2 = httpResponse;
                httpStatement$execute$1.f167560l = objM146814d;
                httpStatement$execute$1.f167561m = null;
                httpStatement$execute$1.f167564p = 3;
                if (httpStatement.m146812b(httpResponse2, httpStatement$execute$1) == objF) {
                    return objF;
                }
                return objM146814d;
            } catch (Throwable th2) {
                th = th2;
                httpStatement$execute$1.f167560l = th;
                httpStatement$execute$1.f167561m = null;
                httpStatement$execute$1.f167564p = 4;
                if (httpStatement.m146812b(httpResponse, httpStatement$execute$1) == objF) {
                    return objF;
                }
                throw th;
            }
            httpResponse = (HttpResponse) objM146814d;
        } catch (CancellationException e3) {
            throw ExceptionUtilsJvmKt.m146831a(e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m146814d(Continuation continuation) throws Throwable {
        HttpStatement$executeUnsafe$1 httpStatement$executeUnsafe$1;
        if (continuation instanceof HttpStatement$executeUnsafe$1) {
            httpStatement$executeUnsafe$1 = (HttpStatement$executeUnsafe$1) continuation;
            int i3 = httpStatement$executeUnsafe$1.f167569n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpStatement$executeUnsafe$1.f167569n = i3 - Integer.MIN_VALUE;
            } else {
                httpStatement$executeUnsafe$1 = new HttpStatement$executeUnsafe$1(this, continuation);
            }
        } else {
            httpStatement$executeUnsafe$1 = new HttpStatement$executeUnsafe$1(this, continuation);
        }
        Object objM146081a = httpStatement$executeUnsafe$1.f167567l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpStatement$executeUnsafe$1.f167569n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM146081a);
                HttpRequestBuilder httpRequestBuilderM146734p = new HttpRequestBuilder().m146734p(this.builder);
                HttpClient httpClient = this.client;
                httpStatement$executeUnsafe$1.f167569n = 1;
                objM146081a = httpClient.m146081a(httpRequestBuilderM146734p, httpStatement$executeUnsafe$1);
                if (objM146081a == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM146081a);
            }
            return ((HttpClientCall) objM146081a).m146110f();
        } catch (CancellationException e3) {
            throw ExceptionUtilsJvmKt.m146831a(e3);
        }
    }

    public String toString() {
        return "HttpStatement[" + this.builder.getUrl().m147185c() + ']';
    }
}
