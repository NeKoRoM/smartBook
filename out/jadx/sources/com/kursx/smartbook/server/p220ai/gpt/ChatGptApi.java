package com.kursx.smartbook.server.p220ai.gpt;

import com.json.C13832nb;
import com.kursx.smartbook.server.p220ai.open.router.OpenRouterResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0001H§@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/gpt/ChatGptApi;", "", "", "authorization", "contentType", "body", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface ChatGptApi {

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Object m106185a(ChatGptApi chatGptApi, String str, String str2, Object obj, Continuation continuation, int i3, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: post");
            }
            if ((i3 & 2) != 0) {
                str2 = C13832nb.f102270L;
            }
            return chatGptApi.m106184a(str, str2, obj, continuation);
        }
    }

    @POST("v1/chat/completions")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m106184a(@Header(HttpHeaders.AUTHORIZATION) @NotNull String str, @Header("Content-Type") @NotNull String str2, @Body @NotNull Object obj, @NotNull Continuation<? super OpenRouterResponse> continuation);
}
