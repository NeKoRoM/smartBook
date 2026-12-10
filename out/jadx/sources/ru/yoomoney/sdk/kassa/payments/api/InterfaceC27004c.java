package ru.yoomoney.sdk.kassa.payments.api;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import ru.yoomoney.sdk.kassa.payments.api.model.confirmationdata.ConfirmationDetailsResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionsResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentdetails.PaymentDetailsResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentmethod.PaymentMethodResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.TokensRequestPaymentInstrumentId;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.TokensRequestPaymentMethodData;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.TokensRequestPaymentMethodId;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.TokensResponse;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.c */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J^\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0002H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\b\b\u0001\u0010\r\u001a\u00020\u0002H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0017H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0018\u0010\u0019J8\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u001aH§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ,\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\t2\b\b\u0001\u0010\u001d\u001a\u00020\u0002H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u001f\u0010\u0010J,\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\t2\b\b\u0001\u0010 \u001a\u00020\u0002H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\"\u0010\u0010J,\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\t2\b\b\u0001\u0010#\u001a\u00020\u0002H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b%\u0010\u0010\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006&"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/c;", "", "", "gatewayId", "amount", "currency", "", "savePaymentMethod", "merchantCustomerId", "Lkotlin/Result;", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentOptionsResponse;", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paymentMethodId", "Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/PaymentMethodResponse;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "walletToken", "Lru/yoomoney/sdk/kassa/payments/api/model/tokens/TokensRequestPaymentMethodData;", "tokensRequest", "Lru/yoomoney/sdk/kassa/payments/api/model/tokens/TokensResponse;", "g", "(Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/api/model/tokens/TokensRequestPaymentMethodData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lru/yoomoney/sdk/kassa/payments/api/model/tokens/TokensRequestPaymentInstrumentId;", "h", "(Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/api/model/tokens/TokensRequestPaymentInstrumentId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lru/yoomoney/sdk/kassa/payments/api/model/tokens/TokensRequestPaymentMethodId;", "c", "(Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/api/model/tokens/TokensRequestPaymentMethodId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "instrumentId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "confirmationData", "Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDetailsResponse;", "f", "paymentId", "Lru/yoomoney/sdk/kassa/payments/api/model/paymentdetails/PaymentDetailsResponse;", "a", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC27004c {
    @GET("/api/frontend/v3/payments/{payment_id}")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m166907a(@Path("payment_id") @NotNull String str, @NotNull Continuation<? super Result<PaymentDetailsResponse>> continuation);

    @GET("/api/frontend/v3/payment_method")
    @Nullable
    /* JADX INFO: renamed from: b */
    Object m166908b(@NotNull @Query("payment_method_id") String str, @NotNull Continuation<? super Result<? extends PaymentMethodResponse>> continuation);

    @POST("/api/frontend/v3/tokens")
    @Nullable
    /* JADX INFO: renamed from: c */
    Object m166909c(@Header("Wallet-Authorization") @Nullable String str, @Body @NotNull TokensRequestPaymentMethodId tokensRequestPaymentMethodId, @NotNull Continuation<? super Result<TokensResponse>> continuation);

    @DELETE("/api/frontend/v3/payment_instruments/{payment_instrument_id}")
    @Nullable
    /* JADX INFO: renamed from: d */
    Object m166910d(@Path("payment_instrument_id") @NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation);

    @GET("/api/frontend/v3/payment_options")
    @Nullable
    /* JADX INFO: renamed from: e */
    Object m166911e(@Nullable @Query("gateway_id") String str, @Nullable @Query("amount") String str2, @Nullable @Query("currency") String str3, @Nullable @Query("save_payment_method") Boolean bool, @Nullable @Query("merchant_customer_id") String str4, @NotNull Continuation<? super Result<PaymentOptionsResponse>> continuation);

    @GET("/api/frontend/v3/confirmation_details")
    @Nullable
    /* JADX INFO: renamed from: f */
    Object m166912f(@NotNull @Query("confirmation_data") String str, @NotNull Continuation<? super Result<ConfirmationDetailsResponse>> continuation);

    @POST("/api/frontend/v3/tokens")
    @Nullable
    /* JADX INFO: renamed from: g */
    Object m166913g(@Header("Wallet-Authorization") @Nullable String str, @Body @NotNull TokensRequestPaymentMethodData tokensRequestPaymentMethodData, @NotNull Continuation<? super Result<TokensResponse>> continuation);

    @POST("/api/frontend/v3/tokens")
    @Nullable
    /* JADX INFO: renamed from: h */
    Object m166914h(@Header("Wallet-Authorization") @Nullable String str, @Body @NotNull TokensRequestPaymentInstrumentId tokensRequestPaymentInstrumentId, @NotNull Continuation<? super Result<TokensResponse>> continuation);
}
