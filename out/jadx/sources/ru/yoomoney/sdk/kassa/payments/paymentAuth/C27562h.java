package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import com.google.protobuf.DescriptorProtos;
import com.json.C14170v8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27388l;
import ru.yoomoney.sdk.kassa.payments.model.C27368b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.h */
/* JADX INFO: loaded from: classes.dex */
public final class C27562h implements InterfaceC27573k1 {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.h$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.MockProcessPaymentAuthRepository", m151441f = "MockProcessPaymentAuthRepository.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "getPaymentAuthToken")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public AbstractC27388l f193291l;

        /* JADX INFO: renamed from: m */
        public String f193292m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f193293n;

        /* JADX INFO: renamed from: p */
        public int f193295p;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193293n = obj;
            this.f193295p |= Integer.MIN_VALUE;
            return C27562h.this.mo167083b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.h$b */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.MockProcessPaymentAuthRepository", m151441f = "MockProcessPaymentAuthRepository.kt", m151442l = {43}, m151443m = "getPaymentAuthToken")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public AbstractC27388l f193296l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f193297m;

        /* JADX INFO: renamed from: o */
        public int f193299o;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193297m = obj;
            this.f193299o |= Integer.MIN_VALUE;
            return C27562h.this.mo167084c(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27573k1
    /* JADX INFO: renamed from: b */
    public final Object mo167083b(AbstractC27388l abstractC27388l, String str, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193295p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193295p = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f193293n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193295p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            aVar.f193291l = abstractC27388l;
            aVar.f193292m = str;
            aVar.f193295p = 1;
            if (DelayKt.m158438b(1000L, aVar) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = aVar.f193292m;
            abstractC27388l = aVar.f193291l;
            ResultKt.m150695b(obj);
        }
        if (Intrinsics.m151739e(str, C14170v8.f.f104067e)) {
            return new AbstractC27387k0.b(new C27567i1(new AbstractC27374e.e(60, 4, Boxing.m151437e(3), Boxing.m151437e(3))));
        }
        if (Intrinsics.m151739e(str, "tech")) {
            return new AbstractC27387k0.a(new C27368b());
        }
        return new AbstractC27387k0.b(new C27558f1(abstractC27388l + str));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27573k1
    /* JADX INFO: renamed from: c */
    public final Object mo167084c(AbstractC27388l abstractC27388l, Continuation continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f193299o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f193299o = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f193297m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f193299o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            bVar.f193296l = abstractC27388l;
            bVar.f193299o = 1;
            if (DelayKt.m158438b(1000L, bVar) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC27388l = bVar.f193296l;
            ResultKt.m150695b(obj);
        }
        return new AbstractC27387k0.b(new C27558f1(abstractC27388l.toString()));
    }
}
