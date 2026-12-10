package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import com.json.mediationsdk.logger.IronSourceError;
import dagger.assisted.AssistedFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p000a.C0245y;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModel;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.w */
/* JADX INFO: loaded from: classes8.dex */
public final class C27066w extends ViewModelProvider.NewInstanceFactory {

    /* JADX INFO: renamed from: d */
    public final InterfaceC27064u f191908d;

    /* JADX INFO: renamed from: e */
    public final b f191909e;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.w$a */
    /* JADX INFO: loaded from: classes12.dex */
    @AssistedFactory
    public interface a {
        /* JADX INFO: renamed from: a */
        C27066w mo166928a(b bVar);
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.w$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f191910a;

        /* JADX INFO: renamed from: b */
        public final String f191911b;

        public b(String confirmationData, String shopId) {
            Intrinsics.m151744j(confirmationData, "confirmationData");
            Intrinsics.m151744j(shopId, "shopId");
            this.f191910a = confirmationData;
            this.f191911b = shopId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m151739e(this.f191910a, bVar.f191910a) && Intrinsics.m151739e(this.f191911b, bVar.f191911b);
        }

        public final int hashCode() {
            return this.f191911b.hashCode() + (this.f191910a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SberPayAssistedParams(confirmationData=");
            sb.append(this.f191910a);
            sb.append(", shopId=");
            return C0245y.m153a(sb, this.f191911b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.w$c */
    /* JADX INFO: loaded from: classes.dex */
    public static final class c extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27059p, AbstractC27056m, AbstractC27058o>, Out<? extends AbstractC27059p, ? extends AbstractC27056m>> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
            Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
            return Out.INSTANCE.m167262a(AbstractC27059p.b.f191871a, new C27069z(RuntimeViewModel, C27066w.this));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.w$d */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class d extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27059p, AbstractC27056m, AbstractC27058o>, Function2<? super AbstractC27059p, ? super AbstractC27056m, ? extends Out<? extends AbstractC27059p, ? extends AbstractC27056m>>> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
            Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
            Function2 showState = RuntimeViewModel.getShowState();
            Function2 showEffect = RuntimeViewModel.getShowEffect();
            Function1 source = RuntimeViewModel.getSource();
            C27066w c27066w = C27066w.this;
            InterfaceC27064u interfaceC27064u = c27066w.f191908d;
            b bVar = c27066w.f191909e;
            return new C27055l(showState, showEffect, source, interfaceC27064u, bVar.f191910a, bVar.f191911b);
        }
    }

    public C27066w(InterfaceC27064u sberPayConfirmationInteractor, b assistedParams) {
        Intrinsics.m151744j(sberPayConfirmationInteractor, "sberPayConfirmationInteractor");
        Intrinsics.m151744j(assistedParams, "assistedParams");
        this.f191908d = sberPayConfirmationInteractor;
        this.f191909e = assistedParams;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel create(Class modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        RuntimeViewModel runtimeViewModelM167209e = CodeKt.m167209e("SberPayConfirmationViewModel", new c(), new d(), null, null, null, null, null, null, null, null, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null);
        Intrinsics.m151742h(runtimeViewModelM167209e, "null cannot be cast to non-null type T of ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.SberPayConfirmationVmFactory.create");
        return runtimeViewModelM167209e;
    }
}
