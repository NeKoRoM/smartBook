package ru.yoomoney.sdk.kassa.payments.confirmation;

import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import com.json.mediationsdk.logger.IronSourceError;
import dagger.assisted.AssistedFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.AbstractC27083n;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.AbstractC27084o;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.AbstractC27085p;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.C27082m;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.InterfaceC27089t;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModel;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.a */
/* JADX INFO: loaded from: classes12.dex */
public final class C27035a extends ViewModelProvider.NewInstanceFactory {

    /* JADX INFO: renamed from: d */
    public final InterfaceC27089t f191815d;

    /* JADX INFO: renamed from: e */
    public final String f191816e;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.a$a */
    @AssistedFactory
    public interface a {
        /* JADX INFO: renamed from: a */
        C27035a mo166927a(String str);
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.a$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class b extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27085p, AbstractC27083n, AbstractC27084o>, Out<? extends AbstractC27085p, ? extends AbstractC27083n>> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
            Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
            return Out.INSTANCE.m167262a(AbstractC27085p.a.f191965a, new C27038d(RuntimeViewModel, C27035a.this));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.a$c */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27085p, AbstractC27083n, AbstractC27084o>, Function2<? super AbstractC27085p, ? super AbstractC27083n, ? extends Out<? extends AbstractC27085p, ? extends AbstractC27083n>>> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
            Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
            return new C27082m(RuntimeViewModel.getShowState(), RuntimeViewModel.getShowEffect(), RuntimeViewModel.getSource(), C27035a.this.f191815d);
        }
    }

    public C27035a(InterfaceC27089t sbpConfirmationUseCase, String confirmationData) {
        Intrinsics.m151744j(sbpConfirmationUseCase, "sbpConfirmationUseCase");
        Intrinsics.m151744j(confirmationData, "confirmationData");
        this.f191815d = sbpConfirmationUseCase;
        this.f191816e = confirmationData;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel create(Class modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        RuntimeViewModel runtimeViewModelM167209e = CodeKt.m167209e("PaymentDetails", new b(), new c(), null, null, null, null, null, null, null, null, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null);
        Intrinsics.m151742h(runtimeViewModelM167209e, "null cannot be cast to non-null type T of ru.yoomoney.sdk.kassa.payments.confirmation.SBPConfirmationVMFactory.create");
        return runtimeViewModelM167209e;
    }
}
