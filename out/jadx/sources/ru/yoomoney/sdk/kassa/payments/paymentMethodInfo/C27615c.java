package ru.yoomoney.sdk.kassa.payments.paymentMethodInfo;

import com.google.protobuf.DescriptorProtos;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.C27410r0;
import ru.yoomoney.sdk.kassa.payments.payment.unbindCard.InterfaceC27526a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.c */
/* JADX INFO: loaded from: classes.dex */
public final class C27615c implements InterfaceC27526a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27004c f193445a;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.c$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.UnbindCardMethodInfoGateway", m151441f = "UnbindCardMethodInfoGateway.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "unbindCard")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f193446l;

        /* JADX INFO: renamed from: n */
        public int f193448n;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193446l = obj;
            this.f193448n |= Integer.MIN_VALUE;
            return C27615c.this.mo167081a(null, this);
        }
    }

    public C27615c(InterfaceC27004c paymentsApi) {
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        this.f193445a = paymentsApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.unbindCard.InterfaceC27526a
    /* JADX INFO: renamed from: a */
    public final Object mo167081a(String str, Continuation continuation) {
        a aVar;
        Object objM166910d;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193448n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193448n = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f193446l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193448n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27004c interfaceC27004c = this.f193445a;
            aVar.f193448n = 1;
            objM166910d = interfaceC27004c.m166910d(str, aVar);
            if (objM166910d == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM166910d = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166910d);
        if (thM150688e != null) {
            return new AbstractC27387k0.a(thM150688e);
        }
        return new AbstractC27387k0.b(C27410r0.f192800a);
    }
}
