package com.kursx.smartbook.auth.server;

import com.kursx.smartbook.shared.dto.UserResponse;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\u0006J\u001a\u0010\n\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\f\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\u00022\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0011\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\u00022\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0011\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\r\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0006J\u001a\u0010\u0014\u001a\u00020\u00122\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0006J*\u0010\u0017\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u000e\b\u0001\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H§@¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/auth/server/AuthApi;", "", "", "email", "Lcom/kursx/smartbook/shared/dto/UserResponse;", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/auth/server/RegistrationRequest;", "registrationRequest", "h", "(Lcom/kursx/smartbook/auth/server/RegistrationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "token", "installDate", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "", "e", "a", "", "body", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface AuthApi {
    @GET("user/password/reset")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m100165a(@NotNull @Query("email") String str, @NotNull Continuation<? super Unit> continuation);

    @POST("user/payments")
    @Nullable
    /* JADX INFO: renamed from: b */
    Object m100166b(@NotNull @Query("email") String str, @Body @NotNull List<String> list, @NotNull Continuation<? super UserResponse> continuation);

    @GET("user/trial/activate")
    @Nullable
    /* JADX INFO: renamed from: c */
    Object m100167c(@NotNull @Query("email") String str, @NotNull Continuation<? super UserResponse> continuation);

    @GET("user")
    @Nullable
    /* JADX INFO: renamed from: d */
    Object m100168d(@NotNull @Query("email") String str, @NotNull Continuation<? super UserResponse> continuation);

    @GET("user/confirmation")
    @Nullable
    /* JADX INFO: renamed from: e */
    Object m100169e(@NotNull @Query("email") String str, @NotNull Continuation<? super Unit> continuation);

    @GET("user/google")
    @Nullable
    /* JADX INFO: renamed from: f */
    Object m100170f(@NotNull @Query("token") String str, @Nullable @Query("install_date") String str2, @NotNull Continuation<? super UserResponse> continuation);

    @GET("user/confirmation")
    @Nullable
    /* JADX INFO: renamed from: g */
    Object m100171g(@NotNull @Query("token") String str, @Nullable @Query("install_date") String str2, @NotNull Continuation<? super UserResponse> continuation);

    @POST("user/login")
    @Nullable
    /* JADX INFO: renamed from: h */
    Object m100172h(@Body @NotNull RegistrationRequest registrationRequest, @NotNull Continuation<? super UserResponse> continuation);

    @POST("user/registration")
    @Nullable
    /* JADX INFO: renamed from: i */
    Object m100173i(@Body @NotNull RegistrationRequest registrationRequest, @NotNull Continuation<? super UserResponse> continuation);
}
