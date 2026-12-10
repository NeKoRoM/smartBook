package ru.yoomoney.sdk.auth.email.confirm.p443di;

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
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.email.confirm.EmailConfirm;
import ru.yoomoney.sdk.auth.email.confirm.EmailConfirmFragment;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmCommandExecutor;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmEmailForgotCommandExecutor;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmResendCommandExecutor;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmCommandExecutor;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmEmailForgotCommandExecutor;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmResendCommandExecutor;
import ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailCommandExecutor;
import ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailResendCommandExecutor;
import ru.yoomoney.sdk.auth.email.confirm.impl.AccountEmailConfirmCommandProcessor;
import ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JN\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/di/AccountEmailConfirmModule;", "", "()V", "provideEmailConfirmFragment", "Landroidx/fragment/app/Fragment;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AccountEmailConfirmModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.di.AccountEmailConfirmModule$a */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class C26369a extends FunctionReferenceImpl implements Function2<Command<?, ? extends EmailConfirm.Action>, Continuation<? super EmailConfirm.Action>, Object>, SuspendFunction {
        public C26369a(AccountEmailConfirmCommandProcessor accountEmailConfirmCommandProcessor) {
            super(2, accountEmailConfirmCommandProcessor, AccountEmailConfirmCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AccountEmailConfirmCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideEmailConfirmFragment(@NotNull EmailChangeRepository emailChangeRepository, @NotNull PasswordChangeRepository passwordChangeRepository, @NotNull PasswordRecoveryRepository passwordRecoveryRepository, @NotNull Lazy<Config> lazyConfig, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull ServerTimeRepository serverTimeRepository) {
        Intrinsics.m151744j(emailChangeRepository, "emailChangeRepository");
        Intrinsics.m151744j(passwordChangeRepository, "passwordChangeRepository");
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        return new EmailConfirmFragment(CodeKt.m167210f("AccountEmailConfirm", TripleBuildersKt.m167276a(new EmailConfirm.State.Invalid(null, null, null, false, 0, 31, null)), new EmailConfirmBusinessLogic(serverTimeRepository, null), new C26369a(new AccountEmailConfirmCommandProcessor(new ChangeEmailConfirmCommandExecutor(emailChangeRepository), new ChangeEmailConfirmResendCommandExecutor(emailChangeRepository), new ChangeEmailConfirmEmailForgotCommandExecutor(emailChangeRepository), new ChangePasswordConfirmCommandExecutor(passwordChangeRepository), new ChangePasswordConfirmResendCommandExecutor(passwordChangeRepository), new ChangePasswordConfirmEmailForgotCommandExecutor(passwordChangeRepository), new PasswordRecoveryConfirmEmailCommandExecutor(passwordRecoveryRepository), new PasswordRecoveryConfirmEmailResendCommandExecutor(passwordRecoveryRepository)))), lazyConfig, router, processMapper, resourceMapper, serverTimeRepository);
    }
}
