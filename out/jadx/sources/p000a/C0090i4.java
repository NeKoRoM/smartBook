package p000a;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: a.i4 */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel", m151441f = "RedirectActivityViewModel.kt", m151442l = {362}, m151443m = "getOrderScreenDataWithOrderId")
public final class C0090i4 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f493l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0038d3 f494m;

    /* JADX INFO: renamed from: n */
    public int f495n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0090i4(C0038d3 c0038d3, Continuation continuation) {
        super(continuation);
        this.f494m = c0038d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f493l = obj;
        this.f495n |= Integer.MIN_VALUE;
        return C0038d3.m33h(this.f494m, null, null, this);
    }
}
