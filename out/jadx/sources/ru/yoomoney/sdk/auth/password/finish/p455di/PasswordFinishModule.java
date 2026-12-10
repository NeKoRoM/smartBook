package ru.yoomoney.sdk.auth.password.finish.p455di;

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
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.events.BusinessLogicEventSenderImpl;
import ru.yoomoney.sdk.auth.events.BusinessLogicEventSubscriber;
import ru.yoomoney.sdk.auth.password.finish.PasswordFinish;
import ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment;
import ru.yoomoney.sdk.auth.password.finish.impl.PasswordFinishAnalyticsLogger;
import ru.yoomoney.sdk.auth.password.finish.impl.PasswordFinishBusinessLogic;
import ru.yoomoney.sdk.auth.password.finish.impl.PasswordFinishBusinessLogicEventSender;
import ru.yoomoney.sdk.auth.password.finish.impl.PasswordFinishCommandProcessor;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/di/PasswordFinishModule;", "", "()V", "providePasswordFinishFragment", "Landroidx/fragment/app/Fragment;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "businessLogicEventsSubscriber", "Lru/yoomoney/sdk/auth/events/BusinessLogicEventSubscriber;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class PasswordFinishModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.finish.di.PasswordFinishModule$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26644a extends FunctionReferenceImpl implements Function2<Command<?, ? extends PasswordFinish.Action>, Continuation<? super PasswordFinish.Action>, Object>, SuspendFunction {
        public C26644a(PasswordFinishCommandProcessor passwordFinishCommandProcessor) {
            super(2, passwordFinishCommandProcessor, PasswordFinishCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((PasswordFinishCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment providePasswordFinishFragment(@NotNull Lazy<Config> lazyConfig, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull BusinessLogicEventSubscriber businessLogicEventsSubscriber, @Nullable AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(businessLogicEventsSubscriber, "businessLogicEventsSubscriber");
        return new PasswordFinishFragment(CodeKt.m167210f("passwordFinish", TripleBuildersKt.m167276a(PasswordFinish.State.Content.INSTANCE), new PasswordFinishBusinessLogic(new PasswordFinishBusinessLogicEventSender(new BusinessLogicEventSenderImpl(businessLogicEventsSubscriber)), analyticsLogger != null ? new PasswordFinishAnalyticsLogger(analyticsLogger) : null), new C26644a(new PasswordFinishCommandProcessor())), (Config) lazyConfig.getValue(), router, processMapper, resourceMapper);
    }
}
