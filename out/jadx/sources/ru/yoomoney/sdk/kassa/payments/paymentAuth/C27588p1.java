package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.p1 */
/* JADX INFO: loaded from: classes11.dex */
public final class C27588p1 implements InterfaceC27582n1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27564h1 f193370a;

    public C27588p1(InterfaceC27564h1 paymentAuthTypeRepository) {
        Intrinsics.m151744j(paymentAuthTypeRepository, "paymentAuthTypeRepository");
        this.f193370a = paymentAuthTypeRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27582n1
    /* JADX INFO: renamed from: a */
    public final Object mo167097a(Continuation continuation, Amount amount, boolean z2) {
        C27585o1 c27585o1;
        C27588p1 c27588p1;
        Object iVar;
        if (continuation instanceof C27585o1) {
            c27585o1 = (C27585o1) continuation;
            int i3 = c27585o1.f193365p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c27585o1.f193365p = i3 - Integer.MIN_VALUE;
            } else {
                c27585o1 = new C27585o1(this, continuation);
            }
        } else {
            c27585o1 = new C27585o1(this, continuation);
        }
        Object objMo167082a = c27585o1.f193363n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c27585o1.f193365p;
        if (i4 == 0) {
            ResultKt.m150695b(objMo167082a);
            InterfaceC27564h1 interfaceC27564h1 = this.f193370a;
            c27585o1.f193361l = this;
            c27585o1.f193362m = z2;
            c27585o1.f193365p = 1;
            objMo167082a = interfaceC27564h1.mo167082a(c27585o1, amount, z2);
            if (objMo167082a == objF) {
                return objF;
            }
            c27588p1 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = c27585o1.f193362m;
            c27588p1 = c27585o1.f193361l;
            ResultKt.m150695b(objMo167082a);
        }
        AbstractC27387k0 abstractC27387k0 = (AbstractC27387k0) objMo167082a;
        if (abstractC27387k0 instanceof AbstractC27387k0.b) {
            AbstractC27387k0.b bVar = (AbstractC27387k0.b) abstractC27387k0;
            c27588p1.getClass();
            AbstractC27374e abstractC27374e = (AbstractC27374e) bVar.f192764a;
            if (Intrinsics.m151739e(abstractC27374e, AbstractC27374e.b.f192724a)) {
                return new AbstractC27565i.b(z2);
            }
            if (abstractC27374e instanceof AbstractC27374e.e) {
                iVar = new AbstractC27565i.j((AbstractC27374e.e) bVar.f192764a);
            } else {
                iVar = new AbstractC27565i.i(new IllegalStateException("This type " + bVar.f192764a + " not supported"));
            }
        } else {
            if (!(abstractC27387k0 instanceof AbstractC27387k0.a)) {
                throw new NoWhenBranchMatchedException();
            }
            iVar = new AbstractC27565i.i(((AbstractC27387k0.a) abstractC27387k0).f192763a);
        }
        return iVar;
    }
}
