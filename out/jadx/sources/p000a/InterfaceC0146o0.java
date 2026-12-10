package p000a;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ru.yoomoney.sdk.auth.net.HttpHeaders;
import spay.sdk.C27904a;
import spay.sdk.domain.model.request.ListOfCardsWithOrderIdRequestBody;
import spay.sdk.domain.model.request.ListOfCardsWithPurchaseRequestBody;
import spay.sdk.domain.model.request.PaymentBnplPlanRequestBody;
import spay.sdk.domain.model.request.PaymentOrderRequestBody;
import spay.sdk.domain.model.request.PaymentTokenWithOrderIdRequestBody;
import spay.sdk.domain.model.request.PaymentTokenWithPurchaseRequestBody;
import spay.sdk.domain.model.request.SessionIdWithOrderIdRequestBody;
import spay.sdk.domain.model.request.SessionIdWithPurchaseRequestBody;

/* JADX INFO: renamed from: a.o0 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J-\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH§@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000eH§@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0013H§@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u0017H§@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u001d\u001a\u00020\u001cH§@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010!\u001a\u00020 H§@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J-\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010%\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0006H§@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J-\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010-\u001a\u00020,H§@ø\u0001\u0000¢\u0006\u0004\b/\u00100\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, m150671d2 = {"La/o0;", "", "", "authorization", "Lspay/sdk/domain/model/request/SessionIdWithOrderIdRequestBody;", "sessionIdWithOrderIdRequestBody", "Lretrofit2/Response;", "La/b9;", "f", "(Ljava/lang/String;Lspay/sdk/domain/model/request/SessionIdWithOrderIdRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lspay/sdk/domain/model/request/SessionIdWithPurchaseRequestBody;", "sessionIdWithPurchaseRequestBody", "i", "(Ljava/lang/String;Lspay/sdk/domain/model/request/SessionIdWithPurchaseRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lspay/sdk/domain/model/request/ListOfCardsWithOrderIdRequestBody;", "listOfCardsWithOrderIdRequestBody", "La/q1;", "h", "(Ljava/lang/String;Lspay/sdk/domain/model/request/ListOfCardsWithOrderIdRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lspay/sdk/domain/model/request/ListOfCardsWithPurchaseRequestBody;", "listOfCardsWithPurchaseRequestBody", "e", "(Ljava/lang/String;Lspay/sdk/domain/model/request/ListOfCardsWithPurchaseRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lspay/sdk/domain/model/request/PaymentTokenWithOrderIdRequestBody;", "paymentTokenWithOrderIdRequestBody", "La/n0;", "g", "(Ljava/lang/String;Lspay/sdk/domain/model/request/PaymentTokenWithOrderIdRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lspay/sdk/domain/model/request/PaymentTokenWithPurchaseRequestBody;", "paymentTokenWithPurchaseRequestBody", "c", "(Ljava/lang/String;Lspay/sdk/domain/model/request/PaymentTokenWithPurchaseRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lspay/sdk/domain/model/request/PaymentOrderRequestBody;", "paymentOrderRequestBody", "La/z8;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lspay/sdk/domain/model/request/PaymentOrderRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", JsonStorageKeyNames.SESSION_ID_KEY, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lspay/sdk/a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lspay/sdk/domain/model/request/PaymentBnplPlanRequestBody;", "paymentBnplPlanRequestBody", "La/q;", "j", "(Ljava/lang/String;Lspay/sdk/domain/model/request/PaymentBnplPlanRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC0146o0 {
    @GET("remoteConfigAndroid")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m117a(@NotNull Continuation<? super Response<C27904a>> continuation);

    @GET("sessionStatus")
    @Nullable
    /* JADX INFO: renamed from: b */
    Object m118b(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @NotNull @Query(JsonStorageKeyNames.SESSION_ID_KEY) String str2, @NotNull Continuation<? super Response<Unit>> continuation);

    @POST("paymentToken")
    @Nullable
    /* JADX INFO: renamed from: c */
    Object m119c(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull PaymentTokenWithPurchaseRequestBody paymentTokenWithPurchaseRequestBody, @NotNull Continuation<? super Response<C0136n0>> continuation);

    @POST("paymentOrder")
    @Nullable
    /* JADX INFO: renamed from: d */
    Object m120d(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull PaymentOrderRequestBody paymentOrderRequestBody, @NotNull Continuation<? super Response<C0264z8>> continuation);

    @POST("listCards")
    @Nullable
    /* JADX INFO: renamed from: e */
    Object m121e(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody, @NotNull Continuation<? super Response<C0167q1>> continuation);

    @POST(JsonStorageKeyNames.SESSION_ID_KEY)
    @Nullable
    /* JADX INFO: renamed from: f */
    Object m122f(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull SessionIdWithOrderIdRequestBody sessionIdWithOrderIdRequestBody, @NotNull Continuation<? super Response<C0022b9>> continuation);

    @POST("paymentToken")
    @Nullable
    /* JADX INFO: renamed from: g */
    Object m123g(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull PaymentTokenWithOrderIdRequestBody paymentTokenWithOrderIdRequestBody, @NotNull Continuation<? super Response<C0136n0>> continuation);

    @POST("listCards")
    @Nullable
    /* JADX INFO: renamed from: h */
    Object m124h(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody, @NotNull Continuation<? super Response<C0167q1>> continuation);

    @POST(JsonStorageKeyNames.SESSION_ID_KEY)
    @Nullable
    /* JADX INFO: renamed from: i */
    Object m125i(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull SessionIdWithPurchaseRequestBody sessionIdWithPurchaseRequestBody, @NotNull Continuation<? super Response<C0022b9>> continuation);

    @POST("paymentPlanBnpl")
    @Nullable
    /* JADX INFO: renamed from: j */
    Object m126j(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull PaymentBnplPlanRequestBody paymentBnplPlanRequestBody, @NotNull Continuation<? super Response<C0165q>> continuation);
}
