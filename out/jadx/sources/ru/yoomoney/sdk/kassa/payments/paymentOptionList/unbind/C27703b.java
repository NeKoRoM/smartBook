package ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.payment.unbindCard.InterfaceC27526a;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27646h;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind.b */
/* JADX INFO: loaded from: classes11.dex */
public final class C27703b implements InterfaceC27702a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27526a f193723a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27429c f193724b;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind.b$a */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind.UnbindCardUseCaseImpl", m151441f = "UnbindCardUseCaseImpl.kt", m151442l = {C24020c9.f164483J}, m151443m = "unbindCard")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27703b f193725l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f193726m;

        /* JADX INFO: renamed from: o */
        public int f193728o;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193726m = obj;
            this.f193728o |= Integer.MIN_VALUE;
            return C27703b.this.mo167140a(null, this);
        }
    }

    public C27703b(InterfaceC27526a unbindCardGateway, InterfaceC27429c getLoadedPaymentOptionListRepository) {
        Intrinsics.m151744j(unbindCardGateway, "unbindCardGateway");
        Intrinsics.m151744j(getLoadedPaymentOptionListRepository, "getLoadedPaymentOptionListRepository");
        this.f193723a = unbindCardGateway;
        this.f193724b = getLoadedPaymentOptionListRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind.InterfaceC27702a
    /* JADX INFO: renamed from: a */
    public final Object mo167140a(String str, Continuation continuation) {
        a aVar;
        C27703b c27703b;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193728o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193728o = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objMo167081a = aVar.f193726m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193728o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo167081a);
            InterfaceC27526a interfaceC27526a = this.f193723a;
            aVar.f193725l = this;
            aVar.f193728o = 1;
            objMo167081a = interfaceC27526a.mo167081a(str, aVar);
            if (objMo167081a == objF) {
                return objF;
            }
            c27703b = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c27703b = aVar.f193725l;
            ResultKt.m150695b(objMo167081a);
        }
        AbstractC27387k0 abstractC27387k0 = (AbstractC27387k0) objMo167081a;
        if (abstractC27387k0 instanceof AbstractC27387k0.b) {
            c27703b.f193724b.mo167049a(false);
            return AbstractC27646h.o.f193551a;
        }
        if (abstractC27387k0 instanceof AbstractC27387k0.a) {
            return AbstractC27646h.n.f193550a;
        }
        throw new NoWhenBranchMatchedException();
    }
}
