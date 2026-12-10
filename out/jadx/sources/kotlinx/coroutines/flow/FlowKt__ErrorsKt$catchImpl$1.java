package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", m151441f = "Errors.kt", m151442l = {152}, m151443m = "catchImpl")
final class FlowKt__ErrorsKt$catchImpl$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181511l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181512m;

    /* JADX INFO: renamed from: n */
    int f181513n;

    FlowKt__ErrorsKt$catchImpl$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181512m = obj;
        this.f181513n |= Integer.MIN_VALUE;
        return FlowKt.m159107h(null, null, this);
    }
}
