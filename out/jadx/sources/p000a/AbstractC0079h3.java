package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.h3 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC0079h3 extends AbstractC0058f2 {

    /* JADX INFO: renamed from: h */
    public final C0112k6 f461h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0079h3(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract, C0112k6 clearSdkUtil) {
        super(dynatraceUtil, sPayDataContract);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(clearSdkUtil, "clearSdkUtil");
        this.f461h = clearSdkUtil;
    }

    @Override // p000a.AbstractC0058f2
    /* JADX INFO: renamed from: j */
    public final void mo55j() {
        super.mo55j();
        this.f461h.f641a.mo73a(InterfaceC0087i1.a.ALL);
        SPayButton.INSTANCE.clearSubComponent$SPaySDK_release();
    }
}
