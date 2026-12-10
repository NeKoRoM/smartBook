package ru.yoomoney.sdk.kassa.payments.api.config;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.GET;
import retrofit2.http.Header;
import ru.yoomoney.sdk.auth.net.HttpHeaders;
import ru.yoomoney.sdk.kassa.payments.api.model.config.GetConfigResponse;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.config.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/config/c;", "", "", "acceptLanguage", "Lkotlin/Result;", "Lru/yoomoney/sdk/kassa/payments/api/model/config/GetConfigResponse;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC27007c {
    @GET("/api/merchant-profile/v1/remote-config/msdk")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m166916a(@Header(HttpHeaders.ACCEPT_LANGUAGE) @NotNull String str, @NotNull Continuation<? super Result<GetConfigResponse>> continuation);
}
