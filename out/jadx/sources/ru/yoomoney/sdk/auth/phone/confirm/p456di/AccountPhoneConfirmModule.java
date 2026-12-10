package ru.yoomoney.sdk.auth.phone.confirm.p456di;

import androidx.fragment.app.Fragment;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirm;
import ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirmFragment;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneForgotCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneResendCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneForgotCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneResendCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneForgotCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneResendCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneResendCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.impl.AccountPhoneConfirmCommandProcessor;
import ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J^\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/di/AccountPhoneConfirmModule;", "", "()V", "providePhoneConfirmFragment", "Landroidx/fragment/app/Fragment;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "phoneChangeRepository", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AccountPhoneConfirmModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.di.AccountPhoneConfirmModule$a */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class C26681a extends FunctionReferenceImpl implements Function2<Command<?, ? extends PhoneConfirm.Action>, Continuation<? super PhoneConfirm.Action>, Object>, SuspendFunction {
        public C26681a(AccountPhoneConfirmCommandProcessor accountPhoneConfirmCommandProcessor) {
            super(2, accountPhoneConfirmCommandProcessor, AccountPhoneConfirmCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AccountPhoneConfirmCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment providePhoneConfirmFragment(@NotNull EmailChangeRepository emailChangeRepository, @NotNull PhoneChangeRepository phoneChangeRepository, @NotNull PasswordChangeRepository passwordChangeRepository, @NotNull PasswordRecoveryRepository passwordRecoveryRepository, @NotNull Lazy<Config> lazyConfig, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull ResultData resultData, @NotNull ServerTimeRepository serverTimeRepository) {
        Intrinsics.m151744j(emailChangeRepository, "emailChangeRepository");
        Intrinsics.m151744j(phoneChangeRepository, "phoneChangeRepository");
        Intrinsics.m151744j(passwordChangeRepository, "passwordChangeRepository");
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        return new PhoneConfirmFragment(CodeKt.m167210f("AccountPhoneConfirm", TripleBuildersKt.m167276a(new PhoneConfirm.State.Content(null, false, null, null, 15, null)), new PhoneConfirmBusinessLogic(serverTimeRepository, null), new C26681a(new AccountPhoneConfirmCommandProcessor(new ChangeEmailConfirmPhoneCommandExecutor(emailChangeRepository), new ChangeEmailConfirmPhoneResendCommandExecutor(emailChangeRepository), new ChangeEmailConfirmPhoneForgotCommandExecutor(emailChangeRepository), new ChangePhoneConfirmPhoneCommandExecutor(phoneChangeRepository), new ChangePhoneConfirmPhoneResendCommandExecutor(phoneChangeRepository), new ChangePhoneConfirmPhoneForgotCommandExecutor(phoneChangeRepository), new ChangePasswordConfirmPhoneCommandExecutor(passwordChangeRepository), new ChangePasswordConfirmPhoneResendCommandExecutor(passwordChangeRepository), new ChangePasswordConfirmPhoneForgotCommandExecutor(passwordChangeRepository), new PasswordRecoveryConfirmPhoneCommandExecutor(passwordRecoveryRepository), new PasswordRecoveryConfirmPhoneResendCommandExecutor(passwordRecoveryRepository)))), lazyConfig, resultData, router, processMapper, resourceMapper, serverTimeRepository);
    }
}
