package ru.yoomoney.sdk.auth.api.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.http.GET;
import ru.yoomoney.sdk.auth.api.core.method.InstallationIdentifierResponse;
import ru.yoomoney.sdk.auth.api.core.model.UnixTime;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/core/CoreApi;", "", "installationIdentifier", "Lretrofit2/Response;", "Lru/yoomoney/sdk/auth/api/core/method/InstallationIdentifierResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unixTime", "Lru/yoomoney/sdk/auth/api/core/model/UnixTime;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface CoreApi {
    @GET("installation-identifier")
    @Nullable
    Object installationIdentifier(@NotNull Continuation<? super Response<InstallationIdentifierResponse>> continuation);

    @GET("unix-time")
    @Nullable
    Object unixTime(@NotNull Continuation<? super Response<UnixTime>> continuation);
}
