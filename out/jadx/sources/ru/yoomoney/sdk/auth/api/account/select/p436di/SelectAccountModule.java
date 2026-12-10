package ru.yoomoney.sdk.auth.api.account.select.p436di;

import androidx.fragment.app.Fragment;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.account.select.SelectAccount;
import ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment;
import ru.yoomoney.sdk.auth.api.account.select.commands.ChooseAccountCommandExecutor;
import ru.yoomoney.sdk.auth.api.account.select.commands.EnrollmentCommandExecutor;
import ru.yoomoney.sdk.auth.api.account.select.commands.EnrollmentLoginCommandExecutor;
import ru.yoomoney.sdk.auth.api.account.select.commands.PasswordRecoveryChooseAccountCommandExecutor;
import ru.yoomoney.sdk.auth.api.account.select.impl.SelectAccountAnalyticsLogger;
import ru.yoomoney.sdk.auth.api.account.select.impl.SelectAccountBusinessLogic;
import ru.yoomoney.sdk.auth.api.account.select.impl.SelectAccountCommandProcessor;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JR\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/di/SelectAccountModule;", "", "()V", "provideSelectAccountFragment", "Landroidx/fragment/app/Fragment;", "loginApiRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "enrollmentApiRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class SelectAccountModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.di.SelectAccountModule$a */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26182a extends FunctionReferenceImpl implements Function2<Command<?, ? extends SelectAccount.Action>, Continuation<? super SelectAccount.Action>, Object>, SuspendFunction {
        public C26182a(SelectAccountCommandProcessor selectAccountCommandProcessor) {
            super(2, selectAccountCommandProcessor, SelectAccountCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((SelectAccountCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideSelectAccountFragment(@NotNull LoginRepository loginApiRepository, @NotNull EnrollmentRepository enrollmentApiRepository, @NotNull PasswordRecoveryRepository passwordRecoveryRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @Nullable AnalyticsLogger analyticsLogger, @NotNull ResultData resultData) {
        Intrinsics.m151744j(loginApiRepository, "loginApiRepository");
        Intrinsics.m151744j(enrollmentApiRepository, "enrollmentApiRepository");
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(resultData, "resultData");
        return new SelectAccountFragment(CodeKt.m167210f("selectAccount", TripleBuildersKt.m167276a(SelectAccount.State.Content.INSTANCE), new SelectAccountBusinessLogic(serverTimeRepository, analyticsLogger != null ? new SelectAccountAnalyticsLogger(analyticsLogger) : null), new C26182a(new SelectAccountCommandProcessor(new ChooseAccountCommandExecutor(loginApiRepository), new EnrollmentCommandExecutor(enrollmentApiRepository), new EnrollmentLoginCommandExecutor(loginApiRepository, resultData), new PasswordRecoveryChooseAccountCommandExecutor(passwordRecoveryRepository)))), router, processMapper, resourceMapper);
    }
}
