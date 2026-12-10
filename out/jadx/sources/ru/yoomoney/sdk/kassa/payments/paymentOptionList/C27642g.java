package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import com.group_ib.sdk.C12512b;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.DelayKt;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27388l;
import ru.yoomoney.sdk.kassa.payments.model.AbstractWallet;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27366a;
import ru.yoomoney.sdk.kassa.payments.model.C27371c0;
import ru.yoomoney.sdk.kassa.payments.model.C27376f;
import ru.yoomoney.sdk.kassa.payments.model.C27405p;
import ru.yoomoney.sdk.kassa.payments.model.C27408q0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.ConfirmationType;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27378g;
import ru.yoomoney.sdk.kassa.payments.model.SBP;
import ru.yoomoney.sdk.kassa.payments.model.SberBank;
import ru.yoomoney.sdk.kassa.payments.model.Wallet;
import ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.InterfaceC27434b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C27642g implements InterfaceC27434b {

    /* JADX INFO: renamed from: a */
    public final int f193517a;

    /* JADX INFO: renamed from: b */
    public final C27405p f193518b;

    /* JADX INFO: renamed from: c */
    public final String f193519c;

    /* JADX INFO: renamed from: d */
    public final Random f193520d = new Random();

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.g$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.MockPaymentOptionListRepository", m151441f = "MockPaymentOptionListRepository.kt", m151442l = {78}, m151443m = "getPaymentOptions")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27642g f193521l;

        /* JADX INFO: renamed from: m */
        public Amount f193522m;

        /* JADX INFO: renamed from: n */
        public AbstractC27388l f193523n;

        /* JADX INFO: renamed from: o */
        public /* synthetic */ Object f193524o;

        /* JADX INFO: renamed from: q */
        public int f193526q;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193524o = obj;
            this.f193526q |= Integer.MIN_VALUE;
            return C27642g.this.mo167052a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.g$b */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Integer, Integer> {
        public b(Integer num) {
            super(1, num, Integer.TYPE, "plus", "plus(I)I", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Integer.valueOf(((Number) this.receiver).intValue() + ((Number) obj).intValue());
        }
    }

    public C27642g(int i3, C27405p c27405p, String str) {
        this.f193517a = i3;
        this.f193518b = c27405p;
        this.f193519c = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.InterfaceC27434b
    /* JADX INFO: renamed from: a */
    public final Object mo167052a(Amount amount, AbstractC27388l abstractC27388l, Continuation continuation) {
        a aVar;
        Amount amount2;
        C27642g c27642g;
        AbstractC27388l abstractC27388l2;
        BigDecimal value;
        List listQ;
        List listQ2;
        Amount amount3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193526q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193526q = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f193524o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193526q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            aVar.f193521l = this;
            amount2 = amount;
            aVar.f193522m = amount2;
            aVar.f193523n = abstractC27388l;
            aVar.f193526q = 1;
            if (DelayKt.m158438b(1000L, aVar) == objF) {
                return objF;
            }
            c27642g = this;
            abstractC27388l2 = abstractC27388l;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC27388l2 = aVar.f193523n;
            Amount amount4 = aVar.f193522m;
            c27642g = aVar.f193521l;
            ResultKt.m150695b(obj);
            amount2 = amount4;
        }
        Iterator f180295a = SequencesKt.m157785i(Boxing.m151437e(0), new b(Boxing.m151437e(1))).getF180295a();
        BigDecimal value2 = amount2.getValue();
        C27405p c27405p = c27642g.f193518b;
        if (c27405p == null || (amount3 = c27405p.f192792b) == null || (value = amount3.getValue()) == null) {
            value = BigDecimal.ZERO;
        }
        Intrinsics.m151743i(value, "fee?.service?.value ?: BigDecimal.ZERO");
        BigDecimal bigDecimalAdd = value2.add(value);
        Intrinsics.m151743i(bigDecimalAdd, "this.add(other)");
        Amount amount5 = new Amount(bigDecimalAdd, amount2.getCurrency());
        if (!(abstractC27388l2 instanceof C27376f)) {
            if (!Intrinsics.m151739e(abstractC27388l2, C27366a.f192702a)) {
                throw new NoWhenBranchMatchedException();
            }
            C27405p c27405p2 = c27642g.f193518b;
            int iIntValue = ((Number) f180295a.next()).intValue();
            Amount amount6 = new Amount(amount5.getValue(), amount5.getCurrency());
            ConfirmationType confirmationType = ConfirmationType.REDIRECT;
            AbstractWallet abstractWallet = new AbstractWallet(iIntValue, amount6, c27405p2, null, null, true, CollectionsKt.m151033e(confirmationType), false);
            SberBank sberBank = new SberBank(((Number) f180295a.next()).intValue(), new Amount(amount5.getValue(), amount5.getCurrency()), c27405p2, null, null, true, CollectionsKt.m151045q(ConfirmationType.MOBILE_APPLICATION, confirmationType, ConfirmationType.EXTERNAL), false);
            int iIntValue2 = ((Number) f180295a.next()).intValue();
            Amount amount7 = new Amount(amount5.getValue(), amount5.getCurrency());
            List listE = CollectionsKt.m151033e(confirmationType);
            if (c27642g.f193519c == null) {
                listQ = CollectionsKt.m151042n();
            } else {
                EnumC27378g enumC27378g = EnumC27378g.MASTER_CARD;
                listQ = CollectionsKt.m151045q(new C27421y("1", "1234", "987654", true, enumC27378g), new C27421y("2", "5678", "987654", false, enumC27378g), new C27421y("3", "9012", "987654", false, enumC27378g));
            }
            return new AbstractC27387k0.b(new C27371c0(CollectionsKt.m151045q(abstractWallet, sberBank, new BankCardPaymentOption(iIntValue2, amount7, c27405p2, null, null, true, listE, listQ, false), new SBP(((Number) f180295a.next()).intValue(), amount5, c27405p2, null, null, true, CollectionsKt.m151033e(confirmationType), true)), new C27408q0(true, true, null)));
        }
        C27405p c27405p3 = c27642g.f193518b;
        ArrayList arrayList = new ArrayList();
        int[] iArrM88986b = C12512b.m88986b(4);
        int i5 = C27665l2.f193632a;
        int i6 = i5 + 1;
        C27665l2.f193632a = i6;
        int i7 = iArrM88986b[i5];
        if (i6 == C12512b.m88986b(4).length) {
            C27665l2.f193632a = 0;
        }
        int iIntValue3 = ((Number) f180295a.next()).intValue();
        BigDecimal TEN = BigDecimal.TEN;
        Intrinsics.m151743i(TEN, "TEN");
        Amount amount8 = new Amount(TEN, amount5.getCurrency());
        ConfirmationType confirmationType2 = ConfirmationType.REDIRECT;
        arrayList.add(new Wallet(iIntValue3, amount5, c27405p3, "11234567887654321", amount8, null, null, true, CollectionsKt.m151033e(confirmationType2), false));
        CollectionsKt.m151061F(arrayList, SequencesKt.m157804L(SequencesKt.m157786j(new C27638f(f180295a, c27642g, amount5, c27405p3)), c27642g.f193517a));
        arrayList.add(new SberBank(((Number) f180295a.next()).intValue(), amount5, c27405p3, null, null, true, CollectionsKt.m151045q(ConfirmationType.MOBILE_APPLICATION, confirmationType2, ConfirmationType.EXTERNAL), false));
        int iIntValue4 = ((Number) f180295a.next()).intValue();
        boolean zM167117a = C27665l2.m167117a(i7);
        List listE2 = CollectionsKt.m151033e(confirmationType2);
        if (c27642g.f193519c == null) {
            listQ2 = CollectionsKt.m151042n();
        } else {
            EnumC27378g enumC27378g2 = EnumC27378g.MASTER_CARD;
            listQ2 = CollectionsKt.m151045q(new C27421y("1", "1234", "987654", true, enumC27378g2), new C27421y("2", "5678", "987654", false, enumC27378g2), new C27421y("3", "9012", "987654", false, enumC27378g2));
        }
        arrayList.add(new BankCardPaymentOption(iIntValue4, amount5, c27405p3, null, null, C27665l2.m167118b(i7), listE2, listQ2, zM167117a));
        arrayList.add(new SBP(((Number) f180295a.next()).intValue(), amount5, c27405p3, null, null, C27665l2.m167118b(i7), CollectionsKt.m151033e(confirmationType2), C27665l2.m167117a(i7)));
        return new AbstractC27387k0.b(new C27371c0(CollectionsKt.m151137o1(arrayList), new C27408q0(true, true, null)));
    }
}
