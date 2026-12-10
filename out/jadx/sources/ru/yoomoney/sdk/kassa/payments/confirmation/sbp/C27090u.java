package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import com.google.protobuf.DescriptorProtos;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.C27386k;
import ru.yoomoney.sdk.kassa.payments.model.C27420x;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.u */
/* JADX INFO: loaded from: classes8.dex */
public final class C27090u implements InterfaceC27089t {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27087r f191988a;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.u$a */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sbp.SBPConfirmationUseCaseImpl", m151441f = "SBPConfirmationUseCaseImpl.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "getConfirmationDetails")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f191989l;

        /* JADX INFO: renamed from: n */
        public int f191991n;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f191989l = obj;
            this.f191991n |= Integer.MIN_VALUE;
            return C27090u.this.mo166941a(null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.u$b */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sbp.SBPConfirmationUseCaseImpl", m151441f = "SBPConfirmationUseCaseImpl.kt", m151442l = {43}, m151443m = "getPaymentDetails")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public String f191992l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f191993m;

        /* JADX INFO: renamed from: o */
        public int f191995o;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f191993m = obj;
            this.f191995o |= Integer.MIN_VALUE;
            return C27090u.this.mo166942b(null, null, this);
        }
    }

    public C27090u(C27088s paymentDetailsGateway) {
        Intrinsics.m151744j(paymentDetailsGateway, "paymentDetailsGateway");
        this.f191988a = paymentDetailsGateway;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.confirmation.sbp.InterfaceC27089t
    /* JADX INFO: renamed from: a */
    public final Object mo166941a(String str, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f191991n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f191991n = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objMo166939a = aVar.f191989l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f191991n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo166939a);
            InterfaceC27087r interfaceC27087r = this.f191988a;
            aVar.f191991n = 1;
            objMo166939a = interfaceC27087r.mo166939a(str, aVar);
            if (objMo166939a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo166939a);
        }
        AbstractC27387k0 abstractC27387k0 = (AbstractC27387k0) objMo166939a;
        if (abstractC27387k0 instanceof AbstractC27387k0.b) {
            C27386k c27386k = (C27386k) ((AbstractC27387k0.b) abstractC27387k0).f192764a;
            return new AbstractC27083n.c(c27386k.f192761a, c27386k.f192762b);
        }
        if (abstractC27387k0 instanceof AbstractC27387k0.a) {
            return new AbstractC27083n.b(((AbstractC27387k0.a) abstractC27387k0).f192763a);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.confirmation.sbp.InterfaceC27089t
    /* JADX INFO: renamed from: b */
    public final Object mo166942b(String str, String str2, Continuation continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f191995o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f191995o = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objMo166940b = bVar.f191993m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f191995o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo166940b);
            InterfaceC27087r interfaceC27087r = this.f191988a;
            bVar.f191992l = str2;
            bVar.f191995o = 1;
            objMo166940b = interfaceC27087r.mo166940b(str, bVar);
            if (objMo166940b == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = bVar.f191992l;
            ResultKt.m150695b(objMo166940b);
        }
        AbstractC27387k0 abstractC27387k0 = (AbstractC27387k0) objMo166940b;
        if (abstractC27387k0 instanceof AbstractC27387k0.b) {
            C27420x c27420x = (C27420x) ((AbstractC27387k0.b) abstractC27387k0).f192764a;
            return new AbstractC27083n.e(str2, c27420x.f192812a, c27420x.f192813b, c27420x.f192814c);
        }
        if (abstractC27387k0 instanceof AbstractC27387k0.a) {
            return new AbstractC27083n.d(((AbstractC27387k0.a) abstractC27387k0).f192763a);
        }
        throw new NoWhenBranchMatchedException();
    }
}
