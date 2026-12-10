package ru.yoomoney.sdk.auth.qrAuth.success.p462di;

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
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessContract;
import ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment;
import ru.yoomoney.sdk.auth.qrAuth.success.impl.QrAuthSuccessBusinessLogic;
import ru.yoomoney.sdk.auth.qrAuth.success.impl.QrAuthSuccessCommandProcessor;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/success/di/QrAuthSuccessModule;", "", "()V", "provideQrAuthSuccessFragment", "Landroidx/fragment/app/Fragment;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class QrAuthSuccessModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.di.QrAuthSuccessModule$a */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class C26811a extends FunctionReferenceImpl implements Function2<Command<?, ? extends QrAuthSuccessContract.Action>, Continuation<? super QrAuthSuccessContract.Action>, Object>, SuspendFunction {
        public C26811a(QrAuthSuccessCommandProcessor qrAuthSuccessCommandProcessor) {
            super(2, qrAuthSuccessCommandProcessor, QrAuthSuccessCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((QrAuthSuccessCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideQrAuthSuccessFragment() {
        return new QrAuthSuccessFragment(CodeKt.m167210f("QrAuthSuccess", TripleBuildersKt.m167276a(QrAuthSuccessContract.State.Content.INSTANCE), new QrAuthSuccessBusinessLogic(), new C26811a(new QrAuthSuccessCommandProcessor())));
    }
}
