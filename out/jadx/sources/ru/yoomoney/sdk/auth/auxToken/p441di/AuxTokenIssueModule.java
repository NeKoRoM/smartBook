package ru.yoomoney.sdk.auth.auxToken.p441di;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.p507navigation.fragment.NavHostFragment;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationApi;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepository;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepositoryImpl;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;
import ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueContract;
import ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueFragment;
import ru.yoomoney.sdk.auth.auxToken.commands.AuxAuthorizationInfoCommandExecutor;
import ru.yoomoney.sdk.auth.auxToken.commands.AuxTokenIssueCommandExecutor;
import ru.yoomoney.sdk.auth.auxToken.impl.AuxTokenIssueBusinessLogic;
import ru.yoomoney.sdk.auth.auxToken.impl.AuxTokenIssueCommandProcessor;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0007J+\u0010\u0011\u001a\u00020\u00122!\u0010\u0013\u001a\u001d\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0002\b\u00170\u0014H\u0007¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/di/AuxTokenIssueModule;", "", "()V", "provideAuxAuthorizationRepository", "Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepository;", "api", "Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationApi;", "provideFailureMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "context", "Landroid/content/Context;", "providePasswordCreateFragment", "Landroidx/fragment/app/Fragment;", "auxAuthorizationRepository", "accountRepository", "Lru/yoomoney/sdk/auth/api/account/AccountRepository;", "resourceMapper", "providesAuxTokenIssueActivityFragmentFactory", "Lru/yoomoney/sdk/auth/api/di/ActivityFragmentFactory;", "fragments", "", "Ljava/lang/Class;", "Ljavax/inject/Provider;", "Lkotlin/jvm/JvmSuppressWildcards;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AuxTokenIssueModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.di.AuxTokenIssueModule$a */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26316a extends FunctionReferenceImpl implements Function2<Command<?, ? extends AuxTokenIssueContract.Action>, Continuation<? super AuxTokenIssueContract.Action>, Object>, SuspendFunction {
        public C26316a(AuxTokenIssueCommandProcessor auxTokenIssueCommandProcessor) {
            super(2, auxTokenIssueCommandProcessor, AuxTokenIssueCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AuxTokenIssueCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.di.AuxTokenIssueModule$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26317b extends Lambda implements Function3<String, String, Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public static final C26317b f188772a = new C26317b();

        public C26317b() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            String tag = (String) obj;
            String message = (String) obj2;
            Intrinsics.m151744j(tag, "tag");
            Intrinsics.m151744j(message, "message");
            Log.w(tag, message, (Throwable) obj3);
            return Unit.f175455a;
        }
    }

    @Provides
    @NotNull
    public final AuxAuthorizationRepository provideAuxAuthorizationRepository(@NotNull AuxAuthorizationApi api) {
        Intrinsics.m151744j(api, "api");
        return new AuxAuthorizationRepositoryImpl(api);
    }

    @Provides
    @NotNull
    public final ResourceMapper provideFailureMapper(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return new ResourceMapper(context);
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment providePasswordCreateFragment(@NotNull AuxAuthorizationRepository auxAuthorizationRepository, @NotNull AccountRepository accountRepository, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(auxAuthorizationRepository, "auxAuthorizationRepository");
        Intrinsics.m151744j(accountRepository, "accountRepository");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        return new AuxTokenIssueFragment(CodeKt.m167210f("AuxTokenIssue", TripleBuildersKt.m167276a(AuxTokenIssueContract.State.LoadingAuxAuthorizationInfo.INSTANCE), new AuxTokenIssueBusinessLogic(), new C26316a(new AuxTokenIssueCommandProcessor(new AuxTokenIssueCommandExecutor(auxAuthorizationRepository), new AuxAuthorizationInfoCommandExecutor(auxAuthorizationRepository, accountRepository)))), resourceMapper);
    }

    @Provides
    @NotNull
    public final ActivityFragmentFactory providesAuxTokenIssueActivityFragmentFactory(@NotNull Map<Class<?>, Provider<Fragment>> fragments) {
        Intrinsics.m151744j(fragments, "fragments");
        return new ActivityFragmentFactory(fragments, SetsKt.m151241d(NavHostFragment.class), C26317b.f188772a);
    }
}
