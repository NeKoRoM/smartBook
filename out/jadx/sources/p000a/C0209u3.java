package p000a;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import spay.sdk.C27904a;
import spay.sdk.SPaySdkApp;

/* JADX INFO: renamed from: a.u3 */
/* JADX INFO: loaded from: classes11.dex */
public final class C0209u3 extends AbstractC0189s3 {

    /* JADX INFO: renamed from: n */
    public final MutableStateFlow f1106n;

    /* JADX INFO: renamed from: o */
    public final MutableStateFlow f1107o;

    /* JADX INFO: renamed from: a.u3$a */
    /* JADX INFO: loaded from: classes9.dex */
    public enum a {
        SUCCESS,
        FAILURE,
        PROCESSING
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0209u3(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract, C0112k6 clearSdkUtil) {
        C27904a.c cVarM167463c;
        super(dynatraceUtil, sPayDataContract, clearSdkUtil);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(clearSdkUtil, "clearSdkUtil");
        String strM167471b = null;
        this.f1106n = StateFlowKt.m159308a(new C0002a0(null));
        C27904a config = SPaySdkApp.INSTANCE.getInstance().getConfig();
        if (config != null && (cVarM167463c = config.m167463c()) != null) {
            strM167471b = cVarM167463c.m167471b();
        }
        this.f1107o = StateFlowKt.m159308a(strM167471b);
    }
}
