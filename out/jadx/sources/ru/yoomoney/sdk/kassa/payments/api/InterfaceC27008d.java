package ru.yoomoney.sdk.kassa.payments.api;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthCheckRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthCheckResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthContextGetRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthContextGetResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthSessionGenerateRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthSessionGenerateResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.TokenIssueExecuteRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.TokenIssueExecuteResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.TokenIssueInitRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.TokenIssueInitResponse;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.d */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\bH§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\r\u001a\u00020\fH§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\b\b\u0001\u0010\r\u001a\u00020\u0011H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0013\u0010\u0014J,\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\b\b\u0001\u0010\r\u001a\u00020\u0015H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/d;", "", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthCheckRequest;", "authCheckRequest", "Lkotlin/Result;", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthCheckResponse;", "c", "(Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthCheckRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthContextGetRequest;", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthContextGetResponse;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthContextGetRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthSessionGenerateRequest;", "authSessionGenerateRequest", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthSessionGenerateResponse;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthSessionGenerateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueExecuteRequest;", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueExecuteResponse;", "a", "(Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueExecuteRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueInitRequest;", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueInitResponse;", "e", "(Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueInitRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC27008d {
    @POST("/api/wallet-auth/v1/checkout/token-issue-execute")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m166917a(@Body @NotNull TokenIssueExecuteRequest tokenIssueExecuteRequest, @NotNull Continuation<? super Result<TokenIssueExecuteResponse>> continuation);

    @POST("/api/wallet-auth/v1/checkout/auth-context-get")
    @Nullable
    /* JADX INFO: renamed from: b */
    Object m166918b(@Body @NotNull AuthContextGetRequest authContextGetRequest, @NotNull Continuation<? super Result<AuthContextGetResponse>> continuation);

    @POST("/api/wallet-auth/v1/checkout/auth-check")
    @Nullable
    /* JADX INFO: renamed from: c */
    Object m166919c(@Body @NotNull AuthCheckRequest authCheckRequest, @NotNull Continuation<? super Result<AuthCheckResponse>> continuation);

    @POST("/api/wallet-auth/v1/checkout/auth-session-generate")
    @Nullable
    /* JADX INFO: renamed from: d */
    Object m166920d(@Body @NotNull AuthSessionGenerateRequest authSessionGenerateRequest, @NotNull Continuation<? super Result<AuthSessionGenerateResponse>> continuation);

    @POST("/api/wallet-auth/v1/checkout/token-issue-init")
    @Nullable
    /* JADX INFO: renamed from: e */
    Object m166921e(@Body @NotNull TokenIssueInitRequest tokenIssueInitRequest, @NotNull Continuation<? super Result<TokenIssueInitResponse>> continuation);
}
