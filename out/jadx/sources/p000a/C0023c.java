package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Dispatchers;
import spay.sdk.domain.model.Scenarios;

/* JADX INFO: renamed from: a.c */
/* JADX INFO: loaded from: classes14.dex */
public final class C0023c extends AbstractC0051e5 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0208u2 f116a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0087i1 f117b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0029c5 f118c;

    /* JADX INFO: renamed from: d */
    public final C0180r4 f119d;

    public C0023c(InterfaceC0208u2 sPayRepository, InterfaceC0087i1 sPayDataContract, InterfaceC0029c5 sPayStorage, C0180r4 orderScreenInteractor) {
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(orderScreenInteractor, "orderScreenInteractor");
        this.f116a = sPayRepository;
        this.f117b = sPayDataContract;
        this.f118c = sPayStorage;
        this.f119d = orderScreenInteractor;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m19a(Continuation continuation) {
        C0012b c0012b;
        InterfaceC0029c5 interfaceC0029c5;
        AbstractC0172q6.n nVar;
        Unit unit;
        C0023c c0023c;
        C0023c c0023c2;
        if (continuation instanceof C0012b) {
            c0012b = (C0012b) continuation;
            int i3 = c0012b.f71o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0012b.f71o = i3 - Integer.MIN_VALUE;
            } else {
                c0012b = new C0012b(this, continuation);
            }
        } else {
            c0012b = new C0012b(this, continuation);
        }
        Object obj = c0012b.f69m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0012b.f71o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (StringsKt.m158041n0(this.f117b.mo95l())) {
                interfaceC0029c5 = this.f118c;
                nVar = new AbstractC0172q6.n(AbstractC0185s.a.f998a);
                interfaceC0029c5.mo31a(nVar);
            } else {
                Scenarios scenariosMo101r = this.f117b.mo101r();
                unit = null;
                if (Intrinsics.m151739e(scenariosMo101r, Scenarios.AutoPayScenario.INSTANCE)) {
                    C0211u5 c0211u5Mo98o = this.f117b.mo98o();
                    if (c0211u5Mo98o != null) {
                        C0180r4 c0180r4 = this.f119d;
                        c0012b.f68l = this;
                        c0012b.f71o = 1;
                        if (c0180r4.m133a(c0211u5Mo98o, Dispatchers.m158454b(), c0012b) == objF) {
                            return objF;
                        }
                        c0023c2 = this;
                        unit = Unit.f175455a;
                    } else {
                        c0023c2 = this;
                    }
                    if (unit == null) {
                        interfaceC0029c5 = c0023c2.f118c;
                        nVar = new AbstractC0172q6.n(AbstractC0185s.a.f998a);
                        interfaceC0029c5.mo31a(nVar);
                    }
                } else if (Intrinsics.m151739e(scenariosMo101r, Scenarios.ManualPayScenario.INSTANCE)) {
                    C0211u5 c0211u5Mo93j = this.f117b.mo93j();
                    if (c0211u5Mo93j != null) {
                        C0180r4 c0180r5 = this.f119d;
                        c0012b.f68l = this;
                        c0012b.f71o = 2;
                        if (c0180r5.m133a(c0211u5Mo93j, Dispatchers.m158454b(), c0012b) == objF) {
                            return objF;
                        }
                        c0023c = this;
                        unit = Unit.f175455a;
                    } else {
                        c0023c = this;
                    }
                    if (unit == null) {
                        interfaceC0029c5 = c0023c.f118c;
                        nVar = new AbstractC0172q6.n(AbstractC0185s.a.f998a);
                        interfaceC0029c5.mo31a(nVar);
                    }
                }
            }
        } else if (i4 == 1) {
            c0023c2 = c0012b.f68l;
            ResultKt.m150695b(obj);
            unit = Unit.f175455a;
            if (unit == null) {
                interfaceC0029c5 = c0023c2.f118c;
                nVar = new AbstractC0172q6.n(AbstractC0185s.a.f998a);
                interfaceC0029c5.mo31a(nVar);
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0023c = c0012b.f68l;
            ResultKt.m150695b(obj);
            unit = Unit.f175455a;
            if (unit == null) {
                interfaceC0029c5 = c0023c.f118c;
                nVar = new AbstractC0172q6.n(AbstractC0185s.a.f998a);
                interfaceC0029c5.mo31a(nVar);
            }
        }
        return Unit.f175455a;
    }
}
