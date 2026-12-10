package ru.yoomoney.sdk.auth.api.account.passwordChange.deserializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.account.emailChange.deserializer.C26143a;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailResendErrorResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailResendSuccessResponse;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/passwordChange/deserializer/ConfirmEmailResendResponseDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmEmailResendResponse;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ConfirmEmailResendResponseDeserializer implements JsonDeserializer<PasswordChangeConfirmEmailResendResponse> {
    @Override // com.google.gson.JsonDeserializer
    @NotNull
    public PasswordChangeConfirmEmailResendResponse deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) {
        PasswordChangeConfirmEmailResendResponse passwordChangeConfirmEmailResendResponse = (PasswordChangeConfirmEmailResendResponse) context.mo87122a(json, C26143a.m166006a(json, "json", typeOfT, "typeOfT", context, "context", "error") ? PasswordChangeConfirmEmailResendErrorResponse.class : PasswordChangeConfirmEmailResendSuccessResponse.class);
        Intrinsics.m151743i(passwordChangeConfirmEmailResendResponse, "with(json.asJsonObject) …ass.java)\n        }\n    }");
        return passwordChangeConfirmEmailResendResponse;
    }
}
