package io.ktor.client.statement;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.util.reflect.TypeInfoJvmKt;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.charsets.EncodingKt;
import io.ktor.utils.p391io.core.Input;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\b\u001a\u00020\u0007*\u00020\u00002\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0015\u0010\u0010\u001a\u00020\r*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m150671d2 = {"Lio/ktor/client/statement/HttpResponse;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/client/statement/HttpResponse;)V", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", "fallbackCharset", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/statement/HttpResponse;Ljava/nio/charset/Charset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "a", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/request/HttpRequest;", "e", "(Lio/ktor/client/statement/HttpResponse;)Lio/ktor/client/request/HttpRequest;", "request", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpResponseKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m146800a(HttpResponse httpResponse, Continuation continuation) {
        HttpResponseKt$bodyAsChannel$1 httpResponseKt$bodyAsChannel$1;
        if (continuation instanceof HttpResponseKt$bodyAsChannel$1) {
            httpResponseKt$bodyAsChannel$1 = (HttpResponseKt$bodyAsChannel$1) continuation;
            int i3 = httpResponseKt$bodyAsChannel$1.f167543m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpResponseKt$bodyAsChannel$1.f167543m = i3 - Integer.MIN_VALUE;
            } else {
                httpResponseKt$bodyAsChannel$1 = new HttpResponseKt$bodyAsChannel$1(continuation);
            }
        } else {
            httpResponseKt$bodyAsChannel$1 = new HttpResponseKt$bodyAsChannel$1(continuation);
        }
        Object objM146106b = httpResponseKt$bodyAsChannel$1.f167542l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpResponseKt$bodyAsChannel$1.f167543m;
        if (i4 == 0) {
            ResultKt.m150695b(objM146106b);
            HttpClientCall httpClientCallMo146128w0 = httpResponse.getCall();
            KType kTypeM151779n = Reflection.m151779n(ByteReadChannel.class);
            TypeInfo typeInfoM148283b = TypeInfoJvmKt.m148283b(TypesJVMKt.m151954f(kTypeM151779n), Reflection.m151767b(ByteReadChannel.class), kTypeM151779n);
            httpResponseKt$bodyAsChannel$1.f167543m = 1;
            objM146106b = httpClientCallMo146128w0.m146106b(typeInfoM148283b, httpResponseKt$bodyAsChannel$1);
            if (objM146106b == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM146106b);
        }
        if (objM146106b != null) {
            return (ByteReadChannel) objM146106b;
        }
        throw new NullPointerException("null cannot be cast to non-null type io.ktor.utils.io.ByteReadChannel");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m146801b(HttpResponse httpResponse, Charset charset, Continuation continuation) {
        HttpResponseKt$bodyAsText$1 httpResponseKt$bodyAsText$1;
        CharsetDecoder decoder;
        if (continuation instanceof HttpResponseKt$bodyAsText$1) {
            httpResponseKt$bodyAsText$1 = (HttpResponseKt$bodyAsText$1) continuation;
            int i3 = httpResponseKt$bodyAsText$1.f167546n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpResponseKt$bodyAsText$1.f167546n = i3 - Integer.MIN_VALUE;
            } else {
                httpResponseKt$bodyAsText$1 = new HttpResponseKt$bodyAsText$1(continuation);
            }
        } else {
            httpResponseKt$bodyAsText$1 = new HttpResponseKt$bodyAsText$1(continuation);
        }
        Object objM146106b = httpResponseKt$bodyAsText$1.f167545m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpResponseKt$bodyAsText$1.f167546n;
        if (i4 == 0) {
            ResultKt.m150695b(objM146106b);
            Charset charsetM147029b = HttpMessagePropertiesKt.m147029b(httpResponse);
            if (charsetM147029b != null) {
                charset = charsetM147029b;
            }
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            HttpClientCall httpClientCallMo146128w0 = httpResponse.getCall();
            KType kTypeM151779n = Reflection.m151779n(Input.class);
            TypeInfo typeInfoM148283b = TypeInfoJvmKt.m148283b(TypesJVMKt.m151954f(kTypeM151779n), Reflection.m151767b(Input.class), kTypeM151779n);
            httpResponseKt$bodyAsText$1.f167544l = charsetDecoderNewDecoder;
            httpResponseKt$bodyAsText$1.f167546n = 1;
            objM146106b = httpClientCallMo146128w0.m146106b(typeInfoM148283b, httpResponseKt$bodyAsText$1);
            if (objM146106b == objF) {
                return objF;
            }
            decoder = charsetDecoderNewDecoder;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            decoder = (CharsetDecoder) httpResponseKt$bodyAsText$1.f167544l;
            ResultKt.m150695b(objM146106b);
        }
        if (objM146106b == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.ktor.utils.io.core.Input");
        }
        Intrinsics.m151743i(decoder, "decoder");
        return EncodingKt.m148736b(decoder, (Input) objM146106b, 0, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m146802c(HttpResponse httpResponse, Charset charset, Continuation continuation, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return m146801b(httpResponse, charset, continuation);
    }

    /* JADX INFO: renamed from: d */
    public static final void m146803d(HttpResponse httpResponse) {
        Intrinsics.m151744j(httpResponse, "<this>");
        CoroutineContext.Element element = httpResponse.getCoroutineContext().get(Job.INSTANCE);
        Intrinsics.m151741g(element);
        ((CompletableJob) element).mo158363b();
    }

    /* JADX INFO: renamed from: e */
    public static final HttpRequest m146804e(HttpResponse httpResponse) {
        Intrinsics.m151744j(httpResponse, "<this>");
        return httpResponse.getCall().m146109e();
    }
}
