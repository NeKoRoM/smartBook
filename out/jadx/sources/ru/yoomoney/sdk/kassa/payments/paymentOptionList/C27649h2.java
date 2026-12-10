package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.SavePaymentMethod;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27285c;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27336o0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractWallet;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27405p;
import ru.yoomoney.sdk.kassa.payments.model.C27408q0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.InterfaceC27407q;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.p469di.C27189f;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind.InterfaceC27702a;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h2 */
/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class C27649h2 implements Function2<AbstractC27654j, AbstractC27646h, Out<? extends AbstractC27654j, ? extends AbstractC27646h>> {

    /* JADX INFO: renamed from: b */
    public final Function2 f193557b;

    /* JADX INFO: renamed from: c */
    public final Function2 f193558c;

    /* JADX INFO: renamed from: d */
    public final Function1 f193559d;

    /* JADX INFO: renamed from: f */
    public final InterfaceC27653i2 f193560f;

    /* JADX INFO: renamed from: g */
    public final PaymentParameters f193561g;

    /* JADX INFO: renamed from: h */
    public final String f193562h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC27285c f193563i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC27702a f193564j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC27407q f193565k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC27669m2 f193566l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC27026e f193567m;

    /* JADX INFO: renamed from: n */
    public final Function2 f193568n;

    /* JADX INFO: renamed from: o */
    public final C27346t0 f193569o;

    public C27649h2(Function2 showState, Function2 showEffect, Function1 source, InterfaceC27653i2 useCase, PaymentParameters paymentParameters, String str, InterfaceC27285c logoutUseCase, InterfaceC27702a unbindCardUseCase, InterfaceC27407q getConfirmation, InterfaceC27669m2 shopPropertiesRepository, InterfaceC27026e configRepository, C27189f getTokenizeScheme, C27346t0 tokenizeSchemeProvider) {
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(showEffect, "showEffect");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(useCase, "useCase");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(logoutUseCase, "logoutUseCase");
        Intrinsics.m151744j(unbindCardUseCase, "unbindCardUseCase");
        Intrinsics.m151744j(getConfirmation, "getConfirmation");
        Intrinsics.m151744j(shopPropertiesRepository, "shopPropertiesRepository");
        Intrinsics.m151744j(configRepository, "configRepository");
        Intrinsics.m151744j(getTokenizeScheme, "getTokenizeScheme");
        Intrinsics.m151744j(tokenizeSchemeProvider, "tokenizeSchemeProvider");
        this.f193557b = showState;
        this.f193558c = showEffect;
        this.f193559d = source;
        this.f193560f = useCase;
        this.f193561g = paymentParameters;
        this.f193562h = str;
        this.f193563i = logoutUseCase;
        this.f193564j = unbindCardUseCase;
        this.f193565k = getConfirmation;
        this.f193566l = shopPropertiesRepository;
        this.f193567m = configRepository;
        this.f193568n = getTokenizeScheme;
        this.f193569o = tokenizeSchemeProvider;
    }

    /* JADX INFO: renamed from: c */
    public static final void m167111c(C27649h2 c27649h2, Out.Builder builder, AbstractC27646h.f fVar) {
        Function1 c27687r0;
        Function1 c27683q0;
        c27649h2.getClass();
        if (fVar.f193539a.mo167135a().size() == 1) {
            AbstractC27367a0 abstractC27367a0 = (AbstractC27367a0) CollectionsKt.m151148u0(fVar.f193539a.mo167135a());
            if (!(abstractC27367a0 instanceof BankCardPaymentOption)) {
                c27683q0 = new C27683q0(abstractC27367a0, null);
            } else if (((BankCardPaymentOption) abstractC27367a0).getPaymentInstruments().isEmpty()) {
                c27683q0 = new C27675o0(abstractC27367a0, null);
            } else {
                c27687r0 = new C27679p0(c27649h2, builder, null);
            }
            CoreKt.m167223d(builder, c27683q0);
            return;
        }
        c27687r0 = new C27687r0(c27649h2, builder, null);
        CoreKt.m167223d(builder, c27687r0);
    }

    /* JADX INFO: renamed from: b */
    public final String m167112b() {
        return this.f193567m.mo166926a().getYooMoneyLogoUrlLight();
    }

    /* JADX WARN: Code duplicated, block: B:81:0x018b  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Out.Companion companion;
        Function1 c27696t1;
        Object next;
        Function1 c27619a0;
        Out.Companion companion2;
        C27421y c27421y;
        Object next2;
        AbstractC27654j state = (AbstractC27654j) obj;
        AbstractC27646h action = (AbstractC27646h) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof AbstractC27654j.d) {
            AbstractC27654j.d dVar = (AbstractC27654j.d) state;
            if (action instanceof AbstractC27646h.c) {
                return Out.INSTANCE.m167262a(dVar, new C27644g1(this));
            }
            if (action instanceof AbstractC27646h.f) {
                return Out.INSTANCE.m167262a(new AbstractC27654j.a(m167112b(), ((AbstractC27646h.f) action).f193539a), new C27648h1(this, action));
            }
            if (action instanceof AbstractC27646h.e) {
                return Out.INSTANCE.m167262a(new AbstractC27654j.c(m167112b(), ((AbstractC27646h.e) action).f193538a), new C27656j1(this));
            }
            return action instanceof AbstractC27646h.g ? Out.INSTANCE.m167262a(dVar, new C27668m1(this)) : Out.INSTANCE.m167263b(dVar, this.f193559d);
        }
        if (!(state instanceof AbstractC27654j.a)) {
            if (state instanceof AbstractC27654j.e) {
                AbstractC27654j.e eVar = (AbstractC27654j.e) state;
                if (action instanceof AbstractC27646h.l) {
                    return Out.INSTANCE.m167262a(eVar, new C27719z1(this));
                }
                if (action instanceof AbstractC27646h.k) {
                    return Out.INSTANCE.m167262a(eVar.f193598c, new C27629c2(this));
                }
                if (!(action instanceof AbstractC27646h.f)) {
                    return action instanceof AbstractC27646h.e ? Out.INSTANCE.m167262a(new AbstractC27654j.c(m167112b(), ((AbstractC27646h.e) action).f193538a), new C27637e2(this)) : Out.INSTANCE.m167262a(eVar.f193598c, new C27645g2(this));
                }
                AbstractC27646h.f fVar = (AbstractC27646h.f) action;
                return Out.INSTANCE.m167262a(new AbstractC27654j.a(m167112b(), fVar.f193539a), new C27631d0(fVar, this, eVar));
            }
            if (!(state instanceof AbstractC27654j.b)) {
                if (state instanceof AbstractC27654j.c) {
                    return action instanceof AbstractC27646h.d ? Out.INSTANCE.m167262a(new AbstractC27654j.d(m167112b()), new C27636e1(this)) : Out.INSTANCE.m167263b((AbstractC27654j.c) state, this.f193559d);
                }
                throw new NoWhenBranchMatchedException();
            }
            AbstractC27654j.b bVar = (AbstractC27654j.b) state;
            if (action instanceof AbstractC27646h.a) {
                return Out.INSTANCE.m167262a(new AbstractC27654j.a(m167112b(), bVar.f193589c), new C27676o1(this));
            }
            if (action instanceof AbstractC27646h.b) {
                companion = Out.INSTANCE;
                c27696t1 = new C27684q1(this);
            } else {
                if (!(action instanceof AbstractC27646h.o)) {
                    if (action instanceof AbstractC27646h.n) {
                        return Out.INSTANCE.m167262a(new AbstractC27654j.a(m167112b(), bVar.f193589c), new C27706v1(this, bVar.f193588b));
                    }
                    return action instanceof AbstractC27646h.f ? Out.INSTANCE.m167262a(new AbstractC27654j.a(m167112b(), ((AbstractC27646h.f) action).f193539a), new C27713x1(this)) : Out.INSTANCE.m167263b(bVar, this.f193559d);
                }
                companion = Out.INSTANCE;
                c27696t1 = new C27696t1(this);
            }
            return companion.m167262a(bVar, c27696t1);
        }
        AbstractC27654j.a aVar = (AbstractC27654j.a) state;
        if (action instanceof AbstractC27646h.d) {
            Object dVar2 = aVar;
            if (!this.f193560f.mo167115a()) {
                dVar2 = null;
            }
            if (dVar2 == null) {
                dVar2 = new AbstractC27654j.d(m167112b());
            }
            return Out.INSTANCE.m167262a(dVar2, new C27715y0(this));
        }
        if (!(action instanceof AbstractC27646h.m)) {
            if (action instanceof AbstractC27646h.f) {
                return Out.INSTANCE.m167262a(new AbstractC27654j.a(m167112b(), ((AbstractC27646h.f) action).f193539a), new C27718z0(this, action));
            }
            if (action instanceof AbstractC27646h.g) {
                return Out.INSTANCE.m167262a(new AbstractC27654j.d(m167112b()), new C27624b1(this));
            }
            if (action instanceof AbstractC27646h.i) {
                AbstractC27646h.i iVar = (AbstractC27646h.i) action;
                AbstractC27367a0 abstractC27367a0Mo167114a = this.f193560f.mo167114a(iVar.f193542a);
                if (abstractC27367a0Mo167114a instanceof LinkedCard) {
                    return Out.INSTANCE.m167262a(aVar, new C27639f0(this, abstractC27367a0Mo167114a));
                }
                return abstractC27367a0Mo167114a instanceof BankCardPaymentOption ? Out.INSTANCE.m167262a(aVar, new C27647h0(this, abstractC27367a0Mo167114a, iVar)) : Out.INSTANCE.m167262a(aVar, new C27655j0(this));
            }
            if (!(action instanceof AbstractC27646h.j)) {
                return Out.INSTANCE.m167263b(aVar, this.f193559d);
            }
            AbstractC27646h.j jVar = (AbstractC27646h.j) action;
            AbstractC27367a0 abstractC27367a0Mo167114a2 = this.f193560f.mo167114a(jVar.f193544a);
            if (!(abstractC27367a0Mo167114a2 instanceof BankCardPaymentOption)) {
                return Out.INSTANCE.m167263b(aVar, this.f193559d);
            }
            String str = jVar.f193545b;
            if (str == null || str.length() == 0) {
                return Out.INSTANCE.m167262a(aVar, new C27663l0(this));
            }
            Out.Companion companion3 = Out.INSTANCE;
            String strM167112b = m167112b();
            BankCardPaymentOption bankCardPaymentOption = (BankCardPaymentOption) abstractC27367a0Mo167114a2;
            for (C27421y c27421y2 : bankCardPaymentOption.getPaymentInstruments()) {
                if (Intrinsics.m151739e(c27421y2.f192815b, jVar.f193545b)) {
                    return companion3.m167262a(new AbstractC27654j.b(strM167112b, c27421y2, aVar.f193586b, bankCardPaymentOption.getId(), this.f193561g.getAmount(), jVar.f193545b), new C27671n0(this));
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        AbstractC27646h.m mVar = (AbstractC27646h.m) action;
        AbstractC27367a0 abstractC27367a0Mo167114a3 = this.f193560f.mo167114a(mVar.f193548a);
        if (abstractC27367a0Mo167114a3 != null) {
            if (abstractC27367a0Mo167114a3 instanceof BankCardPaymentOption) {
                Iterator<T> it = ((BankCardPaymentOption) abstractC27367a0Mo167114a3).getPaymentInstruments().iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!Intrinsics.m151739e(((C27421y) next2).f192815b, mVar.f193549b));
                c27421y = (C27421y) next2;
            } else {
                c27421y = null;
            }
            this.f193569o.f192683b = (AbstractC27336o0) this.f193568n.invoke(abstractC27367a0Mo167114a3, c27421y);
        }
        if (abstractC27367a0Mo167114a3 instanceof AbstractWallet) {
            return Out.INSTANCE.m167262a(new AbstractC27654j.e(((AbstractWallet) abstractC27367a0Mo167114a3).getId(), m167112b(), aVar), new C27695t0(this));
        }
        if (!(abstractC27367a0Mo167114a3 instanceof BankCardPaymentOption)) {
            return Out.INSTANCE.m167262a(aVar, new C27705v0(this, mVar));
        }
        BankCardPaymentOption bankCardPaymentOption2 = (BankCardPaymentOption) abstractC27367a0Mo167114a3;
        Iterator<T> it2 = bankCardPaymentOption2.getPaymentInstruments().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.m151739e(((C27421y) next).f192815b, mVar.f193549b));
        C27421y c27421y3 = (C27421y) next;
        if (c27421y3 != null) {
            boolean z2 = bankCardPaymentOption2.getSavePaymentMethodAllowed() && this.f193561g.getSavePaymentMethod() != SavePaymentMethod.OFF;
            C27408q0 c27408q0Mo167133a = this.f193566l.mo167133a();
            Intrinsics.m151744j(c27408q0Mo167133a, "<this>");
            boolean z3 = c27408q0Mo167133a.f192795a || c27408q0Mo167133a.f192796b;
            if (c27421y3.f192818f || z2 || z3) {
                Out.Companion companion4 = Out.INSTANCE;
                c27619a0 = new C27708w(this, bankCardPaymentOption2, c27421y3);
                companion2 = companion4;
            } else {
                C27405p fee = bankCardPaymentOption2.getFee();
                if ((fee != null ? fee.f192792b : null) != null) {
                    Out.Companion companion5 = Out.INSTANCE;
                    c27619a0 = new C27708w(this, bankCardPaymentOption2, c27421y3);
                    companion2 = companion5;
                } else {
                    Out.Companion companion6 = Out.INSTANCE;
                    c27619a0 = new C27714y(this, bankCardPaymentOption2, c27421y3);
                    companion2 = companion6;
                }
            }
        } else {
            Out.Companion companion7 = Out.INSTANCE;
            c27619a0 = new C27619a0(this, bankCardPaymentOption2);
            companion2 = companion7;
        }
        return companion2.m167262a(aVar, c27619a0);
    }
}
