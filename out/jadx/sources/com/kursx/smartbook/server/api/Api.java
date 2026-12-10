package com.kursx.smartbook.server.api;

import com.applovin.sdk.AppLovinEventParameters;
import com.json.C13371cr;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.server.Sharing;
import com.kursx.smartbook.server.dto.FeedbackDto;
import com.kursx.smartbook.server.dto.ReferrerDto;
import com.kursx.smartbook.server.response.PaymentResponse;
import com.kursx.smartbook.server.response.RaffleResponse;
import com.kursx.smartbook.server.response.TopResponse;
import com.kursx.smartbook.shared.dto.ReadingTimeDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J:\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\t\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0001\u0010\u0012\u001a\u00020\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u0019\u001a\u00020\u00142\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0019\u0010\bJ\u001a\u0010\u001b\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u001aH§@¢\u0006\u0004\b\u001b\u0010\u001cJN\u0010\"\u001a\u00020\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010\u001e\u001a\u00020\u00022\b\b\u0001\u0010\u001f\u001a\u00020\u00022\b\b\u0001\u0010 \u001a\u00020\u00022\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020$2\b\b\u0001\u0010\u0017\u001a\u00020\u0002H§@¢\u0006\u0004\b%\u0010\rJ\u001a\u0010'\u001a\u00020$2\b\b\u0001\u0010&\u001a\u00020\u0002H§@¢\u0006\u0004\b'\u0010\rJ)\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\b\b\u0001\u0010(\u001a\u00020\u00022\b\b\u0003\u0010\u0010\u001a\u00020\u0002H'¢\u0006\u0004\b+\u0010,J3\u0010.\u001a\b\u0012\u0004\u0012\u00020*0)2\b\b\u0001\u0010(\u001a\u00020\u00022\b\b\u0001\u0010-\u001a\u00020\u00022\b\b\u0003\u0010\u0010\u001a\u00020\u0002H'¢\u0006\u0004\b.\u0010/J$\u00103\u001a\u00020\u000b2\b\b\u0001\u00100\u001a\u00020\u00022\b\b\u0001\u00102\u001a\u000201H§@¢\u0006\u0004\b3\u00104JV\u00109\u001a\u00020*2\b\b\u0001\u00105\u001a\u00020\u00022\b\b\u0001\u00106\u001a\u00020\u00022\b\b\u0001\u00100\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u00107\u001a\u00020\u00022\b\b\u0001\u00108\u001a\u00020\u0002H§@¢\u0006\u0004\b9\u0010:J\u001a\u0010;\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u0002H§@¢\u0006\u0004\b;\u0010\rJ:\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00132\b\b\u0001\u0010<\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\u000e\b\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020=0\u0013H§@¢\u0006\u0004\b>\u0010?J\u001a\u0010A\u001a\u00020@2\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\bA\u0010\rJ8\u0010F\u001a\u00020E2\b\b\u0001\u0010B\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\b\b\u0001\u0010C\u001a\u00020\u00022\b\b\u0001\u0010D\u001a\u00020\u0002H§@¢\u0006\u0004\bF\u0010GJ\u001a\u0010H\u001a\u00020E2\b\b\u0001\u0010B\u001a\u00020\u0002H§@¢\u0006\u0004\bH\u0010\r¨\u0006I"}, m150671d2 = {"Lcom/kursx/smartbook/server/api/Api;", "", "", "name", "author", "language", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "email", "", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/dto/FeedbackDto;", "body", TtmlNode.TAG_P, "(Lcom/kursx/smartbook/server/dto/FeedbackDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ids", "", "Lcom/kursx/smartbook/server/response/RaffleResponse;", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "orderId", "j", "Lcom/kursx/smartbook/server/dto/ReferrerDto;", "h", "(Lcom/kursx/smartbook/server/dto/ReferrerDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CommonUrlParts.LOCALE, "translation", "timezone", TtmlNode.TAG_REGION, "androidId", "s", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/Sharing;", CampaignEx.JSON_KEY_AD_Q, "sharing", "c", "hash", "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "l", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", C13371cr.f99728n, "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "filename", "Lokhttp3/MultipartBody$Part;", C14170v8.h.f104164b, "m", "(Ljava/lang/String;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "from", "to", "encoding", "splitter", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C13832nb.f102296q, "updatedAt", "Lcom/kursx/smartbook/shared/dto/ReadingTimeDto;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/response/TopResponse;", "i", "token", AppLovinEventParameters.PRODUCT_IDENTIFIER, "type", "Lcom/kursx/smartbook/server/response/PaymentResponse;", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface Api {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Call m106216a(Api api, String str, String str2, String str3, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEmphasis");
            }
            if ((i3 & 4) != 0) {
                str3 = "a";
            }
            return api.m106211o(str, str2, str3);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Call m106217b(Api api, String str, String str2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEmphasis");
            }
            if ((i3 & 2) != 0) {
                str2 = "a";
            }
            return api.m106208l(str, str2);
        }
    }

    @POST("statistics/time")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m106197a(@NotNull @Query("updated_at") String str, @NotNull @Query("email") String str2, @Body @NotNull List<ReadingTimeDto> list, @NotNull Continuation<? super List<ReadingTimeDto>> continuation);

    @GET("books/level")
    @Nullable
    /* JADX INFO: renamed from: b */
    Object m106198b(@NotNull @Query("name") String str, @NotNull @Query("author") String str2, @NotNull @Query("language") String str3, @NotNull Continuation<? super Map<String, String>> continuation);

    @GET("sharing/{sharing}")
    @Nullable
    /* JADX INFO: renamed from: c */
    Object m106199c(@Path("sharing") @NotNull String str, @NotNull Continuation<? super Sharing> continuation);

    @GET("books/level")
    @Nullable
    /* JADX INFO: renamed from: d */
    Object m106200d(@NotNull @Query("name") String str, @NotNull @Query("author") String str2, @NotNull @Query("language") String str3, @NotNull Continuation<? super String> continuation);

    @GET("payments/create")
    @Nullable
    /* JADX INFO: renamed from: e */
    Object m106201e(@NotNull @Query("token") String str, @NotNull @Query("email") String str2, @NotNull @Query(AppLovinEventParameters.PRODUCT_IDENTIFIER) String str3, @NotNull @Query("type") String str4, @NotNull Continuation<? super PaymentResponse> continuation);

    @GET("raffles")
    @Nullable
    /* JADX INFO: renamed from: f */
    Object m106202f(@NotNull @Query("ids") String str, @Nullable @Query("email") String str2, @NotNull Continuation<? super List<RaffleResponse>> continuation);

    @GET("donation")
    @Nullable
    /* JADX INFO: renamed from: g */
    Object m106203g(@NotNull @Query("email") String str, @NotNull Continuation<? super Unit> continuation);

    @POST("referrer")
    @Nullable
    /* JADX INFO: renamed from: h */
    Object m106204h(@Body @NotNull ReferrerDto referrerDto, @NotNull Continuation<? super Unit> continuation);

    @GET("statistics/top")
    @Nullable
    /* JADX INFO: renamed from: i */
    Object m106205i(@NotNull @Query("email") String str, @NotNull Continuation<? super TopResponse> continuation);

    @POST("raffles/participate")
    @Nullable
    /* JADX INFO: renamed from: j */
    Object m106206j(@NotNull @Query("id") String str, @NotNull @Query("email") String str2, @Nullable @Query("order_id") String str3, @NotNull Continuation<? super RaffleResponse> continuation);

    @GET("sb2")
    @Nullable
    /* JADX INFO: renamed from: k */
    Object m106207k(@NotNull @Query("from") String str, @NotNull @Query("to") String str2, @NotNull @Query("filename") String str3, @NotNull @Query("name") String str4, @NotNull @Query("author") String str5, @NotNull @Query("encoding") String str6, @NotNull @Query("splitter") String str7, @NotNull Continuation<? super ResponseBody> continuation);

    @GET("emphasis")
    @NotNull
    /* JADX INFO: renamed from: l */
    Call<ResponseBody> m106208l(@NotNull @Query("hash") String hash, @NotNull @Query(TtmlNode.TAG_P) String p2);

    @POST("sb2/upload")
    @Nullable
    @Multipart
    /* JADX INFO: renamed from: m */
    Object m106209m(@NotNull @Query("filename") String str, @NotNull @Part MultipartBody.Part part, @NotNull Continuation<? super Unit> continuation);

    @POST("books/loaded")
    @Nullable
    /* JADX INFO: renamed from: n */
    Object m106210n(@Body @NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @GET("emphasis/add")
    @NotNull
    /* JADX INFO: renamed from: o */
    Call<ResponseBody> m106211o(@NotNull @Query("hash") String hash, @NotNull @Query(C13371cr.f99728n) String response, @NotNull @Query(TtmlNode.TAG_P) String p2);

    @POST("feedback")
    @Nullable
    /* JADX INFO: renamed from: p */
    Object m106212p(@Body @NotNull FeedbackDto feedbackDto, @NotNull Continuation<? super Unit> continuation);

    @GET("sharing")
    @Nullable
    /* JADX INFO: renamed from: q */
    Object m106213q(@NotNull @Query("id") String str, @NotNull Continuation<? super Sharing> continuation);

    @GET("payments/refresh")
    @Nullable
    /* JADX INFO: renamed from: r */
    Object m106214r(@NotNull @Query("token") String str, @NotNull Continuation<? super PaymentResponse> continuation);

    @GET("onboarding")
    @Nullable
    /* JADX INFO: renamed from: s */
    Object m106215s(@NotNull @Query("language") String str, @NotNull @Query(CommonUrlParts.LOCALE) String str2, @NotNull @Query("translation") String str3, @NotNull @Query("timezone") String str4, @NotNull @Query(TtmlNode.TAG_REGION) String str5, @Nullable @Query("android_id") String str6, @NotNull Continuation<? super Unit> continuation);
}
