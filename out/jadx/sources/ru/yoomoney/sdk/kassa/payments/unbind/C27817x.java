package ru.yoomoney.sdk.kassa.payments.unbind;

import com.google.protobuf.DescriptorProtos;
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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.x */
/* JADX INFO: loaded from: classes11.dex */
public final class C27817x implements InterfaceC27816w {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27526a f194004a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27429c f194005b;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.x$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.unbind.UnbindCardUseCaseImpl", m151441f = "UnbindCardUseCaseImpl.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "unbindCard")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27817x f194006l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f194007m;

        /* JADX INFO: renamed from: o */
        public int f194009o;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f194007m = obj;
            this.f194009o |= Integer.MIN_VALUE;
            return C27817x.this.mo167185a(null, this);
        }
    }

    public C27817x(InterfaceC27526a unbindCardGateway, InterfaceC27429c getLoadedPaymentOptionListRepository) {
        Intrinsics.m151744j(unbindCardGateway, "unbindCardGateway");
        Intrinsics.m151744j(getLoadedPaymentOptionListRepository, "getLoadedPaymentOptionListRepository");
        this.f194004a = unbindCardGateway;
        this.f194005b = getLoadedPaymentOptionListRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.unbind.InterfaceC27816w
    /* JADX INFO: renamed from: a */
    public final Object mo167185a(String str, Continuation continuation) {
        a aVar;
        C27817x c27817x;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f194009o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f194009o = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objMo167081a = aVar.f194007m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f194009o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo167081a);
            InterfaceC27526a interfaceC27526a = this.f194004a;
            aVar.f194006l = this;
            aVar.f194009o = 1;
            objMo167081a = interfaceC27526a.mo167081a(str, aVar);
            if (objMo167081a == objF) {
                return objF;
            }
            c27817x = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c27817x = aVar.f194006l;
            ResultKt.m150695b(objMo167081a);
        }
        AbstractC27387k0 abstractC27387k0 = (AbstractC27387k0) objMo167081a;
        if (abstractC27387k0 instanceof AbstractC27387k0.b) {
            c27817x.f194005b.mo167049a(false);
            return AbstractC27810q.d.f193982a;
        }
        if (abstractC27387k0 instanceof AbstractC27387k0.a) {
            return AbstractC27810q.c.f193981a;
        }
        throw new NoWhenBranchMatchedException();
    }
}
