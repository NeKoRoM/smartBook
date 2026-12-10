package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.b1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C27446b1 implements Function2<AbstractC27440c, AbstractC27438a, Out<? extends AbstractC27440c, ? extends AbstractC27438a>> {

    /* JADX INFO: renamed from: b */
    public final Function2 f192912b;

    /* JADX INFO: renamed from: c */
    public final Function2 f192913c;

    /* JADX INFO: renamed from: d */
    public final Function1 f192914d;

    /* JADX INFO: renamed from: f */
    public final InterfaceC27449c1 f192915f;

    /* JADX INFO: renamed from: g */
    public final String f192916g;

    /* JADX INFO: renamed from: h */
    public final String f192917h;

    public C27446b1(Function2 showState, Function2 showEffect, Function1 source, InterfaceC27449c1 interactor, String confirmationUrl, String paymentId) {
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(showEffect, "showEffect");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(interactor, "interactor");
        Intrinsics.m151744j(confirmationUrl, "confirmationUrl");
        Intrinsics.m151744j(paymentId, "paymentId");
        this.f192912b = showState;
        this.f192913c = showEffect;
        this.f192914d = source;
        this.f192915f = interactor;
        this.f192916g = confirmationUrl;
        this.f192917h = paymentId;
    }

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
        Function1 c27459g;
        Out.Companion companion;
        AbstractC27440c abstractC27440c;
        AbstractC27440c state = (AbstractC27440c) obj;
        AbstractC27438a action = (AbstractC27438a) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof AbstractC27440c.g) {
            AbstractC27440c.g gVar = (AbstractC27440c.g) state;
            if (action instanceof AbstractC27438a.i) {
                AbstractC27438a.i iVar = (AbstractC27438a.i) action;
                return Out.INSTANCE.m167262a(new AbstractC27440c.h(iVar.f192872a, iVar.f192873b), new C27469j0(this));
            }
            if (!(action instanceof AbstractC27438a.f)) {
                return action instanceof AbstractC27438a.e ? Out.INSTANCE.m167262a(new AbstractC27440c.b(((AbstractC27438a.e) action).f192866a), new C27480n0(this)) : Out.INSTANCE.m167263b(gVar, this.f192914d);
            }
            AbstractC27438a.f fVar = (AbstractC27438a.f) action;
            return Out.INSTANCE.m167262a(new AbstractC27440c.c(fVar.f192867a, fVar.f192869c), new C27475l0(this));
        }
        if (state instanceof AbstractC27440c.b) {
            return action instanceof AbstractC27438a.d ? Out.INSTANCE.m167262a(AbstractC27440c.g.f192897a, new C27483p(this)) : Out.INSTANCE.m167263b((AbstractC27440c.b) state, this.f192914d);
        }
        if (state instanceof AbstractC27440c.h) {
            AbstractC27440c.h hVar = (AbstractC27440c.h) state;
            if (action instanceof AbstractC27438a.g) {
                return Out.INSTANCE.m167262a(new AbstractC27440c.c(hVar.f192899b, true), new C27484p0(this));
            }
            if (action instanceof AbstractC27438a.b) {
                return Out.INSTANCE.m167262a(hVar, new C27488r0(this));
            }
            if (action instanceof AbstractC27438a.n) {
                return Out.INSTANCE.m167262a(hVar, new C27463h0(this, ((AbstractC27438a.n) action).f192878a));
            }
            if (action instanceof AbstractC27438a.c) {
                return Out.INSTANCE.m167262a(new AbstractC27440c.i(hVar.f192898a, hVar.f192899b), new C27477m(this));
            }
            if (action instanceof AbstractC27438a.a) {
                return Out.INSTANCE.m167262a(new AbstractC27440c.a(((AbstractC27438a.a) action).f192862a, hVar), new C27447c(this));
            }
            return Out.INSTANCE.m167263b(hVar, this.f192914d);
        }
        if (state instanceof AbstractC27440c.c) {
            AbstractC27440c.c cVar = (AbstractC27440c.c) state;
            if (action instanceof AbstractC27438a.b) {
                return Out.INSTANCE.m167262a(cVar, new C27489s(this, cVar));
            }
            if (action instanceof AbstractC27438a.i) {
                return Out.INSTANCE.m167262a(new AbstractC27440c.h(((AbstractC27438a.i) action).f192872a, cVar.f192885a), new C27493u(this));
            }
            if (action instanceof AbstractC27438a.n) {
                return Out.INSTANCE.m167262a(cVar, new C27463h0(this, ((AbstractC27438a.n) action).f192878a));
            }
            if (action instanceof AbstractC27438a.c) {
                return Out.INSTANCE.m167262a(new AbstractC27440c.d(cVar.f192886b, cVar.f192885a), new C27468j(this));
            }
            if (action instanceof AbstractC27438a.a) {
                return Out.INSTANCE.m167262a(new AbstractC27440c.a(((AbstractC27438a.a) action).f192862a, cVar), new C27447c(this));
            }
            if (!(action instanceof AbstractC27438a.m)) {
                return Out.INSTANCE.m167263b(cVar, this.f192914d);
            }
            Out.Companion companion2 = Out.INSTANCE;
            String searchText = ((AbstractC27438a.m) action).f192877a;
            ArrayList searchedBanks = this.f192915f.mo167058c(searchText, cVar.f192885a);
            List bankList = cVar.f192885a;
            boolean z2 = cVar.f192886b;
            Intrinsics.m151744j(bankList, "bankList");
            Intrinsics.m151744j(searchText, "searchText");
            Intrinsics.m151744j(searchedBanks, "searchedBanks");
            return companion2.m167262a(new AbstractC27440c.c(bankList, z2, searchText, searchedBanks), new C27497w(this));
        }
        if (state instanceof AbstractC27440c.i) {
            AbstractC27440c.i iVar2 = (AbstractC27440c.i) state;
            if (action instanceof AbstractC27438a.k) {
                return Out.INSTANCE.m167262a(new AbstractC27440c.h(iVar2.f192900a, iVar2.f192901b), new C27498w0(this));
            }
            if (action instanceof AbstractC27438a.j) {
                return Out.INSTANCE.m167262a(iVar2, new C27502y0(this));
            }
            return action instanceof AbstractC27438a.l ? Out.INSTANCE.m167262a(new AbstractC27440c.f(((AbstractC27438a.l) action).f192876a, iVar2.f192900a, iVar2.f192901b), new C27443a1(this)) : Out.INSTANCE.m167263b(iVar2, this.f192914d);
        }
        if (state instanceof AbstractC27440c.d) {
            AbstractC27440c.d dVar = (AbstractC27440c.d) state;
            if (action instanceof AbstractC27438a.k) {
                return Out.INSTANCE.m167262a(new AbstractC27440c.c(dVar.f192889a, dVar.f192890b), new C27445b0(this));
            }
            if (action instanceof AbstractC27438a.j) {
                return Out.INSTANCE.m167262a(dVar, new C27451d0(this));
            }
            return action instanceof AbstractC27438a.l ? Out.INSTANCE.m167262a(new AbstractC27440c.e(((AbstractC27438a.l) action).f192876a, dVar.f192889a, dVar.f192890b), new C27457f0(this)) : Out.INSTANCE.m167263b(dVar, this.f192914d);
        }
        if (state instanceof AbstractC27440c.f) {
            AbstractC27440c.f fVar2 = (AbstractC27440c.f) state;
            return action instanceof AbstractC27438a.h ? true : Intrinsics.m151739e(action, AbstractC27438a.c.f192864a) ? Out.INSTANCE.m167262a(new AbstractC27440c.i(fVar2.f192895b, fVar2.f192896c), new C27494u0(this)) : Out.INSTANCE.m167263b(fVar2, this.f192914d);
        }
        if (state instanceof AbstractC27440c.e) {
            AbstractC27440c.e eVar = (AbstractC27440c.e) state;
            if (action instanceof AbstractC27438a.h ? true : Intrinsics.m151739e(action, AbstractC27438a.c.f192864a)) {
                return Out.INSTANCE.m167262a(new AbstractC27440c.d(eVar.f192893c, eVar.f192892b), new C27503z(this));
            }
            return Out.INSTANCE.m167263b(eVar, this.f192914d);
        }
        if (!(state instanceof AbstractC27440c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC27440c.a aVar = (AbstractC27440c.a) state;
        if (action instanceof AbstractC27438a.b) {
            Out.Companion companion3 = Out.INSTANCE;
            AbstractC27440c abstractC27440c2 = aVar.f192883b;
            c27459g = new C27453e(this);
            abstractC27440c = abstractC27440c2;
            companion = companion3;
        } else {
            if (!(action instanceof AbstractC27438a.c)) {
                return Out.INSTANCE.m167263b(aVar, this.f192914d);
            }
            Out.Companion companion4 = Out.INSTANCE;
            c27459g = new C27459g(this);
            abstractC27440c = aVar;
            companion = companion4;
        }
        return companion.m167262a(abstractC27440c, c27459g);
    }
}
