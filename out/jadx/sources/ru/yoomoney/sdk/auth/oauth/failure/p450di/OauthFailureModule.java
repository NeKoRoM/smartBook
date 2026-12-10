package ru.yoomoney.sdk.auth.oauth.failure.p450di;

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
import ru.yoomoney.sdk.auth.oauth.failure.OauthFailure;
import ru.yoomoney.sdk.auth.oauth.failure.OauthFailureFragment;
import ru.yoomoney.sdk.auth.oauth.failure.impl.OauthFailureBusinessLogic;
import ru.yoomoney.sdk.auth.oauth.failure.impl.OauthFailureCommandProcessor;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/oauth/failure/di/OauthFailureModule;", "", "()V", "provideOauthFailureFragment", "Landroidx/fragment/app/Fragment;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class OauthFailureModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.oauth.failure.di.OauthFailureModule$a */
    public /* synthetic */ class C26522a extends FunctionReferenceImpl implements Function2<Command<?, ? extends OauthFailure.Action>, Continuation<? super OauthFailure.Action>, Object>, SuspendFunction {
        public C26522a(OauthFailureCommandProcessor oauthFailureCommandProcessor) {
            super(2, oauthFailureCommandProcessor, OauthFailureCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((OauthFailureCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideOauthFailureFragment(@NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        return new OauthFailureFragment(CodeKt.m167210f("OauthFailure", TripleBuildersKt.m167276a(OauthFailure.State.Content.INSTANCE), new OauthFailureBusinessLogic(), new C26522a(new OauthFailureCommandProcessor())), router, processMapper, resourceMapper);
    }
}
