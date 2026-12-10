package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import ru.yoomoney.sdk.kassa.payments.model.C27368b;
import ru.yoomoney.sdk.kassa.payments.model.C27420x;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27414t0;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.model.C27505a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.model.PrioritySbpBank;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.d1 */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C27452d1 implements InterfaceC27449c1 {

    /* JADX INFO: renamed from: a */
    public final Context f192925a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27455e1 f192926b;

    /* JADX INFO: renamed from: c */
    public boolean f192927c;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.d1$a */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f192928a;

        static {
            int[] iArr = new int[EnumC27414t0.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f192928a = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.d1$b */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListInteractorImpl", m151441f = "BankListInteractor.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS, 79, 80}, m151443m = "getPaymentStatus")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27452d1 f192929l;

        /* JADX INFO: renamed from: m */
        public String f192930m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f192931n;

        /* JADX INFO: renamed from: p */
        public int f192933p;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f192931n = obj;
            this.f192933p |= Integer.MIN_VALUE;
            return C27452d1.this.mo167056b(null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.d1$c */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListInteractorImpl", m151441f = "BankListInteractor.kt", m151442l = {66}, m151443m = "getPriorityBanks")
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public List f192934l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f192935m;

        /* JADX INFO: renamed from: o */
        public int f192937o;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f192935m = obj;
            this.f192937o |= Integer.MIN_VALUE;
            return C27452d1.this.mo167059d(null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.d1$d */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListInteractorImpl", m151441f = "BankListInteractor.kt", m151442l = {95}, m151443m = "getPrioritySbpBanks")
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27452d1 f192938l;

        /* JADX INFO: renamed from: m */
        public List f192939m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f192940n;

        /* JADX INFO: renamed from: p */
        public int f192942p;

        public d(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f192940n = obj;
            this.f192942p |= Integer.MIN_VALUE;
            return C27452d1.this.m167060e(null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.d1$e */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListInteractorImpl", m151441f = "BankListInteractor.kt", m151442l = {IronSourceConstants.SET_USER_ID, IronSourceConstants.REGISTER_TRIGGER}, m151443m = "getSbpBanks")
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public Object f192943l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f192944m;

        /* JADX INFO: renamed from: o */
        public int f192946o;

        public e(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f192944m = obj;
            this.f192946o |= Integer.MIN_VALUE;
            return C27452d1.this.mo167054a(null, this);
        }
    }

    public C27452d1(Context context, InterfaceC27455e1 bankListRepository) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(bankListRepository, "bankListRepository");
        this.f192925a = context;
        this.f192926b = bankListRepository;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27449c1
    /* JADX INFO: renamed from: a */
    public final Object mo167054a(String str, Continuation continuation) {
        e eVar;
        Object objMo167061a;
        C27452d1 c27452d1;
        List list;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i3 = eVar.f192946o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eVar.f192946o = i3 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.f192944m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = eVar.f192946o;
        if (i4 != 0) {
            if (i4 == 1) {
                c27452d1 = (C27452d1) eVar.f192943l;
                ResultKt.m150695b(obj);
                objMo167061a = ((Result) obj).getValue();
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) eVar.f192943l;
                ResultKt.m150695b(obj);
            }
            List list2 = (List) obj;
            return list2.isEmpty() ? new AbstractC27438a.f(list, list2) : new AbstractC27438a.i(list2, list);
        }
        ResultKt.m150695b(obj);
        InterfaceC27455e1 interfaceC27455e1 = this.f192926b;
        eVar.f192943l = this;
        eVar.f192946o = 1;
        objMo167061a = interfaceC27455e1.mo167061a(str, eVar);
        if (objMo167061a == objF) {
            return objF;
        }
        c27452d1 = this;
        Throwable thM150688e = Result.m150688e(objMo167061a);
        if (thM150688e != null) {
            return new AbstractC27438a.e(thM150688e);
        }
        List list3 = (List) objMo167061a;
        eVar.f192943l = list3;
        eVar.f192946o = 2;
        Object objM167060e = c27452d1.m167060e(list3, eVar);
        if (objM167060e == objF) {
            return objF;
        }
        obj = objM167060e;
        list = list3;
        List list4 = (List) obj;
        if (list4.isEmpty()) {
        }
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27449c1
    /* JADX INFO: renamed from: a */
    public final boolean mo167055a() {
        return this.f192927c;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27449c1
    /* JADX INFO: renamed from: b */
    public final Object mo167056b(String str, Continuation continuation) {
        b bVar;
        Object objMo167062b;
        C27452d1 c27452d1;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f192933p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f192933p = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objMo167056b = bVar.f192931n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f192933p;
        if (i4 != 0) {
            if (i4 == 1) {
                str = bVar.f192930m;
                c27452d1 = bVar.f192929l;
                ResultKt.m150695b(objMo167056b);
                objMo167062b = ((Result) objMo167056b).getValue();
            } else if (i4 == 2) {
                str = bVar.f192930m;
                c27452d1 = bVar.f192929l;
                ResultKt.m150695b(objMo167056b);
                bVar.f192929l = null;
                bVar.f192930m = null;
                bVar.f192933p = 3;
                objMo167056b = c27452d1.mo167056b(str, bVar);
                if (objMo167056b == objF) {
                    return objF;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objMo167056b);
            }
            return (AbstractC27438a) objMo167056b;
        }
        ResultKt.m150695b(objMo167056b);
        InterfaceC27455e1 interfaceC27455e1 = this.f192926b;
        bVar.f192929l = this;
        bVar.f192930m = str;
        bVar.f192933p = 1;
        objMo167062b = interfaceC27455e1.mo167062b(str, bVar);
        if (objMo167062b == objF) {
            return objF;
        }
        c27452d1 = this;
        Throwable thM150688e = Result.m150688e(objMo167062b);
        if (thM150688e == null) {
            return a.f192928a[((C27420x) objMo167062b).f192814c.ordinal()] == 1 ? AbstractC27438a.j.f192874a : AbstractC27438a.k.f192875a;
        }
        if (thM150688e instanceof C27368b) {
            C27368b c27368b = (C27368b) thM150688e;
            if (c27368b.mo167029a().f192770e != null) {
                Integer num = c27368b.mo167029a().f192770e;
                if (num == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                long jIntValue = num.intValue();
                bVar.f192929l = c27452d1;
                bVar.f192930m = str;
                bVar.f192933p = 2;
                if (DelayKt.m158438b(jIntValue, bVar) == objF) {
                    return objF;
                }
                bVar.f192929l = null;
                bVar.f192930m = null;
                bVar.f192933p = 3;
                objMo167056b = c27452d1.mo167056b(str, bVar);
                if (objMo167056b == objF) {
                    return objF;
                }
                return (AbstractC27438a) objMo167056b;
            }
        }
        return new AbstractC27438a.l(thM150688e);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27449c1
    /* JADX INFO: renamed from: b */
    public final void mo167057b() {
        this.f192927c = true;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27449c1
    /* JADX INFO: renamed from: c */
    public final ArrayList mo167058c(String searchText, List banks) {
        Intrinsics.m151744j(searchText, "searchText");
        Intrinsics.m151744j(banks, "banks");
        ArrayList arrayList = new ArrayList();
        for (Object obj : banks) {
            C27505a c27505a = (C27505a) obj;
            if (StringsKt.m158003U(c27505a.f193067c, searchText, true) || StringsKt.m158003U(c27505a.f193066b, searchText, true)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27449c1
    /* JADX INFO: renamed from: d */
    public final Object mo167059d(List list, Continuation continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i3 = cVar.f192937o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cVar.f192937o = i3 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objM167060e = cVar.f192935m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cVar.f192937o;
        if (i4 == 0) {
            ResultKt.m150695b(objM167060e);
            cVar.f192934l = list;
            cVar.f192937o = 1;
            objM167060e = m167060e(list, cVar);
            if (objM167060e == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = cVar.f192934l;
            ResultKt.m150695b(objM167060e);
        }
        return new AbstractC27438a.i((List) objM167060e, list);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m167060e(List list, Continuation continuation) {
        d dVar;
        Object objMo167063c;
        C27452d1 c27452d1;
        Object next;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i3 = dVar.f192942p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dVar.f192942p = i3 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f192940n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dVar.f192942p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27455e1 interfaceC27455e1 = this.f192926b;
            Context context = this.f192925a;
            dVar.f192938l = this;
            dVar.f192939m = list;
            dVar.f192942p = 1;
            objMo167063c = interfaceC27455e1.mo167063c(context, dVar);
            if (objMo167063c == objF) {
                return objF;
            }
            c27452d1 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = dVar.f192939m;
            c27452d1 = dVar.f192938l;
            ResultKt.m150695b(obj);
            objMo167063c = ((Result) obj).getValue();
        }
        if (Result.m150690g(objMo167063c)) {
            objMo167063c = null;
        }
        List listN = (List) objMo167063c;
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            C27505a c27505a = (C27505a) obj2;
            Iterator it = listN.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                PrioritySbpBank prioritySbpBank = (PrioritySbpBank) next;
                if (Intrinsics.m151739e(prioritySbpBank.getMemberId(), c27505a.f193065a)) {
                    Context context2 = c27452d1.f192925a;
                    String packageName = prioritySbpBank.getPackageName();
                    Intrinsics.m151744j(context2, "context");
                    Intrinsics.m151744j(packageName, "packageName");
                    try {
                        context2.getPackageManager().getPackageInfo(packageName, 0);
                        break;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
            }
            if (next != null) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
