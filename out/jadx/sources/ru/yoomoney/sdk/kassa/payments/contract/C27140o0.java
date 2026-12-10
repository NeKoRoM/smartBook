package ru.yoomoney.sdk.kassa.payments.contract;

import android.content.Context;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import com.json.mediationsdk.logger.IronSourceError;
import dagger.assisted.AssistedFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27285c;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.model.InterfaceC27407q;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27669m2;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModel;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.o0 */
/* JADX INFO: loaded from: classes12.dex */
public final class C27140o0 extends ViewModelProvider.NewInstanceFactory {

    /* JADX INFO: renamed from: d */
    public final Context f192188d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC27158x0 f192189e;

    /* JADX INFO: renamed from: f */
    public final PaymentParameters f192190f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC27285c f192191g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC27313f0 f192192h;

    /* JADX INFO: renamed from: i */
    public final C27305c1 f192193i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC27407q f192194j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC27429c f192195k;

    /* JADX INFO: renamed from: l */
    public final C27728i f192196l;

    /* JADX INFO: renamed from: m */
    public final C27346t0 f192197m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC27669m2 f192198n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC27026e f192199o;

    /* JADX INFO: renamed from: p */
    public final int f192200p;

    /* JADX INFO: renamed from: q */
    public final String f192201q;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.o0$a */
    /* JADX INFO: loaded from: classes11.dex */
    @AssistedFactory
    public interface a {
        /* JADX INFO: renamed from: a */
        C27140o0 mo166976a(String str, int i3);
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.o0$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27097c, AbstractC27091a, AbstractC27094b>, Out<? extends AbstractC27097c, ? extends AbstractC27091a>> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
            Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
            return Out.INSTANCE.m167262a(AbstractC27097c.c.f192028a, new C27146r0(RuntimeViewModel, C27140o0.this));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.o0$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class c extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27097c, AbstractC27091a, AbstractC27094b>, Function2<? super AbstractC27097c, ? super AbstractC27091a, ? extends Out<? extends AbstractC27097c, ? extends AbstractC27091a>>> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
            Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
            C27140o0 c27140o0 = C27140o0.this;
            InterfaceC27313f0 interfaceC27313f0 = c27140o0.f192192h;
            PaymentParameters paymentParameters = c27140o0.f192190f;
            Function2 showState = RuntimeViewModel.getShowState();
            Function2 showEffect = RuntimeViewModel.getShowEffect();
            Function1 source = RuntimeViewModel.getSource();
            C27140o0 c27140o1 = C27140o0.this;
            InterfaceC27158x0 interfaceC27158x0 = c27140o1.f192189e;
            InterfaceC27285c interfaceC27285c = c27140o1.f192191g;
            InterfaceC27407q interfaceC27407q = c27140o1.f192194j;
            InterfaceC27429c interfaceC27429c = c27140o1.f192195k;
            InterfaceC27669m2 interfaceC27669m2 = c27140o1.f192198n;
            C27728i c27728i = c27140o1.f192196l;
            InterfaceC27026e interfaceC27026e = c27140o1.f192199o;
            Context context = c27140o1.f192188d;
            Intrinsics.m151744j(context, "context");
            String str = context.getString(R.string.f191548z) + context.getString(R.string.f191462A);
            C27140o0 c27140o2 = C27140o0.this;
            C27110e c27110e = new C27110e(showState, showEffect, source, paymentParameters, interfaceC27158x0, interfaceC27285c, interfaceC27407q, interfaceC27429c, c27728i, interfaceC27669m2, interfaceC27026e, str, c27140o2.f192200p, c27140o2.f192201q);
            C27140o0 c27140o3 = C27140o0.this;
            return new C27100d(interfaceC27313f0, c27110e, c27140o3.f192193i, c27140o3.f192190f, c27140o3.f192197m, new C27148s0(c27140o3));
        }
    }

    public C27140o0(Context context, InterfaceC27158x0 selectPaymentMethodUseCase, PaymentParameters paymentParameters, InterfaceC27285c logoutUseCase, InterfaceC27313f0 reporter, C27305c1 userAuthTypeParamProvider, InterfaceC27407q getConfirmation, InterfaceC27429c loadedPaymentOptionListRepository, C27728i userAuthInfoRepository, C27346t0 tokenizeSchemeParamProvider, InterfaceC27669m2 shopPropertiesRepository, InterfaceC27026e configRepository, int i3, String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(selectPaymentMethodUseCase, "selectPaymentMethodUseCase");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(logoutUseCase, "logoutUseCase");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(userAuthTypeParamProvider, "userAuthTypeParamProvider");
        Intrinsics.m151744j(getConfirmation, "getConfirmation");
        Intrinsics.m151744j(loadedPaymentOptionListRepository, "loadedPaymentOptionListRepository");
        Intrinsics.m151744j(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.m151744j(tokenizeSchemeParamProvider, "tokenizeSchemeParamProvider");
        Intrinsics.m151744j(shopPropertiesRepository, "shopPropertiesRepository");
        Intrinsics.m151744j(configRepository, "configRepository");
        this.f192188d = context;
        this.f192189e = selectPaymentMethodUseCase;
        this.f192190f = paymentParameters;
        this.f192191g = logoutUseCase;
        this.f192192h = reporter;
        this.f192193i = userAuthTypeParamProvider;
        this.f192194j = getConfirmation;
        this.f192195k = loadedPaymentOptionListRepository;
        this.f192196l = userAuthInfoRepository;
        this.f192197m = tokenizeSchemeParamProvider;
        this.f192198n = shopPropertiesRepository;
        this.f192199o = configRepository;
        this.f192200p = i3;
        this.f192201q = str;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel create(Class modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        RuntimeViewModel runtimeViewModelM167209e = CodeKt.m167209e("CONTRACT", new b(), new c(), null, null, null, null, null, null, null, null, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null);
        Intrinsics.m151742h(runtimeViewModelM167209e, "null cannot be cast to non-null type T of ru.yoomoney.sdk.kassa.payments.contract.ContractVmFactory.create");
        return runtimeViewModelM167209e;
    }
}
