package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.auth.api.account.model.AvatarInfo;
import ru.yoomoney.sdk.auth.api.account.model.DisplayNameInfo;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.model.C27376f;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27653i2;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.kassa.payments.tmx.C27729a;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.y */
/* JADX INFO: loaded from: classes8.dex */
public final class C27857y implements Function2<AbstractC27837e, AbstractC27824c, Out<? extends AbstractC27837e, ? extends AbstractC27824c>> {

    /* JADX INFO: renamed from: b */
    public final Function2 f194121b;

    /* JADX INFO: renamed from: c */
    public final Function1 f194122c;

    /* JADX INFO: renamed from: d */
    public final C27729a f194123d;

    /* JADX INFO: renamed from: f */
    public final InterfaceC27428b f194124f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC27823b0 f194125g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC27653i2 f194126h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC27820a f194127i;

    /* JADX INFO: renamed from: j */
    public final PaymentParameters f194128j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC27429c f194129k;

    public C27857y(Function2 showState, Function1 source, C27729a profilingSessionIdStorage, InterfaceC27428b currentUserRepository, C27728i userAuthInfoRepository, InterfaceC27653i2 paymentOptionsListUseCase, InterfaceC27820a getTransferDataUseCase, PaymentParameters paymentParameters, InterfaceC27429c loadedPaymentOptionListRepository) {
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(profilingSessionIdStorage, "profilingSessionIdStorage");
        Intrinsics.m151744j(currentUserRepository, "currentUserRepository");
        Intrinsics.m151744j(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.m151744j(paymentOptionsListUseCase, "paymentOptionsListUseCase");
        Intrinsics.m151744j(getTransferDataUseCase, "getTransferDataUseCase");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(loadedPaymentOptionListRepository, "loadedPaymentOptionListRepository");
        this.f194121b = showState;
        this.f194122c = source;
        this.f194123d = profilingSessionIdStorage;
        this.f194124f = currentUserRepository;
        this.f194125g = userAuthInfoRepository;
        this.f194126h = paymentOptionsListUseCase;
        this.f194127i = getTransferDataUseCase;
        this.f194128j = paymentParameters;
        this.f194129k = loadedPaymentOptionListRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: b */
    public static final Object m167187b(C27857y c27857y, AbstractC27824c.d dVar, Continuation continuation) {
        C27839g c27839g;
        AvatarInfo avatar;
        DisplayNameInfo displayName;
        c27857y.getClass();
        if (continuation instanceof C27839g) {
            c27839g = (C27839g) continuation;
            int i3 = c27839g.f194085n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c27839g.f194085n = i3 - Integer.MIN_VALUE;
            } else {
                c27839g = new C27839g(c27857y, continuation);
            }
        } else {
            c27839g = new C27839g(c27857y, continuation);
        }
        Object obj = c27839g.f194083l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c27839g.f194085n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            c27857y.f194125g.mo167151e(dVar.f194034a);
            InterfaceC27823b0 interfaceC27823b0 = c27857y.f194125g;
            UserAccount userAccount = dVar.f194035b;
            interfaceC27823b0.mo167147a(userAccount != null ? userAccount.getUid() : null);
            InterfaceC27823b0 interfaceC27823b1 = c27857y.f194125g;
            UserAccount userAccount2 = dVar.f194035b;
            interfaceC27823b1.mo167148b((userAccount2 == null || (displayName = userAccount2.getDisplayName()) == null) ? null : displayName.getTitle());
            InterfaceC27823b0 interfaceC27823b2 = c27857y.f194125g;
            UserAccount userAccount3 = dVar.f194035b;
            interfaceC27823b2.mo167150c((userAccount3 == null || (avatar = userAccount3.getAvatar()) == null) ? null : avatar.getUrl());
            c27857y.f194124f.mo166993a(new C27376f());
            c27857y.f194123d.f193783a = dVar.f194036c;
            c27857y.f194129k.mo167049a(false);
            InterfaceC27653i2 interfaceC27653i2 = c27857y.f194126h;
            Amount amount = c27857y.f194128j.getAmount();
            c27839g.f194085n = 1;
            if (interfaceC27653i2.mo167113a(amount, null, c27839g) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return AbstractC27824c.c.f194033a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Out.Companion companion;
        Object obj3;
        Function1 c27848p;
        AbstractC27837e state = (AbstractC27837e) obj;
        AbstractC27824c action = (AbstractC27824c) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof AbstractC27837e.a) {
            if (action instanceof AbstractC27824c.f) {
                return Out.INSTANCE.m167262a(state, new C27841i(this));
            }
            if (action instanceof AbstractC27824c.d) {
                if (((AbstractC27824c.d) action).f194034a != null) {
                    return Out.INSTANCE.m167262a(AbstractC27837e.c.f194078a, new C27843k(this, action));
                }
                companion = Out.INSTANCE;
                obj3 = AbstractC27837e.b.f194077a;
                c27848p = new C27846n(this);
            } else if (action instanceof AbstractC27824c.a) {
                companion = Out.INSTANCE;
                obj3 = AbstractC27837e.d.f194079a;
                c27848p = new C27848p(this);
            } else if (action instanceof AbstractC27824c.e) {
                return Out.INSTANCE.m167262a(state, new C27850r(this, action));
            }
            return companion.m167262a(obj3, c27848p);
        }
        if (Intrinsics.m151739e(state, AbstractC27837e.c.f194078a)) {
            if (action instanceof AbstractC27824c.f) {
                return Out.INSTANCE.m167262a(new AbstractC27837e.a(((AbstractC27824c.f) action).f194039a ? AbstractC27825d.a.f194040a : AbstractC27825d.b.f194041a), new C27852t(this));
            }
        } else {
            if (Intrinsics.m151739e(state, AbstractC27837e.b.f194077a)) {
                return Out.INSTANCE.m167262a(AbstractC27837e.d.f194079a, new C27854v(this));
            }
            if (!Intrinsics.m151739e(state, AbstractC27837e.d.f194079a)) {
                throw new NoWhenBranchMatchedException();
            }
            if (action instanceof AbstractC27824c.f) {
                return Out.INSTANCE.m167262a(new AbstractC27837e.a(((AbstractC27824c.f) action).f194039a ? AbstractC27825d.a.f194040a : AbstractC27825d.b.f194041a), new C27856x(this));
            }
        }
        return Out.INSTANCE.m167263b(state, this.f194122c);
    }
}
