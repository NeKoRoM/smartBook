package ru.yoomoney.sdk.auth.api.account.emailChange.deserializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.UpdateRequiredException;
import ru.yoomoney.sdk.auth.api.account.emailChange.model.Step;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailConfirmEmail;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailConfirmPhone;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailEnterPassword;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailFailure;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailProcess;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailSetEmail;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailSuccess;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/emailChange/deserializer/ChangeEmailProcessDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lru/yoomoney/sdk/auth/api/account/model/ChangeEmailProcess;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailProcessDeserializer implements JsonDeserializer<ChangeEmailProcess> {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Step.values().length];
            iArr[Step.ENTER_PASSWORD.ordinal()] = 1;
            iArr[Step.CONFIRM_PHONE.ordinal()] = 2;
            iArr[Step.CONFIRM_EMAIL.ordinal()] = 3;
            iArr[Step.SET_EMAIL.ordinal()] = 4;
            iArr[Step.SUCCESS.ordinal()] = 5;
            iArr[Step.FAILURE.ordinal()] = 6;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.google.gson.JsonDeserializer
    @NotNull
    public ChangeEmailProcess deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) throws UpdateRequiredException {
        Object objMo87122a;
        String str;
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(typeOfT, "typeOfT");
        Intrinsics.m151744j(context, "context");
        Step step = (Step) context.mo87122a(json.m87124e().m87131o("step"), Step.class);
        switch (step == null ? -1 : WhenMappings.$EnumSwitchMapping$0[step.ordinal()]) {
            case 1:
                objMo87122a = context.mo87122a(json, ChangeEmailEnterPassword.class);
                str = "context.deserialize(json…nterPassword::class.java)";
                break;
            case 2:
                objMo87122a = context.mo87122a(json, ChangeEmailConfirmPhone.class);
                str = "context.deserialize(json…ConfirmPhone::class.java)";
                break;
            case 3:
                objMo87122a = context.mo87122a(json, ChangeEmailConfirmEmail.class);
                str = "context.deserialize(json…ConfirmEmail::class.java)";
                break;
            case 4:
                objMo87122a = context.mo87122a(json, ChangeEmailSetEmail.class);
                str = "context.deserialize(json…mailSetEmail::class.java)";
                break;
            case 5:
                objMo87122a = context.mo87122a(json, ChangeEmailSuccess.class);
                str = "context.deserialize(json…EmailSuccess::class.java)";
                break;
            case 6:
                objMo87122a = context.mo87122a(json, ChangeEmailFailure.class);
                str = "context.deserialize(json…EmailFailure::class.java)";
                break;
            default:
                throw new UpdateRequiredException();
        }
        Intrinsics.m151743i(objMo87122a, str);
        return (ChangeEmailProcess) objMo87122a;
    }
}
