package ru.yoomoney.sdk.auth.api.deserializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.model.ErrorResponse;
import ru.yoomoney.sdk.auth.api.model.IllegalParametersErrorResponse;
import ru.yoomoney.sdk.auth.api.model.InvalidTokenErrorResponse;
import ru.yoomoney.sdk.auth.api.model.RulesViolationErrorResponse;
import ru.yoomoney.sdk.auth.api.model.TechnicalErrorResponse;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/deserializer/ErrorResponseDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lru/yoomoney/sdk/auth/api/model/ErrorResponse;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ErrorResponseDeserializer implements JsonDeserializer<ErrorResponse> {
    @Override // com.google.gson.JsonDeserializer
    @NotNull
    public ErrorResponse deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) {
        Type type;
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(typeOfT, "typeOfT");
        Intrinsics.m151744j(context, "context");
        JsonObject jsonObjectM87124e = json.m87124e().m87131o("error").m87124e();
        String strMo87119h = jsonObjectM87124e.m87131o("type").mo87119h();
        if (strMo87119h != null) {
            int iHashCode = strMo87119h.hashCode();
            if (iHashCode != 681234018) {
                if (iHashCode != 866301289) {
                    if (iHashCode == 1924634080 && strMo87119h.equals("IllegalParameters")) {
                        type = IllegalParametersErrorResponse.class;
                        Object objMo87122a = context.mo87122a(jsonObjectM87124e, type);
                        Intrinsics.m151743i(objMo87122a, "context.deserialize(erro…rrorResponse::class.java)");
                        return (ErrorResponse) objMo87122a;
                    }
                } else if (strMo87119h.equals("RuleViolation")) {
                    type = RulesViolationErrorResponse.class;
                    Object objMo87122a2 = context.mo87122a(jsonObjectM87124e, type);
                    Intrinsics.m151743i(objMo87122a2, "context.deserialize(erro…rrorResponse::class.java)");
                    return (ErrorResponse) objMo87122a2;
                }
            } else if (strMo87119h.equals("InvalidToken")) {
                return InvalidTokenErrorResponse.INSTANCE;
            }
        }
        JsonElement jsonElementM87131o = jsonObjectM87124e.m87131o("retryAfter");
        return new TechnicalErrorResponse(jsonElementM87131o != null ? Long.valueOf(jsonElementM87131o.mo87118g()) : null);
    }
}
