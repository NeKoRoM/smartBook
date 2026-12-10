package ru.yoomoney.sdk.kassa.payments.contract;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27384j;
import ru.yoomoney.sdk.kassa.payments.model.AbstractWallet;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27408q0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.InterfaceC27407q;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.model.PaymentIdCscConfirmation;
import ru.yoomoney.sdk.kassa.payments.model.SBP;
import ru.yoomoney.sdk.kassa.payments.model.SavePaymentMethodOptionTexts;
import ru.yoomoney.sdk.kassa.payments.model.SberBank;
import ru.yoomoney.sdk.kassa.payments.model.Wallet;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.payment.selectOption.C27518a;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27669m2;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.e */
/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class C27110e implements Function2<AbstractC27097c, AbstractC27091a, Out<? extends AbstractC27097c, ? extends AbstractC27091a>> {

    /* JADX INFO: renamed from: b */
    public final Function2 f192100b;

    /* JADX INFO: renamed from: c */
    public final Function2 f192101c;

    /* JADX INFO: renamed from: d */
    public final Function1 f192102d;

    /* JADX INFO: renamed from: f */
    public final PaymentParameters f192103f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC27158x0 f192104g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC27285c f192105h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC27407q f192106i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC27429c f192107j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC27823b0 f192108k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC27669m2 f192109l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC27026e f192110m;

    /* JADX INFO: renamed from: n */
    public final String f192111n;

    /* JADX INFO: renamed from: o */
    public final int f192112o;

    /* JADX INFO: renamed from: p */
    public final String f192113p;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.e$a */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f192114a;

        static {
            int[] iArr = new int[SavePaymentMethod.values().length];
            try {
                iArr[SavePaymentMethod.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SavePaymentMethod.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SavePaymentMethod.USER_SELECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f192114a = iArr;
        }
    }

    public C27110e(Function2 showState, Function2 showEffect, Function1 source, PaymentParameters paymentParameters, InterfaceC27158x0 selectPaymentMethodUseCase, InterfaceC27285c logoutUseCase, InterfaceC27407q getConfirmation, InterfaceC27429c loadedPaymentOptionListRepository, C27728i userAuthInfoRepository, InterfaceC27669m2 shopPropertiesRepository, InterfaceC27026e configRepository, String defaultAgentSchemeUserAgreementUrl, int i3, String str) {
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(showEffect, "showEffect");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(selectPaymentMethodUseCase, "selectPaymentMethodUseCase");
        Intrinsics.m151744j(logoutUseCase, "logoutUseCase");
        Intrinsics.m151744j(getConfirmation, "getConfirmation");
        Intrinsics.m151744j(loadedPaymentOptionListRepository, "loadedPaymentOptionListRepository");
        Intrinsics.m151744j(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.m151744j(shopPropertiesRepository, "shopPropertiesRepository");
        Intrinsics.m151744j(configRepository, "configRepository");
        Intrinsics.m151744j(defaultAgentSchemeUserAgreementUrl, "defaultAgentSchemeUserAgreementUrl");
        this.f192100b = showState;
        this.f192101c = showEffect;
        this.f192102d = source;
        this.f192103f = paymentParameters;
        this.f192104g = selectPaymentMethodUseCase;
        this.f192105h = logoutUseCase;
        this.f192106i = getConfirmation;
        this.f192107j = loadedPaymentOptionListRepository;
        this.f192108k = userAuthInfoRepository;
        this.f192109l = shopPropertiesRepository;
        this.f192110m = configRepository;
        this.f192111n = defaultAgentSchemeUserAgreementUrl;
        this.f192112o = i3;
        this.f192113p = str;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:59:0x010e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    /* JADX WARN: Code duplicated, block: B:62:0x011e  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:70:0x014b A[LOOP:0: B:68:0x0145->B:70:0x014b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0176  */
    /* JADX WARN: Code duplicated, block: B:74:0x0178  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01de  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e1  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Out.Companion companion;
        Function1 c27137n;
        AbstractC27138n0 eVar;
        AbstractC27138n0 bVar;
        AbstractC27138n0 abstractC27138n0;
        boolean savePaymentInstrument;
        int size;
        Iterator it;
        boolean z2;
        Map<String, String> configUserAgreementUrl;
        String userAgreementUrl;
        String str;
        String defaultAgentSchemeProviderAgreement;
        String defaultUserAgreementUrl;
        String str2;
        int i3;
        AbstractC27097c state = (AbstractC27097c) obj;
        AbstractC27091a action = (AbstractC27091a) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        boolean z3 = false;
        if (!(state instanceof AbstractC27097c.c)) {
            if (!(state instanceof AbstractC27097c.a)) {
                if (state instanceof AbstractC27097c.b) {
                    return action instanceof AbstractC27091a.c ? Out.INSTANCE.m167262a(AbstractC27097c.c.f192028a, new C27155w(this)) : Out.INSTANCE.m167263b((AbstractC27097c.b) state, this.f192102d);
                }
                throw new NoWhenBranchMatchedException();
            }
            AbstractC27097c.a aVar = (AbstractC27097c.a) state;
            if (action instanceof AbstractC27091a.c) {
                return Out.INSTANCE.m167262a(AbstractC27097c.c.f192028a, new C27119h(this));
            }
            if (action instanceof AbstractC27091a.h) {
                companion = Out.INSTANCE;
                c27137n = new C27128k(this, action);
            } else {
                if (!(action instanceof AbstractC27091a.j)) {
                    if (action instanceof AbstractC27091a.f) {
                        return Out.INSTANCE.m167262a(aVar, new C27141p(this));
                    }
                    if (action instanceof AbstractC27091a.a) {
                        AbstractC27138n0 abstractC27138n1 = aVar.f192021g;
                        if (abstractC27138n1 instanceof AbstractC27138n0.g) {
                            Out.Companion companion2 = Out.INSTANCE;
                            AbstractC27138n0.g gVar = (AbstractC27138n0.g) abstractC27138n1;
                            boolean z4 = ((AbstractC27091a.a) action).f191997a;
                            Wallet paymentOption = gVar.f192178a;
                            String str3 = gVar.f192179b;
                            String str4 = gVar.f192180c;
                            boolean z5 = gVar.f192181d;
                            Intrinsics.m151744j(paymentOption, "paymentOption");
                            return companion2.m167262a(AbstractC27097c.a.m166945a(aVar, false, false, new AbstractC27138n0.g(paymentOption, str3, str4, z5, z4), 4031), new C27143q(this));
                        }
                    } else if (action instanceof AbstractC27091a.b) {
                        Out.Companion companion3 = Out.INSTANCE;
                        AbstractC27091a.b bVar2 = (AbstractC27091a.b) action;
                        boolean z6 = bVar2.f191998a && aVar.f192021g.mo166975a().getSavePaymentMethodAllowed();
                        if (bVar2.f191998a && aVar.f192021g.mo166975a().getSavePaymentInstrument()) {
                            z3 = true;
                        }
                        return companion3.m167262a(AbstractC27097c.a.m166945a(aVar, z6, z3, null, 4071), new C27145r(this));
                    }
                    return Out.INSTANCE.m167263b(aVar, this.f192102d);
                }
                companion = Out.INSTANCE;
                c27137n = new C27137n(this, action);
            }
            return companion.m167262a(aVar, c27137n);
        }
        AbstractC27097c.c cVar = (AbstractC27097c.c) state;
        if (action instanceof AbstractC27091a.c) {
            return Out.INSTANCE.m167262a(cVar, new C27159y(this));
        }
        if (!(action instanceof AbstractC27091a.e)) {
            return action instanceof AbstractC27091a.d ? Out.INSTANCE.m167262a(new AbstractC27097c.b(((AbstractC27091a.d) action).f192000a), new C27092a0(this)) : Out.INSTANCE.m167263b(cVar, this.f192102d);
        }
        AbstractC27091a.e eVar2 = (AbstractC27091a.e) action;
        C27408q0 c27408q0Mo167133a = this.f192109l.mo167133a();
        Intrinsics.m151744j(c27408q0Mo167133a, "<this>");
        boolean z7 = c27408q0Mo167133a.f192795a || c27408q0Mo167133a.f192796b;
        SavePaymentMethod savePaymentMethod = this.f192103f.getSavePaymentMethod();
        int[] iArr = a.f192114a;
        boolean z8 = iArr[savePaymentMethod.ordinal()] == 1;
        C27518a c27518a = eVar2.f192001a;
        AbstractC27367a0 abstractC27367a0 = c27518a.f193119a;
        if (abstractC27367a0 instanceof Wallet) {
            bVar = new AbstractC27138n0.g((Wallet) abstractC27367a0, this.f192108k.mo167152g(), this.f192108k.mo167153h(), c27518a.f193121c, true);
        } else {
            if (!(abstractC27367a0 instanceof LinkedCard)) {
                if (abstractC27367a0 instanceof PaymentIdCscConfirmation) {
                    eVar = new AbstractC27138n0.d((PaymentIdCscConfirmation) abstractC27367a0);
                } else if (abstractC27367a0 instanceof BankCardPaymentOption) {
                    C27421y c27421y = c27518a.f193120b;
                    if (c27421y != null) {
                        bVar = new AbstractC27138n0.b((BankCardPaymentOption) abstractC27367a0, c27421y);
                    } else {
                        eVar = new AbstractC27138n0.c((BankCardPaymentOption) abstractC27367a0);
                    }
                } else if (abstractC27367a0 instanceof SberBank) {
                    eVar = new AbstractC27138n0.f((SberBank) abstractC27367a0, this.f192103f.getUserPhoneNumber());
                } else if (abstractC27367a0 instanceof AbstractWallet) {
                    eVar = new AbstractC27138n0.a((AbstractWallet) abstractC27367a0);
                } else {
                    if (!(abstractC27367a0 instanceof SBP)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    eVar = new AbstractC27138n0.e((SBP) abstractC27367a0);
                }
                abstractC27138n0 = eVar;
                if (abstractC27138n0 instanceof AbstractC27138n0.c) {
                    i3 = iArr[this.f192103f.getSavePaymentMethod().ordinal()];
                    if (i3 == 1) {
                        if (i3 != 2) {
                            savePaymentInstrument = eVar2.f192001a.f193119a.getSavePaymentInstrument();
                        } else {
                            if (i3 == 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (eVar2.f192001a.f193119a.getSavePaymentMethodAllowed() && eVar2.f192001a.f193119a.getSavePaymentInstrument()) {
                                savePaymentInstrument = true;
                            } else {
                                savePaymentInstrument = false;
                            }
                        }
                    } else if (z8 || !eVar2.f192001a.f193119a.getSavePaymentInstrument()) {
                        savePaymentInstrument = false;
                    } else {
                        savePaymentInstrument = true;
                    }
                } else {
                    savePaymentInstrument = false;
                }
                List listMo167048a = this.f192107j.mo167048a();
                size = listMo167048a.size();
                it = CollectionsKt.m151083b0(listMo167048a, BankCardPaymentOption.class).iterator();
                while (it.hasNext()) {
                    size += ((BankCardPaymentOption) it.next()).getPaymentInstruments().size();
                }
                String title = this.f192103f.getTitle();
                String subtitle = this.f192103f.getSubtitle();
                AbstractC27384j abstractC27384j = (AbstractC27384j) this.f192106i.invoke(eVar2.f192001a.f193119a);
                if (size == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z8 && eVar2.f192001a.f193119a.getSavePaymentMethodAllowed()) {
                    z3 = true;
                }
                SavePaymentMethod savePaymentMethod2 = this.f192103f.getSavePaymentMethod();
                String customerId = this.f192103f.getCustomerId();
                SavePaymentMethodOptionTexts savePaymentMethodOptionTexts = this.f192110m.mo166926a().getSavePaymentMethodOptionTexts();
                configUserAgreementUrl = this.f192110m.mo166926a().getAgentSchemeProviderAgreement();
                if (configUserAgreementUrl != null) {
                    C27408q0 c27408q0Mo167133a2 = this.f192109l.mo167133a();
                    defaultAgentSchemeProviderAgreement = this.f192111n;
                    defaultUserAgreementUrl = this.f192110m.mo166926a().getUserAgreementUrl();
                    Intrinsics.m151744j(c27408q0Mo167133a2, "<this>");
                    Intrinsics.m151744j(configUserAgreementUrl, "configUserAgreementUrl");
                    Intrinsics.m151744j(defaultAgentSchemeProviderAgreement, "defaultAgentSchemeProviderAgreement");
                    Intrinsics.m151744j(defaultUserAgreementUrl, "defaultUserAgreementUrl");
                    str2 = c27408q0Mo167133a2.f192797c;
                    if (str2 != null) {
                        userAgreementUrl = configUserAgreementUrl.get(str2);
                        if (userAgreementUrl == null) {
                            str = defaultAgentSchemeProviderAgreement;
                        }
                    } else {
                        str = defaultUserAgreementUrl;
                    }
                    return Out.INSTANCE.m167262a(new AbstractC27097c.a(title, subtitle, z2, z3, savePaymentInstrument, savePaymentMethod2, abstractC27138n0, abstractC27384j, z7, customerId, savePaymentMethodOptionTexts, str), new C27149t(this));
                }
                userAgreementUrl = this.f192110m.mo166926a().getUserAgreementUrl();
                str = userAgreementUrl;
                return Out.INSTANCE.m167262a(new AbstractC27097c.a(title, subtitle, z2, z3, savePaymentInstrument, savePaymentMethod2, abstractC27138n0, abstractC27384j, z7, customerId, savePaymentMethodOptionTexts, str), new C27149t(this));
            }
            bVar = new AbstractC27138n0.h((LinkedCard) abstractC27367a0, c27518a.f193121c);
        }
        abstractC27138n0 = bVar;
        if (abstractC27138n0 instanceof AbstractC27138n0.c) {
            savePaymentInstrument = false;
        } else {
            i3 = iArr[this.f192103f.getSavePaymentMethod().ordinal()];
            if (i3 == 1) {
                if (z8) {
                }
                savePaymentInstrument = false;
            } else if (i3 != 2) {
                savePaymentInstrument = eVar2.f192001a.f193119a.getSavePaymentInstrument();
            } else {
                if (i3 == 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (eVar2.f192001a.f193119a.getSavePaymentMethodAllowed()) {
                }
                savePaymentInstrument = false;
            }
        }
        List listMo167048a2 = this.f192107j.mo167048a();
        size = listMo167048a2.size();
        it = CollectionsKt.m151083b0(listMo167048a2, BankCardPaymentOption.class).iterator();
        while (it.hasNext()) {
            size += ((BankCardPaymentOption) it.next()).getPaymentInstruments().size();
        }
        String title2 = this.f192103f.getTitle();
        String subtitle2 = this.f192103f.getSubtitle();
        AbstractC27384j abstractC27384j2 = (AbstractC27384j) this.f192106i.invoke(eVar2.f192001a.f193119a);
        if (size == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z8) {
            z3 = true;
        }
        SavePaymentMethod savePaymentMethod3 = this.f192103f.getSavePaymentMethod();
        String customerId2 = this.f192103f.getCustomerId();
        SavePaymentMethodOptionTexts savePaymentMethodOptionTexts2 = this.f192110m.mo166926a().getSavePaymentMethodOptionTexts();
        configUserAgreementUrl = this.f192110m.mo166926a().getAgentSchemeProviderAgreement();
        if (configUserAgreementUrl != null) {
            C27408q0 c27408q0Mo167133a3 = this.f192109l.mo167133a();
            defaultAgentSchemeProviderAgreement = this.f192111n;
            defaultUserAgreementUrl = this.f192110m.mo166926a().getUserAgreementUrl();
            Intrinsics.m151744j(c27408q0Mo167133a3, "<this>");
            Intrinsics.m151744j(configUserAgreementUrl, "configUserAgreementUrl");
            Intrinsics.m151744j(defaultAgentSchemeProviderAgreement, "defaultAgentSchemeProviderAgreement");
            Intrinsics.m151744j(defaultUserAgreementUrl, "defaultUserAgreementUrl");
            str2 = c27408q0Mo167133a3.f192797c;
            if (str2 != null) {
                userAgreementUrl = configUserAgreementUrl.get(str2);
                if (userAgreementUrl == null) {
                    str = defaultAgentSchemeProviderAgreement;
                }
            } else {
                str = defaultUserAgreementUrl;
            }
            return Out.INSTANCE.m167262a(new AbstractC27097c.a(title2, subtitle2, z2, z3, savePaymentInstrument, savePaymentMethod3, abstractC27138n0, abstractC27384j2, z7, customerId2, savePaymentMethodOptionTexts2, str), new C27149t(this));
        }
        userAgreementUrl = this.f192110m.mo166926a().getUserAgreementUrl();
        str = userAgreementUrl;
        return Out.INSTANCE.m167262a(new AbstractC27097c.a(title2, subtitle2, z2, z3, savePaymentInstrument, savePaymentMethod3, abstractC27138n0, abstractC27384j2, z7, customerId2, savePaymentMethodOptionTexts2, str), new C27149t(this));
    }
}
