package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27341r;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27388l;
import ru.yoomoney.sdk.kassa.payments.model.C27368b;
import ru.yoomoney.sdk.kassa.payments.model.C27376f;
import ru.yoomoney.sdk.kassa.payments.model.C27404o0;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.m1 */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C27579m1 implements InterfaceC27576l1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27573k1 f193343a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27428b f193344b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27561g1 f193345c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC27341r f193346d;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.m1$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.ProcessPaymentAuthUseCaseImpl", m151441f = "ProcessPaymentAuthUseCaseImpl.kt", m151442l = {49, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "process")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27579m1 f193347l;

        /* JADX INFO: renamed from: m */
        public boolean f193348m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f193349n;

        /* JADX INFO: renamed from: p */
        public int f193351p;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193349n = obj;
            this.f193351p |= Integer.MIN_VALUE;
            return C27579m1.this.mo167096a(null, false, this);
        }
    }

    public C27579m1(InterfaceC27573k1 processPaymentAuthRepository, InterfaceC27428b currentUserRepository, InterfaceC27561g1 paymentAuthTokenRepository, InterfaceC27341r errorReporter) {
        Intrinsics.m151744j(processPaymentAuthRepository, "processPaymentAuthRepository");
        Intrinsics.m151744j(currentUserRepository, "currentUserRepository");
        Intrinsics.m151744j(paymentAuthTokenRepository, "paymentAuthTokenRepository");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        this.f193343a = processPaymentAuthRepository;
        this.f193344b = currentUserRepository;
        this.f193345c = paymentAuthTokenRepository;
        this.f193346d = errorReporter;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:62:0x010e  */
    /* JADX WARN: Code duplicated, block: B:70:0x012a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:74:0x013d A[PHI: r6
      0x013d: PHI (r6v28 ru.yoomoney.sdk.kassa.payments.paymentAuth.g1) = (r6v26 ru.yoomoney.sdk.kassa.payments.paymentAuth.g1), (r6v33 ru.yoomoney.sdk.kassa.payments.paymentAuth.g1) binds: [B:29:0x0079, B:73:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0143  */
    /* JADX WARN: Code duplicated, block: B:78:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x0151  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00a1, please report this as an issue */
    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27576l1
    /* JADX INFO: renamed from: a */
    public final Object mo167096a(String str, boolean z2, Continuation continuation) {
        a aVar;
        C27579m1 c27579m1;
        C27579m1 c27579m2;
        AbstractC27387k0 abstractC27387k0;
        AbstractC27387k0.a aVar2;
        Throwable th;
        int iOrdinal;
        AbstractC27570j1 abstractC27570j1;
        C27567i1 c27567i1;
        AbstractC27374e abstractC27374e;
        Integer num;
        InterfaceC27561g1 interfaceC27561g1;
        AbstractC27387k0 abstractC27387k1;
        Object obj;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193351p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193351p = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objMo167084c = aVar.f193349n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193351p;
        if (i4 == 0) {
            ResultKt.m150695b(objMo167084c);
            AbstractC27388l abstractC27388lMo166992a = this.f193344b.mo166992a();
            try {
                if (!(abstractC27388lMo166992a instanceof C27376f)) {
                    throw new IllegalStateException("can't submit payment auth for anonymous user");
                }
                if (str != null) {
                    InterfaceC27573k1 interfaceC27573k1 = this.f193343a;
                    aVar.f193347l = this;
                    aVar.f193348m = z2;
                    aVar.f193351p = 1;
                    objMo167084c = interfaceC27573k1.mo167083b(abstractC27388lMo166992a, str, aVar);
                    if (objMo167084c == objF) {
                        return objF;
                    }
                    c27579m2 = this;
                    abstractC27387k0 = (AbstractC27387k0) objMo167084c;
                    if (abstractC27387k0 instanceof AbstractC27387k0.b) {
                        if (abstractC27387k0 instanceof AbstractC27387k0.a) {
                            throw new NoWhenBranchMatchedException();
                        }
                        aVar2 = (AbstractC27387k0.a) abstractC27387k0;
                        th = aVar2.f192763a;
                        if (th instanceof C27368b) {
                            return new AbstractC27565i.a(th);
                        }
                        iOrdinal = ((C27368b) th).mo167029a().f192766a.ordinal();
                        if (iOrdinal != 13) {
                            if (iOrdinal != 17) {
                                if (iOrdinal != 19) {
                                    return new AbstractC27565i.a(aVar2.f192763a);
                                }
                            }
                        }
                        return new AbstractC27565i.d(aVar2.f192763a);
                    }
                    abstractC27570j1 = (AbstractC27570j1) ((AbstractC27387k0.b) abstractC27387k0).f192764a;
                    if (!(abstractC27570j1 instanceof C27558f1)) {
                        if (abstractC27570j1 instanceof C27567i1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c27567i1 = (C27567i1) abstractC27570j1;
                        abstractC27374e = c27567i1.f193317a;
                        if (!(abstractC27374e instanceof AbstractC27374e.e)) {
                            num = ((AbstractC27374e.e) abstractC27374e).f192730d;
                            if (num != null) {
                            }
                            return new AbstractC27565i.g((AbstractC27374e.e) c27567i1.f193317a);
                        }
                        return new AbstractC27565i.a(new IllegalStateException("Auth type: " + c27567i1.f193317a + " not supported"));
                    }
                    interfaceC27561g1 = c27579m2.f193345c;
                    interfaceC27561g1.mo167094d(((C27558f1) abstractC27570j1).f193287a);
                    if (z2) {
                        interfaceC27561g1.mo167093b();
                    }
                    return AbstractC27565i.f.f193308a;
                }
                InterfaceC27573k1 interfaceC27573k2 = this.f193343a;
                aVar.f193347l = this;
                aVar.f193348m = z2;
                aVar.f193351p = 2;
                objMo167084c = interfaceC27573k2.mo167084c(abstractC27388lMo166992a, aVar);
                if (objMo167084c == objF) {
                    return objF;
                }
                c27579m1 = this;
                abstractC27387k1 = (AbstractC27387k0) objMo167084c;
                if (abstractC27387k1 instanceof AbstractC27387k0.b) {
                    if (abstractC27387k1 instanceof AbstractC27387k0.a) {
                        return new AbstractC27565i.a(((AbstractC27387k0.a) abstractC27387k1).f192763a);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                obj = ((AbstractC27387k0.b) abstractC27387k1).f192764a;
                if (obj instanceof C27558f1) {
                    interfaceC27561g1 = c27579m1.f193345c;
                    interfaceC27561g1.mo167094d(((C27558f1) obj).f193287a);
                    if (z2) {
                        interfaceC27561g1.mo167093b();
                    }
                }
            } catch (IllegalStateException e3) {
                this.f193346d.mo167025a(new C27404o0(e3));
                return new AbstractC27565i.a(e3);
            }
        } else {
            if (i4 == 1) {
                z2 = aVar.f193348m;
                c27579m2 = aVar.f193347l;
                ResultKt.m150695b(objMo167084c);
                abstractC27387k0 = (AbstractC27387k0) objMo167084c;
                if (abstractC27387k0 instanceof AbstractC27387k0.b) {
                    if (abstractC27387k0 instanceof AbstractC27387k0.a) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar2 = (AbstractC27387k0.a) abstractC27387k0;
                    th = aVar2.f192763a;
                    if (th instanceof C27368b) {
                        return new AbstractC27565i.a(th);
                    }
                    iOrdinal = ((C27368b) th).mo167029a().f192766a.ordinal();
                    if (iOrdinal != 13 && iOrdinal != 16) {
                        if (iOrdinal != 17) {
                            if (iOrdinal != 19 && iOrdinal != 20) {
                                return new AbstractC27565i.a(aVar2.f192763a);
                            }
                        }
                    }
                    return new AbstractC27565i.d(aVar2.f192763a);
                }
                abstractC27570j1 = (AbstractC27570j1) ((AbstractC27387k0.b) abstractC27387k0).f192764a;
                if (!(abstractC27570j1 instanceof C27558f1)) {
                    interfaceC27561g1 = c27579m2.f193345c;
                    interfaceC27561g1.mo167094d(((C27558f1) abstractC27570j1).f193287a);
                    if (z2) {
                        interfaceC27561g1.mo167093b();
                    }
                } else {
                    if (abstractC27570j1 instanceof C27567i1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c27567i1 = (C27567i1) abstractC27570j1;
                    abstractC27374e = c27567i1.f193317a;
                    if (!(abstractC27374e instanceof AbstractC27374e.e)) {
                        return new AbstractC27565i.a(new IllegalStateException("Auth type: " + c27567i1.f193317a + " not supported"));
                    }
                    num = ((AbstractC27374e.e) abstractC27374e).f192730d;
                    if (num != null || num.intValue() != 0) {
                        return new AbstractC27565i.g((AbstractC27374e.e) c27567i1.f193317a);
                    }
                }
                return AbstractC27565i.f.f193308a;
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = aVar.f193348m;
            c27579m1 = aVar.f193347l;
            ResultKt.m150695b(objMo167084c);
            abstractC27387k1 = (AbstractC27387k0) objMo167084c;
            if (abstractC27387k1 instanceof AbstractC27387k0.b) {
                if (abstractC27387k1 instanceof AbstractC27387k0.a) {
                    return new AbstractC27565i.a(((AbstractC27387k0.a) abstractC27387k1).f192763a);
                }
                throw new NoWhenBranchMatchedException();
            }
            obj = ((AbstractC27387k0.b) abstractC27387k1).f192764a;
            if (obj instanceof C27558f1) {
                interfaceC27561g1 = c27579m1.f193345c;
                interfaceC27561g1.mo167094d(((C27558f1) obj).f193287a);
                if (z2) {
                    interfaceC27561g1.mo167093b();
                }
            }
        }
        return AbstractC27565i.e.f193307a;
    }
}
