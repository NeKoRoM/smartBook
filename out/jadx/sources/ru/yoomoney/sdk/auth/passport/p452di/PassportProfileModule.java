package ru.yoomoney.sdk.auth.passport.p452di;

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
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.ConfigKt;
import ru.yoomoney.sdk.auth.OauthParams;
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.passport.PassportProfile;
import ru.yoomoney.sdk.auth.passport.PassportProfileFragment;
import ru.yoomoney.sdk.auth.passport.commands.AccountCommandExecutor;
import ru.yoomoney.sdk.auth.passport.commands.ChangeEmailCommandExecutor;
import ru.yoomoney.sdk.auth.passport.commands.ChangePasswordCommandExecutor;
import ru.yoomoney.sdk.auth.passport.commands.ChangePhoneCommandExecutor;
import ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeSberIdCommandExecutor;
import ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeVkIdCommandExecutor;
import ru.yoomoney.sdk.auth.passport.commands.StartBindingSocialAccountCommandExecutor;
import ru.yoomoney.sdk.auth.passport.commands.UnbindSocialAccountCommandExecutor;
import ru.yoomoney.sdk.auth.passport.impl.PassportProfileAnalyticsLogger;
import ru.yoomoney.sdk.auth.passport.impl.PassportProfileBusinessLogic;
import ru.yoomoney.sdk.auth.passport.impl.PassportProfileCommandProcessor;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u008e\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\bH\u0007¨\u0006$"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/di/PassportProfileModule;", "", "()V", "provideProfileFragment", "Landroidx/fragment/app/Fragment;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "accountRepository", "Lru/yoomoney/sdk/auth/api/account/AccountRepository;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "phoneChangeRepository", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "socialAccountRepository", "Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;", "clientAppParams", "Lru/yoomoney/sdk/auth/api/ClientAppParams;", "lazyRemoteConfig", "Lru/yoomoney/sdk/auth/RemoteConfig;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class PassportProfileModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.di.PassportProfileModule$a */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26569a extends FunctionReferenceImpl implements Function2<Command<?, ? extends PassportProfile.Action>, Continuation<? super PassportProfile.Action>, Object>, SuspendFunction {
        public C26569a(PassportProfileCommandProcessor passportProfileCommandProcessor) {
            super(2, passportProfileCommandProcessor, PassportProfileCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((PassportProfileCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideProfileFragment(@NotNull ResultData resultData, @NotNull Lazy<Config> lazyConfig, @NotNull AccountRepository accountRepository, @NotNull EmailChangeRepository emailChangeRepository, @NotNull PhoneChangeRepository phoneChangeRepository, @NotNull PasswordChangeRepository passwordChangeRepository, @NotNull YooProfiler profiler, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @Nullable AnalyticsLogger analyticsLogger, @NotNull ServerTimeRepository serverTimeRepository, @NotNull SocialAccountRepository socialAccountRepository, @NotNull ClientAppParams clientAppParams, @NotNull Lazy<RemoteConfig> lazyRemoteConfig) {
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(accountRepository, "accountRepository");
        Intrinsics.m151744j(emailChangeRepository, "emailChangeRepository");
        Intrinsics.m151744j(phoneChangeRepository, "phoneChangeRepository");
        Intrinsics.m151744j(passwordChangeRepository, "passwordChangeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(socialAccountRepository, "socialAccountRepository");
        Intrinsics.m151744j(clientAppParams, "clientAppParams");
        Intrinsics.m151744j(lazyRemoteConfig, "lazyRemoteConfig");
        AccountCommandExecutor accountCommandExecutor = new AccountCommandExecutor(accountRepository);
        ChangeEmailCommandExecutor changeEmailCommandExecutor = new ChangeEmailCommandExecutor(emailChangeRepository, serverTimeRepository, profiler, ConfigKt.toApiOrigin(((Config) lazyConfig.getValue()).getOrigin()));
        ChangePhoneCommandExecutor changePhoneCommandExecutor = new ChangePhoneCommandExecutor(phoneChangeRepository, serverTimeRepository, profiler);
        ChangePasswordCommandExecutor changePasswordCommandExecutor = new ChangePasswordCommandExecutor(passwordChangeRepository, serverTimeRepository, profiler);
        OauthParams oauthParams = ((Config) lazyConfig.getValue()).getOauthParams();
        String packageName = oauthParams != null ? oauthParams.getPackageName() : null;
        if (packageName == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        return new PassportProfileFragment(CodeKt.m167210f("passportProfile", TripleBuildersKt.m167276a(PassportProfile.State.Init.INSTANCE), new PassportProfileBusinessLogic(resultData, analyticsLogger != null ? new PassportProfileAnalyticsLogger(analyticsLogger, resultData) : null), new C26569a(new PassportProfileCommandProcessor(accountCommandExecutor, changeEmailCommandExecutor, changePhoneCommandExecutor, changePasswordCommandExecutor, new StartBindingSocialAccountCommandExecutor(socialAccountRepository, packageName, clientAppParams), new EnterOauthCodeSberIdCommandExecutor(socialAccountRepository), new EnterOauthCodeVkIdCommandExecutor(socialAccountRepository), new UnbindSocialAccountCommandExecutor(socialAccountRepository)))), (Config) lazyConfig.getValue(), router, processMapper, resourceMapper, resultData, (RemoteConfig) lazyRemoteConfig.getValue());
    }
}
