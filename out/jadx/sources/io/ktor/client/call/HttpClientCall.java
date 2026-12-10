package io.ktor.client.call;

import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.client.HttpClient;
import io.ktor.client.request.DefaultHttpRequest;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.statement.DefaultHttpResponse;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.content.NullBody;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.util.reflect.TypeInfoJvmKt;
import io.ktor.utils.p391io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\u0013\u0010\f\u001a\u00020\u000bH\u0094@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R*\u0010*\u001a\u00020#2\u0006\u0010$\u001a\u00020#8\u0006@DX\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010\u0018\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00178\u0006@DX\u0086.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-\"\u0004\b.\u0010\u001bR\u001a\u00102\u001a\u00020/8\u0014X\u0094D¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b \u00101R\u0014\u00106\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0011\u0010:\u001a\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006="}, m150671d2 = {"Lio/ktor/client/call/HttpClientCall;", "Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/client/HttpClient;", "client", "<init>", "(Lio/ktor/client/HttpClient;)V", "Lio/ktor/client/request/HttpRequestData;", "requestData", "Lio/ktor/client/request/HttpResponseData;", "responseData", "(Lio/ktor/client/HttpClient;Lio/ktor/client/request/HttpRequestData;Lio/ktor/client/request/HttpResponseData;)V", "Lio/ktor/utils/io/ByteReadChannel;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/util/reflect/TypeInfo;", "info", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/util/reflect/TypeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "", "toString", "()Ljava/lang/String;", "Lio/ktor/client/statement/HttpResponse;", C13371cr.f99728n, "", "m", "(Lio/ktor/client/statement/HttpResponse;)V", "Lio/ktor/client/HttpClient;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lio/ktor/client/HttpClient;", "Lkotlinx/atomicfu/AtomicBoolean;", "c", "Lkotlinx/atomicfu/AtomicBoolean;", "received", "Lio/ktor/client/request/HttpRequest;", "<set-?>", "Lio/ktor/client/request/HttpRequest;", "e", "()Lio/ktor/client/request/HttpRequest;", "j", "(Lio/ktor/client/request/HttpRequest;)V", "request", "f", "Lio/ktor/client/statement/HttpResponse;", "()Lio/ktor/client/statement/HttpResponse;", CampaignEx.JSON_KEY_AD_K, "", "Z", "()Z", "allowDoubleReceive", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/util/Attributes;", "Q", "()Lio/ktor/util/Attributes;", "attributes", "h", "Companion", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class HttpClientCall implements CoroutineScope {

    /* JADX INFO: renamed from: i */
    private static final AttributeKey f166393i = new AttributeKey("CustomResponse");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HttpClient client;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicBoolean received;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    protected HttpRequest request;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    protected HttpResponse response;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean allowDoubleReceive;

    public HttpClientCall(HttpClient client) {
        Intrinsics.m151744j(client, "client");
        this.client = client;
        this.received = AtomicFU.m158217a(false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpClientCall(HttpClient client, HttpRequestData requestData, HttpResponseData responseData) {
        this(client);
        Intrinsics.m151744j(client, "client");
        Intrinsics.m151744j(requestData, "requestData");
        Intrinsics.m151744j(responseData, "responseData");
        m146112j(new DefaultHttpRequest(this, requestData));
        m146113k(new DefaultHttpResponse(this, responseData));
        if (responseData.getBody() instanceof ByteReadChannel) {
            return;
        }
        m146104Q().mo148038a(f166393i, responseData.getBody());
    }

    /* JADX INFO: renamed from: i */
    static /* synthetic */ Object m146103i(HttpClientCall httpClientCall, Continuation continuation) {
        return httpClientCall.m146110f().getContent();
    }

    /* JADX INFO: renamed from: Q */
    public final Attributes m146104Q() {
        return m146109e().getAttributes();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m146105a(TypeInfo typeInfo, Continuation continuation) {
        HttpClientCall$body$1 httpClientCall$body$1;
        if (continuation instanceof HttpClientCall$body$1) {
            httpClientCall$body$1 = (HttpClientCall$body$1) continuation;
            int i3 = httpClientCall$body$1.f166401n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpClientCall$body$1.f166401n = i3 - Integer.MIN_VALUE;
            } else {
                httpClientCall$body$1 = new HttpClientCall$body$1(this, continuation);
            }
        } else {
            httpClientCall$body$1 = new HttpClientCall$body$1(this, continuation);
        }
        Object objM146106b = httpClientCall$body$1.f166399l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpClientCall$body$1.f166401n;
        if (i4 == 0) {
            ResultKt.m150695b(objM146106b);
            httpClientCall$body$1.f166401n = 1;
            objM146106b = m146106b(typeInfo, httpClientCall$body$1);
            if (objM146106b == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM146106b);
        }
        Intrinsics.m151741g(objM146106b);
        return objM146106b;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m146106b(TypeInfo typeInfo, Continuation continuation) {
        HttpClientCall$bodyNullable$1 httpClientCall$bodyNullable$1;
        HttpClientCall httpClientCall;
        HttpClientCall httpClientCall2;
        Object objM146799c;
        if (continuation instanceof HttpClientCall$bodyNullable$1) {
            httpClientCall$bodyNullable$1 = (HttpClientCall$bodyNullable$1) continuation;
            int i3 = httpClientCall$bodyNullable$1.f166406p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpClientCall$bodyNullable$1.f166406p = i3 - Integer.MIN_VALUE;
            } else {
                httpClientCall$bodyNullable$1 = new HttpClientCall$bodyNullable$1(this, continuation);
            }
        } else {
            httpClientCall$bodyNullable$1 = new HttpClientCall$bodyNullable$1(this, continuation);
        }
        Object objMo148042e = httpClientCall$bodyNullable$1.f166404n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpClientCall$bodyNullable$1.f166406p;
        if (i4 == 0) {
            ResultKt.m150695b(objMo148042e);
            try {
                if (TypeInfoJvmKt.m148282a(m146110f(), typeInfo.getType())) {
                    HttpResponse httpResponseM146110f = m146110f();
                    HttpResponseKt.m146803d(m146110f());
                    return httpResponseM146110f;
                }
                if (!getAllowDoubleReceive() && !this.received.m158214a(false, true)) {
                    throw new DoubleReceiveException(this);
                }
                objMo148042e = m146104Q().mo148042e(f166393i);
                if (objMo148042e == null) {
                    httpClientCall$bodyNullable$1.f166402l = this;
                    httpClientCall$bodyNullable$1.f166403m = typeInfo;
                    httpClientCall$bodyNullable$1.f166406p = 1;
                    objMo148042e = mo146111g(httpClientCall$bodyNullable$1);
                    if (objMo148042e == objF) {
                        return objF;
                    }
                }
                httpClientCall2 = this;
            } catch (Throwable th) {
                th = th;
                httpClientCall = this;
                CoroutineScopeKt.m158409c(httpClientCall.m146110f(), "Receive failed", th);
                throw th;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                typeInfo = (TypeInfo) httpClientCall$bodyNullable$1.f166403m;
                httpClientCall = (HttpClientCall) httpClientCall$bodyNullable$1.f166402l;
                try {
                    ResultKt.m150695b(objMo148042e);
                    objM146799c = ((HttpResponseContainer) objMo148042e).m146799c();
                    if (!Intrinsics.m151739e(objM146799c, NullBody.f168315a)) {
                        objM146799c = null;
                    }
                    if (objM146799c != null && !TypeInfoJvmKt.m148282a(objM146799c, typeInfo.getType())) {
                        throw new NoTransformationFoundException(httpClientCall.m146110f(), Reflection.m151767b(objM146799c.getClass()), typeInfo.getType());
                    }
                    HttpResponseKt.m146803d(httpClientCall.m146110f());
                    return objM146799c;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        CoroutineScopeKt.m158409c(httpClientCall.m146110f(), "Receive failed", th);
                        throw th;
                    } catch (Throwable th3) {
                        HttpResponseKt.m146803d(httpClientCall.m146110f());
                        throw th3;
                    }
                }
            }
            typeInfo = (TypeInfo) httpClientCall$bodyNullable$1.f166403m;
            httpClientCall2 = (HttpClientCall) httpClientCall$bodyNullable$1.f166402l;
            try {
                ResultKt.m150695b(objMo148042e);
            } catch (Throwable th4) {
                th = th4;
                httpClientCall = httpClientCall2;
                CoroutineScopeKt.m158409c(httpClientCall.m146110f(), "Receive failed", th);
                throw th;
            }
        }
        HttpResponseContainer httpResponseContainer = new HttpResponseContainer(typeInfo, objMo148042e);
        HttpResponsePipeline responsePipeline = httpClientCall2.client.getResponsePipeline();
        httpClientCall$bodyNullable$1.f166402l = httpClientCall2;
        httpClientCall$bodyNullable$1.f166403m = typeInfo;
        httpClientCall$bodyNullable$1.f166406p = 2;
        objMo148042e = responsePipeline.m148257d(httpClientCall2, httpResponseContainer, httpClientCall$bodyNullable$1);
        if (objMo148042e == objF) {
            return objF;
        }
        httpClientCall = httpClientCall2;
        objM146799c = ((HttpResponseContainer) objMo148042e).m146799c();
        if (!Intrinsics.m151739e(objM146799c, NullBody.f168315a)) {
            objM146799c = null;
        }
        if (objM146799c != null) {
            throw new NoTransformationFoundException(httpClientCall.m146110f(), Reflection.m151767b(objM146799c.getClass()), typeInfo.getType());
        }
        HttpResponseKt.m146803d(httpClientCall.m146110f());
        return objM146799c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    protected boolean getAllowDoubleReceive() {
        return this.allowDoubleReceive;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final HttpClient getClient() {
        return this.client;
    }

    /* JADX INFO: renamed from: e */
    public final HttpRequest m146109e() {
        HttpRequest httpRequest = this.request;
        if (httpRequest != null) {
            return httpRequest;
        }
        Intrinsics.m151734B("request");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final HttpResponse m146110f() {
        HttpResponse httpResponse = this.response;
        if (httpResponse != null) {
            return httpResponse;
        }
        Intrinsics.m151734B(C13371cr.f99728n);
        return null;
    }

    /* JADX INFO: renamed from: g */
    protected Object mo146111g(Continuation continuation) {
        return m146103i(this, continuation);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return m146110f().getCoroutineContext();
    }

    /* JADX INFO: renamed from: j */
    protected final void m146112j(HttpRequest httpRequest) {
        Intrinsics.m151744j(httpRequest, "<set-?>");
        this.request = httpRequest;
    }

    /* JADX INFO: renamed from: k */
    protected final void m146113k(HttpResponse httpResponse) {
        Intrinsics.m151744j(httpResponse, "<set-?>");
        this.response = httpResponse;
    }

    /* JADX INFO: renamed from: m */
    public final void m146114m(HttpResponse response) {
        Intrinsics.m151744j(response, "response");
        m146113k(response);
    }

    public String toString() {
        return "HttpClientCall[" + m146109e().getUrl() + ", " + m146110f().getStatus() + ']';
    }
}
