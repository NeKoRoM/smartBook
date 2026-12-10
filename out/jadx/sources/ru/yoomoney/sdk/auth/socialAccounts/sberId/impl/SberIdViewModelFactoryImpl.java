package ru.yoomoney.sdk.auth.socialAccounts.sberId.impl;

import androidx.p504lifecycle.AbstractC2395i;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.socialAccounts.sberId.SberId;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.RuntimeViewModel;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u0002H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0007H\u0016¢\u0006\u0002\u0010\b¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/impl/SberIdViewModelFactoryImpl;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "()V", "create", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SberIdViewModelFactoryImpl implements ViewModelProvider.Factory {

    @NotNull
    public static final String FEATURE = "SberId";

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.socialAccounts.sberId.impl.SberIdViewModelFactoryImpl$a */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26823a extends FunctionReferenceImpl implements Function2<Command<?, ? extends SberId.Action>, Continuation<? super SberId.Action>, Object>, SuspendFunction {
        public C26823a(SberIdCommandProcessor sberIdCommandProcessor) {
            super(2, sberIdCommandProcessor, SberIdCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((SberIdCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    @NotNull
    public <T extends ViewModel> T create(@NotNull Class<T> modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        RuntimeViewModel runtimeViewModelM167208d = CodeKt.m167208d(FEATURE, TripleBuildersKt.m167276a(SberId.State.Empty.INSTANCE), new SberIdBusinessLogic(), new C26823a(new SberIdCommandProcessor()), null, null, null, null, null, null, null, null, null, null, null, null, null, 131056, null);
        Intrinsics.m151742h(runtimeViewModelM167208d, "null cannot be cast to non-null type T of ru.yoomoney.sdk.auth.socialAccounts.sberId.impl.SberIdViewModelFactoryImpl.create");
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
