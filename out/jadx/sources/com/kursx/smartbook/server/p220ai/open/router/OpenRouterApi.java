package com.kursx.smartbook.server.p220ai.open.router;

import com.json.C13832nb;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JB\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0001H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/open/router/OpenRouterApi;", "", "", "authorization", "xTitle", "httpReferer", "contentType", "body", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface OpenRouterApi {

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Object m106190a(OpenRouterApi openRouterApi, String str, String str2, String str3, String str4, Object obj, Continuation continuation, int i3, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: post");
            }
            if ((i3 & 2) != 0) {
                str2 = "Smart Book";
            }
            String str5 = str2;
            if ((i3 & 4) != 0) {
                str3 = "https://smart-book.net/app/openrouter";
            }
            String str6 = str3;
            if ((i3 & 8) != 0) {
                str4 = C13832nb.f102270L;
            }
            return openRouterApi.m106189a(str, str5, str6, str4, obj, continuation);
        }
    }

    @POST("api/v1/chat/completions")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m106189a(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Header("X-Title") @NotNull String str2, @Header("HTTP-Referer") @NotNull String str3, @Header("Content-Type") @NotNull String str4, @Body @NotNull Object obj, @NotNull Continuation<? super OpenRouterResponse> continuation);
}
