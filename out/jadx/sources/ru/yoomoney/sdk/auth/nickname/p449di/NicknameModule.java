package ru.yoomoney.sdk.auth.nickname.p449di;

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
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.nickname.Nickname;
import ru.yoomoney.sdk.auth.nickname.NicknameFragment;
import ru.yoomoney.sdk.auth.nickname.commands.SetNicknameCommandExecutor;
import ru.yoomoney.sdk.auth.nickname.impl.NicknameAnalyticsLogger;
import ru.yoomoney.sdk.auth.nickname.impl.NicknameBusinessLogic;
import ru.yoomoney.sdk.auth.nickname.impl.NicknameCommandProcessor;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JH\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007¨\u0006\u0014"}, m150671d2 = {"Lru/yoomoney/sdk/auth/nickname/di/NicknameModule;", "", "()V", "provideNicknameFragment", "Landroidx/fragment/app/Fragment;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "accountRepository", "Lru/yoomoney/sdk/auth/api/account/AccountRepository;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class NicknameModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.nickname.di.NicknameModule$a */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26515a extends FunctionReferenceImpl implements Function2<Command<?, ? extends Nickname.Action>, Continuation<? super Nickname.Action>, Object>, SuspendFunction {
        public C26515a(NicknameCommandProcessor nicknameCommandProcessor) {
            super(2, nicknameCommandProcessor, NicknameCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((NicknameCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideNicknameFragment(@NotNull ResultData resultData, @NotNull Lazy<Config> lazyConfig, @NotNull AccountRepository accountRepository, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @Nullable AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(accountRepository, "accountRepository");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        return new NicknameFragment(resultData, CodeKt.m167210f("nickname", TripleBuildersKt.m167276a(new Nickname.State.Content(null, 1, null)), new NicknameBusinessLogic(analyticsLogger != null ? new NicknameAnalyticsLogger(analyticsLogger) : null), new C26515a(new NicknameCommandProcessor(new SetNicknameCommandExecutor(accountRepository)))), lazyConfig, router, processMapper, resourceMapper);
    }
}
