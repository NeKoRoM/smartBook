package ru.yoomoney.sdk.auth.api.cryptogramAuth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import ru.yoomoney.sdk.auth.api.cryptogramAuth.method.CryptogramAuthRequest;
import ru.yoomoney.sdk.auth.api.cryptogramAuth.method.CryptogramAuthResponse;
import ru.yoomoney.sdk.auth.api.cryptogramAuth.method.CryptogramAuthValidateRequest;
import ru.yoomoney.sdk.auth.api.cryptogramAuth.method.CryptogramAuthValidateResponse;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH§@ø\u0001\u0000¢\u0006\u0002\u0010\tJ+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/cryptogramAuth/CryptogramAuthApi;", "", "cryptogramAuth", "Lretrofit2/Response;", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthResponse;", "token", "", "request", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cryptogramAuthValidate", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthValidateResponse;", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthValidateRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthValidateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface CryptogramAuthApi {
    @POST("cryptogram-auth")
    @Nullable
    Object cryptogramAuth(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull CryptogramAuthRequest cryptogramAuthRequest, @NotNull Continuation<? super Response<CryptogramAuthResponse>> continuation);

    @POST("cryptogram-auth/validate")
    @Nullable
    Object cryptogramAuthValidate(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Body @NotNull CryptogramAuthValidateRequest cryptogramAuthValidateRequest, @NotNull Continuation<? super Response<CryptogramAuthValidateResponse>> continuation);
}
