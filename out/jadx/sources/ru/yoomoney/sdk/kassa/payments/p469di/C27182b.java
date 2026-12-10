package ru.yoomoney.sdk.kassa.payments.p469di;

import android.content.Context;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import com.json.mediationsdk.logger.IronSourceError;
import dagger.assisted.AssistedFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27285c;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.model.InterfaceC27407q;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27646h;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27650i;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27654j;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27649h2;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27658k;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27622b;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27653i2;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27669m2;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind.InterfaceC27702a;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModel;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C27182b extends ViewModelProvider.NewInstanceFactory {

    /* JADX INFO: renamed from: d */
    public final b f192360d;

    /* JADX INFO: renamed from: e */
    public final Context f192361e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC27653i2 f192362f;

    /* JADX INFO: renamed from: g */
    public final PaymentParameters f192363g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC27313f0 f192364h;

    /* JADX INFO: renamed from: i */
    public final C27305c1 f192365i;

    /* JADX INFO: renamed from: j */
    public final C27346t0 f192366j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC27285c f192367k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC27407q f192368l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC27702a f192369m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC27669m2 f192370n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC27622b f192371o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC27026e f192372p;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.b$a */
    /* JADX INFO: loaded from: classes7.dex */
    @AssistedFactory
    public interface a {
        /* JADX INFO: renamed from: a */
        C27182b mo166987a(b bVar);
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.b$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f192373a;

        public b(String str) {
            this.f192373a = str;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.b$c */
    /* JADX INFO: loaded from: classes.dex */
    public static final class c extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27654j, AbstractC27646h, AbstractC27650i>, Out<? extends AbstractC27654j, ? extends AbstractC27646h>> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
            Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
            return Out.INSTANCE.m167262a(new AbstractC27654j.d(C27182b.this.f192372p.mo166926a().getYooMoneyLogoUrlLight()), new C27188e(RuntimeViewModel, C27182b.this));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.b$d */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class d extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27654j, AbstractC27646h, AbstractC27650i>, Function2<? super AbstractC27654j, ? super AbstractC27646h, ? extends Out<? extends AbstractC27654j, ? extends AbstractC27646h>>> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
            Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
            InterfaceC27313f0 interfaceC27313f0 = C27182b.this.f192364h;
            Function2 showState = RuntimeViewModel.getShowState();
            Function2 showEffect = RuntimeViewModel.getShowEffect();
            Function1 source = RuntimeViewModel.getSource();
            C27182b c27182b = C27182b.this;
            InterfaceC27653i2 interfaceC27653i2 = c27182b.f192362f;
            InterfaceC27285c interfaceC27285c = c27182b.f192367k;
            PaymentParameters paymentParameters = c27182b.f192363g;
            String str = c27182b.f192360d.f192373a;
            InterfaceC27407q interfaceC27407q = c27182b.f192368l;
            C27649h2 c27649h2 = new C27649h2(showState, showEffect, source, interfaceC27653i2, paymentParameters, str, interfaceC27285c, c27182b.f192369m, interfaceC27407q, c27182b.f192370n, c27182b.f192372p, new C27189f(c27182b), c27182b.f192366j);
            C27182b c27182b2 = C27182b.this;
            return new C27658k(interfaceC27313f0, c27649h2, c27182b2.f192365i, c27182b2.f192366j);
        }
    }

    public C27182b(b paymentOptionsAssisted, Context context, InterfaceC27653i2 paymentOptionsListUseCase, PaymentParameters paymentParameters, InterfaceC27313f0 reporter, C27305c1 userAuthTypeParamProvider, C27346t0 tokenizeSchemeParamProvider, InterfaceC27285c logoutUseCase, InterfaceC27407q getConfirmation, InterfaceC27702a unbindCardUseCase, InterfaceC27669m2 shopPropertiesRepository, InterfaceC27622b configUseCase, InterfaceC27026e configRepository) {
        Intrinsics.m151744j(paymentOptionsAssisted, "paymentOptionsAssisted");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(paymentOptionsListUseCase, "paymentOptionsListUseCase");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(userAuthTypeParamProvider, "userAuthTypeParamProvider");
        Intrinsics.m151744j(tokenizeSchemeParamProvider, "tokenizeSchemeParamProvider");
        Intrinsics.m151744j(logoutUseCase, "logoutUseCase");
        Intrinsics.m151744j(getConfirmation, "getConfirmation");
        Intrinsics.m151744j(unbindCardUseCase, "unbindCardUseCase");
        Intrinsics.m151744j(shopPropertiesRepository, "shopPropertiesRepository");
        Intrinsics.m151744j(configUseCase, "configUseCase");
        Intrinsics.m151744j(configRepository, "configRepository");
        this.f192360d = paymentOptionsAssisted;
        this.f192361e = context;
        this.f192362f = paymentOptionsListUseCase;
        this.f192363g = paymentParameters;
        this.f192364h = reporter;
        this.f192365i = userAuthTypeParamProvider;
        this.f192366j = tokenizeSchemeParamProvider;
        this.f192367k = logoutUseCase;
        this.f192368l = getConfirmation;
        this.f192369m = unbindCardUseCase;
        this.f192370n = shopPropertiesRepository;
        this.f192371o = configUseCase;
        this.f192372p = configRepository;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel create(Class modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        RuntimeViewModel runtimeViewModelM167209e = CodeKt.m167209e("PaymentOptionList", new c(), new d(), null, null, null, null, null, null, null, null, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null);
        Intrinsics.m151742h(runtimeViewModelM167209e, "null cannot be cast to non-null type T of ru.yoomoney.sdk.kassa.payments.di.PaymentOptionsViewModelFactory.create");
        return runtimeViewModelM167209e;
    }
}
