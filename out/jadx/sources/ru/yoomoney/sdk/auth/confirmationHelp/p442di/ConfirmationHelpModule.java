package ru.yoomoney.sdk.auth.confirmationHelp.p442di;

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
import ru.yoomoney.sdk.auth.confirmationHelp.ConfirmationHelp;
import ru.yoomoney.sdk.auth.confirmationHelp.ConfirmationHelpFragment;
import ru.yoomoney.sdk.auth.confirmationHelp.impl.ConfirmationHelpBusinessLogic;
import ru.yoomoney.sdk.auth.confirmationHelp.impl.ConfirmationHelpCommandProcessor;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/confirmationHelp/di/ConfirmationHelpModule;", "", "()V", "provideConfirmationHelpFragment", "Landroidx/fragment/app/Fragment;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class ConfirmationHelpModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.confirmationHelp.di.ConfirmationHelpModule$a */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26334a extends FunctionReferenceImpl implements Function2<Command<?, ? extends ConfirmationHelp.Action>, Continuation<? super ConfirmationHelp.Action>, Object>, SuspendFunction {
        public C26334a(ConfirmationHelpCommandProcessor confirmationHelpCommandProcessor) {
            super(2, confirmationHelpCommandProcessor, ConfirmationHelpCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((ConfirmationHelpCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideConfirmationHelpFragment(@NotNull Lazy<Config> lazyConfig, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        return new ConfirmationHelpFragment((Config) lazyConfig.getValue(), CodeKt.m167210f("ConfirmationHelp", TripleBuildersKt.m167276a(ConfirmationHelp.State.Content.INSTANCE), new ConfirmationHelpBusinessLogic(), new C26334a(new ConfirmationHelpCommandProcessor())), router, processMapper, resourceMapper);
    }
}
