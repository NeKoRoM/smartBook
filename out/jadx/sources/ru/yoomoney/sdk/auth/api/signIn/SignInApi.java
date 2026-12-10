package ru.yoomoney.sdk.auth.api.signIn;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import ru.yoomoney.sdk.auth.api.signIn.model.SigninQrCheckResponse;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J%\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J%\u0010\u000b\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/signIn/SignInApi;", "", "accept", "", "token", "", "signinQrProcessId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "check", "Lretrofit2/Response;", "Lru/yoomoney/sdk/auth/api/signIn/model/SigninQrCheckResponse;", "decline", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface SignInApi {
    @POST("signin/qr/{signinQrProcessId}/accept")
    @Nullable
    Object accept(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Path("signinQrProcessId") @NotNull String str2, @NotNull Continuation<? super Unit> continuation);

    @POST("signin/qr/{signinQrProcessId}/check")
    @Nullable
    Object check(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Path("signinQrProcessId") @NotNull String str2, @NotNull Continuation<? super Response<SigninQrCheckResponse>> continuation);

    @POST("signin/qr/{signinQrProcessId}/decline")
    @Nullable
    Object decline(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Path("signinQrProcessId") @NotNull String str2, @NotNull Continuation<? super Unit> continuation);
}
