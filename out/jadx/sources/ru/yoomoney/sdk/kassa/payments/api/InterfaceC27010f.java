package ru.yoomoney.sdk.kassa.payments.api;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.GET;
import ru.yoomoney.sdk.kassa.payments.api.model.sberpay.SberPayApiKeyResponse;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.f */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/f;", "", "Lkotlin/Result;", "Lru/yoomoney/sdk/kassa/payments/api/model/sberpay/SberPayApiKeyResponse;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC27010f {
    @GET("/api/frontend/v3/sberpay/api-key")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m166923a(@NotNull Continuation<? super Result<SberPayApiKeyResponse>> continuation);
}
