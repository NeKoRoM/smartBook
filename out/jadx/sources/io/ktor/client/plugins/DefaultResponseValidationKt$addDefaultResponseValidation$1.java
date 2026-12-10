package io.ktor.client.plugins;

import com.google.protobuf.DescriptorProtos;
import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.utils.p391io.charsets.MalformedInputException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/client/plugins/HttpCallValidator$Config;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/plugins/HttpCallValidator$Config;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class DefaultResponseValidationKt$addDefaultResponseValidation$1 extends Lambda implements Function1<HttpCallValidator.Config, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ HttpClientConfig f166722g;

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", C13371cr.f99728n, "Lio/ktor/client/statement/HttpResponse;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1", m151441f = "DefaultResponseValidation.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER, 45}, m151443m = "invokeSuspend")
    static final class C247161 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f166723l;

        /* JADX INFO: renamed from: m */
        int f166724m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f166725n;

        C247161(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C247161 c247161 = new C247161(continuation);
            c247161.f166725n = obj;
            return c247161;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(HttpResponse httpResponse, Continuation continuation) {
            return ((C247161) create(httpResponse, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int value;
            HttpResponse httpResponseM146110f;
            int i3;
            HttpResponse httpResponse;
            String str;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = this.f166724m;
            try {
                if (i4 == 0) {
                    ResultKt.m150695b(obj);
                    HttpResponse httpResponse2 = (HttpResponse) this.f166725n;
                    if (!((Boolean) httpResponse2.getCall().m146104Q().mo148043f(HttpCallValidatorKt.m146313c())).booleanValue()) {
                        return Unit.f175455a;
                    }
                    value = httpResponse2.getStatus().getValue();
                    HttpClientCall call = httpResponse2.getCall();
                    if (value < 300 || call.m146104Q().mo148041d(DefaultResponseValidationKt.f166721a)) {
                        return Unit.f175455a;
                    }
                    this.f166723l = value;
                    this.f166724m = 1;
                    obj = SavedCallKt.m146116a(call, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i3 = this.f166723l;
                        httpResponse = (HttpResponse) this.f166725n;
                        try {
                            ResultKt.m150695b(obj);
                            str = (String) obj;
                        } catch (MalformedInputException unused) {
                            str = "<body failed decoding>";
                        }
                        if (300 > i3 && i3 < 400) {
                            throw new RedirectResponseException(httpResponse, str);
                        }
                        if (400 > i3 && i3 < 500) {
                            throw new ClientRequestException(httpResponse, str);
                        }
                        if (500 <= i3 || i3 >= 600) {
                            throw new ResponseException(httpResponse, str);
                        }
                        throw new ServerResponseException(httpResponse, str);
                    }
                    value = this.f166723l;
                    ResultKt.m150695b(obj);
                }
                this.f166725n = httpResponseM146110f;
                this.f166723l = value;
                this.f166724m = 2;
                Object objM146802c = HttpResponseKt.m146802c(httpResponseM146110f, null, this, 1, null);
                if (objM146802c == objF) {
                    return objF;
                }
                i3 = value;
                httpResponse = httpResponseM146110f;
                obj = objM146802c;
                str = (String) obj;
                if (300 > i3) {
                }
                if (400 > i3) {
                }
                if (500 <= i3) {
                }
                throw new ResponseException(httpResponse, str);
            } catch (MalformedInputException unused2) {
                i3 = value;
                httpResponse = httpResponseM146110f;
                str = "<body failed decoding>";
            }
            HttpClientCall httpClientCall = (HttpClientCall) obj;
            httpClientCall.m146104Q().mo148038a(DefaultResponseValidationKt.f166721a, Unit.f175455a);
            httpResponseM146110f = httpClientCall.m146110f();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m146284b(HttpCallValidator.Config HttpResponseValidator) {
        Intrinsics.m151744j(HttpResponseValidator, "$this$HttpResponseValidator");
        HttpResponseValidator.m146309d(this.f166722g.getExpectSuccess());
        HttpResponseValidator.m146310e(new C247161(null));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146284b((HttpCallValidator.Config) obj);
        return Unit.f175455a;
    }
}
