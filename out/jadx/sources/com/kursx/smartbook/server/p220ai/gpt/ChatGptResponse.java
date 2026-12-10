package com.kursx.smartbook.server.p220ai.gpt;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/gpt/ChatGptResponse;", "", "", "Lcom/kursx/smartbook/server/ai/gpt/ChatGptResponse$Choice;", "choices", "Ljava/util/List;", "getChoices", "()Ljava/util/List;", "Choice", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ChatGptResponse {

    @SerializedName("choices")
    @NotNull
    private final List<Choice> choices;

    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/gpt/ChatGptResponse$Choice;", "", "Lcom/kursx/smartbook/server/ai/gpt/ChatGptResponse$Choice$Message;", PglCryptUtils.KEY_MESSAGE, "Lcom/kursx/smartbook/server/ai/gpt/ChatGptResponse$Choice$Message;", "getMessage", "()Lcom/kursx/smartbook/server/ai/gpt/ChatGptResponse$Choice$Message;", "Message", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Choice {

        @SerializedName(PglCryptUtils.KEY_MESSAGE)
        @NotNull
        private final Message message;

        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/gpt/ChatGptResponse$Choice$Message;", "", "", "content", "Ljava/lang/String;", "getContent", "()Ljava/lang/String;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Message {

            @SerializedName("content")
            @NotNull
            private final String content;
        }
    }
}
