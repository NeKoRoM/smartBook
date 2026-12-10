package ru.yoomoney.sdk.kassa.payments.tokenize;

import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27369b0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27418v0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractWallet;
import ru.yoomoney.sdk.kassa.payments.model.C27375e0;
import ru.yoomoney.sdk.kassa.payments.model.C27406p0;
import ru.yoomoney.sdk.kassa.payments.model.C27416u0;
import ru.yoomoney.sdk.kassa.payments.model.PaymentIdCscConfirmation;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27427a;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27522d;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27523e;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27524f;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.InterfaceC27525g;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.a0 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C27731a0 implements InterfaceC27763z {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27429c f193790a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27525g f193791b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27427a f193792c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC27561g1 f193793d;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.a0$a */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.tokenize.TokenizeUseCaseImpl", m151441f = "TokenizeUseCaseImpl.kt", m151442l = {61}, m151443m = "tokenize")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27731a0 f193794l;

        /* JADX INFO: renamed from: m */
        public AbstractC27521c f193795m;

        /* JADX INFO: renamed from: n */
        public AbstractC27367a0 f193796n;

        /* JADX INFO: renamed from: o */
        public /* synthetic */ Object f193797o;

        /* JADX INFO: renamed from: q */
        public int f193799q;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193797o = obj;
            this.f193799q |= Integer.MIN_VALUE;
            return C27731a0.this.mo167155a(null, this);
        }
    }

    public C27731a0(InterfaceC27429c getLoadedPaymentOptionListRepository, InterfaceC27525g tokenizeRepository, InterfaceC27427a checkPaymentAuthRequiredGateway, InterfaceC27561g1 paymenPaymentAuthTokenRepository) {
        Intrinsics.m151744j(getLoadedPaymentOptionListRepository, "getLoadedPaymentOptionListRepository");
        Intrinsics.m151744j(tokenizeRepository, "tokenizeRepository");
        Intrinsics.m151744j(checkPaymentAuthRequiredGateway, "checkPaymentAuthRequiredGateway");
        Intrinsics.m151744j(paymenPaymentAuthTokenRepository, "paymenPaymentAuthTokenRepository");
        this.f193790a = getLoadedPaymentOptionListRepository;
        this.f193791b = tokenizeRepository;
        this.f193792c = checkPaymentAuthRequiredGateway;
        this.f193793d = paymenPaymentAuthTokenRepository;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // ru.yoomoney.sdk.kassa.payments.tokenize.InterfaceC27763z
    /* JADX INFO: renamed from: a */
    public final Object mo167155a(AbstractC27521c abstractC27521c, Continuation continuation) {
        a aVar;
        Object next;
        AbstractC27367a0 abstractC27367a0;
        Object objMo167074a;
        C27731a0 c27731a0;
        Object eVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193799q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193799q = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object obj = aVar2.f193797o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar2.f193799q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Iterator it = this.f193790a.mo167048a().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AbstractC27367a0) next).getId() != abstractC27521c.mo167080e());
            abstractC27367a0 = (AbstractC27367a0) next;
            if (abstractC27367a0 == null) {
                return new AbstractC27730a.e(new C27406p0(abstractC27521c.mo167080e()));
            }
            if (abstractC27367a0 instanceof AbstractWallet) {
                throw new IllegalStateException("can not tokenize abstract wallet");
            }
            if ((abstractC27367a0 instanceof AbstractC27418v0) && this.f193792c.mo167046d()) {
                return new AbstractC27730a.b(abstractC27367a0.getCharge());
            }
            aVar2.f193794l = this;
            aVar2.f193795m = abstractC27521c;
            aVar2.f193796n = abstractC27367a0;
            aVar2.f193799q = 1;
            if (abstractC27521c instanceof C27524f) {
                C27524f c27524f = (C27524f) abstractC27521c;
                if (abstractC27367a0 instanceof PaymentIdCscConfirmation) {
                    objMo167074a = this.f193791b.mo167075b(abstractC27367a0.getCharge(), abstractC27367a0, c27524f.f193176c, c27524f.f193178f, ((PaymentIdCscConfirmation) abstractC27367a0).getPaymentMethodId(), c27524f.f193182j, aVar2);
                } else {
                    InterfaceC27525g interfaceC27525g = this.f193791b;
                    Amount charge = abstractC27367a0.getCharge();
                    AbstractC27369b0 c27416u0 = c27524f.f193179g;
                    if (c27416u0 == null) {
                        c27416u0 = new C27416u0();
                    }
                    objMo167074a = interfaceC27525g.mo167076c(charge, abstractC27367a0, c27416u0, c27524f.f193176c, c27524f.f193177d, c27524f.f193178f, aVar2);
                }
            } else {
                if (!(abstractC27521c instanceof C27522d)) {
                    throw new NoWhenBranchMatchedException();
                }
                C27522d c27522d = (C27522d) abstractC27521c;
                objMo167074a = this.f193791b.mo167074a(abstractC27367a0, c27522d.f193168d, abstractC27367a0.getCharge(), c27522d.f193167c, c27522d.f193171h, c27522d.f193170g, aVar2);
            }
            if (objMo167074a == objF) {
                return objF;
            }
            c27731a0 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC27367a0 abstractC27367a1 = aVar2.f193796n;
            AbstractC27521c abstractC27521c2 = aVar2.f193795m;
            C27731a0 c27731a1 = aVar2.f193794l;
            ResultKt.m150695b(obj);
            abstractC27367a0 = abstractC27367a1;
            abstractC27521c = abstractC27521c2;
            c27731a0 = c27731a1;
            objMo167074a = obj;
        }
        AbstractC27387k0 abstractC27387k0 = (AbstractC27387k0) objMo167074a;
        c27731a0.getClass();
        if (abstractC27387k0 instanceof AbstractC27387k0.b) {
            eVar = new AbstractC27730a.f(new C27523e(((C27375e0) ((AbstractC27387k0.b) abstractC27387k0).f192764a).f192734a, abstractC27367a0, abstractC27521c.mo167079d()));
        } else {
            if (!(abstractC27387k0 instanceof AbstractC27387k0.a)) {
                throw new NoWhenBranchMatchedException();
            }
            eVar = new AbstractC27730a.e(((AbstractC27387k0.a) abstractC27387k0).f192763a);
        }
        boolean zMo167078c = abstractC27521c.mo167078c();
        Boolean boolValueOf = Boolean.valueOf(zMo167078c);
        if (zMo167078c) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            c27731a0.f193793d.mo167094d(null);
        }
        abstractC27521c.mo167078c();
        c27731a0.f193793d.mo167092a(abstractC27521c.mo167078c());
        return eVar;
    }
}
