package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27388l;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27418v0;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27371c0;
import ru.yoomoney.sdk.kassa.payments.model.C27376f;
import ru.yoomoney.sdk.kassa.payments.model.C27380h;
import ru.yoomoney.sdk.kassa.payments.model.C27405p;
import ru.yoomoney.sdk.kassa.payments.model.C27422z;
import ru.yoomoney.sdk.kassa.payments.model.PaymentIdCscConfirmation;
import ru.yoomoney.sdk.kassa.payments.model.SBP;
import ru.yoomoney.sdk.kassa.payments.model.SberBank;
import ru.yoomoney.sdk.kassa.payments.model.Wallet;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27431e;
import ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.C27433a;
import ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.InterfaceC27434b;
import ru.yoomoney.sdk.kassa.payments.payment.loadPaymentInfo.InterfaceC27435a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.j2 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C27657j2 implements InterfaceC27653i2 {

    /* JADX INFO: renamed from: a */
    public final Set f193601a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27434b f193602b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27431e f193603c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC27435a f193604d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC27428b f193605e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC27429c f193606f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC27669m2 f193607g;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.j2$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f193608a;

        static {
            int[] iArr = new int[PaymentMethodType.values().length];
            try {
                iArr[PaymentMethodType.BANK_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f193608a = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.j2$b */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListUseCaseImpl", m151441f = "PaymentOptionsListUseCase.kt", m151442l = {IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY, 80}, m151443m = "loadPaymentOptions")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27657j2 f193609l;

        /* JADX INFO: renamed from: m */
        public String f193610m;

        /* JADX INFO: renamed from: n */
        public AbstractC27388l f193611n;

        /* JADX INFO: renamed from: o */
        public List f193612o;

        /* JADX INFO: renamed from: p */
        public /* synthetic */ Object f193613p;

        /* JADX INFO: renamed from: r */
        public int f193615r;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193613p = obj;
            this.f193615r |= Integer.MIN_VALUE;
            return C27657j2.this.mo167113a(null, null, this);
        }
    }

    public C27657j2(Set paymentOptionListRestrictions, InterfaceC27434b paymentOptionListRepository, InterfaceC27431e saveLoadedPaymentOptionsListRepository, InterfaceC27435a paymentMethodInfoGateway, InterfaceC27428b currentUserRepository, InterfaceC27429c loadedPaymentOptionListRepository, InterfaceC27669m2 shopPropertiesRepository) {
        Intrinsics.m151744j(paymentOptionListRestrictions, "paymentOptionListRestrictions");
        Intrinsics.m151744j(paymentOptionListRepository, "paymentOptionListRepository");
        Intrinsics.m151744j(saveLoadedPaymentOptionsListRepository, "saveLoadedPaymentOptionsListRepository");
        Intrinsics.m151744j(paymentMethodInfoGateway, "paymentMethodInfoGateway");
        Intrinsics.m151744j(currentUserRepository, "currentUserRepository");
        Intrinsics.m151744j(loadedPaymentOptionListRepository, "loadedPaymentOptionListRepository");
        Intrinsics.m151744j(shopPropertiesRepository, "shopPropertiesRepository");
        this.f193601a = paymentOptionListRestrictions;
        this.f193602b = paymentOptionListRepository;
        this.f193603c = saveLoadedPaymentOptionsListRepository;
        this.f193604d = paymentMethodInfoGateway;
        this.f193605e = currentUserRepository;
        this.f193606f = loadedPaymentOptionListRepository;
        this.f193607g = shopPropertiesRepository;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:107:0x0200  */
    /* JADX WARN: Code duplicated, block: B:112:0x0212  */
    /* JADX WARN: Code duplicated, block: B:114:0x022d  */
    /* JADX WARN: Code duplicated, block: B:122:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[LOOP:2: B:100:0x01de->B:133:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0157  */
    /* JADX WARN: Code duplicated, block: B:58:0x015b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0165  */
    /* JADX WARN: Code duplicated, block: B:64:0x0170  */
    /* JADX WARN: Code duplicated, block: B:67:0x0181  */
    /* JADX WARN: Code duplicated, block: B:70:0x018f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x0196  */
    /* JADX WARN: Code duplicated, block: B:75:0x019a  */
    /* JADX WARN: Code duplicated, block: B:76:0x019d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:99:0x01da  */
    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27653i2
    /* JADX INFO: renamed from: a */
    public final Object mo167113a(Amount amount, String str, Continuation continuation) {
        b bVar;
        String str2;
        C27657j2 c27657j2;
        AbstractC27388l abstractC27388l;
        List listMo167048a;
        List listE;
        List list;
        String str3;
        C27657j2 c27657j3;
        List list2;
        Set set;
        Iterator it;
        ArrayList arrayList;
        ArrayList arrayList2;
        AbstractC27367a0 abstractC27367a0;
        Set set2;
        PaymentMethodType paymentMethodType;
        AbstractC27387k0 abstractC27387k0;
        AbstractC27387k0.b bVar2;
        AbstractC27367a0 abstractC27367a1;
        Iterator it2;
        Object next;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f193615r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f193615r = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f193613p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f193615r;
        if (i4 != 0) {
            if (i4 == 1) {
                abstractC27388l = bVar.f193611n;
                str2 = bVar.f193610m;
                c27657j2 = bVar.f193609l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = bVar.f193612o;
                abstractC27388l = bVar.f193611n;
                String str4 = bVar.f193610m;
                c27657j3 = bVar.f193609l;
                ResultKt.m150695b(obj);
                str3 = str4;
            }
            abstractC27387k0 = (AbstractC27387k0) obj;
            if (abstractC27387k0 instanceof AbstractC27387k0.b) {
                bVar2 = (AbstractC27387k0.b) abstractC27387k0;
                if (a.f193608a[((C27422z) bVar2.f192764a).f192821a.ordinal()] == 1) {
                    it2 = list.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!(((AbstractC27367a0) next) instanceof BankCardPaymentOption));
                    abstractC27367a1 = (AbstractC27367a0) next;
                } else {
                    abstractC27367a1 = null;
                }
                if (abstractC27367a1 != null || ((C27422z) bVar2.f192764a).f192826f == null) {
                    return new AbstractC27646h.e(new C27433a());
                }
                int id = abstractC27367a1.getId();
                Amount charge = abstractC27367a1.getCharge();
                C27405p fee = abstractC27367a1.getFee();
                C27380h c27380h = ((C27422z) bVar2.f192764a).f192826f;
                listE = CollectionsKt.m151033e(new PaymentIdCscConfirmation(id, charge, fee, abstractC27367a1.getIcon(), abstractC27367a1.getTitle(), str3, c27380h.f192755a, c27380h.f192756b, c27380h.f192757c, c27380h.f192758d, c27380h.f192759e, abstractC27367a1.getSavePaymentMethodAllowed(), abstractC27367a1.getConfirmationTypes(), abstractC27367a1.getSavePaymentInstrument()));
                c27657j2 = c27657j3;
            } else {
                if (abstractC27387k0 instanceof AbstractC27387k0.a) {
                    return new AbstractC27646h.e(((AbstractC27387k0.a) abstractC27387k0).f192763a);
                }
                c27657j2 = c27657j3;
                listE = list;
            }
            if (!c27657j2.f193601a.isEmpty()) {
                arrayList2 = new ArrayList();
                for (Object obj2 : listE) {
                    abstractC27367a0 = (AbstractC27367a0) obj2;
                    set2 = c27657j2.f193601a;
                    if (!(abstractC27367a0 instanceof BankCardPaymentOption)) {
                        paymentMethodType = PaymentMethodType.BANK_CARD;
                    } else if (abstractC27367a0 instanceof AbstractC27418v0) {
                        paymentMethodType = PaymentMethodType.YOO_MONEY;
                    } else if (abstractC27367a0 instanceof SberBank) {
                        paymentMethodType = PaymentMethodType.SBERBANK;
                    } else if (abstractC27367a0 instanceof PaymentIdCscConfirmation) {
                        paymentMethodType = PaymentMethodType.BANK_CARD;
                    } else {
                        if (abstractC27367a0 instanceof SBP) {
                            throw new NoWhenBranchMatchedException();
                        }
                        paymentMethodType = PaymentMethodType.SBP;
                    }
                    if (set2.contains(paymentMethodType)) {
                        arrayList2.add(obj2);
                    }
                }
                listE = arrayList2;
            }
            c27657j2.f193603c.mo167051a(listE);
            list2 = listE.isEmpty() ? null : listE;
            if (list2 != null) {
                return new AbstractC27646h.e(new C27433a());
            }
            if (abstractC27388l instanceof C27376f) {
                set = c27657j2.f193601a;
                if ((set instanceof Collection) || !set.isEmpty()) {
                    it = set.iterator();
                    while (it.hasNext()) {
                        if (((PaymentMethodType) it.next()) == PaymentMethodType.YOO_MONEY) {
                            arrayList = new ArrayList();
                            for (Object obj3 : list2) {
                                if (obj3 instanceof Wallet) {
                                    arrayList.add(obj3);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                break;
                            }
                            return new AbstractC27646h.f(new C27682q(list2));
                        }
                    }
                }
            }
            c27657j2.f193606f.mo167049a(true);
            return new AbstractC27646h.f(new C27694t(list2));
        }
        ResultKt.m150695b(obj);
        InterfaceC27429c interfaceC27429c = this.f193606f;
        if (!interfaceC27429c.mo167050b()) {
            interfaceC27429c = null;
        }
        if (interfaceC27429c != null && (listMo167048a = interfaceC27429c.mo167048a()) != null) {
            return new AbstractC27646h.f(new C27694t(listMo167048a));
        }
        AbstractC27388l abstractC27388lMo166992a = this.f193605e.mo166992a();
        InterfaceC27434b interfaceC27434b = this.f193602b;
        bVar.f193609l = this;
        str2 = str;
        bVar.f193610m = str2;
        bVar.f193611n = abstractC27388lMo166992a;
        bVar.f193615r = 1;
        Object objMo167052a = interfaceC27434b.mo167052a(amount, abstractC27388lMo166992a, bVar);
        if (objMo167052a == objF) {
            return objF;
        }
        c27657j2 = this;
        abstractC27388l = abstractC27388lMo166992a;
        obj = objMo167052a;
        AbstractC27387k0 abstractC27387k1 = (AbstractC27387k0) obj;
        if (!(abstractC27387k1 instanceof AbstractC27387k0.b)) {
            if (abstractC27387k1 instanceof AbstractC27387k0.a) {
                return new AbstractC27646h.e(((AbstractC27387k0.a) abstractC27387k1).f192763a);
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC27387k0.b bVar3 = (AbstractC27387k0.b) abstractC27387k1;
        c27657j2.f193607g.mo167134a(((C27371c0) bVar3.f192764a).f192707b);
        listE = ((C27371c0) bVar3.f192764a).f192706a;
        if (str2 != null) {
            InterfaceC27435a interfaceC27435a = c27657j2.f193604d;
            bVar.f193609l = c27657j2;
            bVar.f193610m = str2;
            bVar.f193611n = abstractC27388l;
            bVar.f193612o = listE;
            bVar.f193615r = 2;
            Object objMo167053a = interfaceC27435a.mo167053a(str2, bVar);
            if (objMo167053a == objF) {
                return objF;
            }
            list = listE;
            obj = objMo167053a;
            str3 = str2;
            c27657j3 = c27657j2;
            abstractC27387k0 = (AbstractC27387k0) obj;
            if (abstractC27387k0 instanceof AbstractC27387k0.b) {
                bVar2 = (AbstractC27387k0.b) abstractC27387k0;
                if (a.f193608a[((C27422z) bVar2.f192764a).f192821a.ordinal()] == 1) {
                    it2 = list.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!(((AbstractC27367a0) next) instanceof BankCardPaymentOption));
                    abstractC27367a1 = (AbstractC27367a0) next;
                } else {
                    abstractC27367a1 = null;
                }
                if (abstractC27367a1 != null) {
                }
                return new AbstractC27646h.e(new C27433a());
            }
            if (abstractC27387k0 instanceof AbstractC27387k0.a) {
                return new AbstractC27646h.e(((AbstractC27387k0.a) abstractC27387k0).f192763a);
            }
            c27657j2 = c27657j3;
            listE = list;
        }
        if (!c27657j2.f193601a.isEmpty()) {
            arrayList2 = new ArrayList();
            while (r1.hasNext()) {
                abstractC27367a0 = (AbstractC27367a0) obj2;
                set2 = c27657j2.f193601a;
                if (!(abstractC27367a0 instanceof BankCardPaymentOption)) {
                    paymentMethodType = PaymentMethodType.BANK_CARD;
                } else if (abstractC27367a0 instanceof AbstractC27418v0) {
                    paymentMethodType = PaymentMethodType.YOO_MONEY;
                } else if (abstractC27367a0 instanceof SberBank) {
                    paymentMethodType = PaymentMethodType.SBERBANK;
                } else if (abstractC27367a0 instanceof PaymentIdCscConfirmation) {
                    paymentMethodType = PaymentMethodType.BANK_CARD;
                } else {
                    if (abstractC27367a0 instanceof SBP) {
                        throw new NoWhenBranchMatchedException();
                    }
                    paymentMethodType = PaymentMethodType.SBP;
                }
                if (set2.contains(paymentMethodType)) {
                    arrayList2.add(obj2);
                }
            }
            listE = arrayList2;
        }
        c27657j2.f193603c.mo167051a(listE);
        if (listE.isEmpty()) {
        }
        if (list2 != null) {
            return new AbstractC27646h.e(new C27433a());
        }
        if (abstractC27388l instanceof C27376f) {
            set = c27657j2.f193601a;
            if (set instanceof Collection) {
                it = set.iterator();
                while (it.hasNext()) {
                    if (((PaymentMethodType) it.next()) == PaymentMethodType.YOO_MONEY) {
                        arrayList = new ArrayList();
                        while (r1.hasNext()) {
                            if (obj3 instanceof Wallet) {
                                arrayList.add(obj3);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            break;
                        }
                        return new AbstractC27646h.f(new C27682q(list2));
                    }
                }
            } else {
                it = set.iterator();
                while (it.hasNext()) {
                    if (((PaymentMethodType) it.next()) == PaymentMethodType.YOO_MONEY) {
                        arrayList = new ArrayList();
                        while (r1.hasNext()) {
                            if (obj3 instanceof Wallet) {
                                arrayList.add(obj3);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            break;
                        }
                        return new AbstractC27646h.f(new C27682q(list2));
                    }
                }
            }
        }
        c27657j2.f193606f.mo167049a(true);
        return new AbstractC27646h.f(new C27694t(list2));
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27653i2
    /* JADX INFO: renamed from: a */
    public final AbstractC27367a0 mo167114a(int i3) {
        Object next;
        Iterator it = this.f193606f.mo167048a().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((AbstractC27367a0) next).getId() == i3) {
                return (AbstractC27367a0) next;
            }
        }
        next = null;
        return (AbstractC27367a0) next;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27653i2
    /* JADX INFO: renamed from: a */
    public final boolean mo167115a() {
        return this.f193606f.mo167050b();
    }
}
