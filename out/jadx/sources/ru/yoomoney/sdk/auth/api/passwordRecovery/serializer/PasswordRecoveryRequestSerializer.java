package ru.yoomoney.sdk.auth.api.passwordRecovery.serializer;

import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryIdentifierRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryRequest;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/passwordRecovery/serializer/PasswordRecoveryRequestSerializer;", "Lcom/google/gson/JsonSerializer;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryRequest;", "()V", "serialize", "Lcom/google/gson/JsonElement;", "src", "typeOfSrc", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonSerializationContext;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoveryRequestSerializer implements JsonSerializer<PasswordRecoveryRequest> {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PasswordRecoveryRequest.Type.values().length];
            iArr[PasswordRecoveryRequest.Type.IDENTIFIER.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.google.gson.JsonSerializer
    @NotNull
    public JsonElement serialize(@NotNull PasswordRecoveryRequest src, @NotNull Type typeOfSrc, @NotNull JsonSerializationContext context) {
        Intrinsics.m151744j(src, "src");
        Intrinsics.m151744j(typeOfSrc, "typeOfSrc");
        Intrinsics.m151744j(context, "context");
        if (WhenMappings.$EnumSwitchMapping$0[src.getType().ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        JsonElement jsonElementMo87145b = context.mo87145b((PasswordRecoveryIdentifierRequest) src);
        Intrinsics.m151743i(jsonElementMo87145b, "context.serialize(src as…ecoveryIdentifierRequest)");
        return jsonElementMo87145b;
    }
}
