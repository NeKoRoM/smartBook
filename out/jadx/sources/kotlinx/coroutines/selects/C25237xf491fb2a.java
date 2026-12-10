package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.selects.SelectImplementation", m151441f = "Select.kt", m151442l = {721}, m151443m = "processResultAndInvokeBlockRecoveringException")
final class C25237xf491fb2a extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f182405l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SelectImplementation f182406m;

    /* JADX INFO: renamed from: n */
    int f182407n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C25237xf491fb2a(SelectImplementation selectImplementation, Continuation continuation) {
        super(continuation);
        this.f182406m = selectImplementation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182405l = obj;
        this.f182407n |= Integer.MIN_VALUE;
        return this.f182406m.m159664v(null, null, this);
    }
}
