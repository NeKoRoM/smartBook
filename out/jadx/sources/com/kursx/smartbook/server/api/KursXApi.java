package com.kursx.smartbook.server.api;

import com.kursx.smartbook.server.response.ClicksResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/server/api/KursXApi;", "", "", "tag", "Lcom/kursx/smartbook/server/response/ClicksResponse;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface KursXApi {
    @GET("clicks/smart-book")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m106218a(@NotNull @Query("tag") String str, @NotNull Continuation<? super ClicksResponse> continuation);
}
