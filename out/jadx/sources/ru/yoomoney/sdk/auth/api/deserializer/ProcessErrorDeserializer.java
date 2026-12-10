package ru.yoomoney.sdk.auth.api.deserializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.UpdateRequiredException;
import ru.yoomoney.sdk.auth.api.model.ErrorAccountForRecoveryNotFound;
import ru.yoomoney.sdk.auth.api.model.ErrorAccountNotFound;
import ru.yoomoney.sdk.auth.api.model.ErrorCodeExpired;
import ru.yoomoney.sdk.auth.api.model.ErrorContactTechnicalSupport;
import ru.yoomoney.sdk.auth.api.model.ErrorEmailAlreadyTaken;
import ru.yoomoney.sdk.auth.api.model.ErrorEmailQuarantined;
import ru.yoomoney.sdk.auth.api.model.ErrorFraudSuspected;
import ru.yoomoney.sdk.auth.api.model.ErrorInvalidCode;
import ru.yoomoney.sdk.auth.api.model.ErrorInvalidOauthSecret;
import ru.yoomoney.sdk.auth.api.model.ErrorInvalidPassword;
import ru.yoomoney.sdk.auth.api.model.ErrorInvalidPasswordOrAccount;
import ru.yoomoney.sdk.auth.api.model.ErrorMaxSucceededPasswordAttemptsReached;
import ru.yoomoney.sdk.auth.api.model.ErrorMaxWrongPasswordAttemptsReached;
import ru.yoomoney.sdk.auth.api.model.ErrorOauthAccountNotConnected;
import ru.yoomoney.sdk.auth.api.model.ErrorPasswordRequirementsViolated;
import ru.yoomoney.sdk.auth.api.model.ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail;
import ru.yoomoney.sdk.auth.api.model.ErrorPhoneIsSameAsCurrent;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ErrorSocialAccountAlreadyBound;
import ru.yoomoney.sdk.auth.api.model.ErrorTooFrequentlyResend;
import ru.yoomoney.sdk.auth.api.model.ErrorTooManyLinkedAccountsToPhone;
import ru.yoomoney.sdk.auth.api.model.ErrorType;
import ru.yoomoney.sdk.auth.api.model.ErrorUserTemporaryBanned;
import ru.yoomoney.sdk.auth.api.model.NotNeedMigration;
import ru.yoomoney.sdk.auth.api.model.NotRegistered;
import ru.yoomoney.sdk.auth.api.model.ProcessError;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/deserializer/ProcessErrorDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ProcessErrorDeserializer implements JsonDeserializer<ProcessError> {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorType.values().length];
            iArr[ErrorType.PASSWORD_REQUIREMENTS_VIOLATED.ordinal()] = 1;
            iArr[ErrorType.TOO_FREQUENTLY_RESEND.ordinal()] = 2;
            iArr[ErrorType.FRAUD_SUSPECTED.ordinal()] = 3;
            iArr[ErrorType.EMAIL_QUARANTINED.ordinal()] = 4;
            iArr[ErrorType.EMAIL_ALREADY_TAKEN.ordinal()] = 5;
            iArr[ErrorType.CODE_EXPIRED.ordinal()] = 6;
            iArr[ErrorType.INVALID_CODE.ordinal()] = 7;
            iArr[ErrorType.INVALID_PASSWORD_OR_ACCOUNT.ordinal()] = 8;
            iArr[ErrorType.TEMPORARY_BANNED.ordinal()] = 9;
            iArr[ErrorType.TOO_MANY_ACCOUNTS.ordinal()] = 10;
            iArr[ErrorType.PROCESSING_REQUEST.ordinal()] = 11;
            iArr[ErrorType.NOT_NEED_MIGRATION.ordinal()] = 12;
            iArr[ErrorType.NOT_REGISTERED.ordinal()] = 13;
            iArr[ErrorType.CONTACT_TECHNICAL_SUPPORT.ordinal()] = 14;
            iArr[ErrorType.INVALID_PASSWORD.ordinal()] = 15;
            iArr[ErrorType.ACCOUNT_NOT_FOUND.ordinal()] = 16;
            iArr[ErrorType.MAX_WRONG_PASSWORD_ATTEMPTS_REACHED.ordinal()] = 17;
            iArr[ErrorType.MAX_SUCCEEDED_PASSWORD_ATTEMPTS_REACHED.ordinal()] = 18;
            iArr[ErrorType.PHONE_IS_SAME_AS_CURRENT.ordinal()] = 19;
            iArr[ErrorType.PHONE_IS_ALREADY_ASSIGNED_TO_ACCOUNT_WITHOUT_EMAIL.ordinal()] = 20;
            iArr[ErrorType.ACCOUNT_FOR_RECOVERY_NOT_FOUND.ordinal()] = 21;
            iArr[ErrorType.OAUTH_ACCOUNT_NOT_CONNECTED.ordinal()] = 22;
            iArr[ErrorType.INVALID_OAUTH_SECRET.ordinal()] = 23;
            iArr[ErrorType.SOCIAL_ACCOUNT_ALREADY_BOUND.ordinal()] = 24;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.google.gson.JsonDeserializer
    @NotNull
    public ProcessError deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) throws UpdateRequiredException {
        Type type;
        Object objMo87122a;
        String str;
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(typeOfT, "typeOfT");
        Intrinsics.m151744j(context, "context");
        ErrorType errorType = (ErrorType) context.mo87122a(json.m87124e().m87131o("type"), ErrorType.class);
        switch (errorType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[errorType.ordinal()]) {
            case 1:
                type = ErrorPasswordRequirementsViolated.class;
                objMo87122a = context.mo87122a(json, type);
                str = "context.deserialize(\n   …:class.java\n            )";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 2:
                type = ErrorTooFrequentlyResend.class;
                objMo87122a = context.mo87122a(json, type);
                str = "context.deserialize(\n   …:class.java\n            )";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 3:
                return ErrorFraudSuspected.INSTANCE;
            case 4:
                return ErrorEmailQuarantined.INSTANCE;
            case 5:
                return ErrorEmailAlreadyTaken.INSTANCE;
            case 6:
                objMo87122a = context.mo87122a(json, ErrorCodeExpired.class);
                str = "context.deserialize(json…rCodeExpired::class.java)";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 7:
                objMo87122a = context.mo87122a(json, ErrorInvalidCode.class);
                str = "context.deserialize(json…rInvalidCode::class.java)";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 8:
                type = ErrorInvalidPasswordOrAccount.class;
                objMo87122a = context.mo87122a(json, type);
                str = "context.deserialize(\n   …:class.java\n            )";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 9:
                type = ErrorUserTemporaryBanned.class;
                objMo87122a = context.mo87122a(json, type);
                str = "context.deserialize(\n   …:class.java\n            )";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 10:
                type = ErrorTooManyLinkedAccountsToPhone.class;
                objMo87122a = context.mo87122a(json, type);
                str = "context.deserialize(\n   …:class.java\n            )";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 11:
                type = ErrorProcessingRequest.class;
                objMo87122a = context.mo87122a(json, type);
                str = "context.deserialize(\n   …:class.java\n            )";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 12:
                return NotNeedMigration.INSTANCE;
            case 13:
                return NotRegistered.INSTANCE;
            case 14:
                return ErrorContactTechnicalSupport.INSTANCE;
            case 15:
                type = ErrorInvalidPassword.class;
                objMo87122a = context.mo87122a(json, type);
                str = "context.deserialize(\n   …:class.java\n            )";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 16:
                return ErrorAccountNotFound.INSTANCE;
            case 17:
                type = ErrorMaxWrongPasswordAttemptsReached.class;
                objMo87122a = context.mo87122a(json, type);
                str = "context.deserialize(\n   …:class.java\n            )";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 18:
                type = ErrorMaxSucceededPasswordAttemptsReached.class;
                objMo87122a = context.mo87122a(json, type);
                str = "context.deserialize(\n   …:class.java\n            )";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 19:
                return ErrorPhoneIsSameAsCurrent.INSTANCE;
            case 20:
                return ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail.INSTANCE;
            case 21:
                return ErrorAccountForRecoveryNotFound.INSTANCE;
            case 22:
                type = ErrorOauthAccountNotConnected.class;
                objMo87122a = context.mo87122a(json, type);
                str = "context.deserialize(\n   …:class.java\n            )";
                Intrinsics.m151743i(objMo87122a, str);
                return (ProcessError) objMo87122a;
            case 23:
                return ErrorInvalidOauthSecret.INSTANCE;
            case 24:
                return ErrorSocialAccountAlreadyBound.INSTANCE;
            default:
                throw new UpdateRequiredException();
        }
    }
}
