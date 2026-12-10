package io.ktor.client.engine.cio;

import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.cio.ConnectionOptions;
import io.ktor.http.cio.HttpHeadersMap;
import io.ktor.http.cio.HttpParserKt;
import io.ktor.http.cio.Response;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.CoroutinesKt;
import io.ktor.utils.p391io.core.CloseableJVMKt;
import io.ktor.websocket.RawWebSocketJvmKt;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lio/ktor/client/request/HttpResponseData;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.UtilsKt$readResponse$2", m151441f = "utils.kt", m151442l = {131}, m151443m = "invokeSuspend")
final class UtilsKt$readResponse$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HttpResponseData>, Object> {

    /* JADX INFO: renamed from: l */
    int f166649l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ByteReadChannel f166650m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteWriteChannel f166651n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ CoroutineContext f166652o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ GMTDate f166653p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ HttpRequestData f166654q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UtilsKt$readResponse$2(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, GMTDate gMTDate, HttpRequestData httpRequestData, Continuation continuation) {
        super(2, continuation);
        this.f166650m = byteReadChannel;
        this.f166651n = byteWriteChannel;
        this.f166652o = coroutineContext;
        this.f166653p = gMTDate;
        this.f166654q = httpRequestData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UtilsKt$readResponse$2(this.f166650m, this.f166651n, this.f166652o, this.f166653p, this.f166654q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((UtilsKt$readResponse$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM147374m;
        String string;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166649l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ByteReadChannel byteReadChannel = this.f166650m;
            this.f166649l = 1;
            objM147374m = HttpParserKt.m147374m(byteReadChannel, this);
            if (objM147374m == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM147374m = obj;
        }
        Response response = (Response) objM147374m;
        if (response == null) {
            throw new EOFException("Failed to parse HTTP response: unexpected EOF");
        }
        ByteReadChannel byteReadChannel2 = this.f166650m;
        ByteWriteChannel byteWriteChannel = this.f166651n;
        CoroutineContext coroutineContext = this.f166652o;
        GMTDate gMTDate = this.f166653p;
        HttpRequestData httpRequestData = this.f166654q;
        try {
            HttpStatusCode httpStatusCode = new HttpStatusCode(response.getStatus(), response.getStatusText().toString());
            HttpHeadersMap headers = response.getHeaders();
            HttpHeaders httpHeaders = HttpHeaders.f167841a;
            CharSequence charSequenceM147346c = headers.m147346c(httpHeaders.m147009j());
            long j3 = (charSequenceM147346c == null || (string = charSequenceM147346c.toString()) == null) ? -1L : Long.parseLong(string);
            CharSequence charSequenceM147346c2 = response.getHeaders().m147346c(httpHeaders.m146994C());
            String string2 = charSequenceM147346c2 != null ? charSequenceM147346c2.toString() : null;
            ConnectionOptions connectionOptionsM147337c = ConnectionOptions.INSTANCE.m147337c(response.getHeaders().m147346c(httpHeaders.m147006g()));
            HeadersImpl headersImpl = new HeadersImpl(UtilsKt.m146242e(response.getHeaders()));
            HttpProtocolVersion httpProtocolVersionM147048d = HttpProtocolVersion.INSTANCE.m147048d(response.getVersion());
            HttpStatusCode.Companion companion = HttpStatusCode.INSTANCE;
            if (Intrinsics.m151739e(httpStatusCode, companion.m147119Q())) {
                HttpResponseData httpResponseData = new HttpResponseData(httpStatusCode, gMTDate, headersImpl, httpProtocolVersionM147048d, RawWebSocketJvmKt.m149284b(byteReadChannel2, byteWriteChannel, 0L, true, coroutineContext, 4, null), coroutineContext);
                response.close();
                return httpResponseData;
            }
            HttpResponseData httpResponseData2 = new HttpResponseData(httpStatusCode, gMTDate, headersImpl, httpProtocolVersionM147048d, (Intrinsics.m151739e(httpRequestData.getMethod(), HttpMethod.INSTANCE.m147042c()) || CollectionsKt.m151045q(companion.m147154z(), companion.m147149u()).contains(httpStatusCode) || UtilsKt.m146239b(httpStatusCode)) ? ByteReadChannel.INSTANCE.m148605a() : CoroutinesKt.m148661g(CoroutineScopeKt.m158407a(coroutineContext.plus(new CoroutineName("Response"))), null, true, new UtilsKt$readResponse$2$1$body$httpBodyParser$1(j3, string2, connectionOptionsM147337c, byteReadChannel2, null), 1, null).mo148638y(), coroutineContext);
            response.close();
            return httpResponseData2;
        } catch (Throwable th) {
            try {
                response.close();
                throw th;
            } catch (Throwable th2) {
                CloseableJVMKt.m148842a(th, th2);
                throw th;
            }
        }
    }
}
