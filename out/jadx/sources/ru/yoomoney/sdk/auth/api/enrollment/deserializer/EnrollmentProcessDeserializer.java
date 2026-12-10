package ru.yoomoney.sdk.auth.api.enrollment.deserializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.UpdateRequiredException;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcess;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessAcquireAuthorization;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessConfirmEmail;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessConfirmPhone;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessFailure;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSetEmail;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSetPassword;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSetPhone;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSuccess;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSuggestAccount;
import ru.yoomoney.sdk.auth.api.enrollment.model.Step;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/enrollment/deserializer/EnrollmentProcessDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentProcessDeserializer implements JsonDeserializer<EnrollmentProcess> {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Step.values().length];
            iArr[Step.SET_PHONE.ordinal()] = 1;
            iArr[Step.CONFIRM_PHONE.ordinal()] = 2;
            iArr[Step.SET_PASSWORD.ordinal()] = 3;
            iArr[Step.SUGGEST_ACCOUNT.ordinal()] = 4;
            iArr[Step.SET_EMAIL.ordinal()] = 5;
            iArr[Step.CONFIRM_EMAIL.ordinal()] = 6;
            iArr[Step.ACQUIRE_AUTHORIZATION.ordinal()] = 7;
            iArr[Step.ENROLLMENT_FAILURE.ordinal()] = 8;
            iArr[Step.ENROLLMENT_SUCCESS.ordinal()] = 9;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.google.gson.JsonDeserializer
    @NotNull
    public EnrollmentProcess deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) throws UpdateRequiredException {
        Object objMo87122a;
        String str;
        Type type;
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(typeOfT, "typeOfT");
        Intrinsics.m151744j(context, "context");
        Step step = (Step) context.mo87122a(json.m87124e().m87131o("step"), Step.class);
        switch (step == null ? -1 : WhenMappings.$EnumSwitchMapping$0[step.ordinal()]) {
            case 1:
                objMo87122a = context.mo87122a(json, EnrollmentProcessSetPhone.class);
                str = "context.deserialize(json…cessSetPhone::class.java)";
                Intrinsics.m151743i(objMo87122a, str);
                return (EnrollmentProcess) objMo87122a;
            case 2:
                type = EnrollmentProcessConfirmPhone.class;
                objMo87122a = context.mo87122a(json, type);
                Intrinsics.m151743i(objMo87122a, "context.deserialize(\n   …:class.java\n            )");
                return (EnrollmentProcess) objMo87122a;
            case 3:
                objMo87122a = context.mo87122a(json, EnrollmentProcessSetPassword.class);
                str = "context.deserialize(json…sSetPassword::class.java)";
                Intrinsics.m151743i(objMo87122a, str);
                return (EnrollmentProcess) objMo87122a;
            case 4:
                type = EnrollmentProcessSuggestAccount.class;
                objMo87122a = context.mo87122a(json, type);
                Intrinsics.m151743i(objMo87122a, "context.deserialize(\n   …:class.java\n            )");
                return (EnrollmentProcess) objMo87122a;
            case 5:
                objMo87122a = context.mo87122a(json, EnrollmentProcessSetEmail.class);
                str = "context.deserialize(json…cessSetEmail::class.java)";
                Intrinsics.m151743i(objMo87122a, str);
                return (EnrollmentProcess) objMo87122a;
            case 6:
                type = EnrollmentProcessConfirmEmail.class;
                objMo87122a = context.mo87122a(json, type);
                Intrinsics.m151743i(objMo87122a, "context.deserialize(\n   …:class.java\n            )");
                return (EnrollmentProcess) objMo87122a;
            case 7:
                type = EnrollmentProcessAcquireAuthorization.class;
                objMo87122a = context.mo87122a(json, type);
                Intrinsics.m151743i(objMo87122a, "context.deserialize(\n   …:class.java\n            )");
                return (EnrollmentProcess) objMo87122a;
            case 8:
                type = EnrollmentProcessFailure.class;
                objMo87122a = context.mo87122a(json, type);
                Intrinsics.m151743i(objMo87122a, "context.deserialize(\n   …:class.java\n            )");
                return (EnrollmentProcess) objMo87122a;
            case 9:
                type = EnrollmentProcessSuccess.class;
                objMo87122a = context.mo87122a(json, type);
                Intrinsics.m151743i(objMo87122a, "context.deserialize(\n   …:class.java\n            )");
                return (EnrollmentProcess) objMo87122a;
            default:
                throw new UpdateRequiredException();
        }
    }
}
