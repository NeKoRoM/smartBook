package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.AgentSchemeData;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.ConfirmationType;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Fee;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentInstrumentBankCard;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentInstrumentYooMoney;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionBankCard;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionSBP;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionSberbank;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionsResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.ShopProperties;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.SavePaymentMethod;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27388l;
import ru.yoomoney.sdk.kassa.payments.model.AbstractWallet;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27371c0;
import ru.yoomoney.sdk.kassa.payments.model.C27405p;
import ru.yoomoney.sdk.kassa.payments.model.C27408q0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.ConfigPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27378g;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.model.SBP;
import ru.yoomoney.sdk.kassa.payments.model.SberBank;
import ru.yoomoney.sdk.kassa.payments.model.Wallet;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27392a;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27394c;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27395d;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27397f;
import ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.InterfaceC27434b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.a */
/* JADX INFO: loaded from: classes.dex */
public final class C27618a implements InterfaceC27434b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27004c f193452a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27026e f193453b;

    /* JADX INFO: renamed from: c */
    public final String f193454c;

    /* JADX INFO: renamed from: d */
    public final SavePaymentMethod f193455d;

    /* JADX INFO: renamed from: e */
    public final String f193456e;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.a$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f193457a;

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
            f193457a = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.a$b */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.ApiV3PaymentOptionListRepository", m151441f = "ApiV3PaymentOptionListRepository.kt", m151442l = {48}, m151443m = "getPaymentOptions")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27618a f193458l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f193459m;

        /* JADX INFO: renamed from: o */
        public int f193461o;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193459m = obj;
            this.f193461o |= Integer.MIN_VALUE;
            return C27618a.this.mo167052a(null, null, this);
        }
    }

    public C27618a(InterfaceC27004c paymentsApi, InterfaceC27026e configRepository, String str, SavePaymentMethod savePaymentMethod, String str2) {
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        Intrinsics.m151744j(configRepository, "configRepository");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        this.f193452a = paymentsApi;
        this.f193453b = configRepository;
        this.f193454c = str;
        this.f193455d = savePaymentMethod;
        this.f193456e = str2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.InterfaceC27434b
    /* JADX INFO: renamed from: a */
    public final Object mo167052a(Amount amount, AbstractC27388l abstractC27388l, Continuation continuation) {
        b bVar;
        Boolean boolM151433a;
        Boolean bool;
        Object objM166911e;
        C27618a c27618a;
        Parcelable sbp;
        ConfigPaymentOption configPaymentOption;
        List listN;
        ConfigPaymentOption configPaymentOption2;
        List listN2;
        ConfigPaymentOption configPaymentOption3;
        List listN3;
        List listN4;
        ConfigPaymentOption configPaymentOption4;
        List listN5;
        ConfigPaymentOption configPaymentOption5;
        List listN6;
        List listN7;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f193461o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f193461o = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        b bVar2 = bVar;
        Object obj = bVar2.f193459m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar2.f193461o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            int i5 = a.f193457a[this.f193455d.ordinal()];
            if (i5 != 1) {
                if (i5 == 2) {
                    boolM151433a = Boxing.m151433a(false);
                } else {
                    if (i5 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    bool = null;
                }
                InterfaceC27004c interfaceC27004c = this.f193452a;
                String str = this.f193454c;
                String string = amount.getValue().toString();
                String string2 = amount.getCurrency().toString();
                String str2 = this.f193456e;
                bVar2.f193458l = this;
                bVar2.f193461o = 1;
                objM166911e = interfaceC27004c.m166911e(str, string, string2, bool, str2, bVar2);
                if (objM166911e == objF) {
                    return objF;
                }
                c27618a = this;
            } else {
                boolM151433a = Boxing.m151433a(true);
            }
            bool = boolM151433a;
            InterfaceC27004c interfaceC27004c2 = this.f193452a;
            String str3 = this.f193454c;
            String string3 = amount.getValue().toString();
            String string4 = amount.getCurrency().toString();
            String str4 = this.f193456e;
            bVar2.f193458l = this;
            bVar2.f193461o = 1;
            objM166911e = interfaceC27004c2.m166911e(str3, string3, string4, bool, str4, bVar2);
            if (objM166911e == objF) {
                return objF;
            }
            c27618a = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c27618a = bVar2.f193458l;
            ResultKt.m150695b(obj);
            objM166911e = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166911e);
        if (thM150688e != null) {
            return new AbstractC27387k0.a(thM150688e);
        }
        PaymentOptionsResponse paymentOptionsResponse = (PaymentOptionsResponse) objM166911e;
        List<ConfigPaymentOption> configPaymentOptions = c27618a.f193453b.mo166926a().getPaymentMethods();
        Intrinsics.m151744j(paymentOptionsResponse, "<this>");
        Intrinsics.m151744j(configPaymentOptions, "configPaymentOptions");
        List<PaymentOptionResponse> items = paymentOptionsResponse.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(items, 10));
        int i6 = 0;
        for (Object obj2 : items) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.m151052x();
            }
            PaymentOptionResponse paymentOptionResponse = (PaymentOptionResponse) obj2;
            Intrinsics.m151744j(paymentOptionResponse, "<this>");
            Intrinsics.m151744j(configPaymentOptions, "configPaymentOptions");
            if (paymentOptionResponse instanceof PaymentOptionBankCard) {
                PaymentOptionBankCard paymentOptionBankCard = (PaymentOptionBankCard) paymentOptionResponse;
                Iterator<T> it = configPaymentOptions.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    configPaymentOption5 = (ConfigPaymentOption) it.next();
                } while (!Intrinsics.m151739e(configPaymentOption5.getMethod(), paymentOptionBankCard.getPaymentMethodType().getValue()));
                Intrinsics.m151744j(paymentOptionBankCard, "<this>");
                Intrinsics.m151744j(configPaymentOption5, "configPaymentOption");
                Amount amountM167032a = C27392a.m167032a(paymentOptionBankCard.getCharge());
                Fee fee = paymentOptionBankCard.getFee();
                C27405p c27405pM167038a = fee != null ? C27397f.m167038a(fee) : null;
                String iconUrl = configPaymentOption5.getIconUrl();
                String title = configPaymentOption5.getTitle();
                boolean zIsAllowed = paymentOptionBankCard.getSavePaymentMethod().isAllowed();
                List<ConfirmationType> confirmationTypes = paymentOptionBankCard.getConfirmationTypes();
                if (confirmationTypes != null) {
                    List<ConfirmationType> list = confirmationTypes;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(C27395d.m167036a((ConfirmationType) it2.next()));
                    }
                    listN6 = arrayList2;
                } else {
                    listN6 = CollectionsKt.m151042n();
                }
                List<PaymentInstrumentBankCard> paymentInstruments = paymentOptionBankCard.getPaymentInstruments();
                if (paymentInstruments != null) {
                    List<PaymentInstrumentBankCard> list2 = paymentInstruments;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(list2, 10));
                    for (PaymentInstrumentBankCard paymentInstrumentBankCard : list2) {
                        Intrinsics.m151744j(paymentInstrumentBankCard, "<this>");
                        String paymentInstrumentId = paymentInstrumentBankCard.getPaymentInstrumentId();
                        String last4 = paymentInstrumentBankCard.getLast4();
                        String first6 = paymentInstrumentBankCard.getFirst6();
                        if (first6 == null) {
                            first6 = "";
                        }
                        arrayList3.add(new C27421y(paymentInstrumentId, last4, first6, paymentInstrumentBankCard.getCscRequired(), C27394c.m167035a(paymentInstrumentBankCard.getCardType())));
                    }
                    listN7 = arrayList3;
                } else {
                    listN7 = CollectionsKt.m151042n();
                }
                sbp = new BankCardPaymentOption(i6, amountM167032a, c27405pM167038a, iconUrl, title, zIsAllowed, listN6, listN7, paymentOptionBankCard.getSavePaymentInstrument());
            } else if (paymentOptionResponse instanceof PaymentInstrumentYooMoney) {
                PaymentInstrumentYooMoney paymentInstrumentYooMoney = (PaymentInstrumentYooMoney) paymentOptionResponse;
                Intrinsics.m151744j(paymentInstrumentYooMoney, "<this>");
                Intrinsics.m151744j(configPaymentOptions, "configPaymentOptions");
                if (paymentInstrumentYooMoney instanceof PaymentInstrumentYooMoney.PaymentInstrumentYooMoneyWallet) {
                    PaymentInstrumentYooMoney.PaymentInstrumentYooMoneyWallet paymentInstrumentYooMoneyWallet = (PaymentInstrumentYooMoney.PaymentInstrumentYooMoneyWallet) paymentInstrumentYooMoney;
                    Iterator<T> it3 = configPaymentOptions.iterator();
                    do {
                        if (!it3.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        configPaymentOption4 = (ConfigPaymentOption) it3.next();
                    } while (!Intrinsics.m151739e(configPaymentOption4.getMethod(), paymentInstrumentYooMoneyWallet.getPaymentMethodType().getValue()));
                    Intrinsics.m151744j(paymentInstrumentYooMoneyWallet, "<this>");
                    Intrinsics.m151744j(configPaymentOption4, "configPaymentOption");
                    Amount amountM167032a2 = C27392a.m167032a(paymentInstrumentYooMoneyWallet.getCharge());
                    Fee fee2 = paymentInstrumentYooMoneyWallet.getFee();
                    C27405p c27405pM167038a2 = fee2 != null ? C27397f.m167038a(fee2) : null;
                    String id = paymentInstrumentYooMoneyWallet.getId();
                    ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Amount balance = paymentInstrumentYooMoneyWallet.getBalance();
                    Amount amountM167032a3 = balance != null ? C27392a.m167032a(balance) : null;
                    String iconUrl2 = configPaymentOption4.getIconUrl();
                    String title2 = configPaymentOption4.getTitle();
                    boolean zIsAllowed2 = paymentInstrumentYooMoneyWallet.getSavePaymentMethod().isAllowed();
                    List<ConfirmationType> confirmationTypes2 = paymentInstrumentYooMoneyWallet.getConfirmationTypes();
                    if (confirmationTypes2 != null) {
                        List<ConfirmationType> list3 = confirmationTypes2;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(list3, 10));
                        Iterator<T> it4 = list3.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(C27395d.m167036a((ConfirmationType) it4.next()));
                        }
                        listN5 = arrayList4;
                    } else {
                        listN5 = CollectionsKt.m151042n();
                    }
                    sbp = new Wallet(i6, amountM167032a2, c27405pM167038a2, id, amountM167032a3, iconUrl2, title2, zIsAllowed2, listN5, paymentInstrumentYooMoneyWallet.getSavePaymentInstrument());
                } else if (paymentInstrumentYooMoney instanceof PaymentInstrumentYooMoney.PaymentInstrumentYooMoneyLinkedBankCard) {
                    PaymentInstrumentYooMoney.PaymentInstrumentYooMoneyLinkedBankCard paymentInstrumentYooMoneyLinkedBankCard = (PaymentInstrumentYooMoney.PaymentInstrumentYooMoneyLinkedBankCard) paymentInstrumentYooMoney;
                    Intrinsics.m151744j(paymentInstrumentYooMoneyLinkedBankCard, "<this>");
                    Amount amountM167032a4 = C27392a.m167032a(paymentInstrumentYooMoneyLinkedBankCard.getCharge());
                    Fee fee3 = paymentInstrumentYooMoneyLinkedBankCard.getFee();
                    C27405p c27405pM167038a3 = fee3 != null ? C27397f.m167038a(fee3) : null;
                    String id2 = paymentInstrumentYooMoneyLinkedBankCard.getId();
                    EnumC27378g enumC27378gM167035a = C27394c.m167035a(paymentInstrumentYooMoneyLinkedBankCard.getCardType());
                    String cardMask = paymentInstrumentYooMoneyLinkedBankCard.getCardMask();
                    String cardName = paymentInstrumentYooMoneyLinkedBankCard.getCardName();
                    boolean zIsAllowed3 = paymentInstrumentYooMoneyLinkedBankCard.getSavePaymentMethod().isAllowed();
                    List<ConfirmationType> confirmationTypes3 = paymentInstrumentYooMoneyLinkedBankCard.getConfirmationTypes();
                    if (confirmationTypes3 != null) {
                        List<ConfirmationType> list4 = confirmationTypes3;
                        ArrayList arrayList5 = new ArrayList(CollectionsKt.m151055y(list4, 10));
                        Iterator<T> it5 = list4.iterator();
                        while (it5.hasNext()) {
                            arrayList5.add(C27395d.m167036a((ConfirmationType) it5.next()));
                        }
                        listN4 = arrayList5;
                    } else {
                        listN4 = CollectionsKt.m151042n();
                    }
                    sbp = new LinkedCard(i6, amountM167032a4, c27405pM167038a3, null, null, id2, enumC27378gM167035a, cardMask, cardName, true, zIsAllowed3, listN4, paymentInstrumentYooMoneyLinkedBankCard.getSavePaymentInstrument());
                } else {
                    if (!(paymentInstrumentYooMoney instanceof PaymentInstrumentYooMoney.AbstractYooMoneyWallet)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    PaymentInstrumentYooMoney.AbstractYooMoneyWallet abstractYooMoneyWallet = (PaymentInstrumentYooMoney.AbstractYooMoneyWallet) paymentInstrumentYooMoney;
                    Iterator<T> it6 = configPaymentOptions.iterator();
                    do {
                        if (!it6.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        configPaymentOption3 = (ConfigPaymentOption) it6.next();
                    } while (!Intrinsics.m151739e(configPaymentOption3.getMethod(), abstractYooMoneyWallet.getPaymentMethodType().getValue()));
                    Intrinsics.m151744j(abstractYooMoneyWallet, "<this>");
                    Intrinsics.m151744j(configPaymentOption3, "configPaymentOption");
                    Amount amountM167032a5 = C27392a.m167032a(abstractYooMoneyWallet.getCharge());
                    Fee fee4 = abstractYooMoneyWallet.getFee();
                    C27405p c27405pM167038a4 = fee4 != null ? C27397f.m167038a(fee4) : null;
                    String iconUrl3 = configPaymentOption3.getIconUrl();
                    String title3 = configPaymentOption3.getTitle();
                    boolean zIsAllowed4 = abstractYooMoneyWallet.getSavePaymentMethod().isAllowed();
                    List<ConfirmationType> confirmationTypes4 = abstractYooMoneyWallet.getConfirmationTypes();
                    if (confirmationTypes4 != null) {
                        List<ConfirmationType> list5 = confirmationTypes4;
                        ArrayList arrayList6 = new ArrayList(CollectionsKt.m151055y(list5, 10));
                        Iterator<T> it7 = list5.iterator();
                        while (it7.hasNext()) {
                            arrayList6.add(C27395d.m167036a((ConfirmationType) it7.next()));
                        }
                        listN3 = arrayList6;
                    } else {
                        listN3 = CollectionsKt.m151042n();
                    }
                    sbp = new AbstractWallet(i6, amountM167032a5, c27405pM167038a4, iconUrl3, title3, zIsAllowed4, listN3, abstractYooMoneyWallet.getSavePaymentInstrument());
                }
            } else {
                if (paymentOptionResponse instanceof PaymentOptionSberbank) {
                    PaymentOptionSberbank paymentOptionSberbank = (PaymentOptionSberbank) paymentOptionResponse;
                    Iterator<T> it8 = configPaymentOptions.iterator();
                    do {
                        if (!it8.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        configPaymentOption2 = (ConfigPaymentOption) it8.next();
                    } while (!Intrinsics.m151739e(configPaymentOption2.getMethod(), paymentOptionSberbank.getPaymentMethodType().getValue()));
                    Intrinsics.m151744j(paymentOptionSberbank, "<this>");
                    Intrinsics.m151744j(configPaymentOption2, "configPaymentOption");
                    Amount amountM167032a6 = C27392a.m167032a(paymentOptionSberbank.getCharge());
                    Fee fee5 = paymentOptionSberbank.getFee();
                    C27405p c27405pM167038a5 = fee5 != null ? C27397f.m167038a(fee5) : null;
                    String iconUrl4 = configPaymentOption2.getIconUrl();
                    String title4 = configPaymentOption2.getTitle();
                    boolean zIsAllowed5 = paymentOptionSberbank.getSavePaymentMethod().isAllowed();
                    List<ConfirmationType> confirmationTypes5 = paymentOptionSberbank.getConfirmationTypes();
                    if (confirmationTypes5 != null) {
                        List<ConfirmationType> list6 = confirmationTypes5;
                        ArrayList arrayList7 = new ArrayList(CollectionsKt.m151055y(list6, 10));
                        Iterator<T> it9 = list6.iterator();
                        while (it9.hasNext()) {
                            arrayList7.add(C27395d.m167036a((ConfirmationType) it9.next()));
                        }
                        listN2 = arrayList7;
                    } else {
                        listN2 = CollectionsKt.m151042n();
                    }
                    sbp = new SberBank(i6, amountM167032a6, c27405pM167038a5, iconUrl4, title4, zIsAllowed5, listN2, paymentOptionSberbank.getSavePaymentInstrument());
                } else if (paymentOptionResponse instanceof PaymentOptionSBP) {
                    PaymentOptionSBP paymentOptionSBP = (PaymentOptionSBP) paymentOptionResponse;
                    Iterator<T> it10 = configPaymentOptions.iterator();
                    do {
                        if (!it10.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        configPaymentOption = (ConfigPaymentOption) it10.next();
                    } while (!Intrinsics.m151739e(configPaymentOption.getMethod(), paymentOptionSBP.getPaymentMethodType().getValue()));
                    Intrinsics.m151744j(paymentOptionSBP, "<this>");
                    Intrinsics.m151744j(configPaymentOption, "configPaymentOption");
                    Amount amountM167032a7 = C27392a.m167032a(paymentOptionSBP.getCharge());
                    Fee fee6 = paymentOptionSBP.getFee();
                    C27405p c27405pM167038a6 = fee6 != null ? C27397f.m167038a(fee6) : null;
                    String iconUrl5 = configPaymentOption.getIconUrl();
                    String title5 = configPaymentOption.getTitle();
                    boolean zIsAllowed6 = paymentOptionSBP.getSavePaymentMethod().isAllowed();
                    List<ConfirmationType> confirmationTypes6 = paymentOptionSBP.getConfirmationTypes();
                    if (confirmationTypes6 != null) {
                        List<ConfirmationType> list7 = confirmationTypes6;
                        ArrayList arrayList8 = new ArrayList(CollectionsKt.m151055y(list7, 10));
                        Iterator<T> it11 = list7.iterator();
                        while (it11.hasNext()) {
                            arrayList8.add(C27395d.m167036a((ConfirmationType) it11.next()));
                        }
                        listN = arrayList8;
                    } else {
                        listN = CollectionsKt.m151042n();
                    }
                    sbp = new SBP(i6, amountM167032a7, c27405pM167038a6, iconUrl5, title5, zIsAllowed6, listN, paymentOptionSBP.getSavePaymentInstrument());
                } else {
                    sbp = null;
                }
                arrayList.add(sbp);
                i6 = i7;
            }
            arrayList.add(sbp);
            i6 = i7;
        }
        List listR0 = CollectionsKt.m151142r0(arrayList);
        ShopProperties shopProperties = paymentOptionsResponse.getShopProperties();
        Intrinsics.m151744j(shopProperties, "<this>");
        boolean zIsSafeDeal = shopProperties.isSafeDeal();
        boolean zIsMarketplace = shopProperties.isMarketplace();
        AgentSchemeData agentSchemeData = shopProperties.getAgentSchemeData();
        return new AbstractC27387k0.b(new C27371c0(listR0, new C27408q0(zIsSafeDeal, zIsMarketplace, agentSchemeData != null ? agentSchemeData.getProviderName() : null)));
    }
}
