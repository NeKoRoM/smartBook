package com.kursx.smartbook.server.p220ai.open.router;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/open/router/OpenRouterResponse;", "", "", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterResponse$Choice;", "choices", "Ljava/util/List;", "a", "()Ljava/util/List;", "Choice", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OpenRouterResponse {

    @SerializedName("choices")
    @Nullable
    private final List<Choice> choices;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/open/router/OpenRouterResponse$Choice;", "", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterResponse$Choice$Message;", PglCryptUtils.KEY_MESSAGE, "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterResponse$Choice$Message;", "a", "()Lcom/kursx/smartbook/server/ai/open/router/OpenRouterResponse$Choice$Message;", "Message", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Choice {

        @SerializedName(PglCryptUtils.KEY_MESSAGE)
        @NotNull
        private final Message message;

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/open/router/OpenRouterResponse$Choice$Message;", "", "", "content", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Message {

            @SerializedName("content")
            @NotNull
            private final String content;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getContent() {
                return this.content;
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Message getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getChoices() {
        return this.choices;
    }
}
