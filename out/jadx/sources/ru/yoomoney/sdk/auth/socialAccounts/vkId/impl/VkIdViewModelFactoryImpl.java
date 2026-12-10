package ru.yoomoney.sdk.auth.socialAccounts.vkId.impl;

import android.app.Application;
import androidx.p504lifecycle.AbstractC2395i;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.OauthParams;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.crypt.oauth.OauthKeyProviderImpl;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.VkId;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.commands.InitVkSdkCommand;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.commands.InitVkSdkCommandExecutor;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.domain.VkIdSdkParameters;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.repository.VkIdRepositoryImpl;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.RuntimeViewModel;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J%\u0010\u0007\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\b0\u000bH\u0016¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/vkId/impl/VkIdViewModelFactoryImpl;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "application", "Landroid/app/Application;", "oauthParams", "Lru/yoomoney/sdk/auth/OauthParams;", "(Landroid/app/Application;Lru/yoomoney/sdk/auth/OauthParams;)V", "create", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class VkIdViewModelFactoryImpl implements ViewModelProvider.Factory {

    @NotNull
    public static final String FEATURE = "VkId";

    @NotNull
    private final Application application;

    @Nullable
    private final OauthParams oauthParams;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.impl.VkIdViewModelFactoryImpl$a */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26834a extends FunctionReferenceImpl implements Function1<Result<? extends VkIdSdkParameters>, VkId.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26834a f189539a = new C26834a();

        public C26834a() {
            super(1, VkIdBusinessLogicKt.class, "transformInitVkSdk", "transformInitVkSdk(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/socialAccounts/vkId/VkId$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return VkIdBusinessLogicKt.transformInitVkSdk(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.vkId.impl.VkIdViewModelFactoryImpl$b */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26835b extends FunctionReferenceImpl implements Function2<Command<?, ? extends VkId.Action>, Continuation<? super VkId.Action>, Object>, SuspendFunction {
        public C26835b(VkIdCommandProcessor vkIdCommandProcessor) {
            super(2, vkIdCommandProcessor, VkIdCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((VkIdCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    public VkIdViewModelFactoryImpl(@NotNull Application application, @Nullable OauthParams oauthParams) {
        Intrinsics.m151744j(application, "application");
        this.application = application;
        this.oauthParams = oauthParams;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    @NotNull
    public <T extends ViewModel> T create(@NotNull Class<T> modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        RuntimeViewModel runtimeViewModelM167208d = CodeKt.m167208d(FEATURE, TripleBuildersKt.m167278c(VkId.State.Progress.INSTANCE, new InitVkSdkCommand(C26834a.f189539a)), new VkIdBusinessLogic(), new C26835b(new VkIdCommandProcessor(new InitVkSdkCommandExecutor(this.application, new VkIdRepositoryImpl(new OauthKeyProviderImpl(), this.oauthParams)))), null, null, null, null, null, null, null, null, null, null, null, null, null, 131056, null);
        Intrinsics.m151742h(runtimeViewModelM167208d, "null cannot be cast to non-null type T of ru.yoomoney.sdk.auth.socialAccounts.vkId.impl.VkIdViewModelFactoryImpl.create");
        return runtimeViewModelM167208d;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    @NotNull
    public /* bridge */ /* synthetic */ ViewModel create(@NotNull Class cls, @NotNull CreationExtras creationExtras) {
        return AbstractC2395i.m31551b(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    @NotNull
    public /* bridge */ /* synthetic */ ViewModel create(@NotNull KClass kClass, @NotNull CreationExtras creationExtras) {
        return AbstractC2395i.m31552c(this, kClass, creationExtras);
    }
}
