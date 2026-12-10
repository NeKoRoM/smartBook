package ru.yoomoney.sdk.auth.phone.select.p458di;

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
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.phone.select.PhoneSelect;
import ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment;
import ru.yoomoney.sdk.auth.phone.select.commands.SetPhoneCommandExecutor;
import ru.yoomoney.sdk.auth.phone.select.impl.PhoneSelectAnalyticsLogger;
import ru.yoomoney.sdk.auth.phone.select.impl.PhoneSelectBusinessLogic;
import ru.yoomoney.sdk.auth.phone.select.impl.PhoneSelectCommandProcessor;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/select/di/PhoneSelectModule;", "", "()V", "providePhoneSelectFragment", "Landroidx/fragment/app/Fragment;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class PhoneSelectModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.di.PhoneSelectModule$a */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26748a extends FunctionReferenceImpl implements Function2<Command<?, ? extends PhoneSelect.Action>, Continuation<? super PhoneSelect.Action>, Object>, SuspendFunction {
        public C26748a(PhoneSelectCommandProcessor phoneSelectCommandProcessor) {
            super(2, phoneSelectCommandProcessor, PhoneSelectCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((PhoneSelectCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment providePhoneSelectFragment(@NotNull MigrationRepository migrationRepository, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull ServerTimeRepository serverTimeRepository, @Nullable AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        return new PhoneSelectFragment(CodeKt.m167210f("phoneSelect", TripleBuildersKt.m167276a(PhoneSelect.State.Initial.INSTANCE), new PhoneSelectBusinessLogic(serverTimeRepository, analyticsLogger != null ? new PhoneSelectAnalyticsLogger(analyticsLogger) : null), new C26748a(new PhoneSelectCommandProcessor(new SetPhoneCommandExecutor(migrationRepository)))), router, processMapper, resourceMapper);
    }
}
