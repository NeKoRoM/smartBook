package ru.yoomoney.sdk.auth.qrAuth.info.p461di;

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
import ru.yoomoney.sdk.auth.api.signIn.SignInApi;
import ru.yoomoney.sdk.auth.api.signIn.SignInRepository;
import ru.yoomoney.sdk.auth.api.signIn.SignInRepositoryImpl;
import ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoContract;
import ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment;
import ru.yoomoney.sdk.auth.qrAuth.info.commands.QrAuthAcceptCommandExecutor;
import ru.yoomoney.sdk.auth.qrAuth.info.commands.QrAuthLoadInfoCommandExecutor;
import ru.yoomoney.sdk.auth.qrAuth.info.impl.QrAuthInfoBusinessLogic;
import ru.yoomoney.sdk.auth.qrAuth.info.impl.QrAuthInfoCommandProcessor;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/info/di/QrAuthInfoModule;", "", "()V", "provideQrAuthInfoFragment", "Landroidx/fragment/app/Fragment;", "signInRepository", "Lru/yoomoney/sdk/auth/api/signIn/SignInRepository;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "provideSignInRepository", "signInApi", "Lru/yoomoney/sdk/auth/api/signIn/SignInApi;", "accountToken", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class QrAuthInfoModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.di.QrAuthInfoModule$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26793a extends FunctionReferenceImpl implements Function2<Command<?, ? extends QrAuthInfoContract.Action>, Continuation<? super QrAuthInfoContract.Action>, Object>, SuspendFunction {
        public C26793a(QrAuthInfoCommandProcessor qrAuthInfoCommandProcessor) {
            super(2, qrAuthInfoCommandProcessor, QrAuthInfoCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((QrAuthInfoCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideQrAuthInfoFragment(@NotNull SignInRepository signInRepository, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(signInRepository, "signInRepository");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        return new QrAuthInfoFragment(CodeKt.m167210f("QrAuthInfo", TripleBuildersKt.m167276a(QrAuthInfoContract.State.Loading.INSTANCE), new QrAuthInfoBusinessLogic(), new C26793a(new QrAuthInfoCommandProcessor(new QrAuthLoadInfoCommandExecutor(signInRepository), new QrAuthAcceptCommandExecutor(signInRepository)))), resourceMapper);
    }

    @Provides
    @NotNull
    public final SignInRepository provideSignInRepository(@NotNull SignInApi signInApi, @NotNull String accountToken) {
        Intrinsics.m151744j(signInApi, "signInApi");
        Intrinsics.m151744j(accountToken, "accountToken");
        return new SignInRepositoryImpl(signInApi, accountToken);
    }
}
