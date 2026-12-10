package com.kursx.smartbook.server.api;

import kotlin.Metadata;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.GET;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/server/api/PingApi;", "", "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "a", "()Lretrofit2/Call;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface PingApi {
    @GET("ping")
    @NotNull
    /* JADX INFO: renamed from: a */
    Call<ResponseBody> m106220a();
}
