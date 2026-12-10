package ru.yoomoney.sdk.auth.api.account.passwordChange.deserializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.account.emailChange.deserializer.C26143a;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeEnterPasswordForgotErrorResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeEnterPasswordForgotResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeEnterPasswordForgotSuccessResponse;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/passwordChange/deserializer/EnterPasswordForgotResponseDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeEnterPasswordForgotResponse;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnterPasswordForgotResponseDeserializer implements JsonDeserializer<PasswordChangeEnterPasswordForgotResponse> {
    @Override // com.google.gson.JsonDeserializer
    @NotNull
    public PasswordChangeEnterPasswordForgotResponse deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) {
        PasswordChangeEnterPasswordForgotResponse passwordChangeEnterPasswordForgotResponse = (PasswordChangeEnterPasswordForgotResponse) context.mo87122a(json, C26143a.m166006a(json, "json", typeOfT, "typeOfT", context, "context", "error") ? PasswordChangeEnterPasswordForgotErrorResponse.class : PasswordChangeEnterPasswordForgotSuccessResponse.class);
        Intrinsics.m151743i(passwordChangeEnterPasswordForgotResponse, "with(json.asJsonObject) …ass.java)\n        }\n    }");
        return passwordChangeEnterPasswordForgotResponse;
    }
}
