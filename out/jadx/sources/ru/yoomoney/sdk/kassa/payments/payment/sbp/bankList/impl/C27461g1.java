package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import com.json.mediationsdk.logger.IronSourceError;
import dagger.assisted.AssistedFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27439b;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModel;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.g1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27461g1 extends ViewModelProvider.NewInstanceFactory {

    /* JADX INFO: renamed from: d */
    public final InterfaceC27313f0 f192972d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC27449c1 f192973e;

    /* JADX INFO: renamed from: f */
    public final b f192974f;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.g1$a */
    /* JADX INFO: loaded from: classes14.dex */
    @AssistedFactory
    public interface a {
        /* JADX INFO: renamed from: a */
        C27461g1 mo167064a(b bVar);
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.g1$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f192975a;

        /* JADX INFO: renamed from: b */
        public final String f192976b;

        public b(String confirmationUrl, String paymentId) {
            Intrinsics.m151744j(confirmationUrl, "confirmationUrl");
            Intrinsics.m151744j(paymentId, "paymentId");
            this.f192975a = confirmationUrl;
            this.f192976b = paymentId;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.g1$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class c extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27440c, AbstractC27438a, AbstractC27439b>, Out<? extends AbstractC27440c, ? extends AbstractC27438a>> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
            Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
            return Out.INSTANCE.m167262a(AbstractC27440c.g.f192897a, new C27470j1(RuntimeViewModel, C27461g1.this));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.g1$d */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class d extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27440c, AbstractC27438a, AbstractC27439b>, Function2<? super AbstractC27440c, ? super AbstractC27438a, ? extends Out<? extends AbstractC27440c, ? extends AbstractC27438a>>> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
            Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
            InterfaceC27313f0 interfaceC27313f0 = C27461g1.this.f192972d;
            Function2 showState = RuntimeViewModel.getShowState();
            Function2 showEffect = RuntimeViewModel.getShowEffect();
            Function1 source = RuntimeViewModel.getSource();
            C27461g1 c27461g1 = C27461g1.this;
            InterfaceC27449c1 interfaceC27449c1 = c27461g1.f192973e;
            b bVar = c27461g1.f192974f;
            return new C27441a(interfaceC27313f0, new C27446b1(showState, showEffect, source, interfaceC27449c1, bVar.f192975a, bVar.f192976b));
        }
    }

    public C27461g1(InterfaceC27313f0 reporter, InterfaceC27449c1 interactor, b bankListParams) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(interactor, "interactor");
        Intrinsics.m151744j(bankListParams, "bankListParams");
        this.f192972d = reporter;
        this.f192973e = interactor;
        this.f192974f = bankListParams;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel create(Class modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        RuntimeViewModel runtimeViewModelM167209e = CodeKt.m167209e("BankListViewModel", new c(), new d(), null, null, null, null, null, null, null, null, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null);
        Intrinsics.m151742h(runtimeViewModelM167209e, "null cannot be cast to non-null type T of ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListViewModelFactory.create");
        return runtimeViewModelM167209e;
    }
}
