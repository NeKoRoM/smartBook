package io.ktor.client.engine.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.request.HttpRequestData;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.cio.HttpHeadersMap;
import io.ktor.http.cio.HttpParserKt;
import io.ktor.http.cio.RequestResponseBuilder;
import io.ktor.http.cio.Response;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.ByteWriteChannelKt;
import io.ktor.utils.p391io.CoroutinesKt;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.CloseableJVMKt;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a=\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0080@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a%\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00180\u0016*\u00020\u0015H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u0006*\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010 \u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b \u0010!\u001a#\u0010#\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0006H\u0000¢\u0006\u0004\b#\u0010!\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, m150671d2 = {"Lio/ktor/client/request/HttpRequestData;", "request", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "Lkotlin/coroutines/CoroutineContext;", "callContext", "", "overProxy", "closeChannel", "", "h", "(Lio/ktor/client/request/HttpRequestData;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/util/date/GMTDate;", "requestTime", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/client/request/HttpResponseData;", "c", "(Lio/ktor/util/date/GMTDate;Lio/ktor/client/request/HttpRequestData;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/client/request/HttpRequestData;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/HttpHeadersMap;", "", "", "", "e", "(Lio/ktor/http/cio/HttpHeadersMap;)Ljava/util/Map;", "Lio/ktor/http/HttpStatusCode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/HttpStatusCode;)Z", "coroutineContext", "closeOnCoroutineCompletion", "f", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;Z)Lio/ktor/utils/io/ByteWriteChannel;", "propagateClose", "a", "ktor-client-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final ByteWriteChannel m146238a(ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, boolean z2) {
        Intrinsics.m151744j(byteWriteChannel, "<this>");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        return z2 ? byteWriteChannel : m146244g(byteWriteChannel, coroutineContext, false, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m146239b(HttpStatusCode httpStatusCode) {
        Intrinsics.m151744j(httpStatusCode, "<this>");
        return httpStatusCode.getValue() / 100 == 1;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m146240c(GMTDate gMTDate, HttpRequestData httpRequestData, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, Continuation continuation) {
        return BuildersKt.m158288g(coroutineContext, new UtilsKt$readResponse$2(byteReadChannel, byteWriteChannel, coroutineContext, gMTDate, httpRequestData, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x010e A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #5 {all -> 0x0038, blocks: (B:14:0x0033, B:57:0x013e, B:50:0x010e, B:52:0x0116, B:54:0x0126, B:63:0x0155, B:64:0x015c), top: B:76:0x0023, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0116 A[Catch: all -> 0x0038, TryCatch #5 {all -> 0x0038, blocks: (B:14:0x0033, B:57:0x013e, B:50:0x010e, B:52:0x0116, B:54:0x0126, B:63:0x0155, B:64:0x015c), top: B:76:0x0023, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0126 A[Catch: all -> 0x0038, TryCatch #5 {all -> 0x0038, blocks: (B:14:0x0033, B:57:0x013e, B:50:0x010e, B:52:0x0116, B:54:0x0126, B:63:0x0155, B:64:0x015c), top: B:76:0x0023, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0155 A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #5 {all -> 0x0038, blocks: (B:14:0x0033, B:57:0x013e, B:50:0x010e, B:52:0x0116, B:54:0x0126, B:63:0x0155, B:64:0x015c), top: B:76:0x0023, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0168 A[Catch: all -> 0x0150, TryCatch #0 {all -> 0x0150, blocks: (B:58:0x0147, B:71:0x0167, B:48:0x0109, B:72:0x0168, B:73:0x016f, B:65:0x015d, B:69:0x0165, B:68:0x0162, B:14:0x0033, B:57:0x013e, B:50:0x010e, B:52:0x0116, B:54:0x0126, B:63:0x0155, B:64:0x015c), top: B:76:0x0023, inners: #2, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX INFO: renamed from: d */
    public static final Object m146241d(HttpRequestData httpRequestData, ByteWriteChannel byteWriteChannel, ByteReadChannel byteReadChannel, Continuation continuation) throws Throwable {
        UtilsKt$startTunnel$1 utilsKt$startTunnel$1;
        RequestResponseBuilder requestResponseBuilder;
        RequestResponseBuilder requestResponseBuilder2;
        Response response;
        CharSequence charSequenceM147346c;
        Closeable closeable;
        Closeable closeable2;
        if (continuation instanceof UtilsKt$startTunnel$1) {
            utilsKt$startTunnel$1 = (UtilsKt$startTunnel$1) continuation;
            int i3 = utilsKt$startTunnel$1.f166666q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                utilsKt$startTunnel$1.f166666q = i3 - Integer.MIN_VALUE;
            } else {
                utilsKt$startTunnel$1 = new UtilsKt$startTunnel$1(continuation);
            }
        } else {
            utilsKt$startTunnel$1 = new UtilsKt$startTunnel$1(continuation);
        }
        Object objM147374m = utilsKt$startTunnel$1.f166665p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = utilsKt$startTunnel$1.f166666q;
        try {
            try {
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            requestResponseBuilder = (RequestResponseBuilder) utilsKt$startTunnel$1.f166663n;
                            byteReadChannel = (ByteReadChannel) utilsKt$startTunnel$1.f166662m;
                            byteWriteChannel = (ByteWriteChannel) utilsKt$startTunnel$1.f166661l;
                            ResultKt.m150695b(objM147374m);
                        } else {
                            if (i4 == 2) {
                                requestResponseBuilder = (RequestResponseBuilder) utilsKt$startTunnel$1.f166662m;
                                ByteReadChannel byteReadChannel2 = (ByteReadChannel) utilsKt$startTunnel$1.f166661l;
                                ResultKt.m150695b(objM147374m);
                                byteReadChannel = byteReadChannel2;
                                requestResponseBuilder2 = requestResponseBuilder;
                                response = (Response) objM147374m;
                                if (response != null) {
                                    throw new EOFException("Failed to parse CONNECT response: unexpected EOF");
                                }
                                if (response.getStatus() / 200 == 1) {
                                    throw new IOException("Can not establish tunnel connection");
                                }
                                charSequenceM147346c = response.getHeaders().m147346c(HttpHeaders.f167841a.m147009j());
                                closeable = response;
                                if (charSequenceM147346c != null) {
                                    long j3 = Long.parseLong(charSequenceM147346c.toString());
                                    utilsKt$startTunnel$1.f166661l = requestResponseBuilder2;
                                    utilsKt$startTunnel$1.f166662m = response;
                                    utilsKt$startTunnel$1.f166664o = 0;
                                    utilsKt$startTunnel$1.f166666q = 3;
                                    objM147374m = byteReadChannel.mo148467r(j3, utilsKt$startTunnel$1);
                                    closeable2 = response;
                                    if (objM147374m == objF) {
                                        return objF;
                                    }
                                }
                                closeable.close();
                                requestResponseBuilder2.m147416d();
                                return Unit.f175455a;
                            }
                            if (i4 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Closeable closeable3 = (Closeable) utilsKt$startTunnel$1.f166662m;
                            requestResponseBuilder2 = (RequestResponseBuilder) utilsKt$startTunnel$1.f166661l;
                            ResultKt.m150695b(objM147374m);
                            closeable2 = closeable3;
                        }
                        Boxing.m151438f(((Number) objM147374m).longValue());
                        closeable = closeable2;
                        closeable.close();
                        requestResponseBuilder2.m147416d();
                        return Unit.f175455a;
                    }
                    ResultKt.m150695b(objM147374m);
                    RequestResponseBuilder requestResponseBuilder3 = new RequestResponseBuilder();
                    try {
                        String strM147255i = URLUtilsKt.m147255i(httpRequestData.getUrl());
                        requestResponseBuilder3.m147417e(new HttpMethod("CONNECT"), strM147255i, HttpProtocolVersion.INSTANCE.m147046b().toString());
                        HttpHeaders httpHeaders = HttpHeaders.f167841a;
                        requestResponseBuilder3.m147415c(httpHeaders.m147015p(), strM147255i);
                        requestResponseBuilder3.m147415c("Proxy-Connection", "Keep-Alive");
                        String str = httpRequestData.getHeaders().get(httpHeaders.m146997F());
                        if (str != null) {
                            requestResponseBuilder3.m147415c(httpHeaders.m146997F(), str);
                        }
                        String str2 = httpRequestData.getHeaders().get(httpHeaders.m147021v());
                        if (str2 != null) {
                            requestResponseBuilder3.m147415c(httpHeaders.m147021v(), str2);
                        }
                        String str3 = httpRequestData.getHeaders().get(httpHeaders.m147022w());
                        if (str3 != null) {
                            requestResponseBuilder3.m147415c(httpHeaders.m147022w(), str3);
                        }
                        requestResponseBuilder3.m147414b();
                        ByteReadPacket byteReadPacketM147413a = requestResponseBuilder3.m147413a();
                        utilsKt$startTunnel$1.f166661l = byteWriteChannel;
                        utilsKt$startTunnel$1.f166662m = byteReadChannel;
                        utilsKt$startTunnel$1.f166663n = requestResponseBuilder3;
                        utilsKt$startTunnel$1.f166666q = 1;
                        if (byteWriteChannel.mo148455i(byteReadPacketM147413a, utilsKt$startTunnel$1) == objF) {
                            return objF;
                        }
                        requestResponseBuilder = requestResponseBuilder3;
                    } catch (Throwable th) {
                        th = th;
                        httpRequestData = requestResponseBuilder3;
                        httpRequestData.m147416d();
                        throw th;
                    }
                    byteWriteChannel.flush();
                    utilsKt$startTunnel$1.f166661l = byteReadChannel;
                    utilsKt$startTunnel$1.f166662m = requestResponseBuilder;
                    utilsKt$startTunnel$1.f166663n = null;
                    utilsKt$startTunnel$1.f166666q = 2;
                    objM147374m = HttpParserKt.m147374m(byteReadChannel, utilsKt$startTunnel$1);
                    if (objM147374m == objF) {
                        return objF;
                    }
                    requestResponseBuilder2 = requestResponseBuilder;
                    response = (Response) objM147374m;
                    if (response != null) {
                        throw new EOFException("Failed to parse CONNECT response: unexpected EOF");
                    }
                    if (response.getStatus() / 200 == 1) {
                        throw new IOException("Can not establish tunnel connection");
                    }
                    charSequenceM147346c = response.getHeaders().m147346c(HttpHeaders.f167841a.m147009j());
                    closeable = response;
                    if (charSequenceM147346c != null) {
                        long j4 = Long.parseLong(charSequenceM147346c.toString());
                        utilsKt$startTunnel$1.f166661l = requestResponseBuilder2;
                        utilsKt$startTunnel$1.f166662m = response;
                        utilsKt$startTunnel$1.f166664o = 0;
                        utilsKt$startTunnel$1.f166666q = 3;
                        objM147374m = byteReadChannel.mo148467r(j4, utilsKt$startTunnel$1);
                        closeable2 = response;
                        if (objM147374m == objF) {
                            return objF;
                        }
                        Boxing.m151438f(((Number) objM147374m).longValue());
                        closeable = closeable2;
                    }
                    closeable.close();
                    requestResponseBuilder2.m147416d();
                    return Unit.f175455a;
                } catch (Throwable th2) {
                    th = th2;
                    httpRequestData = byteWriteChannel;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            try {
                httpRequestData.close();
            } catch (Throwable th5) {
                CloseableJVMKt.m148842a(th4, th5);
            }
            throw th4;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Map m146242e(HttpHeadersMap httpHeadersMap) {
        Intrinsics.m151744j(httpHeadersMap, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = httpHeadersMap.getSize();
        for (int i3 = 0; i3 < size; i3++) {
            String string = httpHeadersMap.m147349f(i3).toString();
            String string2 = httpHeadersMap.m147352i(i3).toString();
            List list = (List) linkedHashMap.get(string);
            if ((list != null ? Boolean.valueOf(list.add(string2)) : null) == null) {
                linkedHashMap.put(string, CollectionsKt.m151048t(string2));
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: f */
    public static final ByteWriteChannel m146243f(final ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, boolean z2) {
        Intrinsics.m151744j(byteWriteChannel, "<this>");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        if (z2) {
            CoroutineContext.Element element = coroutineContext.get(Job.INSTANCE);
            Intrinsics.m151741g(element);
            ((Job) element).mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.cio.UtilsKt$withoutClosePropagation$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.f175455a;
                }

                public final void invoke(Throwable th) {
                    ByteWriteChannelKt.m148623a(byteWriteChannel);
                }
            });
        }
        return CoroutinesKt.m148657c(GlobalScope.f180758b, coroutineContext, true, new UtilsKt$withoutClosePropagation$2(byteWriteChannel, null)).mo148638y();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ ByteWriteChannel m146244g(ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return m146243f(byteWriteChannel, coroutineContext, z2);
    }

    /* JADX INFO: renamed from: h */
    public static final Object m146245h(HttpRequestData httpRequestData, ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, boolean z2, boolean z3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(coroutineContext, new UtilsKt$writeRequest$2(httpRequestData, z2, byteWriteChannel, z3, coroutineContext, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
