package com.kursx.smartbook.server.p220ai.claude;

import com.json.C13832nb;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J8\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0001H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/claude/ClaudeApi;", "", "", "authorization", "contentType", "anthropicVersion", "body", "Lcom/kursx/smartbook/server/ai/claude/ClaudeResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface ClaudeApi {

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Object m106178a(ClaudeApi claudeApi, String str, String str2, String str3, Object obj, Continuation continuation, int i3, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: post");
            }
            if ((i3 & 2) != 0) {
                str2 = C13832nb.f102270L;
            }
            String str4 = str2;
            if ((i3 & 4) != 0) {
                str3 = "2023-06-01";
            }
            return claudeApi.m106177a(str, str4, str3, obj, continuation);
        }
    }

    @POST("v1/messages")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m106177a(@Header("x-api-key") @NotNull String str, @Header("Content-Type") @NotNull String str2, @Header("anthropic-version") @NotNull String str3, @Body @NotNull Object obj, @NotNull Continuation<? super ClaudeResponse> continuation);
}
