package ru.yoomoney.sdk.kassa.payments.contract;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27418v0;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27406p0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.model.Wallet;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27427a;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.payment.selectOption.C27518a;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.y0 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C27160y0 implements InterfaceC27158x0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27429c f192251a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27427a f192252b;

    /* JADX INFO: renamed from: c */
    public final AccountRepository f192253c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC27823b0 f192254d;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.y0$a */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.contract.SelectPaymentMethodUseCaseImpl", m151441f = "SelectPaymentMethodUseCaseImpl.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "select")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27160y0 f192255l;

        /* JADX INFO: renamed from: m */
        public String f192256m;

        /* JADX INFO: renamed from: n */
        public AbstractC27367a0 f192257n;

        /* JADX INFO: renamed from: o */
        public /* synthetic */ Object f192258o;

        /* JADX INFO: renamed from: q */
        public int f192260q;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f192258o = obj;
            this.f192260q |= Integer.MIN_VALUE;
            return C27160y0.this.mo166977a(0, null, this);
        }
    }

    public C27160y0(InterfaceC27429c getLoadedPaymentOptionListRepository, InterfaceC27427a checkPaymentAuthRequiredGateway, AccountRepository accountRepository, C27728i userAuthInfoRepository) {
        Intrinsics.m151744j(getLoadedPaymentOptionListRepository, "getLoadedPaymentOptionListRepository");
        Intrinsics.m151744j(checkPaymentAuthRequiredGateway, "checkPaymentAuthRequiredGateway");
        Intrinsics.m151744j(accountRepository, "accountRepository");
        Intrinsics.m151744j(userAuthInfoRepository, "userAuthInfoRepository");
        this.f192251a = getLoadedPaymentOptionListRepository;
        this.f192252b = checkPaymentAuthRequiredGateway;
        this.f192253c = accountRepository;
        this.f192254d = userAuthInfoRepository;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:? A[LOOP:0: B:54:0x00e1->B:64:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.contract.InterfaceC27158x0
    /* JADX INFO: renamed from: a */
    public final Object mo166977a(int i3, String str, Continuation continuation) {
        a aVar;
        Object next;
        AbstractC27367a0 abstractC27367a0;
        C27160y0 c27160y0;
        AbstractC27367a0 abstractC27367a1;
        BankCardPaymentOption bankCardPaymentOption;
        List<C27421y> paymentInstruments;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i4 = aVar.f192260q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                aVar.f192260q = i4 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f192258o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = aVar.f192260q;
        boolean z2 = true;
        C27421y c27421y = null;
        Object obj2 = null;
        c27421y = null;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            Iterator it = this.f192251a.mo167048a().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AbstractC27367a0) next).getId() != i3);
            abstractC27367a0 = (AbstractC27367a0) next;
            if (abstractC27367a0 == null) {
                return new AbstractC27091a.d(new C27406p0(i3));
            }
            String strMo167149c = this.f192254d.mo167149c();
            if (strMo167149c == null || !(abstractC27367a0 instanceof Wallet)) {
                c27160y0 = this;
            } else {
                AccountRepository accountRepository = this.f192253c;
                aVar.f192255l = this;
                aVar.f192256m = str;
                aVar.f192257n = abstractC27367a0;
                aVar.f192260q = 1;
                Object objAccount = accountRepository.account(strMo167149c, aVar);
                if (objAccount == objF) {
                    return objF;
                }
                c27160y0 = this;
                obj = objAccount;
                abstractC27367a1 = abstractC27367a0;
            }
            if (((abstractC27367a0 instanceof AbstractC27418v0) || !c27160y0.f192252b.mo167046d()) && !(abstractC27367a0 instanceof LinkedCard)) {
            }
            if (abstractC27367a0 instanceof BankCardPaymentOption) {
                bankCardPaymentOption = (BankCardPaymentOption) abstractC27367a0;
            } else {
                bankCardPaymentOption = null;
            }
            if (bankCardPaymentOption != null && (paymentInstruments = bankCardPaymentOption.getPaymentInstruments()) != null) {
                for (Object obj3 : paymentInstruments) {
                    if (Intrinsics.m151739e(((C27421y) obj3).f192815b, str)) {
                        obj2 = obj3;
                        break;
                    }
                }
                c27421y = (C27421y) obj2;
            }
            return new AbstractC27091a.e(new C27518a(abstractC27367a0, c27421y, z2));
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        abstractC27367a1 = aVar.f192257n;
        str = aVar.f192256m;
        c27160y0 = aVar.f192255l;
        ResultKt.m150695b(obj);
        Result result = (Result) obj;
        if (result instanceof Result.Success) {
            UserAccount userAccount = (UserAccount) ((Result.Success) result).getValue();
            c27160y0.f192254d.mo167148b(userAccount.getDisplayName().getTitle());
            c27160y0.f192254d.mo167150c(userAccount.getAvatar().getUrl());
        }
        abstractC27367a0 = abstractC27367a1;
        z2 = abstractC27367a0 instanceof AbstractC27418v0 ? false : false;
        if (abstractC27367a0 instanceof BankCardPaymentOption) {
            bankCardPaymentOption = (BankCardPaymentOption) abstractC27367a0;
        } else {
            bankCardPaymentOption = null;
        }
        if (bankCardPaymentOption != null) {
            while (r8.hasNext()) {
                if (Intrinsics.m151739e(((C27421y) obj3).f192815b, str)) {
                    obj2 = obj3;
                    break;
                }
            }
            c27421y = (C27421y) obj2;
        }
        return new AbstractC27091a.e(new C27518a(abstractC27367a0, c27421y, z2));
    }
}
