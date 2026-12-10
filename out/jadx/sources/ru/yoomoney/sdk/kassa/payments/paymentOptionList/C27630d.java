package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27341r;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27388l;
import ru.yoomoney.sdk.kassa.payments.model.C27404o0;
import ru.yoomoney.sdk.kassa.payments.model.C27417v;
import ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.InterfaceC27434b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.d */
/* JADX INFO: loaded from: classes12.dex */
public final class C27630d implements InterfaceC27434b {

    /* JADX INFO: renamed from: a */
    public final Context f193485a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27434b f193486b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27341r f193487c;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.d$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.InternetDependentRepository", m151441f = "InternetDependentRepository.kt", m151442l = {43}, m151443m = "getPaymentOptions")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27630d f193488l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f193489m;

        /* JADX INFO: renamed from: o */
        public int f193491o;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193489m = obj;
            this.f193491o |= Integer.MIN_VALUE;
            return C27630d.this.mo167052a(null, null, this);
        }
    }

    public C27630d(Context context, C27618a paymentOptionListRepository, InterfaceC27341r errorReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(paymentOptionListRepository, "paymentOptionListRepository");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        this.f193485a = context;
        this.f193486b = paymentOptionListRepository;
        this.f193487c = errorReporter;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.InterfaceC27434b
    /* JADX INFO: renamed from: a */
    public final Object mo167052a(Amount amount, AbstractC27388l abstractC27388l, Continuation continuation) {
        a aVar;
        C27630d c27630d;
        NetworkInfo activeNetworkInfo;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193491o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193491o = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objMo167052a = aVar.f193489m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193491o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo167052a);
            try {
                Context context = this.f193485a;
                Intrinsics.m151744j(context, "<this>");
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (!Intrinsics.m151739e((connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) ? null : Boolean.valueOf(activeNetworkInfo.isConnectedOrConnecting()), Boolean.TRUE)) {
                    throw new C27417v();
                }
                InterfaceC27434b interfaceC27434b = this.f193486b;
                aVar.f193488l = this;
                aVar.f193491o = 1;
                objMo167052a = interfaceC27434b.mo167052a(amount, abstractC27388l, aVar);
                if (objMo167052a == objF) {
                    return objF;
                }
                c27630d = this;
            } catch (Throwable th) {
                th = th;
                c27630d = this;
                c27630d.f193487c.mo167025a(new C27404o0(th));
                return new AbstractC27387k0.a(th);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c27630d = aVar.f193488l;
            try {
                ResultKt.m150695b(objMo167052a);
            } catch (Throwable th2) {
                th = th2;
                c27630d.f193487c.mo167025a(new C27404o0(th));
                return new AbstractC27387k0.a(th);
            }
        }
        return (AbstractC27387k0) objMo167052a;
    }
}
