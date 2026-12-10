package ru.yoomoney.sdk.auth.router.auth;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.Process;
import ru.yoomoney.sdk.auth.api.ProcessKt;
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
import ru.yoomoney.sdk.auth.api.login.model.LoginProcess;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessAcquireAuthorization;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessChooseAccount;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessConfirmEmail;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessConfirmPhone;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessEnterIdentifier;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessEnterPassword;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessFailure;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessSuccess;
import ru.yoomoney.sdk.auth.api.migration.model.EmailInputSuggestions;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcess;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessAcquireAuthorization;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessConfirmEmail;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessConfirmPhone;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessFailure;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSetEmail;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSetPassword;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSetPhone;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSetYandexToken;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSuccess;
import ru.yoomoney.sdk.auth.api.migration.model.PhoneInputRaw;
import ru.yoomoney.sdk.auth.api.migration.model.PhoneInputSuggestions;
import ru.yoomoney.sdk.auth.api.model.Account;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;
import ru.yoomoney.sdk.auth.api.model.Suggestion;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcess;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessChooseAccount;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessConfirmEmail;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessConfirmPhone;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessEnterPhone;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessFailure;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessSetPassword;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessSuccess;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.auth.router.ProcessMapper;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/router/auth/AuthProcessMapperImpl;", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "()V", "fromEnrollment", "Landroid/os/Bundle;", "process", "Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "fromLogin", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "fromMigration", "Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcess;", "fromPasswordRecovery", "Lru/yoomoney/sdk/auth/api/passwordRecovery/model/PasswordRecoveryProcess;", "toBundle", "Lru/yoomoney/sdk/auth/api/Process;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthProcessMapperImpl implements ProcessMapper {
    private final Bundle fromEnrollment(EnrollmentProcess process) {
        CountryCallingCode[] countryCallingCodeArr;
        if (process instanceof EnrollmentProcessSetPhone) {
            EnrollmentProcessSetPhone enrollmentProcessSetPhone = (EnrollmentProcessSetPhone) process;
            List<CountryCallingCode> countryCallingCodes = enrollmentProcessSetPhone.getCountryCallingCodes();
            if (countryCallingCodes != null) {
                Object[] array = countryCallingCodes.toArray(new CountryCallingCode[0]);
                Intrinsics.m151742h(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                countryCallingCodeArr = (CountryCallingCode[]) array;
            } else {
                countryCallingCodeArr = null;
            }
            return BundleKt.m27422b(TuplesKt.m150704a("countryCodes", countryCallingCodeArr), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()), TuplesKt.m150704a("prefilledPhone", enrollmentProcessSetPhone.getPrefilledPhone()));
        }
        if (process instanceof EnrollmentProcessConfirmPhone) {
            EnrollmentProcessConfirmPhone enrollmentProcessConfirmPhone = (EnrollmentProcessConfirmPhone) process;
            return BundleKt.m27422b(TuplesKt.m150704a("secretLength", Integer.valueOf(enrollmentProcessConfirmPhone.getSecretLength())), TuplesKt.m150704a("nextResendFrom", enrollmentProcessConfirmPhone.getNextResendFrom()), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("phone", enrollmentProcessConfirmPhone.getPhone()), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof EnrollmentProcessConfirmEmail) {
            EnrollmentProcessConfirmEmail enrollmentProcessConfirmEmail = (EnrollmentProcessConfirmEmail) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("secretLength", Integer.valueOf(enrollmentProcessConfirmEmail.getSecretLength())), TuplesKt.m150704a("nextResendFrom", enrollmentProcessConfirmEmail.getNextResendFrom()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof EnrollmentProcessSuggestAccount) {
            Pair pairM150704a = TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId());
            Object[] array2 = ((EnrollmentProcessSuggestAccount) process).getAccounts().toArray(new Account[0]);
            Intrinsics.m151742h(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return BundleKt.m27422b(pairM150704a, TuplesKt.m150704a("accounts", array2), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof EnrollmentProcessSetPassword) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()), TuplesKt.m150704a("isEmailSet", Boolean.valueOf(((EnrollmentProcessSetPassword) process).isEmailSet())));
        }
        if (process instanceof EnrollmentProcessSetEmail) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()), TuplesKt.m150704a("prefilledEmail", ((EnrollmentProcessSetEmail) process).getPrefilledEmail()));
        }
        if (process instanceof EnrollmentProcessAcquireAuthorization) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()));
        }
        if (process instanceof EnrollmentProcessSuccess) {
            EnrollmentProcessSuccess enrollmentProcessSuccess = (EnrollmentProcessSuccess) process;
            return BundleKt.m27422b(TuplesKt.m150704a(YooMoneyAuth.KEY_ACCESS_TOKEN, enrollmentProcessSuccess.getAccessToken()), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("bindSocialAccountResult", enrollmentProcessSuccess.getBindSocialAccountResult()));
        }
        if (process instanceof EnrollmentProcessFailure) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("processError", ((EnrollmentProcessFailure) process).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final Bundle fromLogin(LoginProcess process) {
        if (process instanceof LoginProcessEnterIdentifier) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof LoginProcessConfirmPhone) {
            LoginProcessConfirmPhone loginProcessConfirmPhone = (LoginProcessConfirmPhone) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("secretLength", Integer.valueOf(loginProcessConfirmPhone.getSecretLength())), TuplesKt.m150704a("nextResendFrom", loginProcessConfirmPhone.getNextResendFrom()), TuplesKt.m150704a("phone", loginProcessConfirmPhone.getPhone()), TuplesKt.m150704a("nextResendFrom", loginProcessConfirmPhone.getNextResendFrom()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof LoginProcessConfirmEmail) {
            LoginProcessConfirmEmail loginProcessConfirmEmail = (LoginProcessConfirmEmail) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("secretLength", Integer.valueOf(loginProcessConfirmEmail.getSecretLength())), TuplesKt.m150704a("nextResendFrom", loginProcessConfirmEmail.getNextResendFrom()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof LoginProcessEnterPassword) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("account", ((LoginProcessEnterPassword) process).getAccount()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof LoginProcessChooseAccount) {
            Pair pairM150704a = TuplesKt.m150704a("processType", ProcessKt.toProcessType(process));
            Pair pairM150704a2 = TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId());
            Object[] array = ((LoginProcessChooseAccount) process).getAccounts().toArray(new Account[0]);
            Intrinsics.m151742h(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return BundleKt.m27422b(pairM150704a, pairM150704a2, TuplesKt.m150704a("accounts", array), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof LoginProcessAcquireAuthorization) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("applicationInfo", ((LoginProcessAcquireAuthorization) process).getApplicationInfo()));
        }
        if (!(process instanceof LoginProcessSuccess)) {
            return process instanceof LoginProcessFailure ? BundleKt.m27422b(TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("processError", ((LoginProcessFailure) process).getError())) : BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        LoginProcessSuccess loginProcessSuccess = (LoginProcessSuccess) process;
        return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a(YooMoneyAuth.KEY_ACCESS_TOKEN, loginProcessSuccess.getAccessToken()), TuplesKt.m150704a("bindSocialAccountResult", loginProcessSuccess.getBindSocialAccountResult()));
    }

    private final Bundle fromMigration(MigrationProcess process) {
        List<Suggestion> listN;
        CountryCallingCode[] countryCallingCodeArr;
        List<Suggestion> items;
        List<CountryCallingCode> countryCallingCodes;
        if (process instanceof MigrationProcessSetPhone) {
            MigrationProcessSetPhone migrationProcessSetPhone = (MigrationProcessSetPhone) process;
            PhoneInputRaw raw = migrationProcessSetPhone.getInputType().getRaw();
            Suggestion[] suggestionArr = null;
            if (raw == null || (countryCallingCodes = raw.getCountryCallingCodes()) == null) {
                countryCallingCodeArr = null;
            } else {
                Object[] array = countryCallingCodes.toArray(new CountryCallingCode[0]);
                Intrinsics.m151742h(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                countryCallingCodeArr = (CountryCallingCode[]) array;
            }
            Pair pairM150704a = TuplesKt.m150704a("countryCodes", countryCallingCodeArr);
            PhoneInputSuggestions suggestion = migrationProcessSetPhone.getInputType().getSuggestion();
            if (suggestion != null && (items = suggestion.getItems()) != null) {
                Object[] array2 = items.toArray(new Suggestion[0]);
                Intrinsics.m151742h(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                suggestionArr = (Suggestion[]) array2;
            }
            return BundleKt.m27422b(pairM150704a, TuplesKt.m150704a("suggestions", suggestionArr), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof MigrationProcessConfirmPhone) {
            MigrationProcessConfirmPhone migrationProcessConfirmPhone = (MigrationProcessConfirmPhone) process;
            return BundleKt.m27422b(TuplesKt.m150704a("secretLength", Integer.valueOf(migrationProcessConfirmPhone.getSecretLength())), TuplesKt.m150704a("nextResendFrom", migrationProcessConfirmPhone.getNextResendFrom()), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("phone", migrationProcessConfirmPhone.getPhone()), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof MigrationProcessSetPassword) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()), TuplesKt.m150704a("isEmailSet", Boolean.valueOf(((MigrationProcessSetPassword) process).isEmailSet())));
        }
        if (process instanceof MigrationProcessConfirmEmail) {
            MigrationProcessConfirmEmail migrationProcessConfirmEmail = (MigrationProcessConfirmEmail) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("secretLength", Integer.valueOf(migrationProcessConfirmEmail.getSecretLength())), TuplesKt.m150704a("nextResendFrom", migrationProcessConfirmEmail.getNextResendFrom()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof MigrationProcessSetEmail) {
            Pair pairM150704a2 = TuplesKt.m150704a("processType", ProcessKt.toProcessType(process));
            Pair pairM150704a3 = TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId());
            EmailInputSuggestions suggestion2 = ((MigrationProcessSetEmail) process).getInputType().getSuggestion();
            if (suggestion2 == null || (listN = suggestion2.getItems()) == null) {
                listN = CollectionsKt.m151042n();
            }
            Object[] array3 = listN.toArray(new Suggestion[0]);
            Intrinsics.m151742h(array3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return BundleKt.m27422b(pairM150704a2, pairM150704a3, TuplesKt.m150704a("suggestions", array3), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof MigrationProcessSuccess) {
            MigrationProcessSuccess migrationProcessSuccess = (MigrationProcessSuccess) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a(YooMoneyAuth.KEY_ACCESS_TOKEN, migrationProcessSuccess.getAccessToken()), TuplesKt.m150704a("bindSocialAccountResult", migrationProcessSuccess.getBindSocialAccountResult()));
        }
        if (process instanceof MigrationProcessAcquireAuthorization) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("applicationInfo", ((MigrationProcessAcquireAuthorization) process).getApplicationInfo()));
        }
        if (process instanceof MigrationProcessSetYandexToken) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof MigrationProcessFailure) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("processError", ((MigrationProcessFailure) process).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final Bundle fromPasswordRecovery(PasswordRecoveryProcess process) {
        if (process instanceof PasswordRecoveryProcessEnterPhone) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("countryCodes", new CountryCallingCode[0]), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof PasswordRecoveryProcessChooseAccount) {
            Pair pairM150704a = TuplesKt.m150704a("processType", ProcessKt.toProcessType(process));
            Pair pairM150704a2 = TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId());
            Object[] array = ((PasswordRecoveryProcessChooseAccount) process).getAccounts().toArray(new Account[0]);
            Intrinsics.m151742h(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return BundleKt.m27422b(pairM150704a, pairM150704a2, TuplesKt.m150704a("accounts", array), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof PasswordRecoveryProcessConfirmPhone) {
            PasswordRecoveryProcessConfirmPhone passwordRecoveryProcessConfirmPhone = (PasswordRecoveryProcessConfirmPhone) process;
            return BundleKt.m27422b(TuplesKt.m150704a("secretLength", Integer.valueOf(passwordRecoveryProcessConfirmPhone.getSecretLength())), TuplesKt.m150704a("nextResendFrom", passwordRecoveryProcessConfirmPhone.getNextResendFrom()), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("phone", passwordRecoveryProcessConfirmPhone.getPhone()), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof PasswordRecoveryProcessConfirmEmail) {
            PasswordRecoveryProcessConfirmEmail passwordRecoveryProcessConfirmEmail = (PasswordRecoveryProcessConfirmEmail) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("secretLength", Integer.valueOf(passwordRecoveryProcessConfirmEmail.getSecretLength())), TuplesKt.m150704a("nextResendFrom", passwordRecoveryProcessConfirmEmail.getNextResendFrom()), TuplesKt.m150704a("expireAt", process.getExpireAt()), TuplesKt.m150704a("email", passwordRecoveryProcessConfirmEmail.getEmail()));
        }
        if (process instanceof PasswordRecoveryProcessSetPassword) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()), TuplesKt.m150704a("isEmailSet", Boolean.FALSE));
        }
        if (process instanceof PasswordRecoveryProcessFailure) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("processError", ((PasswordRecoveryProcessFailure) process).getError()));
        }
        if (process instanceof PasswordRecoveryProcessSuccess) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()), TuplesKt.m150704a("passwordRecoverySuccess", Boolean.TRUE));
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // ru.yoomoney.sdk.auth.router.ProcessMapper
    @NotNull
    public Bundle toBundle(@NotNull Process process) {
        Intrinsics.m151744j(process, "process");
        if (process instanceof EnrollmentProcess) {
            return fromEnrollment((EnrollmentProcess) process);
        }
        if (process instanceof LoginProcess) {
            return fromLogin((LoginProcess) process);
        }
        if (process instanceof MigrationProcess) {
            return fromMigration((MigrationProcess) process);
        }
        if (process instanceof PasswordRecoveryProcess) {
            return fromPasswordRecovery((PasswordRecoveryProcess) process);
        }
        throw new IllegalArgumentException("unknown process: " + process);
    }
}
