package ru.yoomoney.sdk.kassa.payments.tokenize;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27292b1;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27310e0;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27322i0;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27336o0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27289a1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27307d0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27315g;
import ru.yoomoney.sdk.kassa.payments.metrics.C27316g0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27319h0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27323i1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27325j0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27328k0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27334n0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27337p;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27349v;
import ru.yoomoney.sdk.kassa.payments.metrics.C27358z0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27343s;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.ColorScheme;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27523e;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.d */
/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class C27734d implements Function2<AbstractC27733c, AbstractC27730a, Out<? extends AbstractC27733c, ? extends AbstractC27730a>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC27313f0 f193809b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27343s f193810c;

    /* JADX INFO: renamed from: d */
    public final Function2 f193811d;

    /* JADX INFO: renamed from: f */
    public final Function0 f193812f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC27823b0 f193813g;

    /* JADX INFO: renamed from: h */
    public final Function0 f193814h;

    /* JADX INFO: renamed from: i */
    public final PaymentParameters f193815i;

    /* JADX INFO: renamed from: j */
    public final UiParameters f193816j;

    public C27734d(InterfaceC27313f0 reporter, InterfaceC27343s errorScreenReporter, C27759v businessLogic, C27305c1 getUserAuthType, C27728i userAuthInfoRepository, C27346t0 getTokenizeScheme, PaymentParameters paymentParameters, UiParameters uiParameters) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(errorScreenReporter, "errorScreenReporter");
        Intrinsics.m151744j(businessLogic, "businessLogic");
        Intrinsics.m151744j(getUserAuthType, "getUserAuthType");
        Intrinsics.m151744j(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.m151744j(getTokenizeScheme, "getTokenizeScheme");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(uiParameters, "uiParameters");
        this.f193809b = reporter;
        this.f193810c = errorScreenReporter;
        this.f193811d = businessLogic;
        this.f193812f = getUserAuthType;
        this.f193813g = userAuthInfoRepository;
        this.f193814h = getTokenizeScheme;
        this.f193815i = paymentParameters;
        this.f193816j = uiParameters;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final List m167156b(AbstractC27336o0 abstractC27336o0) {
        AbstractC27322i0 c27316g0;
        AbstractC27292b1 c27323i1;
        AbstractC27310e0[] abstractC27310e0Arr = new AbstractC27310e0[6];
        abstractC27310e0Arr[0] = this.f193812f.invoke();
        abstractC27310e0Arr[1] = abstractC27336o0;
        PaymentParameters parameters = this.f193815i;
        Intrinsics.m151744j(parameters, "parameters");
        int i3 = C27325j0.f192663a[parameters.getSavePaymentMethod().ordinal()];
        if (i3 == 1) {
            c27316g0 = new C27316g0();
        } else if (i3 == 2) {
            c27316g0 = new C27319h0();
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            c27316g0 = new C27328k0();
        }
        abstractC27310e0Arr[2] = c27316g0;
        UiParameters uiParameters = this.f193816j;
        Intrinsics.m151744j(uiParameters, "uiParameters");
        abstractC27310e0Arr[3] = uiParameters.getShowLogo() ? new C27334n0() : new C27349v();
        UiParameters uiParameters2 = this.f193816j;
        Intrinsics.m151744j(uiParameters2, "uiParameters");
        abstractC27310e0Arr[4] = uiParameters2.getColorScheme().getPrimaryColor() == ColorScheme.INSTANCE.getDefaultPrimaryColor() ? new C27289a1() : new C27358z0();
        InterfaceC27823b0 userAuthInfoRepository = this.f193813g;
        Intrinsics.m151744j(userAuthInfoRepository, "userAuthInfoRepository");
        PaymentParameters paymentParameters = this.f193815i;
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        if (paymentParameters.getCustomerId() != null && userAuthInfoRepository.mo167149c() != null) {
            c27323i1 = new C27315g();
        } else if (paymentParameters.getCustomerId() != null) {
            c27323i1 = new C27337p();
        } else {
            c27323i1 = userAuthInfoRepository.mo167149c() != null ? new C27323i1() : new C27307d0();
        }
        abstractC27310e0Arr[5] = c27323i1;
        return CollectionsKt.m151045q(abstractC27310e0Arr);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002b, code lost:
    
        if (r0 != null) goto L17;
     */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        Pair pairM150704a;
        List<Pair> listE;
        InterfaceC27343s interfaceC27343s;
        String str;
        AbstractC27733c state = (AbstractC27733c) obj;
        AbstractC27730a action = (AbstractC27730a) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (!(action instanceof AbstractC27730a.d)) {
            if (action instanceof AbstractC27730a.f) {
                AbstractC27336o0 abstractC27336o0 = (AbstractC27336o0) this.f193814h.invoke();
                if ((((AbstractC27730a.f) action).f193789a instanceof C27523e) && abstractC27336o0 != null) {
                    pairM150704a = TuplesKt.m150704a("actionTokenize", m167156b(abstractC27336o0));
                }
            }
            listE = CollectionsKt.m151033e(pairM150704a);
            for (Pair pair : listE) {
                str = (String) pair.m150681e();
                if (str != null) {
                    this.f193809b.mo167020c(str, (List) pair.m150682f());
                }
            }
            interfaceC27343s = action instanceof AbstractC27730a.e ? this.f193810c : null;
            if (interfaceC27343s != null) {
                interfaceC27343s.mo167028a();
            }
            return (Out) this.f193811d.invoke(state, action);
        }
        AbstractC27336o0 abstractC27336o1 = (AbstractC27336o0) this.f193814h.invoke();
        if (abstractC27336o1 != null) {
            listE = CollectionsKt.m151033e(TuplesKt.m150704a("actionTryTokenize", m167156b(abstractC27336o1)));
        }
        pairM150704a = TuplesKt.m150704a(null, null);
        listE = CollectionsKt.m151033e(pairM150704a);
        while (r0.hasNext()) {
            str = (String) pair.m150681e();
            if (str != null) {
                this.f193809b.mo167020c(str, (List) pair.m150682f());
            }
        }
        if (action instanceof AbstractC27730a.e) {
        }
        if (interfaceC27343s != null) {
            interfaceC27343s.mo167028a();
        }
        return (Out) this.f193811d.invoke(state, action);
    }
}
