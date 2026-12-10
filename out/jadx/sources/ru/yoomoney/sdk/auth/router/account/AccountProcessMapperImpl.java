package ru.yoomoney.sdk.auth.router.account;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Process;
import ru.yoomoney.sdk.auth.api.ProcessKt;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailConfirmEmail;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailConfirmPhone;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailEnterPassword;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailFailure;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailProcess;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailSetEmail;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailSuccess;
import ru.yoomoney.sdk.auth.api.account.model.ChangePasswordConfirmEmail;
import ru.yoomoney.sdk.auth.api.account.model.ChangePasswordConfirmPhone;
import ru.yoomoney.sdk.auth.api.account.model.ChangePasswordEnterPassword;
import ru.yoomoney.sdk.auth.api.account.model.ChangePasswordFailure;
import ru.yoomoney.sdk.auth.api.account.model.ChangePasswordProcess;
import ru.yoomoney.sdk.auth.api.account.model.ChangePasswordSetPassword;
import ru.yoomoney.sdk.auth.api.account.model.ChangePasswordSuccess;
import ru.yoomoney.sdk.auth.api.account.model.ChangePhoneConfirmPhone;
import ru.yoomoney.sdk.auth.api.account.model.ChangePhoneFailure;
import ru.yoomoney.sdk.auth.api.account.model.ChangePhoneProcess;
import ru.yoomoney.sdk.auth.api.account.model.ChangePhoneSetPhone;
import ru.yoomoney.sdk.auth.api.account.model.ChangePhoneSuccess;
import ru.yoomoney.sdk.auth.api.model.Account;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;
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

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/router/account/AccountProcessMapperImpl;", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "()V", "fromChangeEmail", "Landroid/os/Bundle;", "process", "Lru/yoomoney/sdk/auth/api/account/model/ChangeEmailProcess;", "fromChangePassword", "Lru/yoomoney/sdk/auth/api/account/model/ChangePasswordProcess;", "fromChangePhone", "Lru/yoomoney/sdk/auth/api/account/model/ChangePhoneProcess;", "fromPasswordRecovery", "Lru/yoomoney/sdk/auth/api/passwordRecovery/model/PasswordRecoveryProcess;", "toBundle", "Lru/yoomoney/sdk/auth/api/Process;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AccountProcessMapperImpl implements ProcessMapper {
    private final Bundle fromChangeEmail(ChangeEmailProcess process) {
        if (process instanceof ChangeEmailConfirmEmail) {
            ChangeEmailConfirmEmail changeEmailConfirmEmail = (ChangeEmailConfirmEmail) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("secretLength", Integer.valueOf(changeEmailConfirmEmail.getSecretLength())), TuplesKt.m150704a("nextResendFrom", changeEmailConfirmEmail.getNextResendFrom()), TuplesKt.m150704a("expireAt", process.getExpireAt()), TuplesKt.m150704a("email", changeEmailConfirmEmail.getEmail()), TuplesKt.m150704a("isCurrentUserAccountEmail", Boolean.valueOf(changeEmailConfirmEmail.isCurrentUserAccountEmail())));
        }
        if (process instanceof ChangeEmailConfirmPhone) {
            ChangeEmailConfirmPhone changeEmailConfirmPhone = (ChangeEmailConfirmPhone) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("secretLength", Integer.valueOf(changeEmailConfirmPhone.getSecretLength())), TuplesKt.m150704a("nextResendFrom", changeEmailConfirmPhone.getNextResendFrom()), TuplesKt.m150704a("phone", changeEmailConfirmPhone.getPhone()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof ChangeEmailEnterPassword) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("account", null), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof ChangeEmailSetEmail) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof ChangeEmailSuccess) {
            return BundleKt.m27422b(TuplesKt.m150704a("account", ((ChangeEmailSuccess) process).getAccount()), TuplesKt.m150704a("processTypeCode", Integer.valueOf(ProcessKt.toProcessType(process).ordinal())));
        }
        return process instanceof ChangeEmailFailure ? BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("processError", ((ChangeEmailFailure) process).getError())) : BundleKt.m27422b(TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
    }

    private final Bundle fromChangePassword(ChangePasswordProcess process) {
        if (process instanceof ChangePasswordConfirmEmail) {
            ChangePasswordConfirmEmail changePasswordConfirmEmail = (ChangePasswordConfirmEmail) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("secretLength", Integer.valueOf(changePasswordConfirmEmail.getSecretLength())), TuplesKt.m150704a("nextResendFrom", changePasswordConfirmEmail.getNextResendFrom()), TuplesKt.m150704a("expireAt", process.getExpireAt()), TuplesKt.m150704a("email", changePasswordConfirmEmail.getEmail()));
        }
        if (process instanceof ChangePasswordConfirmPhone) {
            ChangePasswordConfirmPhone changePasswordConfirmPhone = (ChangePasswordConfirmPhone) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("secretLength", Integer.valueOf(changePasswordConfirmPhone.getSecretLength())), TuplesKt.m150704a("nextResendFrom", changePasswordConfirmPhone.getNextResendFrom()), TuplesKt.m150704a("phone", changePasswordConfirmPhone.getPhone()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof ChangePasswordSetPassword) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof ChangePasswordEnterPassword) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("account", null), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (process instanceof ChangePasswordSuccess) {
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("account", ((ChangePasswordSuccess) process).getAccount()), TuplesKt.m150704a("processTypeCode", Integer.valueOf(ProcessKt.toProcessType(process).ordinal())));
        }
        return process instanceof ChangePasswordFailure ? BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("processError", ((ChangePasswordFailure) process).getError())) : BundleKt.m27422b(TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
    }

    private final Bundle fromChangePhone(ChangePhoneProcess process) {
        CountryCallingCode[] countryCallingCodeArr;
        if (process instanceof ChangePhoneConfirmPhone) {
            ChangePhoneConfirmPhone changePhoneConfirmPhone = (ChangePhoneConfirmPhone) process;
            return BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("secretLength", Integer.valueOf(changePhoneConfirmPhone.getSecretLength())), TuplesKt.m150704a("nextResendFrom", changePhoneConfirmPhone.getNextResendFrom()), TuplesKt.m150704a("phone", changePhoneConfirmPhone.getPhone()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        if (!(process instanceof ChangePhoneSetPhone)) {
            if (process instanceof ChangePhoneSuccess) {
                return BundleKt.m27422b(TuplesKt.m150704a("account", ((ChangePhoneSuccess) process).getAccount()), TuplesKt.m150704a("processTypeCode", Integer.valueOf(ProcessKt.toProcessType(process).ordinal())));
            }
            return process instanceof ChangePhoneFailure ? BundleKt.m27422b(TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a("processError", ((ChangePhoneFailure) process).getError())) : BundleKt.m27422b(TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
        }
        List<CountryCallingCode> countryCallingCodes = ((ChangePhoneSetPhone) process).getCountryCallingCodes();
        if (countryCallingCodes != null) {
            Object[] array = countryCallingCodes.toArray(new CountryCallingCode[0]);
            Intrinsics.m151742h(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            countryCallingCodeArr = (CountryCallingCode[]) array;
        } else {
            countryCallingCodeArr = null;
        }
        return BundleKt.m27422b(TuplesKt.m150704a("countryCodes", countryCallingCodeArr), TuplesKt.m150704a("processType", ProcessKt.toProcessType(process)), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, process.getId()), TuplesKt.m150704a("expireAt", process.getExpireAt()));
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
        if (process instanceof ChangeEmailProcess) {
            return fromChangeEmail((ChangeEmailProcess) process);
        }
        if (process instanceof ChangePhoneProcess) {
            return fromChangePhone((ChangePhoneProcess) process);
        }
        if (process instanceof ChangePasswordProcess) {
            return fromChangePassword((ChangePasswordProcess) process);
        }
        if (process instanceof PasswordRecoveryProcess) {
            return fromPasswordRecovery((PasswordRecoveryProcess) process);
        }
        throw new IllegalArgumentException("unknown process: " + process);
    }
}
