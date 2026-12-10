package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import spay.sdk.domain.model.response.ContentResponse;

/* JADX INFO: renamed from: a.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0106k0 extends AbstractC0120l4<C0226w0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0208u2 f575a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0029c5 f576b;

    /* JADX INFO: renamed from: c */
    public final C0096j0 f577c;

    /* JADX INFO: renamed from: d */
    public int f578d;

    /* JADX INFO: renamed from: a.k0$a */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentOrderUseCase", m151441f = "GetPaymentOrderUseCase.kt", m151442l = {106}, m151443m = "retryWithCount")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f579l;

        /* JADX INFO: renamed from: n */
        public int f581n;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f579l = obj;
            this.f581n |= Integer.MIN_VALUE;
            return C0106k0.this.m108e(null, null, this);
        }
    }

    public C0106k0(InterfaceC0208u2 sPayRepository, InterfaceC0029c5 sPayStorage, C0096j0 exceptionHandler) {
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        this.f575a = sPayRepository;
        this.f576b = sPayStorage;
        this.f577c = exceptionHandler;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: d */
    public static final Object m107d(C0106k0 c0106k0, C0226w0 c0226w0, CoroutineDispatcher coroutineDispatcher, ContentResponse contentResponse, Continuation continuation) {
        C0135n c0135n;
        InterfaceC0029c5 interfaceC0029c5;
        AbstractC0172q6.j jVar;
        c0106k0.getClass();
        if (continuation instanceof C0135n) {
            c0135n = (C0135n) continuation;
            int i3 = c0135n.f750o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0135n.f750o = i3 - Integer.MIN_VALUE;
            } else {
                c0135n = new C0135n(c0106k0, continuation);
            }
        } else {
            c0135n = new C0135n(c0106k0, continuation);
        }
        Object objM108e = c0135n.f748m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0135n.f750o;
        if (i4 == 0) {
            ResultKt.m150695b(objM108e);
            int code = contentResponse.getCode();
            if (code == 200) {
                interfaceC0029c5 = c0106k0.f576b;
                jVar = new AbstractC0172q6.j(AbstractC0064f8.c.f410a);
            } else if (code != 400) {
                c0135n.f747l = c0106k0;
                c0135n.f750o = 1;
                objM108e = c0106k0.m108e(c0226w0, coroutineDispatcher, c0135n);
                if (objM108e == objF) {
                    return objF;
                }
            } else {
                interfaceC0029c5 = c0106k0.f576b;
                jVar = new AbstractC0172q6.j(new AbstractC0064f8.a(contentResponse.getErrorResponse()));
            }
            interfaceC0029c5.mo31a(jVar);
            return Unit.f175455a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0106k0 = c0135n.f747l;
        ResultKt.m150695b(objM108e);
        if (!((Boolean) objM108e).booleanValue()) {
            interfaceC0029c5 = c0106k0.f576b;
            jVar = new AbstractC0172q6.j(AbstractC0064f8.b.f409a);
            interfaceC0029c5.mo31a(jVar);
        }
        return Unit.f175455a;
    }

    @Override // p000a.AbstractC0120l4
    /* JADX INFO: renamed from: c */
    public final Object mo15c(Object obj, CoroutineDispatcher coroutineDispatcher, boolean z2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(coroutineDispatcher.plus(SupervisorKt.m158647b(null, 1, null)), new C0013b0(z2, this, (C0226w0) obj, coroutineDispatcher, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m108e(C0226w0 c0226w0, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f581n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f581n = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f579l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f581n;
        boolean z2 = true;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            int i5 = this.f578d;
            if (i5 < 3) {
                this.f578d = i5 + 1;
                aVar.f581n = 1;
                Object objMo15c = mo15c(c0226w0, coroutineDispatcher, true, aVar);
                if (objMo15c != IntrinsicsKt.m151432f()) {
                    objMo15c = Unit.f175455a;
                }
                if (objMo15c == objF) {
                    return objF;
                }
            } else {
                z2 = false;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Boxing.m151433a(z2);
    }
}
